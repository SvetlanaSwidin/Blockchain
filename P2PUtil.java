import java.io.*;
import java.net.InetSocketAddress;
import java.net.Socket;


/**
 * This class holds any utility methods needed for P2P networking communication.
 */
public class P2PUtil {


    /**
     * Allows a one time socket call to a server, gets reply, and then closes connection.
     * @param sIP The IP address of the server to connect to (e.g., "127.0.0.1")
     * @param iPort The port number the server is listening on (e.g., 8000)
     * @param sMessage  The message to send to the server
     * @return The response message received from the server, or null if an error occurred
     */
    public static String connectForOneMessage(String sIP, int iPort, String sMessage){

// adding Sockets **
            try (Socket socket = new Socket()) {
                socket.connect(new InetSocketAddress(sIP, iPort), 2000);

                PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
                BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));

                writer.println(sMessage);
                writer.flush();

                return reader.readLine();
            } catch (IOException e) {
                System.out.println("[P2PUtil] Error connecting to " + sIP + ":" + iPort);
                e.printStackTrace();
                return null;
            }
        }

//		#####################
//		### ADD CODE HERE ###
//		#####################


}
