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

/* JADX INFO: renamed from: gc.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2808s0 extends KeyFactorySpi implements C0 {
    @Override // p107gc.C0
    public final PrivateKey a(C2814t0 c2814t0) {
        o5 o5Var = (o5) c2814t0.f();
        o5Var.getClass();
        F0 f0E = F0.e(o5Var);
        return new C2732f1(new L0(f0E.f27696a, f0E.f27697b, new L4(f0E.f27698c), new C2719d0(new L4(f0E.f27698c), f0E.f27699d), new Y(f0E.f27700e), null));
    }

    @Override // java.security.KeyFactorySpi
    public final PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof PKCS8EncodedKeySpec)) {
            throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
        }
        try {
            C2814t0 c2814t0E = C2814t0.e(o5.e(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
            try {
                if (!m5.f28347c.equals(c2814t0E.f28423b.f27997a)) {
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece public key");
                }
                F0 f0E = F0.e((o5) c2814t0E.f());
                return new C2732f1(new L0(f0E.f27696a, f0E.f27697b, new L4(f0E.f27698c), new C2719d0(new L4(f0E.f27698c), f0E.f27699d), new Y(f0E.f27700e), C2852z2.d(f0E.f27701f).a()));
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
                if (!m5.f28347c.equals(tE.f27979a.f27997a)) {
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece private key");
                }
                S0 s0E = S0.e(tE.f());
                return new C2768l1(new X0(s0E.f27953a, s0E.f27954b, s0E.f27955c, C2852z2.d(s0E.f27956d).a()));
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
