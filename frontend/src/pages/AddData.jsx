import React, { useState } from 'react';
import Navbar from '../components/Navbar';
import api from '../utils/api';
import { toast } from 'react-toastify';
import './AddData.css';

const AddData = () => {
  const [formData, setFormData] = useState({
    sensorType: 'TEMPERATURE',
    value: '',
  });
  const [loading, setLoading] = useState(false);

  const sensorTypes = [
    { value: 'TEMPERATURE', label: 'Temperature (°C)', icon: '🌡️' },
    { value: 'HUMIDITY', label: 'Humidity (%)', icon: '💧' },
    { value: 'MOTION', label: 'Motion (units)', icon: '🏃' },
    { value: 'CUSTOM', label: 'Custom (units)', icon: '📊' },
  ];

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);

    try {
      await api.post('/sensor/data', {
        sensorType: formData.sensorType,
        value: parseFloat(formData.value),
      });

      toast.success('Sensor data added successfully!');
      setFormData({ sensorType: 'TEMPERATURE', value: '' });
    } catch (error) {
      toast.error(error.response?.data?.message || 'Failed to add sensor data');
    } finally {
      setLoading(false);
    }
  };

  const selectedSensor = sensorTypes.find((s) => s.value === formData.sensorType);

  return (
    <div>
      <Navbar />
      <div className="add-data-container">
        <div className="add-data-card glass-card">
          <div className="add-data-header">
            <h1>➕ Add Sensor Data</h1>
            <p>Record new sensor readings</p>
          </div>

          <form onSubmit={handleSubmit} className="add-data-form">
            <div className="input-group">
              <label htmlFor="sensorType">Sensor Type</label>
              <select
                id="sensorType"
                name="sensorType"
                value={formData.sensorType}
                onChange={handleChange}
                required
              >
                {sensorTypes.map((sensor) => (
                  <option key={sensor.value} value={sensor.value}>
                    {sensor.icon} {sensor.label}
                  </option>
                ))}
              </select>
            </div>

            <div className="input-group">
              <label htmlFor="value">
                Value {selectedSensor && `(${selectedSensor.label.split('(')[1]}`}
              </label>
              <input
                type="number"
                id="value"
                name="value"
                value={formData.value}
                onChange={handleChange}
                required
                step="0.01"
                placeholder="Enter sensor value"
              />
            </div>

            <button type="submit" className="btn btn-primary add-data-submit" disabled={loading}>
              {loading ? 'Adding...' : 'Add Data'}
            </button>
          </form>

          <div className="threshold-info glass-card">
            <h3>⚠️ Threshold Information</h3>
            <div className="threshold-grid">
              <div className="threshold-item">
                <div className="threshold-type">🌡️ Temperature</div>
                <div className="threshold-values">
                  <span className="badge badge-high">High: &gt; 35°C</span>
                  <span className="badge badge-critical">Critical: &gt; 100°C</span>
                </div>
              </div>
              <div className="threshold-item">
                <div className="threshold-type">💧 Humidity</div>
                <div className="threshold-values">
                  <span className="badge badge-high">High: &gt; 70%</span>
                  <span className="badge badge-critical">Critical: &gt; 90%</span>
                </div>
              </div>
              <div className="threshold-item">
                <div className="threshold-type">🏃 Motion</div>
                <div className="threshold-values">
                  <span className="badge badge-high">High: &gt; 50</span>
                  <span className="badge badge-critical">Critical: &gt; 100</span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};

export default AddData;
