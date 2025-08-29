
 class Example {
        // Constructor
        Example() {
            System.out.println("Object Created");
        }
    
        // Overriding finalize() to perform cleanup
        @Override
        protected void finalize() {
            System.out.println("Object is being garbage collected");
        }
    }
    
    public class finalise {
        public static void main(String[] args) {
            Example obj1 = new Example();
            Example obj2 = new Example();
            
            // Nullify references so they become eligible for garbage collection
            obj1 = null;
            obj2 = null;
            
            // Requesting Garbage Collector to run
            System.gc();
    
            System.out.println("End of main method");
        }
    }
    

