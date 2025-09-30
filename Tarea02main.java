package Clases_5;

public class Tarea02main {
    public static void main(String[] args) {
        Tarea02 carrera1 =new Tarea02();
        carrera1.nombre="Melisa";
        carrera1.nombreCurso="Ofimatica";
        carrera1.Cprofecional="Arquitectura de plataformas y servicios TI";
        carrera1.semestre=4;
        System.out.println("Hola mi nombre es "+carrera1.nombre+" soy de la carrera profecional de "
                +carrera1.Cprofecional+" estoy en el curso de "+ carrera1.nombreCurso+ " estoy  en el semetre "+carrera1.semestre);

        Tarea02 carrera2 =new Tarea02();
        carrera2.nombre="Raul";
        carrera2.nombreCurso="Anatomia";
        carrera2.Cprofecional="Enfermeria ";
        carrera2.semestre=2;
        System.out.println("Hola mi nombre es "+carrera2.nombre+" soy de la carrera profecional de "
                +carrera2.Cprofecional+" estoy en el curso de "+ carrera2.nombreCurso+ " estoy  en el semetre "+carrera2.semestre);

        Tarea02 carrera3 =new Tarea02();
        carrera3.nombre="Angel";
        carrera3.nombreCurso="Dispositivos electricos";
        carrera3.Cprofecional="Electricidad Industrial";
        carrera3.semestre=6;
        System.out.println("Hola mi nombre es "+carrera3.nombre+" soy de la carrera profecional de "
                +carrera3.Cprofecional+" estoy en el curso de "+ carrera3.nombreCurso+ " estoy  en el semetre "+carrera3.semestre);

        Tarea02 carrera4 =new Tarea02();
        carrera4.nombre="Tatiana";
        carrera4.nombreCurso="Quimica";
        carrera4.Cprofecional="Laboratorio Clinico";
        carrera4.semestre=4;
        System.out.println("Hola mi nombre es "+carrera4.nombre+" soy de la carrera profecional de "
                +carrera4.Cprofecional+" estoy en el curso de "+ carrera4.nombreCurso+ " estoy  en el semetre "+carrera4.semestre);

        Tarea02 instituto =new Tarea02();
        instituto.nombreInstituto="Instituto de educacion superior tecnologico publico naranjillo";
        instituto.carreras="Arquitectura de plataformas,Enfermeria,Laboratorio clinico,Electricidad industrial";
        System.out.println("Somos del "+instituto.nombreInstituto+"  tenemos 4 carreras tecnicas: "+instituto.carreras);

    }
}
