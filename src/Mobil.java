public class Mobil{
    String color;
    String tipe;
   
    public void nyalakanMesin(){
        System.out.println("Mobil "+this.tipe+" warna " + this.color + " Menyala.");
    }
    public void matikanMesin(){
        System.out.println("Mobil "+this.tipe+" warna " + this.color + " Mati.");
    }
    public void Klakson(){
        System.out.println("Mobil "+this.tipe+" warna " + this.color + " Klakson.");
    }
}