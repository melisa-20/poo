package Clases_5;

public class Clase01main {
    public static void main(String[] args) {
        Clase01 mascota1= new Clase01();
        mascota1.nombre= "bella";
        mascota1.raza="pastor aleman";
        mascota1.edad= 2;
        System.out.println("hola soy  "+mascota1.nombre+" mi edad es "+mascota1.edad+" soy de raza "+mascota1.raza);

        Clase01 mascota2= new Clase01();
        mascota2.nombre= "luna";
        mascota2.raza="labrador";
        mascota2.edad= 1;
        System.out.println("hola soy  "+mascota2.nombre+" mi edad es "+mascota2.edad+" soy de raza "+mascota2.raza);

        Clase01 mascota3= new Clase01();
        mascota3.nombre= "estrella";
        mascota3.raza="salchicha";
        mascota3.edad= 2;
        System.out.println("hola soy  "+mascota3.nombre+" mi edad es "+mascota3.edad+" soy de raza "+mascota3.raza);

    }
}
