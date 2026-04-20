# SETUP DAN INSTALASI SIAKADEMIK

## 1. PERSYARATAN SISTEM

- Java Development Kit (JDK) 11 atau lebih tinggi
- MySQL Server 5.7 atau lebih tinggi
- MySQL Connector/J 8.x (sudah di-include di folder lib/)
- Windows 7 atau lebih tinggi (atau Linux/Mac)

## 2. SETUP DATABASE

### Langkah 1: Jalankan MySQL Server
```bash
# Di Windows
mysql -u root -p

# Di Linux/Mac
mysql -u root -p
```

### Langkah 2: Import Database
```sql
-- Jalankan dari root project (direkomendasikan)
mysql -u root -p < database/uts_pbo2.sql
```

Alternatif jika Anda sudah masuk ke client MySQL:
```sql
SOURCE database/uts_pbo2.sql;
```

Atau bisa dengan GUI tool seperti MySQL Workbench:
- Buka MySQL Workbench
- Klik File > Open SQL Script
- Pilih `database/uts_pbo2.sql`
- Klik Execute

## 3. KONFIGURASI DATABASE

Edit file `src/main/resources/db.properties`:

```properties
# JDBC Driver (jangan diubah)
db.driver=com.mysql.cj.jdbc.Driver

# Database URL (sesuaikan dengan username dan password Anda)
db.url=jdbc:mysql://localhost:3306/uts_pbo2

# Username MySQL (default: root)
db.user=root

# Password MySQL (kosong jika tidak ada password)
db.password=

# Jika Anda menggunakan password:
# db.password=your_mysql_password
```

## 4. COMPILE PROJECT

### Di Windows:
1. Buka Command Prompt
2. Navigate ke folder project
3. Jalankan:
```cmd
build.bat
```

### Di Linux/Mac:
1. Buka Terminal
2. Navigate ke folder project
3. Jalankan:
```bash
chmod +x build.sh
./build.sh
```

### Manual (Semua platform):
```bash
mkdir bin
javac -d bin -sourcepath src/main/java -cp "lib/*" src/main/java/com/siakademik/**/*.java
```

## 5. MENJALANKAN APLIKASI

### Di Windows:
Double-click file `run.bat` atau jalankan di Command Prompt:
```cmd
run.bat
```

### Di Linux/Mac:
```bash
java -cp bin:lib/* com.siakademik.main.Main
```

## 6. LOGIN KE APLIKASI

Gunakan kredensial berikut:

### Admin (Akses penuh):
- **Username**: admin
- **Password**: admin123

**Menu Admin:**
- Dashboard
- Master Mahasiswa
- Master Dosen
- Master Matakuliah
- Data Prodi
- Manajemen User
- Ganti Password

### Operator (Akses terbatas):
- **Username**: operator
- **Password**: operator123

**Menu Operator:**
- Dashboard
- Transaksi KRS
- Transaksi Nilai
- Pembayaran UKT
- Ganti Password

## 7. TROUBLESHOOTING

### Error: "Gagal menghubungkan ke database"
- **Solusi 1**: Pastikan MySQL server sudah running
- **Solusi 2**: Cek konfigurasi di `db.properties`
- **Solusi 3**: Verifikasi username dan password MySQL
- **Solusi 4**: Pastikan `database/uts_pbo2.sql` sudah berhasil di-import

### Error: "JDBC Driver not found"
- **Solusi**: Pastikan file `mysql-connector-j-8.x.x.jar` ada di folder `lib/`
- Download dari: https://dev.mysql.com/downloads/connector/j/

### Error: "Class not found" saat compile
- **Solusi 1**: Jalankan `build.bat` atau `build.sh` kembali
- **Solusi 2**: Pastikan semua file Java ada di folder yang benar
- **Solusi 3**: Cek CLASSPATH di environment variables

### GUI tidak tampil atau error saat klik menu
- **Solusi 1**: Cek log di Command Prompt untuk melihat error detail
- **Solusi 2**: Pastikan database query berhasil dijalankan
- **Solusi 3**: Cek data di database menggunakan MySQL Workbench

### Form menunjukkan "Fitur sedang dalam pengembangan"
- Ini normal! Form-form tersebut adalah template placeholder
- Anda bisa mengembangkan lebih lanjut dengan mereferensi MahasiswaForm atau DosenForm

## 8. STRUKTUR FOLDER PENTING

```
SIAcademic/
├── src/
│   └── main/
│       ├── java/com/siakademik/    ← Semua kode Java
│       └── resources/              ← db.properties
├── lib/                            ← External libraries (JDBC driver)
├── database/                       ← SQL initialization file (`uts_pbo2.sql`)
├── bin/                            ← Compiled classes (auto-generated)
├── build.bat                       ← Script compile (Windows)
├── build.sh                        ← Script compile (Linux/Mac)
└── run.bat                         ← Script run (Windows)
```

## 9. DEVELOPMENT TIPS

### Menambah fitur baru:

1. **Buat Model** (src/main/java/com/siakademik/model/)
2. **Buat DAO** (src/main/java/com/siakademik/dao/)
3. **Buat Service** (src/main/java/com/siakademik/service/) - optional
4. **Buat Controller** (src/main/java/com/siakademik/controller/) - optional
5. **Buat View/Form** (src/main/java/com/siakademik/view/)

### Contoh DAO template:
```java
public class NamaDAO {
    public static boolean create(Nama nama) { }
    public static Nama getById(String id) { }
    public static List<Nama> getAll() { }
    public static boolean update(Nama nama) { }
    public static boolean delete(String id) { }
}
```

## 10. KONTAK & SUPPORT

Jika ada pertanyaan atau masalah, silakan hubungi:
- Email: support@siakademik.com
- GitHub: https://github.com/siakademik

---

**Happy Coding! 🚀**

