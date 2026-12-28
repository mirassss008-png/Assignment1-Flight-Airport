public class StepCounter extends Counter {
    private int step;

    public StepCounter(int start, int step) {
        super(start);
        this.step = step;
    }

    @Override
    public void increment() {
        add(step);
    }
}
