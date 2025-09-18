
//imports
import java.text.Normalizer;
import java.util.HashMap;
import java.util.Scanner;

//corregir nombre clase
public class Codigo7 {

    // Función que se podria implementar para normalizar texto (quita tildes, espacios y pone en minúscula)
    public static String normalizar(String texto) {
        texto = texto.trim().toLowerCase();
        texto = Normalizer.normalize(texto, Normalizer.Form.NFD);
        return texto.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
    }
  public static void main(String[] args) {
    // system.in
    Scanner s = new Scanner(System.in);

    // uso de tipo de dato correcto
    HashMap<String, String> capitales = new HashMap<>();

    capitales.put("Canadá", "Otawwa");
    capitales.put("Estados Unidos", "Washington DC");
    capitales.put("México", "México DF");
    capitales.put("Belice", "Belmopán");
    capitales.put("Costa rica", "San José");
    // agregar, segundo string
    capitales.put("El Salvador", "San Salvador");
    capitales.put("Guatemala", "Ciudad de Guatemala");
    capitales.put("Honduras", "Tegucigalpa");
    capitales.put("Nicaragua", "Managua");
    capitales.put("Panamá", "Panamá");

    //correciones ortograficas y variables mas descriptivas
    String pais;

    do {
      System.out.print("Escribe el nombre de un país y te diré su capital (escribe 'salir' para terminar): ");
      pais = s.nextLine().trim();

      if (!pais.equalsIgnoreCase("salir")) {
        //uso correcto de hasmap key value
        if (capitales.containsKey(pais)) {
          System.out.println("La capital de " + pais + " es " + capitales.get(pais));
        } else {
          System.out.print("No conozco la capital de " + pais + ". ¿Cuál es?: ");
          String nuevaCapital = s.nextLine().trim();
          capitales.put(pais, nuevaCapital);
          System.out.println("Gracias por enseñarme nuevas capitales.");
        }
      }
    } while (!pais.equalsIgnoreCase("salir"));

    s.close();
  }
}