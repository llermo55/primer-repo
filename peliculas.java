import java.util.Scanner;

public class peliculas{
    static Scanner scanner = new Scanner(System.in);
    static String[] peliculas = {"Los Increibles", "Bad Boys", "Encanto", "La liga de la Justicia", "IT(eso)"};

    public static void main(String[] args) {
        System.out.print("Ingrese el número de votantes: ");
        int numVotantes = scanner.nextInt();

        int[][] votos = new int[numVotantes][peliculas.length];

        
        for (int i = 0; i < numVotantes; i++) {
            System.out.println("\nVotante #" + (i + 1));
            for (int j = 0; j < peliculas.length; j++) {
                int voto;
                do {
                    System.out.print("Ingrese su voto (1-5) para \"" + peliculas[j] + "\": ");
                    voto = scanner.nextInt();
                    if (voto < 1 || voto > 5) {
                        System.out.println(" Voto inválido. Intente nuevamente.");
                    }
                } while (voto < 1 || voto > 5);
                votos[i][j] = voto;
            }
        }

        
        int[] totalPuntos = new int[peliculas.length];
        double[] promedio = new double[peliculas.length];

        for (int j = 0; j < peliculas.length; j++) {
            int suma = 0;
            for (int i = 0; i < numVotantes; i++) {
                suma += votos[i][j];
            }
            totalPuntos[j] = suma;
            promedio[j] = (double) suma / numVotantes;
        }

        
        System.out.println("\n Resultados por película:");
        for (int j = 0; j < peliculas.length; j++) {
            System.out.printf(peliculas[j]+" - Total: "+ totalPuntos[j] +", Promedio: " +promedio[j]+ "\n");
        }

        
        int maxIndex = 0, minIndex = 0;
        for (int j = 1; j < peliculas.length; j++) {
            if (totalPuntos[j] > totalPuntos[maxIndex]) maxIndex = j;
            if (totalPuntos[j] < totalPuntos[minIndex]) minIndex = j;
        }

        System.out.println("\n Película más votada: " + peliculas[maxIndex] + " (" + totalPuntos[maxIndex] + " puntos)");
        System.out.println(" Película menos votada: " + peliculas[minIndex] + " (" + totalPuntos[minIndex] + " puntos)");

        
        System.out.println("\n Reporte final de votos:");
        System.out.print("Votante\t");
        for (String peli : peliculas) {
            System.out.print(peli + "\t");
        }
        System.out.println();

        for (int i = 0; i < numVotantes; i++) {
            System.out.print((i + 1) + "\t");
            for (int j = 0; j < peliculas.length; j++) {
                System.out.print(votos[i][j] + "\t\t");
            }
            
            int mejor = 0, peor = 0;
            for (int j = 1; j < peliculas.length; j++) {
                if (votos[i][j] > votos[i][mejor]) mejor = j;
                if (votos[i][j] < votos[i][peor]) peor = j;
            }
            System.out.println("Ganadora: " + peliculas[mejor] + ", Peor: " + peliculas[peor]);
        }

       
        String[] peliculasOrdenadas = peliculas.clone();
        int[] puntosOrdenados = totalPuntos.clone();

        for (int i = 0; i < puntosOrdenados.length - 1; i++) {
            for (int j = i + 1; j < puntosOrdenados.length; j++) {
                if (puntosOrdenados[i] > puntosOrdenados[j]) {
                    int tempP = puntosOrdenados[i];
                    puntosOrdenados[i] = puntosOrdenados[j];
                    puntosOrdenados[j] = tempP;

                    String tempS = peliculasOrdenadas[i];
                    peliculasOrdenadas[i] = peliculasOrdenadas[j];
                    peliculasOrdenadas[j] = tempS;
                }
            }
        }

        System.out.println("\n Películas ordenadas por votos (menor a mayor):");
        for (int i = 0; i < peliculasOrdenadas.length; i++) {
            System.out.println(peliculasOrdenadas[i] + " - " + puntosOrdenados[i] + " puntos");
        }

        
        System.out.println("\n Gráfico de votos por película:");
        for (int i = 0; i < peliculas.length; i++) {
            System.out.printf("%s: ", peliculas[i]);
            for (int k = 0; k < totalPuntos[i]; k++) {
                System.out.print("*");
            }
            System.out.println(" (" + totalPuntos[i] + ")");
        }
    }
}
