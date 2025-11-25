import React, { useState, useEffect } from 'react';
import Navbar from '../components/Navbar';
import api from '../utils/api';
import { toast } from 'react-toastify';
import './History.css';

const History = () => {
  const [sensorData, setSensorData] = useState([]);
  const [filteredData, setFilteredData] = useState([]);
  const [loading, setLoading] = useState(true);
  const [filters, setFilters] = useState({
    startDate: '',
    endDate: '',
  });

  useEffect(() => {
    fetchSensorData();
  }, []);

  const fetchSensorData = async () => {
    try {
      const response = await api.get('/sensor/data');
      setSensorData(response.data);
      setFilteredData(response.data);
    } catch (error) {
      toast.error('Failed to load sensor data');
      console.error(error);
    } finally {
      setLoading(false);
    }
  };

  const handleFilterChange = (e) => {
    setFilters({
      ...filters,
      [e.target.name]: e.target.value,
    });
  };

  const applyFilters = () => {
    if (!filters.startDate || !filters.endDate) {
      setFilteredData(sensorData);
      return;
    }

    const start = new Date(filters.startDate);
    const end = new Date(filters.endDate);

    const filtered = sensorData.filter((data) => {
      const dataDate = new Date(data.timestamp);
      return dataDate >= start && dataDate <= end;
    });

    setFilteredData(filtered);
    toast.success(`Filtered ${filtered.length} records`);
  };

  const clearFilters = () => {
    setFilters({ startDate: '', endDate: '' });
    setFilteredData(sensorData);
  };

  const handleDelete = async (id) => {
    if (!window.confirm('Are you sure you want to delete this record?')) {
      return;
    }

    try {
      await api.delete(`/sensor/data/${id}`);
      toast.success('Record deleted successfully');
      fetchSensorData();
    } catch (error) {
      toast.error(error.response?.data?.message || 'Failed to delete record');
    }
  };

  const getSeverityBadge = (severity) => {
    const badges = {
      NORMAL: 'badge-normal',
      HIGH: 'badge-high',
      CRITICAL: 'badge-critical',
    };
    return `badge ${badges[severity]}`;
  };

  if (loading) {
    return (
      <div>
        <Navbar />
        <div className="spinner"></div>
      </div>
    );
  }

  return (
    <div>
      <Navbar />
      <div className="history-container">
        <div className="history-header">
          <h1>📜 History</h1>
          <p>View and manage your sensor data records</p>
        </div>

        <div className="filters-section glass-card">
          <h3>🔍 Filter by Date Range</h3>
          <div className="filters-grid">
            <div className="input-group">
              <label htmlFor="startDate">Start Date</label>
              <input
                type="datetime-local"
                id="startDate"
                name="startDate"
                value={filters.startDate}
                onChange={handleFilterChange}
              />
            </div>
            <div className="input-group">
              <label htmlFor="endDate">End Date</label>
              <input
                type="datetime-local"
                id="endDate"
                name="endDate"
                value={filters.endDate}
                onChange={handleFilterChange}
              />
            </div>
            <div className="filter-actions">
              <button onClick={applyFilters} className="btn btn-primary">
                Apply Filters
              </button>
              <button onClick={clearFilters} className="btn btn-danger">
                Clear
              </button>
            </div>
          </div>
        </div>

        <div className="history-table glass-card">
          <h3>📊 Sensor Records ({filteredData.length})</h3>
          <div className="table-container">
            <table>
              <thead>
                <tr>
                  <th>Timestamp</th>
                  <th>Sensor Type</th>
                  <th>Value</th>
                  <th>Severity</th>
                  <th>Status</th>
                  <th>Actions</th>
                </tr>
              </thead>
              <tbody>
                {filteredData.length === 0 ? (
                  <tr>
                    <td colSpan="6" style={{ textAlign: 'center', padding: '32px' }}>
                      No records found
                    </td>
                  </tr>
                ) : (
                  filteredData.map((data) => (
                    <tr key={data.id} className={data.isPeak ? 'peak-row' : ''}>
                      <td>{new Date(data.timestamp).toLocaleString()}</td>
                      <td>{data.sensorType}</td>
                      <td>{data.value.toFixed(2)}</td>
                      <td>
                        <span className={getSeverityBadge(data.severity)}>
                          {data.severity}
                        </span>
                      </td>
                      <td>
                        {data.isPeak && (
                          <span className="badge badge-peak">⭐ PEAK</span>
                        )}
                      </td>
                      <td>
                        <button
                          onClick={() => handleDelete(data.id)}
                          className="btn btn-danger btn-sm"
                        >
                          Delete
                        </button>
                      </td>
                    </tr>
                  ))
                )}
              </tbody>
            </table>
          </div>
        </div>
      </div>
    </div>
  );
};

export default History;
