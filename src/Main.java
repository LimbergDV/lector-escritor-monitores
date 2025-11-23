public class Main {
    public static void main(String[] args) {

        MonitorRW monitor = new MonitorRW();

        for (int i = 1; i <= 3; i++) {
            new Thread(new Lector(monitor, i)).start();
        }

        for (int i = 1; i <= 2; i++) {
            new Thread(new Escritor(monitor, i)).start();
        }
    }
}
