package p107gc;

import java.io.IOException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

/* JADX INFO: renamed from: gc.c1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2714c1 extends KeyFactorySpi implements C0 {
    @Override // p107gc.C0
    public final PrivateKey a(C2814t0 c2814t0) {
        o5 o5Var = (o5) c2814t0.f();
        o5Var.getClass();
        C2798q1 c2798q1E = C2798q1.e(o5Var);
        return new C2786o1(new C2833w1(c2798q1E.f28380a, c2798q1E.f28381b, new L4(c2798q1E.f28382c), new C2719d0(new L4(c2798q1E.f28382c), c2798q1E.f28383d), new Y(c2798q1E.f28385f), new Y(c2798q1E.f28386g), new F4(c2798q1E.f28384e)));
    }

    @Override // java.security.KeyFactorySpi
    public final PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof PKCS8EncodedKeySpec)) {
            throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
        }
        try {
            C2814t0 c2814t0E = C2814t0.e(o5.e(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
            try {
                if (!m5.f28346b.equals(c2814t0E.f28423b.f27997a)) {
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece private key");
                }
                C2798q1 c2798q1E = C2798q1.e((o5) c2814t0E.f());
                return new C2786o1(new C2833w1(c2798q1E.f28380a, c2798q1E.f28381b, new L4(c2798q1E.f28382c), new C2719d0(new L4(c2798q1E.f28382c), c2798q1E.f28383d), new Y(c2798q1E.f28385f), new Y(c2798q1E.f28386g), new F4(c2798q1E.f28384e)));
            } catch (IOException unused) {
                throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec.");
            }
        } catch (IOException e10) {
            throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec: " + e10);
        }
    }

    @Override // java.security.KeyFactorySpi
    public final PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof X509EncodedKeySpec)) {
            throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
        }
        try {
            T tE = T.e(o5.e(((X509EncodedKeySpec) keySpec).getEncoded()));
            try {
                if (!m5.f28346b.equals(tE.f27979a.f27997a)) {
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece public key");
                }
                C1 c1E = C1.e(tE.f());
                return new C2809s1(new I1(c1E.f27640a, c1E.f27641b, new F4(c1E.f27642c)));
            } catch (IOException e10) {
                throw new InvalidKeySpecException("Unable to decode X509EncodedKeySpec: " + e10.getMessage());
            }
        } catch (IOException e11) {
            throw new InvalidKeySpecException(e11.toString());
        }
    }

    @Override // java.security.KeyFactorySpi
    public final KeySpec engineGetKeySpec(Key key, Class cls) {
        return null;
    }

    @Override // java.security.KeyFactorySpi
    public final Key engineTranslateKey(Key key) {
        return null;
    }
}
