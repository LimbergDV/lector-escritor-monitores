public class MonitorRW {

    private int lectoresActivos = 0;
    private int escritoresActivos = 0;
    private int escritoresEsperando = 0;

    public synchronized void iniciarLectura() throws InterruptedException {
        while (escritoresActivos > 0 || escritoresEsperando > 0) {
            wait();
        }
        lectoresActivos++;
    }

    public synchronized void terminarLectura() {
        lectoresActivos--;
        if (lectoresActivos == 0) {
            notifyAll();
        }
    }

    public synchronized void iniciarEscritura() throws InterruptedException {
        escritoresEsperando++;
        while (lectoresActivos > 0 || escritoresActivos > 0) {
            wait();
        }
        escritoresEsperando--;
        escritoresActivos = 1;
    }

    public synchronized void terminarEscritura() {
        escritoresActivos = 0;
        notifyAll();
    }
}
