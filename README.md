# IoT Sensor Data Collector

A secure, multi-user IoT Sensor Data Collection application built with **Java 25**, **Spring Boot**, **React**, **Vite**, and **MongoDB**. Features JWT authentication, role-based access control, real-time data visualization, and critical alert notifications.

## 🚀 Features

### Authentication & Security
- ✅ JWT-based authentication with access and refresh tokens
- ✅ bcrypt password hashing for secure storage
- ✅ Role-based access control (USER and ADMIN roles)
- ✅ Protected API endpoints with Spring Security

### User Features
- 📊 Real-time sensor data visualization with interactive charts
- ➕ Add sensor readings (Temperature, Humidity, Motion, Custom)
- 📜 Historical data view with date range filtering
- 🏆 Peak value tracking with visual indicators
- 🚨 Critical alert notifications for dangerous readings
- 👤 User profile management

### Admin Features
- 👑 System-wide analytics dashboard
- 👥 View all users and their statistics
- 📊 Access all sensor data from all users
- 🌍 Global peak value tracking
- 🗑️ Delete any sensor data (admin privilege)
- 🚨 Monitor all critical alerts

### Data Management
- 🏷️ Automatic severity labeling (NORMAL, HIGH, CRITICAL)
- 📈 Peak value identification and tracking
- ⚠️ Configurable alert thresholds per sensor type
- 🕒 Time-series data storage optimized for MongoDB

## 🛠️ Technology Stack

### Backend
- **Java 21 (LTS)** with modern features (records, sealed classes, pattern matching)
- **Spring Boot 3.3.5**
- **Spring Security** with JWT
- **Spring Data MongoDB**
- **Maven** for dependency management
- **bcrypt** for password hashing

### Frontend
- **React 18**
- **Vite** for fast development
- **React Router** for navigation
- **Axios** for API calls
- **Recharts** for data visualization
- **React Toastify** for notifications
- **JWT Decode** for token management

### Database
- **MongoDB** (local instance)
- Optimized for time-series sensor data
- Indexed fields for fast queries

## 📋 Prerequisites

Before running the application, ensure you have the following installed:

- **Java Development Kit (JDK) 21** - [Download](https://www.oracle.com/java/technologies/downloads/)
- **Maven 3.8+** - [Download](https://maven.apache.org/download.cgi)
- **Node.js 18+** and **npm** - [Download](https://nodejs.org/)
- **MongoDB 6.0+** - [Download](https://www.mongodb.com/try/download/community)
- **MongoDB Compass** (optional, for database inspection) - [Download](https://www.mongodb.com/products/compass)

## 🚀 Getting Started

### 1. Clone the Repository

```bash
cd "C:\Users\ri3ha\OneDrive\Desktop\Desktop\SEM 5\SEM 5 PRJCTS\BIG DATA PROJECT\other\DataCollector"
```

### 2. Start MongoDB

Ensure MongoDB is running on `mongodb://localhost:27017`

```bash
# Windows (if MongoDB is installed as a service)
net start MongoDB

# Or run mongod directly
mongod --dbpath "C:\data\db"
```

### 3. Backend Setup
 
1. Configure environment variables (see [Environment Setup](#-environment-setup))
 
2. Navigate to backend directory:
   ```bash
   cd backend
   ```

# Install dependencies and build
mvn clean install

# Run the Spring Boot application
mvn spring-boot:run
```

The backend will start on **http://localhost:8081**

### 4. Frontend Setup
 
 1. Configure environment variables (see [Environment Setup](#-environment-setup))
 
 2. Open a new terminal and navigate to frontend:
 
 ```bash
 cd frontend

# Install dependencies
npm install

# Start the development server
npm run dev
```

The frontend will start on **http://localhost:5173**

### 5. Access the Application

Open your browser and navigate to:
- **Frontend**: http://localhost:5173
- **Backend API**: http://localhost:8080/api

## 👥 Default User Accounts

You can register new users through the application. Use the following roles:

- **USER**: Regular user with access to personal sensor data
- **ADMIN**: Administrator with system-wide access

### Register Your First User

1. Go to http://localhost:5173/register
2. Fill in the registration form
3. Select role (USER or ADMIN)
4. Click "Register"

## 📊 API Endpoints

### Authentication (Public)
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login and get JWT tokens
- `POST /api/auth/refresh` - Refresh access token

### Sensor Data (Authenticated)
- `POST /api/sensor/data` - Add new sensor reading
- `GET /api/sensor/data` - Get user's sensor data
- `GET /api/sensor/data?startDate=...&endDate=...` - Filter by date range
- `GET /api/sensor/data/peak` - Get user's peak value
- `DELETE /api/sensor/data/{id}` - Delete user's sensor reading
- `GET /api/sensor/dashboard` - Get dashboard statistics
- `GET /api/sensor/alerts` - Get user's critical alerts

### Admin (ADMIN Role Required)
- `GET /api/admin/users` - Get all users
- `GET /api/admin/sensor/data` - Get all sensor data
- `GET /api/admin/sensor/data/peak` - Get global peak value
- `DELETE /api/admin/sensor/data/{id}` - Delete any sensor reading
- `GET /api/admin/dashboard` - Get system-wide statistics
- `GET /api/admin/alerts` - Get all critical alerts

## ⚙️ Environment Setup
 
 ### Backend Setup
 
 1. Create a `.env` file in the `backend` directory:
    ```bash
    cd backend
    # Create .env file
    ```
 
 2. Add the following configuration to `backend/.env`:
    ```env
    MONGO_URI=mongodb://localhost:27017/iot_sensor_db
    JWT_SECRET=YourSuperSecretKeyForJWTGeneration
    CORS_ALLOWED_ORIGINS=http://localhost:5173,http://localhost:3000
    ```
 
 ### Frontend Setup
 
 1. Create a `.env` file in the `frontend` directory:
    ```bash
    cd frontend
    # Create .env file
    ```
 
 2. Add the following configuration to `frontend/.env`:
    ```env
    VITE_API_URL=http://localhost:8081/api
    ```
 
 ## ⚙️ Configuration
 
 ### Backend Configuration
 
 The backend uses `application.properties` which now reads from the `.env` file. You generally don't need to edit `application.properties` directly.
 
 ### Frontend Configuration
 
 The frontend API URL is configured in `frontend/.env`.
 
 ```javascript
 // vite.config.js
 export default defineConfig({
   server: {
     proxy: {
       '/api': {
         target: 'http://localhost:8081',
         changeOrigin: true,
       }
     }
   }
 })
 ```

## 🎯 Alert Thresholds

Default thresholds for sensor types:

| Sensor Type | High Threshold | Critical Threshold |
|-------------|----------------|-------------------|
| Temperature | > 35°C | > 100°C |
| Humidity | > 70% | > 90% |
| Motion | > 50 units | > 100 units |
| Custom | > 50 units | > 100 units |

To modify thresholds, edit `backend/src/main/java/com/iot/sensor/model/SensorType.java`

## 🗄️ MongoDB Schema

### Collections

**users**
```javascript
{
  _id: ObjectId,
  username: String (unique),
  email: String (unique),
  password: String (bcrypt hashed),
  role: String ("USER" or "ADMIN"),
  createdAt: Date
}
```

**sensorData**
```javascript
{
  _id: ObjectId,
  userId: String,
  sensorType: String ("TEMPERATURE", "HUMIDITY", "MOTION", "CUSTOM"),
  value: Double,
  timestamp: Date,
  severity: String ("NORMAL", "HIGH", "CRITICAL"),
  isPeak: Boolean
}
```

**alerts**
```javascript
{
  _id: ObjectId,
  userId: String,
  sensorDataId: String,
  sensorType: String,
  value: Double,
  threshold: Double,
  message: String,
  timestamp: Date,
  acknowledged: Boolean
}
```

## 🧪 Testing

### Backend Tests

```bash
cd backend
mvn test
```

### Frontend Build

```bash
cd frontend
npm run build
```

## 📱 Screenshots

The application features:
- 🌙 Modern dark mode UI with glassmorphism effects
- 📊 Interactive charts with Recharts
- 🎨 Vibrant color scheme with smooth animations
- 📱 Fully responsive design for mobile, tablet, and desktop

## 🔒 Security Features

- **JWT Authentication**: Stateless authentication with access and refresh tokens
- **bcrypt Password Hashing**: Industry-standard password encryption
- **Role-Based Access Control**: Separate permissions for users and admins
- **CORS Protection**: Configured allowed origins
- **Input Validation**: Server-side validation for all inputs
- **Protected Routes**: Frontend route guards based on authentication and role

## 🐛 Troubleshooting

### MongoDB Connection Issues
```bash
# Check if MongoDB is running
mongo --eval "db.adminCommand('ping')"

# Restart MongoDB service
net stop MongoDB
net start MongoDB
```

### Backend Port Already in Use
```bash
# Change port in application.properties
server.port=8081
```

### Frontend Build Errors
```bash
# Clear node_modules and reinstall
rm -rf node_modules package-lock.json
npm install
```

## 📝 License

This project is created for educational purposes as part of a university Big Data project.

## 👨‍💻 Author

Created for SEM 5 Big Data Project

## 🙏 Acknowledgments

- Spring Boot for the robust backend framework
- React and Vite for the modern frontend development experience
- MongoDB for flexible NoSQL data storage
- Recharts for beautiful data visualizations
"# IoT-Sensor-Data-Collector" 
