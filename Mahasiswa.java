//class mahasiswa untuk simpan data mahasiswa
class Mahasiswa {
    //atribut dibuat private agar tidak bisa diakses langsung dari luar
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    //constructor untuk isi nilai awal saat objek dibuat
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    //method untuk ambil nilai atribut
    public String getNama() {
        return nama;
    }

    public String getNim() {
        return nim;
    }

    public String getJurusan() {
        return jurusan;
    }

    public double getIpk() {
        return ipk;
    }

    //method untuk update nilai IPK
    public void updateIpk(double ipkBaru) {
        ipk = ipkBaru;
        System.out.println("Data berhasil diperbarui!");
        System.out.println("\n=== Data Mahasiswa ===");
        tampilkanData();
    }

    //method untuk cek status kelulusan
    public String cekKelulusan() {
        if (ipk >= 3.00) return "Lulus";
        else return "Belum Lulus";
    }

    //method untuk menghitung predikat
    public String hitungPredikat() {
        if (ipk >= 3.75)
            return "Dengan Pujian";
        else if (ipk >= 3.50)
            return "Sangat Memuaskan";
        else if (ipk >= 3.00)
            return "Memuaskan";
        else
            return "Perlu Perbaikan";
    }

    //method untuk menampilkan data mahasiswa
    public void tampilkanData() {
        System.out.println("Nama    : " + nama);
        System.out.println("NIM     : " + nim);
        System.out.println("Jurusan : " + jurusan);
        System.out.println("IPK     : " + ipk);
        System.out.println("Status  : " + cekKelulusan());
        System.out.println("Predikat: " + hitungPredikat());
        System.out.println();
    }
}