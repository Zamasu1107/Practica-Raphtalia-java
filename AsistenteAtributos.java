package raphtalia;

public class AsistenteAtributos {
     private String nombre;
     public String rango;
     private int energia;
     private int maxEnergia;
     private boolean estaAgotada;
    
    public AsistenteAtributos(String nombre, String rango) {
        this.nombre = nombre;
        this.rango = rango;
        this.energia = 10;
        this.maxEnergia = 10;
        this.estaAgotada = false;
    }
    
    
    public int getEnergia() {
        return this.energia;
    } 
    
    
    public void setEnergia(int nuevaEnergia) {
        if (nuevaEnergia >= 0 && nuevaEnergia <= 10) {
            this.energia = nuevaEnergia;
        } else {
            System.out.println("Error: Energía fuera de rango.");
        }
    }
    
    public String getNombre() {
        return this.nombre;
    }
    
    public void saludar() {
        
         if (this.energia <= 0) {
    estaAgotada = true;
        }if (estaAgotada) {
            System.out.println("Por el momento no puedo ayudarlo....debo descansar un rato");
            return;
        }
        
        if (this.energia > 0) {
        System.out.println("Hola Andrik-sama, que haremos hoy? Su querida " + rango + " lista para ayudarle.");
        this.energia -=1;
        System.out.println(" Energia(" + getEnergia() + "/10)");
        }   
      }
    
    
    public void descansar(){
        if (this.energia < this.maxEnergia) {
            this.energia = this.maxEnergia;
            this.estaAgotada = false;
            System.out.println("Gracias por el descanso Andrik-sama, sigamos trabajando duro! " + "(Energia " + energia + "/10)");
        }
    }
    
    
}
