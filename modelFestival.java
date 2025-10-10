package Model;

public class modelFestival {
    private int id;
    private String namaFestival;
    private String asal;
    private String tanggalPelaksanaan;
    private String jenisFestival;

    public modelFestival() {}

    public modelFestival(int id, String namaFestival, String asal, String tanggalPelaksanaan, String jenisFestival) {
        this.id = id;
        this.namaFestival = namaFestival;
        this.asal = asal;
        this.tanggalPelaksanaan = tanggalPelaksanaan;
        this.jenisFestival = jenisFestival;
    }

    public modelFestival(String namaFestival, String asal, String tanggalPelaksanaan, String jenisFestival) {
        this.namaFestival = namaFestival;
        this.asal = asal;
        this.tanggalPelaksanaan = tanggalPelaksanaan;
        this.jenisFestival = jenisFestival;
    }

    // Getter & Setter
    public int getId(){ 
        return id; 
    }
    
    public void setId(int id){ 
        this.id = id; 
    }
    
    public String getNamaFestival(){ 
        return namaFestival; 
    }
    
    public void setNamaFestival(String namaFestival){ 
        this.namaFestival = namaFestival; 
    }
    
    public String getAsal(){ 
        return asal; 
    }
    
    public void setAsal(String asal){ 
        this.asal = asal; 
    }
    
    public String getTanggalPelaksanaan(){ 
        return tanggalPelaksanaan; 
    }
    
    public void setTanggalPelaksanaan(String tanggalPelaksanaan){ 
        this.tanggalPelaksanaan = tanggalPelaksanaan; 
    }
    
    public String getJenisFestival(){ 
        return jenisFestival; 
    }
    
    public void setJenisFestival(String jenisFestival){ 
        this.jenisFestival = jenisFestival; 
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Nama: %s | Asal: %s | Tanggal: %s | Jenis: %s",
                id, namaFestival, asal, tanggalPelaksanaan, jenisFestival);
    }
}
