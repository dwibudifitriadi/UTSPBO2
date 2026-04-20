# DOKUMENTASI STRUKTUR PROJECT SIAKADEMIK

## 📂 Struktur Direktori Lengkap

```
SIAcademic/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/siakademik/
│   │   │       ├── config/                    # 🔧 Konfigurasi & Database
│   │   │       │   ├── Config.java           # Baca konfigurasi dari file
│   │   │       │   └── DatabaseConnection.java # Singleton koneksi database
│   │   │       │
│   │   │       ├── model/                     # 📊 Entity Classes
│   │   │       │   ├── User.java             # Model User
│   │   │       │   ├── Mahasiswa.java        # Model Mahasiswa
│   │   │       │   ├── Dosen.java            # Model Dosen
│   │   │       │   ├── Matakuliah.java       # Model Matakuliah
│   │   │       │   ├── Prodi.java            # Model Program Studi
│   │   │       │   ├── DosenPengampu.java    # Model Relasi Dosen-MK
│   │   │       │   ├── KRS.java              # Model Kartu Rencana Studi
│   │   │       │   ├── Nilai.java            # Model Nilai
│   │   │       │   └── PembayaranUKT.java    # Model Pembayaran UKT
│   │   │       │
│   │   │       ├── dao/                      # 🔍 Data Access Objects
│   │   │       │   ├── UserDAO.java          # CRUD untuk User
│   │   │       │   ├── MahasiswaDAO.java     # CRUD untuk Mahasiswa
│   │   │       │   ├── DosenDAO.java         # CRUD untuk Dosen
│   │   │       │   ├── MatakuliahDAO.java    # CRUD untuk Matakuliah
│   │   │       │   ├── ProdiDAO.java         # CRUD untuk Prodi
│   │   │       │   ├── KRSdao.java           # CRUD untuk KRS (template)
│   │   │       │   ├── NilaiDAO.java         # CRUD untuk Nilai (template)
│   │   │       │   └── PembayaranUKTDAO.java # CRUD untuk UKT (template)
│   │   │       │
│   │   │       ├── service/                  # 🎯 Business Logic
│   │   │       │   ├── AuthService.java      # Login, password change, role check
│   │   │       │   ├── KRSService.java       # Business logic KRS (template)
│   │   │       │   └── NilaiService.java     # Business logic Nilai (template)
│   │   │       │
│   │   │       ├── controller/               # 🎮 Controllers
│   │   │       │   ├── LoginController.java  # Handle login flow
│   │   │       │   ├── MahasiswaController.java # Handle mahasiswa operations
│   │   │       │   ├── DosenController.java  # Handle dosen operations
│   │   │       │   ├── KRSController.java    # Handle KRS operations
│   │   │       │   └── NilaiController.java  # Handle nilai operations
│   │   │       │
│   │   │       ├── view/                     # 🖼️ GUI Swing Forms
│   │   │       │   ├── LoginFrame.java       # Frame login
│   │   │       │   ├── MainDashboard.java    # Dashboard utama
│   │   │       │   │
│   │   │       │   ├── admin/                # Menu Admin
│   │   │       │   │   ├── MahasiswaForm.java    # Form master mahasiswa
│   │   │       │   │   ├── DosenForm.java       # Form master dosen
│   │   │       │   │   ├── MatakuliahForm.java  # Form master matakuliah
│   │   │       │   │   ├── ProdiForm.java       # Form master prodi
│   │   │       │   │   └── UserManagementForm.java # Form manajemen user
│   │   │       │   │
│   │   │       │   ├── operator/             # Menu Operator
│   │   │       │   │   ├── KRSForm.java      # Form KRS
│   │   │       │   │   ├── NilaiForm.java    # Form Nilai
│   │   │       │   │   └── UKTForm.java      # Form Pembayaran UKT
│   │   │       │   │
│   │   │       │   ├── shared/               # Shared Components
│   │   │       │   │   ├── ChangePasswordDialog.java # Dialog ganti password
│   │   │       │   │   ├── AboutDialog.java  # Dialog tentang app
│   │   │       │   │   └── TablePanel.java   # Custom table component
│   │   │       │   │
│   │   │       │   └── components/           # Custom Swing Components
│   │   │       │       ├── CustomTableModel.java
│   │   │       │       ├── ComboBoxRenderer.java
│   │   │       │       └── ButtonRenderer.java
│   │   │       │
│   │   │       ├── utils/                    # 🛠️ Utility Classes
│   │   │       │   ├── PasswordUtil.java     # SHA-256 hashing & verification
│   │   │       │   ├── DateUtil.java         # Date formatting & operations
│   │   │       │   ├── ValidationUtil.java   # Input validation
│   │   │       │   ├── SessionManager.java   # Session management (singleton)
│   │   │       │   └── ExportExcelUtil.java  # Export to Excel (template)
│   │   │       │
│   │   │       ├── enum/                     # 📋 Enum Types
│   │   │       │   ├── RoleEnum.java         # ADMIN, OPERATOR
│   │   │       │   ├── JabatanEnum.java      # DOSEN, DOSEN_WALI, KAPRODI
│   │   │       │   └── StatusEnum.java       # AKTIF, NONAKTIF
│   │   │       │
│   │   │       └── main/                     # 🚀 Entry Point
│   │   │           └── MainApp.java          # Main application class
│   │   │
│   │   └── resources/                        # 📄 Resources
│   │       ├── db.properties                 # Database configuration
│   │       ├── log4j.properties              # Logging configuration
│   │       ├── icons/                        # Icons untuk UI
│   │       │   ├── dashboard.png
│   │       │   ├── user.png
│   │       │   └── logout.png
│   │       └── sql/                          # SQL Query scripts
│   │           └── queries.sql
│   │
│   └── test/                                 # 🧪 Unit Tests
│       └── java/com/siakademik/
│           ├── dao/
│           │   └── UserDAOTest.java
│           └── service/
│               └── AuthServiceTest.java
│
├── lib/                                      # 📦 External Libraries
│   └── mysql-connector-j-8.x.x.jar           # MySQL JDBC Driver
│
├── database/                                 # 💾 Database Files
│   └── uts_pbo2.sql                          # Database initialization script
│
├── bin/                                      # 🔨 Compiled Classes (auto-generated)
│   └── com/siakademik/...
│
├── docs/                                     # 📚 Documentation
│   ├── SETUP_GUIDE.md                        # Setup & instalasi guide
│   ├── API_DOCUMENTATION.md                  # API documentation
│   ├── DATABASE_SCHEMA.md                    # Database schema explanation
│   └── USER_MANUAL.md                        # User manual
│
├── logs/                                     # 📝 Log Files (auto-generated)
│   └── app.log
│
├── build.bat                                 # 🖥️ Compile script (Windows)
├── build.sh                                  # 🐧 Compile script (Linux/Mac)
├── run.bat                                   # ▶️ Run script (Windows)
├── run.sh                                    # ▶️ Run script (Linux/Mac)
│
├── .gitignore                                # Git ignore file
├── README.md                                 # Project readme
└── SIAcademic.iml                           # IntelliJ IDEA project file (optional)
```

## 🏗️ Arsitektur Aplikasi

```
┌─────────────────────────────────────────────┐
│           UI Layer (Swing GUI)              │
│  ┌──────────────────────────────────────┐   │
│  │   LoginFrame    │    MainDashboard   │   │
│  │  MahasiswaForm  │  DosenForm ...     │   │
│  └──────────────────────────────────────┘   │
└─────────────────────────────────────────────┘
                      ▲
                      │
┌─────────────────────────────────────────────┐
│       Controller Layer (Logic Flow)         │
│  ┌──────────────────────────────────────┐   │
│  │  LoginController  MahasiswaController│   │
│  │  DosenController  KRSController      │   │
│  └──────────────────────────────────────┘   │
└─────────────────────────────────────────────┘
                      ▲
                      │
┌─────────────────────────────────────────────┐
│        Service Layer (Business Logic)       │
│  ┌──────────────────────────────────────┐   │
│  │   AuthService   │   KRSService       │   │
│  │   NilaiService  │                    │   │
│  └──────────────────────────────────────┘   │
└─────────────────────────────────────────────┘
                      ▲
                      │
┌─────────────────────────────────────────────┐
│         DAO Layer (Data Access)             │
│  ┌──────────────────────────────────────┐   │
│  │ UserDAO  │  MahasiswaDAO  │ DosenDAO │   │
│  │ MatakuliahDAO │ KRSdao │ NilaiDAO    │   │
│  └──────────────────────────────────────┘   │
└─────────────────────────────────────────────┘
                      ▲
                      │
┌─────────────────────────────────────────────┐
│      Database Layer (MySQL Database)        │
│  ┌──────────────────────────────────────┐   │
│  │ DatabaseConnection │ uts_pbo2 (DB)   │   │
│  └──────────────────────────────────────┘   │
└─────────────────────────────────────────────┘
```

## 📊 Database Schema

### Tabel Utama:
- **users**: Menyimpan data user (admin, operator)
- **dosen**: Menyimpan data dosen
- **prodi**: Menyimpan data program studi
- **mahasiswa**: Menyimpan data mahasiswa
- **matakuliah**: Menyimpan data matakuliah
- **dosen_pengampu**: Relasi many-to-many antara dosen dan matakuliah
- **krs**: Kartu rencana studi mahasiswa
- **nilai**: Nilai mahasiswa per matakuliah
- **pembayaran_ukt**: Status pembayaran UKT

## 🔑 Key Classes Explanation

### Config.java
Membaca konfigurasi database dari file `db.properties`

### DatabaseConnection.java
Singleton pattern untuk mengelola koneksi database

### DAO Classes
Mengimplementasikan CRUD operations dengan prepared statements untuk keamanan

### Model Classes
Plain Old Java Objects (POJO) yang represent table di database

### Service Classes
Berisi business logic dan validation

### Controller Classes
Menghubungkan view dengan service/DAO

### View Classes
Extend dari JPanel atau JFrame untuk Swing GUI

### Utils
Helper classes untuk password hashing, date formatting, input validation, dll

## 🔒 Security Features

- **Password Hashing**: SHA-256
- **Session Management**: Singleton SessionManager
- **Role-based Access Control**: Admin vs Operator
- **SQL Injection Prevention**: Prepared Statements
- **Input Validation**: ValidationUtil class

## 📝 Naming Conventions

- **Classes**: PascalCase (UserDAO, LoginFrame)
- **Methods**: camelCase (getUsername, handleLogin)
- **Variables**: camelCase (userName, isActive)
- **Constants**: UPPER_CASE (DB_DRIVER, DEFAULT_SIZE)
- **Packages**: lowercase (com.siakademik.dao)

---

**Untuk pertanyaan lebih lanjut, silakan baca SETUP_GUIDE.md**

