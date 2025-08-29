class DemoFinalize {
    // Override the finalize method
    // @Override
    public void finalize() {
        System.out.println("Finalize method called - Performing clean-up operations");
    }
}

public class _8_3_finalizeDemo {
    public static void main(String[] args) {
        DemoFinalize demo = new DemoFinalize();

        // Making the object eligible for garbage collection
        demo = null;

        // Requesting garbage collection
        System.gc();

        System.out.println("Main method completed");
    }
}