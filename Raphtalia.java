package raphtalia;

public class Raphtalia {

    public static void main(String[] args) {
        
        AsistenteAtributos raphtalia = new AsistenteAtributos("Raphtalia", "esclava");
        
        System.out.println("Hola Amo Andrik soy yo " + raphtalia.getNombre() + " su confiable " + raphtalia.rango);
        
        
        raphtalia.saludar();
        
        AsistenteAtributos hinata = new AsistenteAtributos("Hinata", "compañera");
        System.out.println("Hola Andrik soy yo " + hinata.getNombre() + " su confiable " + hinata.rango);
        
        hinata.saludar();
        hinata.getEnergia();
      
        
        hinata.setEnergia(10);
        
        
        hinata.saludar(); hinata.saludar(); hinata.saludar(); hinata.saludar(); hinata.saludar();
        hinata.descansar();
        
        System.out.println(hinata.getNombre()); 
    }
    
}
