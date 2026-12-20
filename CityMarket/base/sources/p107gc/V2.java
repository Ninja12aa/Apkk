package p107gc;

import com.usdk_nimbusds.jose.jwk.KeyOperation;
import java.math.BigInteger;
import java.net.URI;
import java.security.KeyFactory;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.jcip.annotations.Immutable;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class V2 extends AbstractC2722d3 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Set<C2758j3> f28040q = Collections.unmodifiableSet(new HashSet(Arrays.asList(C2758j3.f28295b, C2758j3.f28296c, C2758j3.f28297d, C2758j3.f28298e)));

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C2758j3 f28041l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b5 f28042m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b5 f28043n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final b5 f28044o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final PrivateKey f28045p;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C2758j3 f28046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b5 f28047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b5 f28048c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public b5 f28049d;

        public a(C2758j3 c2758j3, b5 b5Var, b5 b5Var2) {
            if (c2758j3 == null) {
                throw new IllegalArgumentException("The curve must not be null");
            }
            this.f28046a = c2758j3;
            if (b5Var == null) {
                throw new IllegalArgumentException("The 'x' coordinate must not be null");
            }
            this.f28047b = b5Var;
            if (b5Var2 == null) {
                throw new IllegalArgumentException("The 'y' coordinate must not be null");
            }
            this.f28048c = b5Var2;
        }

        public a(C2758j3 c2758j3, ECPublicKey eCPublicKey) {
            this(c2758j3, V2.f(eCPublicKey.getParams().getCurve().getField().getFieldSize(), eCPublicKey.getW().getAffineX()), V2.f(eCPublicKey.getParams().getCurve().getField().getFieldSize(), eCPublicKey.getW().getAffineY()));
        }

        public final V2 a() {
            try {
                return this.f28049d == null ? new V2(this.f28046a, this.f28047b, this.f28048c, null, null, null, null, null, null, null, null, null) : new V2(this.f28046a, this.f28047b, this.f28048c, this.f28049d, (G4) null, (Set<KeyOperation>) null, (M) null, (String) null, (URI) null, (b5) null, (b5) null, (List<Q4>) null, (KeyStore) null);
            } catch (IllegalArgumentException e10) {
                throw new IllegalStateException(e10.getMessage(), e10);
            }
        }
    }

    public V2(C2758j3 c2758j3, b5 b5Var, b5 b5Var2, G4 g10, Set<KeyOperation> set, M m10, String str, URI uri, b5 b5Var3, b5 b5Var4, List<Q4> list, KeyStore keyStore) {
        super(C2848y4.f28535b, g10, set, m10, str, uri, b5Var3, b5Var4, list, keyStore);
        if (c2758j3 == null) {
            throw new IllegalArgumentException("The curve must not be null");
        }
        this.f28041l = c2758j3;
        if (b5Var == null) {
            throw new IllegalArgumentException("The 'x' coordinate must not be null");
        }
        this.f28042m = b5Var;
        if (b5Var2 == null) {
            throw new IllegalArgumentException("The 'y' coordinate must not be null");
        }
        this.f28043n = b5Var2;
        g(c2758j3, b5Var, b5Var2);
        h(c());
        this.f28044o = null;
        this.f28045p = null;
    }

    public V2(C2758j3 c2758j3, b5 b5Var, b5 b5Var2, b5 b5Var3, G4 g10, Set<KeyOperation> set, M m10, String str, URI uri, b5 b5Var4, b5 b5Var5, List<Q4> list, KeyStore keyStore) {
        super(C2848y4.f28535b, g10, set, m10, str, uri, b5Var4, b5Var5, list, keyStore);
        if (c2758j3 == null) {
            throw new IllegalArgumentException("The curve must not be null");
        }
        this.f28041l = c2758j3;
        if (b5Var == null) {
            throw new IllegalArgumentException("The 'x' coordinate must not be null");
        }
        this.f28042m = b5Var;
        if (b5Var2 == null) {
            throw new IllegalArgumentException("The 'y' coordinate must not be null");
        }
        this.f28043n = b5Var2;
        g(c2758j3, b5Var, b5Var2);
        h(c());
        if (b5Var3 == null) {
            throw new IllegalArgumentException("The 'd' coordinate must not be null");
        }
        this.f28044o = b5Var3;
        this.f28045p = null;
    }

    public V2(C2758j3 c2758j3, b5 b5Var, b5 b5Var2, PrivateKey privateKey, G4 g10, Set<KeyOperation> set, M m10, String str, URI uri, b5 b5Var3, b5 b5Var4, List<Q4> list, KeyStore keyStore) {
        super(C2848y4.f28535b, g10, set, m10, str, uri, b5Var3, b5Var4, list, keyStore);
        if (c2758j3 == null) {
            throw new IllegalArgumentException("The curve must not be null");
        }
        this.f28041l = c2758j3;
        if (b5Var == null) {
            throw new IllegalArgumentException("The 'x' coordinate must not be null");
        }
        this.f28042m = b5Var;
        if (b5Var2 == null) {
            throw new IllegalArgumentException("The 'y' coordinate must not be null");
        }
        this.f28043n = b5Var2;
        g(c2758j3, b5Var, b5Var2);
        h(c());
        this.f28044o = null;
        this.f28045p = privateKey;
    }

    public static b5 f(int i10, BigInteger bigInteger) {
        int iBitLength = ((bigInteger.bitLength() + 7) >> 3) << 3;
        byte[] byteArray = bigInteger.toByteArray();
        int i11 = 1;
        if (bigInteger.bitLength() % 8 == 0 || (bigInteger.bitLength() / 8) + 1 != iBitLength / 8) {
            int length = byteArray.length;
            if (bigInteger.bitLength() % 8 == 0) {
                length--;
            } else {
                i11 = 0;
            }
            int i12 = iBitLength / 8;
            int i13 = i12 - length;
            byte[] bArr = new byte[i12];
            System.arraycopy(byteArray, i11, bArr, i13, length);
            byteArray = bArr;
        }
        int i14 = (i10 + 7) / 8;
        if (byteArray.length >= i14) {
            return b5.c(byteArray);
        }
        byte[] bArr2 = new byte[i14];
        System.arraycopy(byteArray, 0, bArr2, i14 - byteArray.length, byteArray.length);
        return b5.c(bArr2);
    }

    public static void g(C2758j3 c2758j3, b5 b5Var, b5 b5Var2) {
        if (!f28040q.contains(c2758j3)) {
            throw new IllegalArgumentException("Unknown / unsupported curve: " + c2758j3);
        }
        if (C2852z2.n(b5Var.b(), b5Var2.b(), c2758j3.b())) {
            return;
        }
        throw new IllegalArgumentException("Invalid EC JWK: The 'x' and 'y' public coordinates are not on the " + c2758j3 + " curve");
    }

    @Override // p107gc.AbstractC2722d3
    public final boolean d() {
        return (this.f28044o == null && this.f28045p == null) ? false : true;
    }

    @Override // p107gc.AbstractC2722d3
    public final N1 e() {
        N1 n1E = super.e();
        n1E.put("crv", this.f28041l.f28303a);
        n1E.put("x", this.f28042m.f27951a);
        n1E.put("y", this.f28043n.f27951a);
        b5 b5Var = this.f28044o;
        if (b5Var != null) {
            n1E.put("d", b5Var.f27951a);
        }
        return n1E;
    }

    public final void h(List<X509Certificate> list) {
        if (list == null) {
            return;
        }
        list.get(0);
        try {
            ECPublicKey eCPublicKey = (ECPublicKey) c().get(0).getPublicKey();
            if (this.f28042m.b().equals(eCPublicKey.getW().getAffineX()) && this.f28043n.b().equals(eCPublicKey.getW().getAffineY())) {
                return;
            }
        } catch (ClassCastException unused) {
        }
        throw new IllegalArgumentException("The public subject key info of the first X.509 certificate in the chain must match the JWK type and public parameters");
    }

    public final ECPrivateKey i() throws C2827v1 {
        b5 b5Var = this.f28044o;
        if (b5Var == null) {
            return null;
        }
        C2758j3 c2758j3 = this.f28041l;
        ECParameterSpec eCParameterSpecB = c2758j3.b();
        if (eCParameterSpecB == null) {
            throw new C2827v1("Couldn't get EC parameter spec for curve " + c2758j3);
        }
        try {
            return (ECPrivateKey) KeyFactory.getInstance("EC").generatePrivate(new ECPrivateKeySpec(b5Var.b(), eCParameterSpecB));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e10) {
            throw new C2827v1(e10.getMessage(), e10);
        }
    }

    public final ECPublicKey j() throws C2827v1 {
        C2758j3 c2758j3 = this.f28041l;
        ECParameterSpec eCParameterSpecB = c2758j3.b();
        if (eCParameterSpecB == null) {
            throw new C2827v1("Couldn't get EC parameter spec for curve " + c2758j3);
        }
        try {
            return (ECPublicKey) KeyFactory.getInstance("EC").generatePublic(new ECPublicKeySpec(new ECPoint(this.f28042m.b(), this.f28043n.b()), eCParameterSpecB));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e10) {
            throw new C2827v1(e10.getMessage(), e10);
        }
    }

    public final V2 k() {
        List<Q4> list = this.f28198i;
        return new V2(this.f28041l, this.f28042m, this.f28043n, this.f28191b, this.f28192c, this.f28193d, this.f28194e, this.f28195f, this.f28196g, this.f28197h, list == null ? null : Collections.unmodifiableList(list), this.f28200k);
    }
}
