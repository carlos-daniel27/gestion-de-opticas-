package SGOpticas;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.binary.Hex;

public class SecurityUtils {

    public static String cifrarContraseña(String contraseña) {
        try {
            // Genera una sal aleatoria
            SecureRandom random = new SecureRandom();
            byte[] salt = new byte[16];
            random.nextBytes(salt);

            // Combina la sal con la contraseña usando UTF-8
            String saltedPassword = new String(salt, StandardCharsets.UTF_8) + contraseña;

            // Cifra con SHA-256
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(saltedPassword.getBytes("UTF-8"));

            // Codifica la sal en hexadecimal
            String saltHex = Hex.encodeHexString(salt); // Asegúrate de que la sal se codifica en hexadecimal

            // Codifica el hash en Base64
            String hashBase64 = Base64.getEncoder().encodeToString(hash);

            // Concatena la sal hexadecimal con el hash codificado en Base64
            return saltHex + "|" + hashBase64; // Concatena solo la sal hexadecimal y el hash codificado en Base64
        } catch (NoSuchAlgorithmException | UnsupportedEncodingException ex) {
            Logger.getLogger(SecurityUtils.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

   public static byte[] extraerSal(String passDb) throws DecoderException {
    String[] parts = passDb.split("\\|");
    if (parts.length >= 2) {
        // Decodifica la sal como hexadecimal
        return Hex.decodeHex(parts[0].toCharArray()); 
    } else {
        throw new DecoderException("La contraseña cifrada no tiene el formato correcto.");
    }
}

   public static String cifrarContraseñaConSal(String contraseña, String saltHex) {
        try {
            // Decodifica la sal hexadecimal
            byte[] salt = Hex.decodeHex(saltHex.toCharArray()); 

            // Combina la sal con la contraseña como bytes
            byte[] saltedPassword = new byte[salt.length + contraseña.getBytes("UTF-8").length];
            System.arraycopy(salt, 0, saltedPassword, 0, salt.length);
            System.arraycopy(contraseña.getBytes("UTF-8"), 0, saltedPassword, salt.length, contraseña.getBytes("UTF-8").length);

            // Cifra con SHA-256
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(saltedPassword);

            // Codifica en Base64
            return Base64.getEncoder().encodeToString(hash); 
        } catch (NoSuchAlgorithmException | UnsupportedEncodingException | DecoderException ex) {
            Logger.getLogger(SecurityUtils.class.getName()).log(Level.SEVERE, null, ex);
            return null;
            
            
            
        }
        
    }
}