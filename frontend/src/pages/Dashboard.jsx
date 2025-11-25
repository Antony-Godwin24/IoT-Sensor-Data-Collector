import React, { useState, useEffect } from 'react';
import Navbar from '../components/Navbar';
import AlertNotification from '../components/AlertNotification';
import api from '../utils/api';
import { LineChart, Line, XAxis, YAxis, CartesianGrid, Tooltip, Legend, ResponsiveContainer } from 'recharts';
import { toast } from 'react-toastify';
import './Dashboard.css';

const Dashboard = () => {
  const [stats, setStats] = useState(null);
  const [sensorData, setSensorData] = useState([]);
  const [alerts, setAlerts] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    fetchDashboardData();
  }, []);

  const fetchDashboardData = async () => {
    try {
      const [statsRes, dataRes, alertsRes] = await Promise.all([
        api.get('/sensor/dashboard'),
        api.get('/sensor/data'),
        api.get('/sensor/alerts'),
      ]);

      setStats(statsRes.data);
      setSensorData(dataRes.data);
      setAlerts(alertsRes.data);
    } catch (error) {
      toast.error('Failed to load dashboard data');
      console.error(error);
    } finally {
      setLoading(false);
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

  // Prepare chart data
  const chartData = sensorData.slice(0, 20).reverse().map((data) => ({
    time: new Date(data.timestamp).toLocaleTimeString(),
    value: data.value,
    type: data.sensorType,
  }));

  return (
    <div>
      <Navbar />
      <div className="dashboard-container">
        <div className="dashboard-header">
          <h1>📊 Dashboard</h1>
          <p>Real-time sensor data visualization</p>
        </div>

        <AlertNotification alerts={alerts} />

        <div className="stats-grid">
          <div className="stat-card glass-card">
            <div className="stat-icon">📈</div>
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

          <div className="stat-card glass-card">
            <div className="stat-icon">✅</div>
            <div className="stat-content">
              <div className="stat-value">{stats?.normalReadings || 0}</div>
              <div className="stat-label">Normal Readings</div>
            </div>
          </div>
        </div>

        {stats?.peakReading && (
          <div className="peak-section glass-card">
            <h2>🏆 Peak Value</h2>
            <div className="peak-content">
              <div className="peak-type">{stats.peakReading.sensorType}</div>
              <div className="peak-value">{stats.peakReading.value.toFixed(2)}</div>
              <div className="peak-time">
                {new Date(stats.peakReading.timestamp).toLocaleString()}
              </div>
            </div>
          </div>
        )}

        <div className="chart-section glass-card">
          <h2>📉 Sensor Data Trends</h2>
          <ResponsiveContainer width="100%" height={400}>
            <LineChart data={chartData}>
              <CartesianGrid strokeDasharray="3 3" stroke="#334155" />
              <XAxis dataKey="time" stroke="#94a3b8" />
              <YAxis stroke="#94a3b8" />
              <Tooltip
                contentStyle={{
                  background: '#1e293b',
                  border: '1px solid #334155',
                  borderRadius: '8px',
                }}
              />
              <Legend />
              <Line
                type="monotone"
                dataKey="value"
                stroke="#6366f1"
                strokeWidth={2}
                dot={{ fill: '#6366f1', r: 4 }}
                activeDot={{ r: 6 }}
              />
            </LineChart>
          </ResponsiveContainer>
        </div>
      </div>
    </div>
  );
};

export default Dashboard;
