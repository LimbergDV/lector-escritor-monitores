public class Escritor implements Runnable {

    private MonitorRW monitor;
    private int id;

    public Escritor(MonitorRW monitor, int id) {
        this.monitor = monitor;
        this.id = id;
    }

    @Override
    public void run() {
        try {
            while (true) {
                monitor.iniciarEscritura();
                System.out.println("Escritor " + id + " escribiendo...");
                Thread.sleep(1500);
                monitor.terminarEscritura();
                System.out.println("Escritor " + id + " terminó de escribir.");
                Thread.sleep(800);
            }
        } catch (Exception e) {}
    }
}
