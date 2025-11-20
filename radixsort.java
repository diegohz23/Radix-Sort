import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class radixsort {

    private BufferedReader reader;

    public radixsort() {
        reader = new BufferedReader(new InputStreamReader(System.in));
    }

    // Leer archivo -> arreglo de enteros
    public int[] fileToIntArray(String fileName){
        int[] array = null;
        int i = 0;
        try{
            int totalLineas = countFileLines(fileName);
            array = new int[totalLineas];

            File file = new File("C:\\archivos\\" + fileName);
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            String linea;
            while( (linea = br.readLine()) != null ){
                array[i] = Integer.parseInt(linea.trim());
                i++;
            }
            fr.close();
        } catch(Exception e){
            System.out.println("Error al leer archivo: " + e);
        }
        return array;
    }

    // Contar líneas del archivo
    public int countFileLines(String fileName){
        int contador = 0;
        try{
            File file = new File("C:\\archivos\\" + fileName);
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            while( br.readLine() != null ){
                contador++;
            }
            fr.close();
        } catch(Exception e){
            System.out.println("Error al contar líneas: " + e);
        }
        return contador;
    }

    // Guardar arreglo en archivo
    public void writeIntArrayToFile(String fileName, int[] array){
        try{
            FileWriter fw = new FileWriter("C:\\archivos\\" + fileName);
            PrintWriter pw = new PrintWriter(fw);
            for (int n : array) {
                pw.println(n);
            }
            pw.close();
        } catch(Exception e){
            System.out.println("Error al crear archivo: " + e);
        }
    }

    // ---- RADIX SORT ----
    public void radixSort(int[] arr){
        int max = getMax(arr);
        for (int exp = 1; max / exp > 0; exp *= 10){
            countingSort(arr, exp);
        }
    }

    private int getMax(int[] arr){
        int max = arr[0];
        for (int n : arr) {
            if (n > max) max = n;
        }
        return max;
    }

    // counting sort por dígito
    private void countingSort(int[] arr, int exp){
        int[] salida = new int[arr.length];
        int[] count = new int[10];

        for (int i = 0; i < arr.length; i++)
            count[(arr[i] / exp) % 10]++;

        for (int i = 1; i < 10; i++)
            count[i] += count[i - 1];

        for (int i = arr.length - 1; i >= 0; i--) {
            int idx = (arr[i] / exp) % 10;
            salida[count[idx] - 1] = arr[i];
            count[idx]--;
        }

        for (int i = 0; i < arr.length; i++)
            arr[i] = salida[i];
    }

    // ---- PROCESO COMPLETO ----
    public void ejecutarRadixSort(){
        try{
            System.out.print("Nombre del archivo a ordenar: ");
            String archivoEntrada = reader.readLine();

            int[] datos = fileToIntArray(archivoEntrada);

            radixSort(datos);

            System.out.print("Nombre del archivo resultado: ");
            String archivoSalida = reader.readLine();

            writeIntArrayToFile(archivoSalida, datos);

            System.out.println("Ordenamiento completado. Resultado guardado en: " + archivoSalida);

        } catch(Exception e){
            System.out.println("Error: " + e);
        }
    }

    // MAIN
    public static void main(String[] args) {
        radixsort r = new radixsort();
        r.ejecutarRadixSort();
    }
}
