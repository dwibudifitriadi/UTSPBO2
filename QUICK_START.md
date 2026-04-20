# 🚀 QUICK START - SIAcademic

Panduan cepat untuk menjalankan aplikasi SIAcademic.

## ⚡ 5 Langkah Cepat

### 1️⃣ Download & Setup
```bash
# Clone/Download project
# Pastikan Anda sudah di folder SIAcademic
cd SIAcademic
```

### 2️⃣ Setup Database
```bash
# Pastikan MySQL sudah running
# Open terminal/command prompt:

mysql -u root -p < database/uts_pbo2.sql

# Atau gunakan MySQL Workbench:
# - File → Open SQL Script
# - Pilih database/uts_pbo2.sql
# - Execute
```

### 3️⃣ Configure Database (Optional)
Edit `src/main/resources/db.properties` jika perlu:
```properties
db.url=jdbc:mysql://localhost:3306/uts_pbo2
db.user=root
db.password=your_password_here
```

### 4️⃣ Compile
**Windows:**
```cmd
build.bat
```

**Linux/Mac:**
```bash
./build.sh
```

### 5️⃣ Run
**Windows:**
```cmd
run.bat
```

**Linux/Mac:**
```bash
java -cp bin:lib/* com.siakademik.main.Main
```

## 🔐 Login Credentials

### Admin
- Username: `admin`
- Password: `admin123`

### Operator
- Username: `operator`
- Password: `operator123`

## 📋 Fitur Utama

### Admin Dashboard
- ✅ Master Mahasiswa (CRUD)
- ✅ Master Dosen (CRUD)
- ✅ Master Matakuliah
- ✅ Master Prodi (CRUD)
- ✅ Manajemen User
- ✅ Ganti Password

### Operator Dashboard
- ✅ KRS Management
- ✅ Nilai Management
- ✅ Pembayaran UKT
- ✅ Ganti Password

## 🆘 Troubleshooting

### "Database connection failed"
```
✓ Pastikan MySQL running
✓ Cek db.properties configuration
✓ Verifikasi username & password
```

### "JDBC Driver not found"
```
✓ Pastikan mysql-connector-j-*.jar ada di lib/
✓ Download: https://dev.mysql.com/downloads/connector/j/
```

### "Class Not Found"
```
✓ Jalankan build.bat/build.sh lagi
✓ Hapus folder bin dan compile ulang
```

## 📚 Dokumentasi Lengkap

- **SETUP_GUIDE.md** - Panduan instalasi detail
- **PROJECT_STRUCTURE.md** - Struktur project & arsitektur
- **README.md** - Project overview

## 💡 Tips

1. **First Time Run**
   - Pastikan database sudah diimport
   - Pastikan MySQL server sudah running
   - Check logs di console untuk debug

2. **Adding New Features**
   - Reference: `MahasiswaForm.java` atau `DosenForm.java`
   - Follow: Model → DAO → Service → Controller → View

3. **Database Issues**
   - Check MySQL Workbench untuk verify data
   - Rerun: `mysql -u root -p < database/uts_pbo2.sql`

## 🎯 Next Steps

1. ✅ Compile & Run aplikasi
2. ✅ Login dengan akun admin/operator
3. ✅ Explore features
4. ✅ Baca dokumentasi lengkap jika ada masalah
5. ✅ Develop new features sesuai kebutuhan

## ❓ FAQ

**Q: Gimana cara menambah data mahasiswa?**
A: Admin → Master Mahasiswa → Form input → Klik Tambah

**Q: Bagaimana cara ganti password?**
A: Klik tombol "Ganti Password" di top bar

**Q: Data tidak muncul di table?**
A: Klik tombol "Refresh" untuk reload data dari database

**Q: Gimana cara logout?**
A: Klik tombol "Logout" di top bar

## 📞 Support

Ada masalah? Cek:
1. SETUP_GUIDE.md
2. Console output (error messages)
3. MySQL Workbench (verify data)

---

**Happy Coding! 🎉**

Untuk dokumentasi detail, baca: **docs/SETUP_GUIDE.md**

