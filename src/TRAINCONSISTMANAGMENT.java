import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Comparator;
import java.util.stream.Collectors;

public class TRAINCONSISTMANAGMENT {
    static class Bogie {
        private String name;
        private int capacity;

        public Bogie(String name, int capacity) {
            this.name = name;
            this.capacity = capacity;
        }

        public String getName() {
            return name;
        }

        public int getCapacity() {
            return capacity;
        }

        @Override
        public String toString() {
            return name + " – " + capacity;
        }
    }

    static class GoodsBogie {
        String shape;
        String cargo;

        GoodsBogie(String shape) {
            this.shape = shape;
        }

        void assignCargo(String cargo) {
            try {
                if ("Rectangular".equalsIgnoreCase(shape) && "Petroleum".equalsIgnoreCase(cargo)) {
                    throw new CargoSafetyException("Unsafe cargo assignment!");
                }
                this.cargo = cargo;
                System.out.println("Cargo assigned successfully -> " + cargo);
            } catch (CargoSafetyException e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("Cargo validation completed for " + shape + " bogie");
            }
        }
    }

        @Override
        public String toString() {
            return type + " -> " + cargo;
        }


    static class InvalidCapacityException extends Exception {
        public InvalidCapacityException(String message) {
            super(message);
        }
    }

    static class PassengerBogie {
        String type;
        int capacity;

        PassengerBogie(String type, int capacity) throws InvalidCapacityException {
            if (capacity <= 0) {
                throw new InvalidCapacityException("Capacity must be greater than zero");
            }
            this.type = type;
            this.capacity = capacity;
        }

        @Override
        public String toString() {
            return type + " -> " + capacity;
        }
    }

    public static void main(String[] args) {
        System.out.println("===============================================");
        System.out.println("UC20 - Exception Handling During Search Operations");
        System.out.println("===============================================\n");

        String[] bogieIds = {};
        String searchId = "BG101";

        try {
            boolean found = searchBogie(bogieIds, searchId);
            if (found) {
                System.out.println("\nBogie " + searchId + " found in train consist.");
            } else {
                System.out.println("\nBogie " + searchId + " not found in train consist.");
            }
        } catch (IllegalStateException e) {
            System.err.println("Exception: " + e.getMessage());
        }

        System.out.println("\nUC20 execution completed...");
    }

    public static boolean searchBogie(String[] arr, String key) {
      if (arr == null || arr.length == 0) {
        throw new IllegalStateException("Cause message: Bogies collection is empty. Cannot perform search.");
      }

      for (String id : arr) {
        if (id.equals(key)) {
            return true;
        }
      }
      return false;
    }
}
