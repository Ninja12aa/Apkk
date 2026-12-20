package p107gc;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.util.Collections;
import java.util.Set;
import net.jcip.annotations.ThreadSafe;

/* JADX INFO: renamed from: gc.x2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class C2840x2 extends AbstractC2799q2 implements F3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N2 f28502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RSAPublicKey f28503e;

    public C2840x2(RSAPublicKey rSAPublicKey) {
        this(rSAPublicKey, null);
    }

    public C2840x2(RSAPublicKey rSAPublicKey, Set<String> set) {
        N2 n10 = new N2();
        this.f28502d = n10;
        if (rSAPublicKey == null) {
            throw new IllegalArgumentException("The public RSA key must not be null");
        }
        this.f28503e = rSAPublicKey;
        if (set == null) {
            n10.f27881a = Collections.emptySet();
        } else {
            n10.f27881a = set;
        }
    }

    @Override // p107gc.F3
    public final boolean a(C2847y3 c2847y3, byte[] bArr, b5 b5Var) throws C2827v1 {
        String str;
        String str2;
        if (!this.f28502d.a(c2847y3)) {
            return false;
        }
        C2800q3 c2800q3 = (C2800q3) c2847y3.f27771a;
        Provider provider = this.f28116b.f28372a;
        PSSParameterSpec pSSParameterSpec = null;
        if (c2800q3.equals(C2800q3.f28391f)) {
            str2 = "SHA256withRSA";
        } else if (c2800q3.equals(C2800q3.f28392g)) {
            str2 = "SHA384withRSA";
        } else if (c2800q3.equals(C2800q3.f28393h)) {
            str2 = "SHA512withRSA";
        } else {
            if (c2800q3.equals(C2800q3.f28398m)) {
                pSSParameterSpec = new PSSParameterSpec("SHA256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1);
                str = "SHA256withRSAandMGF1";
            } else if (c2800q3.equals(C2800q3.f28399n)) {
                pSSParameterSpec = new PSSParameterSpec("SHA384", "MGF1", MGF1ParameterSpec.SHA384, 48, 1);
                str = "SHA384withRSAandMGF1";
            } else {
                if (!c2800q3.equals(C2800q3.f28400o)) {
                    throw new C2827v1(C2852z2.f(c2800q3, AbstractC2799q2.f28387c));
                }
                pSSParameterSpec = new PSSParameterSpec("SHA512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1);
                str = "SHA512withRSAandMGF1";
            }
            str2 = str;
        }
        try {
            Signature signature = provider != null ? Signature.getInstance(str2, provider) : Signature.getInstance(str2);
            if (pSSParameterSpec != null) {
                try {
                    signature.setParameter(pSSParameterSpec);
                } catch (InvalidAlgorithmParameterException e10) {
                    throw new C2827v1("Invalid RSASSA-PSS salt length parameter: " + e10.getMessage(), e10);
                }
            }
            try {
                signature.initVerify(this.f28503e);
                try {
                    signature.update(bArr);
                    return signature.verify(b5Var.a());
                } catch (SignatureException unused) {
                    return false;
                }
            } catch (InvalidKeyException e11) {
                throw new C2827v1("Invalid public RSA key: " + e11.getMessage(), e11);
            }
        } catch (NoSuchAlgorithmException e12) {
            throw new C2827v1("Unsupported RSASSA algorithm: " + e12.getMessage(), e12);
        }
    }
}
