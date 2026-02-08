package vziz.passwordmanager;

import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private static final String FILE_NAME = "accounts.txt";

    public static void saveAccounts(ArrayList<Account> accounts) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));

        for (Account acc : accounts) {
            writer.write(acc.getWebsite() + ";" +
                         acc.getUsername() + ";" +
                         acc.getEmail() + ";" +
                         acc.getEncryptedPassword());
            writer.newLine();
        }

        writer.close();
    }

    public static ArrayList<Account> loadAccounts() throws IOException {
        ArrayList<Account> accounts = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return accounts;
        }

        BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
        String line;

        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(";");

            if (parts.length == 4) {
                Account acc = new Account(parts[0], parts[1], parts[2], parts[3]);
                accounts.add(acc);
            }
        }

        reader.close();
        return accounts;
    }
}
