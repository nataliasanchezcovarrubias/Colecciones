import java.lang.reflect.Array;
import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<Alumno> listaAlumnos=new ArrayList<>();
        Alumno alumno1 =new Alumno("Leopoldo", 5);
        Alumno alumno2 =new Alumno("Randi", 3);
        Alumno alumno3 =new Alumno("Kafka", 6);
        listaAlumnos.add(alumno1);
        listaAlumnos.add(alumno2);
        listaAlumnos.add(alumno3);
        System.out.println(listaAlumnos);
        System.out.println("nombre el indice 2"+ listaAlumnos.get(2).getNombre());
        listaAlumnos.remove(2);
        System.out.println("alumno eliminado indice 2 = alumno 3"+listaAlumnos);
        listaAlumnos.get(1).setNombre("Leobardo");
        System.out.println("nombre el indice 1"+ listaAlumnos.get(1).getNombre());
        alumno1.setNombre("Leon");
        listaAlumnos.set(1,alumno2);
        System.out.println("Mi lista mide "+listaAlumnos.size());
        System.out.println("nombre el indice 1"+ listaAlumnos.get(1).getNombre());
        for (int i = 0 ; i < listaAlumnos.size(); i++){
            System.out.println("El alumno en el indice "+i+" Es: "+listaAlumnos.get(i));
        }
        for (Alumno alumno: listaAlumnos){
            System.out.println(""+alumno);
            System.out.println(""+alumno.getNombre());
        }
        for (int i = 1; i< 11; i++){
            System.out.println("Num"+i);
        }
        System.out.println("hola");

    }
}