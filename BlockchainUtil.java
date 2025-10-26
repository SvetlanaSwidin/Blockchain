import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Scanner;

/**
 * This class has utility methods used by the Blockchain logic.
 */
public class BlockchainUtil {

    /**
     * This method produces an SHA-256 hash of the string input.
     *
     * @param sOriginal The original string to hash.
     * @return A 64-character SHA-256 hash.
     */
    public static synchronized String generateHash(String sOriginal) {

        //adding what was made in class
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] btEncodedhash = digest.digest(sOriginal.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();

            for (int i = 0; i < btEncodedhash.length; ++i) {
                sb.append(Integer.toString((btEncodedhash[i] & 255) + 256, 16).substring(1));
            }

            return sb.toString();
        } catch (Exception var6) {
            System.out.println("Error generating hash: " + var6.getMessage());
            return null;
        }
    }

//		#####################
//		### ADD CODE HERE ###
//		#####################


    /**
     * This method can either use Scanner or JOptionPane approaches to get user input.
     *
     * @param sQuestion The question to display to the user.
     * @return The user's input as a string.
     */
    public String promptUser(String sQuestion) {

        // Using input dialog:
        //return JOptionPane.showInputDialog(sQuestion);

        // Using Scanner:
        System.out.print(sQuestion);
        Scanner oCommandInput = new Scanner(System.in);

        return oCommandInput.nextLine();
    }


    /**
     * This method allows user to avoid extra typing and efficient code, especially if this class variable is one letter
     * such as u, thus:
     * u.p("hello");
     *
     * @param sMessage The message to be printed.
     */
    public void p(String sMessage) {
        System.out.println(sMessage);
    }


    /**
     * This is used by any thread that needs to sleep to allow updating of static variables or to alleviate
     * CPU usage on continuous looping.
     *
     * @param lMillis The amount of time in milliseconds to sleep.
     */
    public void sleep(long lMillis) {

        try {
            Thread.sleep(lMillis);
        } catch (Exception ex) {

        }
    }
}

