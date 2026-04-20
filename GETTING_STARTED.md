# 📋 SIAcademic - README & Getting Started

Selamat datang di **SIAcademic** - Sistem Informasi Akademik berbasis Java Swing!

## 🎯 Apa Itu SIAcademic?

SIAcademic adalah aplikasi desktop untuk manajemen akademik yang menyediakan fitur lengkap:
- **Master Data**: Mahasiswa, Dosen, Matakuliah, Program Studi
- **Transaksi**: KRS, Nilai, Pembayaran UKT
- **User Management**: Role-based access control

## 🚀 Mulai Sekarang!

### Pilihan 1: Quick Start (Rekomendasi untuk pemula)
👉 Buka file **QUICK_START.md** untuk setup cepat 5 langkah

### Pilihan 2: Setup Lengkap
👉 Buka file **docs/SETUP_GUIDE.md** untuk panduan detail

### Pilihan 3: Pahami Struktur
👉 Buka file **docs/PROJECT_STRUCTURE.md** untuk mengerti arsitektur

## 📊 Project Statistics

- **40+ Java Files** - Clean architecture dengan separation of concerns
- **8 DAO Classes** - Full CRUD operations untuk semua entity
- **3 Complete Forms** - MahasiswaForm, DosenForm, ProdiForm (fully functional)
- **5 Template Forms** - Siap dikembangkan lebih lanjut
- **Comprehensive Documentation** - Panduan setup, struktur, dan development

## 🔑 Fitur Utama

### 👨‍💼 Admin
- Dashboard
- Master Mahasiswa (Create, Read, Update, Delete)
- Master Dosen (CRUD)
- Master Matakuliah
- Master Prodi (CRUD)
- Manajemen User
- Ganti Password

### 👨‍💻 Operator
- Dashboard
- Transaksi KRS
- Transaksi Nilai
- Pembayaran UKT
- Ganti Password

## 🔐 Default Credentials

| Role | Username | Password |
|------|----------|----------|
| Admin | admin | admin123 |
| Operator | operator | operator123 |

## 📚 Dokumentasi

| File | Deskripsi |
|------|-----------|
| **QUICK_START.md** | Setup cepat 5 langkah ⚡ |
| **README.md** | Project overview |
| **docs/SETUP_GUIDE.md** | Panduan instalasi detail 📖 |
| **docs/PROJECT_STRUCTURE.md** | Arsitektur & struktur project 🏗️ |

## 🛠️ Technology Stack

- **Language**: Java 11+
- **GUI**: Java Swing
- **Database**: MySQL 5.7+
- **JDBC**: MySQL Connector/J 8.x
- **Security**: SHA-256 Password Hashing
- **Architecture**: MVC + DAO Pattern

## 📋 File Structure

```
SIAcademic/
├── src/main/java/com/siakademik/     ← Semua kode Java
│   ├── config/                        ← Database config
│   ├── model/                         ← Entity classes
│   ├── dao/                           ← Data access layer
│   ├── service/                       ← Business logic
│   ├── controller/                    ← Controllers
│   ├── view/                          ← GUI forms
│   ├── utils/                         ← Utilities
│   ├── enum/                          ← Enum types
│   └── main/                          ← Entry point
├── src/main/resources/                ← Config files
├── database/                          ← SQL scripts
├── docs/                              ← Documentation
├── lib/                               ← External libraries
├── build.bat / build.sh              ← Compile scripts
└── run.bat / run.sh                  ← Run scripts
```

## 🎯 Langkah Pertama

### 1. Setup Database
```bash
mysql -u root -p < database/uts_pbo2.sql
```

### 2. Compile
```bash
build.bat   # Windows
# atau
./build.sh  # Linux/Mac
```

### 3. Run
```bash
run.bat     # Windows
# atau
java -cp bin:lib/* com.siakademik.main.Main  # Linux/Mac
```

### 4. Login
- Username: `admin`
- Password: `admin123`

## 💡 Tips Pengembangan

### Menambah Fitur Baru
1. **Create Model** di `model/`
2. **Create DAO** di `dao/` (reference: MahasiswaDAO.java)
3. **Create Service** (optional) di `service/`
4. **Create Form** di `view/`
5. **Update MainDashboard** untuk tambah menu

### Contoh: Menambah CRUD Mahasiswa
- Model ✅ (Mahasiswa.java)
- DAO ✅ (MahasiswaDAO.java)
- Form ✅ (MahasiswaForm.java - fully implemented!)

Tinggal copy pattern dan sesuaikan dengan entity yang diinginkan.

## 🔍 Code Examples

### DAO Pattern
```java
// Lihat: MahasiswaDAO.java
public class MahasiswaDAO {
    public static Mahasiswa getByNim(String nim) { }
    public static List<Mahasiswa> getAll() { }
    public static boolean create(Mahasiswa m) { }
    public static boolean update(Mahasiswa m) { }
    public static boolean delete(String nim) { }
}
```

### Form Pattern
```java
// Lihat: MahasiswaForm.java
public class MahasiswaForm extends JPanel {
    private JTable tableData;
    private JButton btnAdd, btnEdit, btnDelete;
    
    public MahasiswaForm() {
        // Setup UI
    }
    
    private void loadData() { }
    private void handleAdd() { }
}
```

## ❓ FAQ

**Q: Bagaimana cara menjalankan aplikasi?**
A: Buka QUICK_START.md dan ikuti 5 langkah sederhana

**Q: Database tidak terdeteksi**
A: Pastikan:
1. MySQL server sudah running
2. Database uts_pbo2 sudah diimport
3. Konfigurasi db.properties sudah benar

**Q: Bagaimana cara membuat form baru?**
A: Lihat MahasiswaForm.java sebagai reference, copy pattern-nya

**Q: Form X menunjukkan "sedang dalam pengembangan"**
A: Ini template placeholder. Anda bisa mengembangkannya mengikuti pola MahasiswaForm.java

## 🐛 Troubleshooting

### Build Error
```
✓ Jalankan: build.bat atau ./build.sh
✓ Hapus folder bin dan compile ulang
✓ Pastikan semua Java file ada
```

### Runtime Error
```
✓ Lihat output di console untuk error message
✓ Verify database connection di db.properties
✓ Check MySQL Workbench untuk data
```

### GUI Issues
```
✓ Refresh tombol di form
✓ Check MySQL query di console
✓ Verify data di database
```

## 📞 Support & Contact

- Email: support@siakademik.com
- GitHub: https://github.com/siakademik
- Dokumentasi: Lihat folder `docs/`

## 📖 Dokumentasi Referensi

Untuk informasi lebih lengkap, baca:
1. **QUICK_START.md** - Quick setup guide
2. **docs/SETUP_GUIDE.md** - Detailed installation
3. **docs/PROJECT_STRUCTURE.md** - Architecture & design

## 🎓 Learning Resources

Yang bisa dipelajari dari project ini:
- ✅ MVC Architecture dengan Swing
- ✅ DAO Pattern untuk database access
- ✅ Singleton Pattern (DatabaseConnection, SessionManager)
- ✅ Password hashing dengan SHA-256
- ✅ Role-based access control
- ✅ Form validation
- ✅ Table management di Swing
- ✅ Dialog & modal windows

## 📝 License

MIT License - Silakan gunakan dan modifikasi sesuai kebutuhan

---

## 🚀 Sekarang Mulai!

1. Baca **QUICK_START.md** ← MULAI DARI SINI
2. Setup database
3. Compile & run aplikasi
4. Explore fitur-fiturnya
5. Develop fitur baru sesuai kebutuhan

**Happy Coding! 🎉**

---

**Dibuat dengan ❤️ untuk pembelajaran OOP & Desktop Application Development**

