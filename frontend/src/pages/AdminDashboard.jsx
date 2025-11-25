import React, { useState, useEffect } from 'react';
import Navbar from '../components/Navbar';
import api from '../utils/api';
import { toast } from 'react-toastify';
import './AdminDashboard.css';

const AdminDashboard = () => {
  const [stats, setStats] = useState(null);
  const [users, setUsers] = useState([]);
  const [allData, setAllData] = useState([]);
  const [alerts, setAlerts] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchAdminData();
  }, []);

  const fetchAdminData = async () => {
    try {
      const [statsRes, usersRes, dataRes, alertsRes] = await Promise.all([
        api.get('/admin/dashboard'),
        api.get('/admin/users'),
        api.get('/admin/sensor/data'),
        api.get('/admin/alerts'),
      ]);

      setStats(statsRes.data);
      setUsers(usersRes.data);
      setAllData(dataRes.data);
      setAlerts(alertsRes.data);
    } catch (error) {
      toast.error('Failed to load admin dashboard data');
      console.error(error);
    } finally {
      setLoading(false);
    }
  };

  const handleDeleteData = async (id) => {
    if (!window.confirm('Are you sure you want to delete this record?')) {
      return;
    }

    try {
      await api.delete(`/admin/sensor/data/${id}`);
      toast.success('Record deleted successfully');
      fetchAdminData();
    } catch (error) {
      toast.error('Failed to delete record');
    }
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
      <div className="admin-container">
        <div className="admin-header">
          <h1>👑 Admin Dashboard</h1>
          <p>System-wide analytics and management</p>
        </div>

        <div className="stats-grid">
          <div className="stat-card glass-card">
            <div className="stat-icon">👥</div>
            <div className="stat-content">
              <div className="stat-value">{stats?.totalUsers || 0}</div>
              <div className="stat-label">Total Users</div>
            </div>
          </div>

          <div className="stat-card glass-card">
            <div className="stat-icon">📊</div>
            <div className="stat-content">
              <div className="stat-value">{stats?.totalReadings || 0}</div>
              <div className="stat-label">Total Readings</div>
            </div>
          </div>

          <div className="stat-card glass-card">
            <div className="stat-icon">⚠️</div>
            <div className="stat-content">
              <div className="stat-value">{stats?.criticalAlerts || 0}</div>
              <div className="stat-label">Critical Alerts</div>
            </div>
          </div>

          <div className="stat-card glass-card">
            <div className="stat-icon">🔥</div>
            <div className="stat-content">
              <div className="stat-value">{stats?.highSeverityReadings || 0}</div>
              <div className="stat-label">High Severity</div>
            </div>
          </div>
        </div>

        {stats?.globalPeakReading && (
          <div className="peak-section glass-card">
            <h2>🏆 Global Peak Value</h2>
            <div className="peak-content">
              <div className="peak-type">{stats.globalPeakReading.sensorType}</div>
              <div className="peak-value">{stats.globalPeakReading.value.toFixed(2)}</div>
              <div className="peak-time">
                User: {stats.globalPeakReading.userId} | {new Date(stats.globalPeakReading.timestamp).toLocaleString()}
              </div>
            </div>
          </div>
        )}

        <div className="admin-section glass-card">
          <h2>👥 All Users ({users.length})</h2>
          <div className="table-container">
            <table>
              <thead>
                <tr>
                  <th>Username</th>
                  <th>Email</th>
                  <th>Role</th>
                  <th>Created At</th>
                </tr>
              </thead>
              <tbody>
                {users.map((user) => (
                  <tr key={user.id}>
                    <td>{user.username}</td>
                    <td>{user.email}</td>
                    <td>
                      <span className={`badge ${user.role === 'ADMIN' ? 'badge-critical' : 'badge-normal'}`}>
                        {user.role}
                      </span>
                    </td>
                    <td>{new Date(user.createdAt).toLocaleString()}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>

        <div className="admin-section glass-card">
          <h2>📊 All Sensor Data ({allData.length})</h2>
          <div className="table-container">
            <table>
              <thead>
                <tr>
                  <th>User ID</th>
                  <th>Timestamp</th>
                  <th>Sensor Type</th>
                  <th>Value</th>
                  <th>Severity</th>
                  <th>Actions</th>
                </tr>
              </thead>
              <tbody>
                {allData.slice(0, 50).map((data) => (
                  <tr key={data.id}>
                    <td>{data.userId}</td>
                    <td>{new Date(data.timestamp).toLocaleString()}</td>
                    <td>{data.sensorType}</td>
                    <td>{data.value.toFixed(2)}</td>
                    <td>
                      <span className={`badge badge-${data.severity.toLowerCase()}`}>
                        {data.severity}
                      </span>
                    </td>
                    <td>
                      <button
                        onClick={() => handleDeleteData(data.id)}
                        className="btn btn-danger btn-sm"
                      >
                        Delete
                      </button>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>

        <div className="admin-section glass-card">
          <h2>🚨 Critical Alerts ({alerts.length})</h2>
          <div className="alerts-list">
            {alerts.slice(0, 10).map((alert) => (
              <div key={alert.id} className="alert alert-critical">
                <div className="alert-icon">⚠️</div>
                <div className="alert-content">
                  <div className="alert-message">{alert.message}</div>
                  <div className="alert-time">
                    User: {alert.userId} | {new Date(alert.timestamp).toLocaleString()}
                  </div>
                </div>
              </div>
            ))}
          </div>
        </div>
      </div>
    </div>
  );
};

export default AdminDashboard;
