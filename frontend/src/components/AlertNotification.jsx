import React from 'react';
import './AlertNotification.css';

const AlertNotification = ({ alerts }) => {
  if (!alerts || alerts.length === 0) return null;

  return (
    <div className="alerts-container">
      <h3 className="alerts-title">🚨 Critical Alerts</h3>
      {alerts.slice(0, 5).map((alert) => (
        <div key={alert.id} className="alert alert-critical">
          <div className="alert-icon">⚠️</div>
          <div className="alert-content">
            <div className="alert-message">{alert.message}</div>
            <div className="alert-time">
              {new Date(alert.timestamp).toLocaleString()}
            </div>
          </div>
        </div>
      ))}
    </div>
  );
};

export default AlertNotification;
