import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.PosixFilePermissions;
import java.security.MessageDigest;
import javax.servlet.http.HttpServletRequest;

public class ConfidenceDemo {
    void openToEveryone(Path path) throws Exception {
        java.nio.file.Files.setPosixFilePermissions(path, java.nio.file.attribute.PosixFilePermissions.fromString("rwxrwxrwx"));
    }

    String toHex(byte[] input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(input);
        StringBuilder text = new StringBuilder();
        for (byte b : hash) {
            text.append(Integer.toHexString(b));
        }
        return text.toString();
    }

    void greet(HttpServletRequest request) {
        String name = request.getParameter("name");
        String format = "Hello " + name;
        String.format(format, "x");
    }

    byte[] encrypt(byte[] data) throws Exception {
        return javax.crypto.Cipher.getInstance("DES/ECB/PKCS5Padding").doFinal(data);
    }
}
