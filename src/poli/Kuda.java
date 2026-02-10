package poli;
public class Kuda extends ambapoli {
    public void bersuara() {
        System.out.println("Ngieeehh itu suara aku");
    }
    
    public static void main (String [] args) {
        ambapoli kuda_poni = new Kuda();
        kuda_poni.bersuara();
    }
}
