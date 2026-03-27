# Biometric Medical System

A full-stack medical system with biometric authentication using face recognition. The application allows patients to register and login using facial recognition, and doctors to manage patient data and send medical reports.

## Features

- **Patient Registration & Login**: Secure authentication using face recognition and password
- **Doctor Registration & Login**: Separate authentication for medical professionals
- **Face Recognition**: Real-time face detection and verification using OpenCV
- **Medical Reports**: Doctors can send medical reports and files to patients
- **Payment Integration**: Payment processing functionality
- **Dashboard**: Separate dashboards for patients, doctors, and administrators

## Tech Stack

### Backend
- **Flask**: Python web framework
- **OpenCV**: Face detection and image processing
- **bcrypt**: Password hashing
- **Flask-CORS**: Cross-origin resource sharing

### Frontend
- **React**: JavaScript UI library
- **React Router**: Client-side routing
- **Axios**: HTTP client for API calls
- **Bootstrap**: CSS framework
- **Chart.js**: Data visualization
- **face-api.js**: Browser-based face detection

## Prerequisites

- Python 3.8+
- Node.js 14+
- npm or yarn

## Installation

### Backend Setup

1. Navigate to the project directory:
```bash
cd biometric-medical-system
```

2. Install Python dependencies:
```bash
pip install flask flask-cors bcrypt opencv-python numpy Pillow
```

3. Start the Flask server:
```bash
python backend/app.py
```

The backend will run on http://127.0.0.1:5000

### Frontend Setup

1. Navigate to the frontend directory:
```bash
cd frontend
```

2. Install Node.js dependencies:
```bash
npm install
```

3. Start the React development server:
```bash
npm start
```

The frontend will run on http://localhost:3000

## Project Structure

```
biometric-medical-system/
├── backend/
│   ├── app.py                 # Flask application
│   ├── haarcascade_frontalface_default.xml  # Face detection model
│   ├── users_db.json          # User database
│   └── uploads/               # User uploaded files
├── frontend/
│   ├── public/                # Static files
│   └── src/
│       ├── api/               # API integration
│       ├── components/        # React components
│       └── services/          # Service layer
├── framework/
│   └── bio/Medicalsystem/     # Java Spring Boot backend (optional)
└── README.md
```

## API Endpoints

### Authentication
- `POST /register` - Register a new patient with face image
- `POST /login` - Login with username, password, and face image
- `POST /register_doctor` - Register a new doctor
- `POST /login_doctor` - Login as doctor

### Data Management
- `POST /send_data` - Send medical data/reports to patients
- `GET /get_data` - Retrieve patient data
- `GET /get_users` - Get all registered users
- `GET /download_file` - Download medical files

## Usage

1. Start the backend server
2. Start the frontend development server
3. Open http://localhost:3000 in your browser
4. Register as a patient with face capture or login as a doctor
5. Access the respective dashboards

## Security Features

- Password hashing using bcrypt
- Face recognition for biometric authentication
- CORS protection
- Secure file handling

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Acknowledgments

- OpenCV for face detection
- React team for the amazing framework
- Flask for the lightweight backend framework
