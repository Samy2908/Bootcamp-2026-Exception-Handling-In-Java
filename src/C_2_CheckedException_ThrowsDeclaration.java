class InvalidAgeException extends Exception {
 public InvalidAgeException(String message) {
     super(message);
 }
}

public class C_2_CheckedException_ThrowsDeclaration {

 // Method that declares it may throw a checked exception
 public static void validateAge(int age) throws InvalidAgeException {
     if (age < 18) {
         // Throwing a checked exception
         throw new InvalidAgeException("Age must be 18 or above.");
     }
     System.out.println("Age is valid: " + age);
 }

 public static void main(String[] args) {
     try {
         // This will cause the exception to be thrown
         validateAge(15);
     } catch (InvalidAgeException e) {
         System.out.println("Caught Exception: " + e.getMessage());
     }

     try {
         validateAge(21);
     } catch (InvalidAgeException e) {
         System.out.println("Caught Exception: " + e.getMessage());
     }
 }
}