import java.util.Scanner;

public class ProgramaRepartos {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce la cantidad " +
                "total de trabajos a realizar");
        int N = teclado.nextInt();
        System.out.println("Introduce la cantidad de hilos " +
                "que se ejecutarán para realizar el trabajo");
        int M = teclado.nextInt();
        RepartoEnBloque[] hilosEnBloque = new RepartoEnBloque[M];
        int tamanoBloque = (N + M - 1) / M;
        System.out.println("COMIENZA LA IMPLEMENTACIÓN POR BLOQUES");
        for (int i = 0; i < M; i++) {
            int ini = tamanoBloque * i;
            int fin = Math.min(ini+ tamanoBloque, N);
            hilosEnBloque[i] = new RepartoEnBloque(i, ini, fin);
            hilosEnBloque[i].start();
        }
        for (int i = 0; i < M; i++) {
            try {
                hilosEnBloque[i].join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("COMIENZA LA IMPLEMENTACIÓN CÍCLICA");
        RepartoCiclico[] hilosCiclico = new RepartoCiclico[M];
        for (int i = 0; i < M; i++) {
            hilosCiclico[i] = new RepartoCiclico(i,N,M);
            hilosCiclico[i].start();
        }
        for (int i = 0; i < M; i++) {
            try {
                hilosCiclico[i].join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("FIN DEL PROGRAMA");
    }
}
class RepartoCiclico extends Thread{
    int numero,N, M;
    public RepartoCiclico(int numero, int N, int M){
        this.numero = numero;
        this.N = N;
        this.M = M;
    }
    @Override
    public void run() {
        for (int i = numero; i < N; i+= M) {
            System.out.println("Soy el hilo "+numero+" y mi trabajo es el "+i);
        }
    }
}
class RepartoEnBloque extends Thread{
    int numero,ini, fin;
    public RepartoEnBloque(int numero, int ini, int fin){
        this.numero = numero;
        this.ini = ini;
        this.fin = fin;
    }
    @Override
    public void run() {
        for (int i = ini; i < fin; i++) {
            System.out.println("Soy el hilo "+numero+" y mi trabajo es el "+i);
        }
    }
}