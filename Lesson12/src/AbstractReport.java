public abstract class AbstractReport implements Report {

    public final void processReport() {
        generate();
        check();
        print();
    }
}