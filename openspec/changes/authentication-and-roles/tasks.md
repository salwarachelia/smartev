# Tasks

## 1. Akses data dan keamanan

- [x] 1.1 Tambahkan DAO pengguna dan service autentikasi dengan PreparedStatement; verifikasi query parameterized login bekerja pada data dummy.
- [x] 1.2 Buat hash password bersalt untuk akun seed dan verifikasi source/database tidak menyimpan password plaintext.
- [x] 1.3 Buat Session dan aturan role admin/operator; verifikasi aksi admin ditolak untuk operator.

## 2. GUI dan verifikasi

- [x] 2.1 Ubah LoginFrame form menjadi login username/password dan error aman; verifikasi TC-01 serta TC-02.
- [x] 2.2 Terapkan logout yang membersihkan sesi dan UI role; verifikasi login ulang tidak memakai akses sesi lama.
