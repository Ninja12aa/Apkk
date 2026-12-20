package p107gc;

import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

/* JADX INFO: loaded from: classes3.dex */
public class R2 extends KeyFactorySpi implements C0 {
    @Override // p107gc.C0
    public final PrivateKey a(C2814t0 c2814t0) {
        X2 x2E = X2.e((o5) c2814t0.f());
        short[][] sArrK = C2807s.k(x2E.f28085c);
        short[] sArrI = C2807s.i(x2E.f28086d);
        short[][] sArrK2 = C2807s.k(x2E.f28087e);
        short[] sArrI2 = C2807s.i(x2E.f28088f);
        byte[] bArr = x2E.f28089g;
        int[] iArr = new int[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            iArr[i10] = bArr[i10] & 255;
        }
        return new S1(sArrK, sArrI, sArrK2, sArrI2, iArr, x2E.f28090h);
    }

    @Override // java.security.KeyFactorySpi
    public final PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof C2734f3) {
            return new S1((C2734f3) keySpec);
        }
        if (keySpec instanceof PKCS8EncodedKeySpec) {
            try {
                return a(C2814t0.e(o5.e(((PKCS8EncodedKeySpec) keySpec).getEncoded())));
            } catch (Exception e10) {
                throw new InvalidKeySpecException(e10.toString());
            }
        }
        throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
    }

    @Override // java.security.KeyFactorySpi
    public final PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        if (keySpec instanceof C2811s3) {
            return new Y1((C2811s3) keySpec);
        }
        if (keySpec instanceof X509EncodedKeySpec) {
            try {
                C2770l3 c2770l3E = C2770l3.e(T.e(((X509EncodedKeySpec) keySpec).getEncoded()).f());
                return new Y1(c2770l3E.f28326c.v().intValue(), C2807s.k(c2770l3E.f28327d), C2807s.k(c2770l3E.f28328e), C2807s.i(c2770l3E.f28329f));
            } catch (Exception e10) {
                throw new InvalidKeySpecException(e10.toString());
            }
        }
        throw new InvalidKeySpecException("Unknown key specification: " + keySpec + ".");
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        if (key instanceof S1) {
            if (PKCS8EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new PKCS8EncodedKeySpec(key.getEncoded());
            }
            if (C2734f3.class.isAssignableFrom(cls)) {
                S1 s10 = (S1) key;
                return new C2734f3(s10.f27957a, s10.f27958b, s10.f27959c, s10.f27960d, s10.f27962f, s10.f27961e);
            }
        } else {
            if (!(key instanceof Y1)) {
                throw new InvalidKeySpecException("Unsupported key type: " + key.getClass() + ".");
            }
            if (X509EncodedKeySpec.class.isAssignableFrom(cls)) {
                return new X509EncodedKeySpec(key.getEncoded());
            }
            if (C2811s3.class.isAssignableFrom(cls)) {
                Y1 y10 = (Y1) key;
                int i10 = y10.f28101d;
                short[][] sArr = y10.f28099b;
                short[][] sArr2 = new short[sArr.length][];
                for (int i11 = 0; i11 != sArr.length; i11++) {
                    sArr2[i11] = C2761k0.e(sArr[i11]);
                }
                return new C2811s3(i10, y10.f28098a, sArr2, C2761k0.e(y10.f28100c));
            }
        }
        throw new InvalidKeySpecException("Unknown key specification: " + cls + ".");
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) throws InvalidKeyException {
        if ((key instanceof S1) || (key instanceof Y1)) {
            return key;
        }
        throw new InvalidKeyException("Unsupported key type");
    }
}
