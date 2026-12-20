package p107gc;

import java.security.AlgorithmParameters;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKey;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import net.jcip.annotations.ThreadSafe;
import p139ic.c;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class J1 extends c implements C2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RSAPublicKey f27777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SecretKey f27778f;

    public J1(RSAPublicKey rSAPublicKey) {
        this(rSAPublicKey, null);
    }

    public J1(RSAPublicKey rSAPublicKey, SecretKey secretKey) {
        if (rSAPublicKey == null) {
            throw new IllegalArgumentException("The public RSA key must not be null");
        }
        this.f27777e = rSAPublicKey;
        if (secretKey == null) {
            this.f27778f = null;
        } else {
            if (secretKey.getAlgorithm() == null || !secretKey.getAlgorithm().equals("AES")) {
                throw new IllegalArgumentException("The algorithm of the content encryption key (CEK) must be AES");
            }
            this.f27778f = secretKey;
        }
    }

    @Override // p107gc.C2
    public final C2787o2 a(J2 j10, byte[] bArr) throws C2827v1 {
        b5 b5VarC;
        C2757j2 c2757j2 = (C2757j2) j10.f27771a;
        P2 p10 = this.f28875c;
        SecretKey secretKeyB = this.f27778f;
        if (secretKeyB == null) {
            secretKeyB = H2.b(j10.f27780o, p10.a());
        }
        boolean zEquals = c2757j2.equals(C2757j2.f28278c);
        RSAPublicKey rSAPublicKey = this.f27777e;
        if (zEquals) {
            Provider provider = p10.f27913c;
            if (provider == null) {
                provider = p10.f28372a;
            }
            try {
                Cipher cipher = provider == null ? Cipher.getInstance("RSA/ECB/PKCS1Padding") : Cipher.getInstance("RSA/ECB/PKCS1Padding", provider);
                cipher.init(1, rSAPublicKey);
                b5VarC = b5.c(cipher.doFinal(secretKeyB.getEncoded()));
            } catch (IllegalBlockSizeException e10) {
                throw new C2827v1("RSA block size exception: The RSA key is too short, try a longer one", e10);
            } catch (Exception e11) {
                throw new C2827v1(android.support.v4.media.session.c.i(e11, new StringBuilder("Couldn't encrypt Content Encryption Key (CEK): ")), e11);
            }
        } else if (c2757j2.equals(C2757j2.f28279d)) {
            Provider provider2 = p10.f27913c;
            if (provider2 == null) {
                provider2 = p10.f28372a;
            }
            try {
                Cipher cipher2 = provider2 == null ? Cipher.getInstance("RSA/ECB/OAEPWithSHA-1AndMGF1Padding") : Cipher.getInstance("RSA/ECB/OAEPWithSHA-1AndMGF1Padding", provider2);
                cipher2.init(1, rSAPublicKey, new SecureRandom());
                b5VarC = b5.c(cipher2.doFinal(secretKeyB.getEncoded()));
            } catch (IllegalBlockSizeException e12) {
                throw new C2827v1("RSA block size exception: The RSA key is too short, try a longer one", e12);
            } catch (Exception e13) {
                throw new C2827v1(e13.getMessage(), e13);
            }
        } else {
            if (!c2757j2.equals(C2757j2.f28280e)) {
                throw new C2827v1(C2852z2.e(c2757j2, c.f28878d));
            }
            Provider provider3 = p10.f27913c;
            if (provider3 == null) {
                provider3 = p10.f28372a;
            }
            try {
                AlgorithmParameters algorithmParameters = provider3 == null ? AlgorithmParameters.getInstance("OAEP") : AlgorithmParameters.getInstance("OAEP", provider3);
                algorithmParameters.init(new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT));
                Cipher cipher3 = provider3 == null ? Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding") : Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding", provider3);
                cipher3.init(1, rSAPublicKey, algorithmParameters);
                b5VarC = b5.c(cipher3.doFinal(secretKeyB.getEncoded()));
            } catch (IllegalBlockSizeException e14) {
                throw new C2827v1("RSA block size exception: The RSA key is too short, try a longer one", e14);
            } catch (Exception e15) {
                throw new C2827v1(e15.getMessage(), e15);
            }
        }
        return H2.a(j10, bArr, secretKeyB, b5VarC, p10);
    }
}
