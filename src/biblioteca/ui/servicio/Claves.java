package biblioteca.ui.servicio;
import java.security.*;import javax.crypto.SecretKeyFactory;import javax.crypto.spec.PBEKeySpec;import java.util.HexFormat;
public final class Claves {
 public static String crear(String clave){byte[] sal=new byte[16];new SecureRandom().nextBytes(sal);return HexFormat.of().formatHex(sal)+":"+hash(clave,sal);}
 private static String hash(String clave,byte[] sal){try{return HexFormat.of().formatHex(SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(new PBEKeySpec(clave.toCharArray(),sal,120000,256)).getEncoded());}catch(GeneralSecurityException e){throw new IllegalStateException(e);}}
 public static boolean verificar(String clave,String valor){String[] p=valor.split(":");return p.length==2&&MessageDigest.isEqual(hash(clave,HexFormat.of().parseHex(p[0])).getBytes(java.nio.charset.StandardCharsets.US_ASCII),p[1].getBytes(java.nio.charset.StandardCharsets.US_ASCII));}
}
