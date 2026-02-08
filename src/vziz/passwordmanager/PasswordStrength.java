package vziz.passwordmanager;

public class PasswordStrength {

    public static String checkStrength(String password) {

        int score = 0;

        if (password.length() >= 8) score += 20;
        if (password.length() >= 12) score += 20;

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSymbol = false;

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);

            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else hasSymbol = true;
        }

        if (hasUpper) score += 15;
        if (hasLower) score += 15;
        if (hasDigit) score += 15;
        if (hasSymbol) score += 15;

        if (score >= 80) return "STRONG";
        else if (score >= 50) return "MEDIUM";
        else return "WEAK";
    }

    public static int getScore(String password) {

        int score = 0;

        if (password.length() >= 8) score += 20;
        if (password.length() >= 12) score += 20;

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSymbol = false;

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);

            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else hasSymbol = true;
        }

        if (hasUpper) score += 15;
        if (hasLower) score += 15;
        if (hasDigit) score += 15;
        if (hasSymbol) score += 15;

        return score;
    }
}
