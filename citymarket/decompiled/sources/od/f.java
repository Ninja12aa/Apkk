package od;

import java.io.IOException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import nc.s;

/* loaded from: classes3.dex */
public class f extends KeyFactorySpi implements ad.a {
    @Override // java.security.KeyFactorySpi
    protected PrivateKey engineGeneratePrivate(KeySpec keySpec) {
        if (!(keySpec instanceof PKCS8EncodedKeySpec)) {
            throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
        }
        try {
            sc.b v10 = sc.b.v(s.y(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
            try {
                if (!cd.e.f5973m.x(v10.w().u())) {
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece private key");
                }
                cd.c w10 = cd.c.w(v10.z());
                return new c(new ed.f(w10.y(), w10.x(), w10.u(), w10.v(), w10.z(), w10.A(), w10.B()));
            } catch (IOException unused) {
                throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec.");
            }
        } catch (IOException e10) {
            throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec: " + e10);
        }
    }

    @Override // java.security.KeyFactorySpi
    protected PublicKey engineGeneratePublic(KeySpec keySpec) {
        if (!(keySpec instanceof X509EncodedKeySpec)) {
            throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
        }
        try {
            tc.b v10 = tc.b.v(s.y(((X509EncodedKeySpec) keySpec).getEncoded()));
            try {
                if (!cd.e.f5973m.x(v10.u().u())) {
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece public key");
                }
                cd.d v11 = cd.d.v(v10.x());
                return new d(new ed.g(v11.w(), v11.x(), v11.u()));
            } catch (IOException e10) {
                throw new InvalidKeySpecException("Unable to decode X509EncodedKeySpec: " + e10.getMessage());
            }
        } catch (IOException e11) {
            throw new InvalidKeySpecException(e11.toString());
        }
    }

    @Override // java.security.KeyFactorySpi
    protected KeySpec engineGetKeySpec(Key key, Class cls) {
        return null;
    }

    @Override // java.security.KeyFactorySpi
    protected Key engineTranslateKey(Key key) {
        return null;
    }
}
