// Pobierz liczbę całkowitą n (0 ≤ n ≤ 20) i oblicz n! iteracyjnie. Jeśli n jest poza zakresem, wypisz komunikat o błędzie i zakończ program.

import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    double factorial=1, number=0;
    System.out.print("Type number 0-20: ");
    Scanner scanner = new Scanner(System.in);
    number = scanner.nextInt();
    if (number < 0 || number > 20) {
      System.out.println("Invalid number");
    }
    else
    {
      for(int i=1; i<=number; i++)
        factorial = factorial * i;
      System.out.println("Factorial of "+number+" is: "+factorial);
    }
  }

}