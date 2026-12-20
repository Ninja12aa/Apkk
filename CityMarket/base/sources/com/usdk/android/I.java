package com.usdk.android;

import com.usdk_nimbusds.jose.crypto.impl.ECDH;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import p107gc.C2757j2;
import p107gc.C2787o2;
import p107gc.C2792p1;
import p107gc.C2807s;
import p107gc.C2827v1;
import p107gc.C2828v2;
import p107gc.C2841x3;
import p107gc.C2852z2;
import p107gc.H2;
import p107gc.J2;
import p107gc.P2;
import p107gc.V2;
import p107gc.Z1;
import p107gc.b5;

/* JADX INFO: loaded from: classes3.dex */
public class I extends C2828v2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ECPublicKey f26062f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final V2 f26063g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final H f26064h;

    public I(V2 v10, ECPublicKey eCPublicKey, String str) {
        super(v10);
        this.f26063g = v10;
        this.f26062f = eCPublicKey;
        H h10 = new H("SHA-256");
        this.f26064h = h10;
        h10.f26056c = 128;
        h10.f26057d = Z1.c(null);
        h10.f26059f = Z1.c(null);
        h10.f26058e = Z1.c(str.getBytes());
        h10.f26060g = C2807s.e(256);
        h10.f26061h = new byte[0];
    }

    @Override // p107gc.C2
    public final C2787o2 a(J2 j10, byte[] bArr) throws C2827v1 {
        int i10;
        String str;
        ECPrivateKey eCPrivateKeyI = this.f26063g.i();
        P2 p10 = this.f28875c;
        Provider provider = p10.f27913c;
        if (provider == null) {
            provider = p10.f28372a;
        }
        SecretKeySpec secretKeySpecB = ECDH.b(this.f26062f, eCPrivateKeyI, provider);
        ECDH.AlgorithmMode algorithmModeA = ECDH.a((C2757j2) j10.f27771a);
        H h10 = this.f26064h;
        C2792p1 c2792p1 = h10.f28111b;
        Provider provider2 = p10.f27915e;
        if (provider2 == null) {
            provider2 = p10.f28372a;
        }
        c2792p1.f28372a = provider2;
        C2757j2 c2757j2 = (C2757j2) j10.f27771a;
        boolean zEquals = c2757j2.equals(C2757j2.f28285j);
        C2841x3 c2841x3 = j10.f27780o;
        if (zEquals) {
            i10 = c2841x3.f28512c;
            if (i10 == 0) {
                throw new C2827v1("Unsupported JWE encryption method " + c2841x3);
            }
        } else if (c2757j2.equals(C2757j2.f28286k)) {
            i10 = 128;
        } else if (c2757j2.equals(C2757j2.f28287l)) {
            i10 = 192;
        } else {
            if (!c2757j2.equals(C2757j2.f28288m)) {
                throw new C2827v1(C2852z2.e(c2757j2, com.usdk_nimbusds.jose.crypto.impl.a.f26367d));
            }
            i10 = 256;
        }
        int i11 = i10;
        ECDH.AlgorithmMode algorithmModeA2 = ECDH.a(c2757j2);
        ECDH.AlgorithmMode algorithmMode = ECDH.AlgorithmMode.DIRECT;
        if (algorithmModeA2 == algorithmMode) {
            str = c2841x3.f27867a;
        } else {
            if (algorithmModeA2 != ECDH.AlgorithmMode.KW) {
                throw new C2827v1("Unsupported JWE ECDH algorithm mode: " + algorithmModeA2);
            }
            str = c2757j2.f27867a;
        }
        byte[] bArrC = Z1.c(str.getBytes(Charset.forName("ASCII")));
        b5 b5VarC = null;
        b5 b5Var = j10.f27783r;
        byte[] bArrC2 = Z1.c(b5Var != null ? b5Var.a() : null);
        b5 b5Var2 = j10.f27784s;
        SecretKeySpec secretKeySpecB2 = h10.b(secretKeySpecB, i11, bArrC, bArrC2, Z1.c(b5Var2 != null ? b5Var2.a() : null), C2807s.e(i11), new byte[0]);
        if (!algorithmModeA.equals(algorithmMode)) {
            if (!algorithmModeA.equals(ECDH.AlgorithmMode.KW)) {
                throw new C2827v1("Unexpected JWE ECDH algorithm mode: " + algorithmModeA);
            }
            SecretKeySpec secretKeySpecB3 = H2.b(c2841x3, p10.a());
            Provider provider3 = p10.f27913c;
            if (provider3 == null) {
                provider3 = p10.f28372a;
            }
            try {
                Cipher cipher = provider3 != null ? Cipher.getInstance("AESWrap", provider3) : Cipher.getInstance("AESWrap");
                cipher.init(3, secretKeySpecB2);
                b5VarC = b5.c(cipher.wrap(secretKeySpecB3));
                secretKeySpecB2 = secretKeySpecB3;
            } catch (InvalidKeyException e10) {
                e = e10;
                throw new C2827v1("Couldn't wrap AES key: " + e.getMessage(), e);
            } catch (NoSuchAlgorithmException e11) {
                e = e11;
                throw new C2827v1("Couldn't wrap AES key: " + e.getMessage(), e);
            } catch (IllegalBlockSizeException e12) {
                e = e12;
                throw new C2827v1("Couldn't wrap AES key: " + e.getMessage(), e);
            } catch (NoSuchPaddingException e13) {
                e = e13;
                throw new C2827v1("Couldn't wrap AES key: " + e.getMessage(), e);
            }
        }
        return H2.a(j10, bArr, secretKeySpecB2, b5VarC, p10);
    }
}
