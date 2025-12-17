
package tugas10;

public class Beca extends Kendaraan{
    String nama;
    String jenis;
    
    Beca(String nama,String jenis){
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    void informasi() {
        System.out.println("Nama Beca : " + nama);
        System.out.println("Jenis Beca : " + jenis);
    }
    
    
}
