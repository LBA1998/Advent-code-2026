import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// resultado: 186276
public class Main {
    public static void main(String[] args) {

        Map<Integer, Integer> map = new HashMap<>();

        // Ubicacion del archivo
        Path ruta = Path.of("/home/leo/advent-code-2026/resources/test-inputs.md");

        // Abrir un archivo
        try(BufferedReader br = Files.newBufferedReader(ruta)){

            String linea;

        // Leer un archivo
            while((linea = br.readLine()) != null) {
                int numero = Integer.parseInt(linea.trim());

                map.put(numero,map.getOrDefault(numero, 0) +1); // Guardar los datos en un HasMAp
            }

        } catch (IOException e) {
            System.out.println("Has tenido un error en la apertura y/o lectura del archivo" + e);
        }

        // Buscar los 3 mas repetidos

        List<Integer> top3 =  map.entrySet().stream().sorted(Map.Entry.<Integer,Integer>comparingByValue()
                .reversed()).limit(3).map(Map.Entry::getKey)
                .toList();

        // Buscar los 3 menos repetidos
        List<Integer> top3menos = map.entrySet().stream().sorted(Map.Entry.<Integer, Integer>comparingByValue()).limit(3)
                .map(Map.Entry::getKey)
                .toList();

        // Multiplicarlos entre si

        int resultado = top3.get(0) * top3.get(1) * top3.get(2);
        int resultadoMinimo = top3menos.get(0) *top3menos.get(1) * top3menos.get(2);

        // Devolver valor
        System.out.println("Resultado de los mas usados: " + resultado);
        System.out.println("Resultado de los menos usados: " + resultadoMinimo);

    }
}