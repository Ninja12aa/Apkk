import com.android.apksig.ApkSigner;
import java.io.File; import java.io.FileInputStream; import java.security.*; import java.security.cert.*; import java.util.*;
public class Sign { public static void main(String[] a) throws Exception {
 KeyStore ks=KeyStore.getInstance("PKCS12"); ks.load(new FileInputStream(a[0]),"android".toCharArray());
 PrivateKey k=(PrivateKey)ks.getKey("k","android".toCharArray());
 List<X509Certificate> c=new ArrayList<>(); for(java.security.cert.Certificate x:ks.getCertificateChain("k")) c.add((X509Certificate)x);
 ApkSigner.SignerConfig sc=new ApkSigner.SignerConfig.Builder("k",k,c).build();
 new ApkSigner.Builder(Arrays.asList(sc)).setInputApk(new File(a[1])).setOutputApk(new File(a[2])).setV1SigningEnabled(true).setV2SigningEnabled(true).setV3SigningEnabled(true).build().sign(); } }
