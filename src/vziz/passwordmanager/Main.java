package vziz.passwordmanager;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Account> accounts = new ArrayList<>();

        try {
            accounts = FileManager.loadAccounts();
        } catch (Exception e) {
            System.out.println("Error loading file.");
        }

        System.out.print("Enter Master Password: ");
        String masterPassword = sc.nextLine();

        boolean flag = true;

        while (flag) {
            System.out.println("\n--- PASSWORD MANAGER ---");
            System.out.println("1) Add Account");
            System.out.println("2) View Accounts");
            System.out.println("3) Search Account");
            System.out.println("4) Delete Account");
            System.out.println("5) Generate Password");
            System.out.println("6) Exit");

            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Website: ");
                String website = sc.nextLine();

                System.out.print("Username: ");
                String username = sc.nextLine();

                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Password: ");
                String password = sc.nextLine();

                System.out.println("Strength: " + PasswordStrength.checkStrength(password));
                System.out.println("Score: " + PasswordStrength.getScore(password) + "/100");

                try {
                    String encryptedPassword = CryptoUtils.encrypt(password, masterPassword);
                    Account acc = new Account(website, username, email, encryptedPassword);
                    accounts.add(acc);

                    FileManager.saveAccounts(accounts);
                    System.out.println("Account saved successfully.");
                } catch (Exception e) {
                    System.out.println("Encryption error.");
                }
            }

            else if (choice == 2) {
                if (accounts.isEmpty()) {
                    System.out.println("No accounts saved.");
                } else {
                    for (int i = 0; i < accounts.size(); i++) {
                        System.out.println((i + 1) + ") " + accounts.get(i));
                    }
                }
            }

            else if (choice == 3) {
                System.out.print("Search website: ");
                String search = sc.nextLine();

                boolean found = false;

                for (Account acc : accounts) {
                    if (acc.getWebsite().equalsIgnoreCase(search)) {
                        try {
                            String decrypted = CryptoUtils.decrypt(acc.getEncryptedPassword(), masterPassword);

                            System.out.println("\n--- ACCOUNT FOUND ---");
                            System.out.println("Website: " + acc.getWebsite());
                            System.out.println("Username: " + acc.getUsername());
                            System.out.println("Email: " + acc.getEmail());
                            System.out.println("Password: " + decrypted);

                            found = true;
                        } catch (Exception e) {
                            System.out.println("Wrong master password.");
                        }
                    }
                }

                if (!found) {
                    System.out.println("Account not found.");
                }
            }

            else if (choice == 4) {
                System.out.print("Website to delete: ");
                String website = sc.nextLine();

                boolean removed = accounts.removeIf(acc -> acc.getWebsite().equalsIgnoreCase(website));

                if (removed) {
                    try {
                        FileManager.saveAccounts(accounts);
                        System.out.println("Account deleted.");
                    } catch (Exception e) {
                        System.out.println("Error saving file.");
                    }
                } else {
                    System.out.println("Account not found.");
                }
            }

            else if (choice == 5) {
                System.out.print("Length: ");
                int len = sc.nextInt();
                sc.nextLine();

                System.out.println("Generated Password: " + PasswordGenerator.generatePassword(len));
            }

            else if (choice == 6) {
                flag = false;
                System.out.println("Bye!");
            }

            else {
                System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }
}
