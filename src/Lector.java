public class Lector implements Runnable {

    private MonitorRW monitor;
    private int id;

    public Lector(MonitorRW monitor, int id) {
        this.monitor = monitor;
        this.id = id;
    }

    @Override
    public void run() {
        try {
            while (true) {
                monitor.iniciarLectura();
                System.out.println("Lector " + id + " leyendo...");
                Thread.sleep(1000);
                monitor.terminarLectura();
                System.out.println("Lector " + id + " terminó de leer.");
                Thread.sleep(500);
            }
        } catch (Exception e) {}
    }
}
