import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner input = new Scanner(System.in);

        System.out.println("Indtast brugernavn: ");
        String username = input.nextLine();

        System.out.println("Indtast Adgangkode: ");
        String password = input.nextLine();

        System.out.println("Sikkerhedsniveau: ");
        int safetyLevel = input.nextInt();

        for (int i = 0; i < 3; i++) {
            Thread.sleep(1500);
            System.out.println(". ");
        }
        System.out.println();

        if (username.equals("admin") && password.equals("letmein123")) {

            switch (safetyLevel) {
                case 1:
                    System.out.println("Adgang til offentlige dokumenter.");
                    break;
                case 2:
                    System.out.println("Adgang til klassificerede dokumenter.");
                    break;
                case 3:
                    System.out.println("Adgang til TOP SECRET FILER - Overvågning aktiveret!");
                    break;
                default:
                    System.out.println("Ukendt sikkerhedsniveau - Adgang begrænset");
                    break;
            }

        }else {
            System.out.println("Adgang nægtet - Uautoriseret forsøg registreret.");
        }
    }
}