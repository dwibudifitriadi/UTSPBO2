# SIAcademic - Sistem Informasi Akademik

Aplikasi desktop untuk manajemen akademik berbasis Java Swing dengan database MySQL.

## Fitur Utama

### Untuk Admin:
- ✅ Dashboard
- ✅ Master Mahasiswa
- ✅ Master Dosen
- ✅ Master Matakuliah
- ✅ Manajemen User
- ✅ Ganti Password

### Untuk Operator:
- ✅ Dashboard
- ✅ Transaksi KRS
- ✅ Transaksi Nilai
- ✅ Pembayaran UKT
- ✅ Ganti Password

## Persyaratan Sistem

- Java JDK 11 atau lebih tinggi
- MySQL 5.7 atau lebih tinggi
- MySQL Connector/J 8.x

## Instalasi

### 1. Setup Database

```sql
-- Jalankan 1 file inisialisasi database dari root project
mysql -u root -p < database/uts_pbo2.sql
```

### 2. Konfigurasi Database

Edit file `src/main/resources/db.properties`:

```properties
db.driver=com.mysql.cj.jdbc.Driver
db.url=jdbc:mysql://localhost:3306/uts_pbo2
db.user=root
db.password=your_password
```

### 3. Compile dan Run

```bash
# Windows
build.bat
run.bat

# Linux/Mac
chmod +x build.sh
./build.sh
java -cp bin:lib/* com.siakademik.main.Main
```

## Default Login Credentials

### Admin
- Username: `admin`
- Password: `admin123`

### Operator
- Username: `operator`
- Password: `operator123`

## Struktur Folder

```
SIAcademic/
├── src/
│   ├── main/
│   │   ├── java/com/siakademik/
│   │   │   ├── config/        - Database configuration
│   │   │   ├── model/         - Entity classes
│   │   │   ├── dao/           - Data Access Objects
│   │   │   ├── service/       - Business logic
│   │   │   ├── view/          - GUI Components
│   │   │   ├── controller/    - Controllers
│   │   │   ├── utils/         - Utility classes
│   │   │   ├── enums/         - Enum types
│   │   │   └── main/          - Entry point
│   │   └── resources/         - Configuration files
│   └── test/                  - Unit tests
├── lib/                       - External libraries
├── database/                  - SQL initialization file (`uts_pbo2.sql`)
├── docs/                      - Documentation
├── logs/                      - Log files
└── README.md
```

## Teknologi yang Digunakan

- **Language:** Java
- **GUI Framework:** Swing
- **Database:** MySQL
- **JDBC Driver:** MySQL Connector/J 8.x
- **Hashing:** SHA-256

## Fitur Keamanan

- Password hashing menggunakan SHA-256
- Session management untuk user yang login
- Role-based access control (Admin & Operator)
- Validasi input data
- Prepared statements untuk mencegah SQL injection

## Development Tips

### Membuat DAO Baru

```java
public class NamaDAO {
    public static boolean create(Nama nama) {
        String sql = "INSERT INTO nama (...) VALUES (...)";
        // Implementasi
    }
    
    public static Nama getById(String id) {
        // Implementasi
    }
    
    // CRUD operations lainnya
}
```

### Membuat View Form

```java
public class NamaForm extends JPanel {
    public NamaForm() {
        setLayout(new BorderLayout());
        // Implementasi GUI
    }
}
```

## Troubleshooting

### Koneksi Database Gagal
- Pastikan MySQL server sudah berjalan
- Cek konfigurasi di `db.properties`
- Verifikasi username dan password

### Error JDBC Driver
- Pastikan `mysql-connector-j-8.x.x.jar` sudah ada di folder `lib/`
- Update `CLASSPATH` jika diperlukan

## Kontribusi

Silakan buat branch baru untuk fitur/perbaikan dan submit pull request.

## Lisensi

MIT License

## Kontak & Support

Email: support@siakademik.com

---

**Dibuat dengan ❤️ untuk Sistem Informasi Akademik**

