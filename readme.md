# CRUD KTP
## Dokumentasi REST API

Base URL: `http://localhost:8080/api/ktp`

| HTTP Method | Endpoint | Deskripsi | Request Body |
| :--- | :--- | :--- | :--- |
| **POST** | `/` | Menambah data KTP baru | JSON (`KtpAddRequest`) |
| **GET** | `/` | Mengambil semua data KTP | - |
| **GET** | `/{id}` | Mengambil data KTP berdasarkan ID | - |
| **PUT** | `/{id}` | Memperbarui data KTP berdasarkan ID | JSON (`KtpAddRequest`) |
| **DELETE** | `/{id}` | Menghapus data KTP berdasarkan ID | - |

---

## Screenshot Aplikasi

1. **Tampilan Awal**
   ![Tampilan Awal](tampilanAwal.png)

2. **Tambah Data KTP**
   ![Tambah Data](tambah.png)

3. **Edit Data KTP**
   ![Edit Data 1](edit1.png)
   ![Edit Data 2](edit2.png)

4. **Hapus Data KTP**
   ![Hapus Data](delete.png)

---
