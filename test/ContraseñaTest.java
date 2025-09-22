import SGOpticas.SecurityUtils;
import org.apache.commons.codec.binary.Hex;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import org.apache.commons.codec.DecoderException;

public class ContraseñaTest {

    public static void main(String[] args) throws NoSuchAlgorithmException, UnsupportedEncodingException, DecoderException {
        String contraseñaEnTextoPlano = "123";
        String contraseñaCifradaDb = "ddc514b87ee418749de700b709a789f4|FBYwcYVHHLGFWeXW7AI/SwcBNTwg0BKEzm80n57g3/E=";

        // Extraer la sal
        byte[] salt = SecurityUtils.extraerSal(contraseñaCifradaDb);
        String saltHex = Hex.encodeHexString(salt);

        // Cifrar la contraseña en texto plano
        String contraseñaCifrada = SecurityUtils.cifrarContraseñaConSal(contraseñaEnTextoPlano, saltHex);

        // Comparar (código corregido)
        String[] parts = contraseñaCifradaDb.split("\\|");
        if (parts.length >= 2 && contraseñaCifrada.equals(parts[1])) {
            System.out.println("La contraseña coincide!");
        } else {
            System.out.println("La contraseña NO coincide.");
        }
    }
}