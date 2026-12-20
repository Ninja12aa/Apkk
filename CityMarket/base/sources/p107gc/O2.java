package p107gc;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import net.jcip.annotations.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class O2 extends I2 implements F3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final N2 f27887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ECPublicKey f27888e;

    public O2(ECPublicKey eCPublicKey) {
        this(eCPublicKey, null);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000b  */
    /* JADX WARN: Illegal instructions before constructor call */
    public O2(ECPublicKey eCPublicKey, Set<String> set) throws C2827v1 {
        C2758j3 c2758j3;
        C2800q3 c2800q3;
        C2758j3 c2758j4;
        ECParameterSpec params = eCPublicKey.getParams();
        C2758j3 c2758j5 = C2758j3.f28295b;
        ECParameterSpec eCParameterSpec = C2716c3.f28162a;
        Set setUnmodifiableSet = null;
        if (params == null) {
            c2758j3 = null;
        } else {
            int fieldSize = params.getCurve().getField().getFieldSize();
            ECParameterSpec eCParameterSpec2 = C2716c3.f28162a;
            if (fieldSize == eCParameterSpec2.getCurve().getField().getFieldSize() && params.getCurve().getA().equals(eCParameterSpec2.getCurve().getA()) && params.getCurve().getB().equals(eCParameterSpec2.getCurve().getB()) && params.getGenerator().getAffineX().equals(eCParameterSpec2.getGenerator().getAffineX()) && params.getGenerator().getAffineY().equals(eCParameterSpec2.getGenerator().getAffineY()) && params.getOrder().equals(eCParameterSpec2.getOrder()) && params.getCofactor() == eCParameterSpec2.getCofactor()) {
                c2758j3 = C2758j3.f28295b;
            } else {
                int fieldSize2 = params.getCurve().getField().getFieldSize();
                ECParameterSpec eCParameterSpec3 = C2716c3.f28163b;
                if (fieldSize2 == eCParameterSpec3.getCurve().getField().getFieldSize() && params.getCurve().getA().equals(eCParameterSpec3.getCurve().getA()) && params.getCurve().getB().equals(eCParameterSpec3.getCurve().getB()) && params.getGenerator().getAffineX().equals(eCParameterSpec3.getGenerator().getAffineX()) && params.getGenerator().getAffineY().equals(eCParameterSpec3.getGenerator().getAffineY()) && params.getOrder().equals(eCParameterSpec3.getOrder()) && params.getCofactor() == eCParameterSpec3.getCofactor()) {
                    c2758j3 = C2758j3.f28296c;
                } else {
                    int fieldSize3 = params.getCurve().getField().getFieldSize();
                    ECParameterSpec eCParameterSpec4 = C2716c3.f28164c;
                    if (fieldSize3 == eCParameterSpec4.getCurve().getField().getFieldSize() && params.getCurve().getA().equals(eCParameterSpec4.getCurve().getA()) && params.getCurve().getB().equals(eCParameterSpec4.getCurve().getB()) && params.getGenerator().getAffineX().equals(eCParameterSpec4.getGenerator().getAffineX()) && params.getGenerator().getAffineY().equals(eCParameterSpec4.getGenerator().getAffineY()) && params.getOrder().equals(eCParameterSpec4.getOrder()) && params.getCofactor() == eCParameterSpec4.getCofactor()) {
                        c2758j3 = C2758j3.f28297d;
                    } else {
                        int fieldSize4 = params.getCurve().getField().getFieldSize();
                        ECParameterSpec eCParameterSpec5 = C2716c3.f28165d;
                        if (fieldSize4 == eCParameterSpec5.getCurve().getField().getFieldSize() && params.getCurve().getA().equals(eCParameterSpec5.getCurve().getA()) && params.getCurve().getB().equals(eCParameterSpec5.getCurve().getB()) && params.getGenerator().getAffineX().equals(eCParameterSpec5.getGenerator().getAffineX()) && params.getGenerator().getAffineY().equals(eCParameterSpec5.getGenerator().getAffineY()) && params.getOrder().equals(eCParameterSpec5.getOrder()) && params.getCofactor() == eCParameterSpec5.getCofactor()) {
                            c2758j3 = C2758j3.f28298e;
                        } else {
                            c2758j3 = null;
                        }
                    }
                }
            }
        }
        if (c2758j3 == null) {
            throw new C2827v1("The EC key curve is not supported, must be P-256, P-384 or P-521");
        }
        C2758j3 c2758j6 = C2758j3.f28295b;
        if (c2758j6.equals(c2758j3)) {
            c2800q3 = C2800q3.f28394i;
        } else if (C2758j3.f28296c.equals(c2758j3)) {
            c2800q3 = C2800q3.f28395j;
        } else if (C2758j3.f28297d.equals(c2758j3)) {
            c2800q3 = C2800q3.f28396k;
        } else {
            if (!C2758j3.f28298e.equals(c2758j3)) {
                throw new C2827v1("Unexpected curve: " + c2758j3);
            }
            c2800q3 = C2800q3.f28397l;
        }
        super(c2800q3);
        N2 n10 = new N2();
        this.f27887d = n10;
        this.f27888e = eCPublicKey;
        C2800q3 next = this.f28115a.iterator().next();
        if (C2800q3.f28394i.equals(next)) {
            setUnmodifiableSet = Collections.singleton(c2758j6);
        } else {
            if (C2800q3.f28395j.equals(next)) {
                c2758j4 = C2758j3.f28296c;
            } else if (C2800q3.f28396k.equals(next)) {
                c2758j4 = C2758j3.f28297d;
            } else if (C2800q3.f28397l.equals(next)) {
                c2758j4 = C2758j3.f28298e;
            } else if (C2800q3.f28401p.equals(next)) {
                setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(C2758j3.f28299f, C2758j3.f28300g)));
            }
            setUnmodifiableSet = Collections.singleton(c2758j4);
        }
        ECParameterSpec eCParameterSpecB = ((C2758j3) setUnmodifiableSet.iterator().next()).b();
        ECPoint w10 = eCPublicKey.getW();
        if (!C2852z2.n(w10.getAffineX(), w10.getAffineY(), eCParameterSpecB)) {
            throw new C2827v1("Curve / public key parameters mismatch");
        }
        if (set == null) {
            n10.f27881a = Collections.emptySet();
        } else {
            n10.f27881a = set;
        }
    }

    @Override // p107gc.F3
    public final boolean a(C2847y3 c2847y3, byte[] bArr, b5 b5Var) throws C2827v1 {
        String str;
        C2800q3 c2800q3 = (C2800q3) c2847y3.f27771a;
        Set<C2800q3> set = this.f28115a;
        if (!set.contains(c2800q3)) {
            throw new C2827v1(C2852z2.f(c2800q3, set));
        }
        if (!this.f27887d.a(c2847y3)) {
            return false;
        }
        try {
            byte[] bArrL = C2813t.l(b5Var.a());
            Provider provider = this.f28116b.f28372a;
            if (c2800q3.equals(C2800q3.f28394i) || c2800q3.equals(C2800q3.f28395j)) {
                str = "SHA256withECDSA";
            } else if (c2800q3.equals(C2800q3.f28396k)) {
                str = "SHA384withECDSA";
            } else {
                if (!c2800q3.equals(C2800q3.f28397l)) {
                    throw new C2827v1(C2852z2.f(c2800q3, I2.f27747c));
                }
                str = "SHA512withECDSA";
            }
            try {
                Signature signature = provider != null ? Signature.getInstance(str, provider) : Signature.getInstance(str);
                try {
                    signature.initVerify(this.f27888e);
                    signature.update(bArr);
                    return signature.verify(bArrL);
                } catch (InvalidKeyException e10) {
                    throw new C2827v1("Invalid EC public key: " + e10.getMessage(), e10);
                } catch (SignatureException unused) {
                    return false;
                }
            } catch (NoSuchAlgorithmException e11) {
                throw new C2827v1("Unsupported ECDSA algorithm: " + e11.getMessage(), e11);
            }
        } catch (C2827v1 unused2) {
            return false;
        }
    }
}
