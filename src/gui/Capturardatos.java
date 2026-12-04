package gui;

/**
 * @author Juan
 */
public class Capturardatos {

   private String nombre;
   private String apellido;
   private long matricula;
   private int cuatri;
   
   /*Declaramos las variables que vamos a usar*/
   public Capturardatos(){
   }
   /*Constructor vacio y un constructor sobrecargado para la llamada de los mismos*/
   
   public Capturardatos(String nombre, String apellido, long matricula, int cuatri){
       this.nombre = nombre;
       this.apellido = apellido;
       this.matricula = matricula;
       this. cuatri = cuatri;
   }
   
   /*Getter y Setter para obtener los datos privatizados y poderlos cambiar*/
   
   public String getNombre(){
   return nombre;
   }

    public String getApellido() {
        return apellido;
    }

    public long getMatricula() {
        return matricula;
    }

    public int getCuatri() {
        return cuatri;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setMatricula(long matricula) {
        this.matricula = matricula;
    }

    public void setCuatri(int cuatri) {
        this.cuatri = cuatri;
    }
   
   private void capturarDatos(String nombre, String apellido, long matricula, int cuatri){
   setNombre(nombre);
   setApellido(apellido);
   setMatricula(matricula);
   setCuatri(cuatri);
   
   } 
   
   private void mostrarDatos(String nombre, String apellido, long matricula, int cuatri){
   nombre = getNombre();
   apellido = getApellido();
   matricula = getMatricula();
   cuatri = getCuatri();
       
   }
       
   
   
   
   
}
