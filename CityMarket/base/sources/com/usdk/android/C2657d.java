package com.usdk.android;

import android.text.TextUtils;
import android.util.Log;
import androidx.datastore.preferences.protobuf.C1443e;
import com.usdk_nimbusds.jose.JWEObject;
import com.usdk_nimbusds.jose.JWSObject;
import com.usdk_nimbusds.jose.Payload;
import com.usdk_nimbusds.jose.crypto.impl.ECDH;
import java.io.ByteArrayInputStream;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Security;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.RSAPublicKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.crypto.spec.SecretKeySpec;
import p107gc.AbstractC2722d3;
import p107gc.C2701a0;
import p107gc.C2757j2;
import p107gc.C2758j3;
import p107gc.C2760k;
import p107gc.C2807s;
import p107gc.C2827v1;
import p107gc.C2840x2;
import p107gc.C2841x3;
import p107gc.C2847y3;
import p107gc.F3;
import p107gc.J1;
import p107gc.J2;
import p107gc.O2;
import p107gc.P1;
import p107gc.Q4;
import p107gc.U1;
import p107gc.V2;
import p107gc.Z1;
import p107gc.b5;

/* JADX INFO: renamed from: com.usdk.android.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2657d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2701a0 f26166a = new C2701a0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C2663j f26167b = new C2663j(Q.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2841x3 f26168c = C2841x3.f28509i;

    /* JADX INFO: renamed from: com.usdk.android.d$a */
    public class a extends RuntimeException {
        public a(C2657d c2657d, String str) {
            super(str);
        }

        public a(C2657d c2657d, String str, Throwable th) {
            super(str, th);
        }
    }

    public static String c(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        try {
            C2701a0 c2701a0 = f26166a;
            Security.insertProviderAt(c2701a0, 1);
            SecretKeySpec secretKeySpecF = f(((V2) AbstractC2722d3.b(new String(bArr3))).i(), ((V2) AbstractC2722d3.b(new String(bArr2))).j());
            byte[] encoded = secretKeySpecF.getEncoded();
            int length = secretKeySpecF.getEncoded().length / 2;
            int length2 = secretKeySpecF.getEncoded().length / 2;
            byte[] bArr4 = new byte[length2];
            System.arraycopy(encoded, length, bArr4, 0, length2);
            b5[] b5VarArrA = p123hc.a.a(new String(bArr));
            if (b5VarArrA.length != 5) {
                throw new ParseException("Unexpected number of Base64URL parts, must be five", 0);
            }
            JWEObject jWEObject = new JWEObject(b5VarArrA[0], b5VarArrA[1], b5VarArrA[2], b5VarArrA[3], b5VarArrA[4]);
            U1 u10 = new U1(bArr4);
            u10.f28875c.f28372a = c2701a0;
            jWEObject.b(u10);
            String string = jWEObject.f28711a.toString();
            g();
            return string;
        } catch (Throwable th) {
            g();
            throw th;
        }
    }

    public static SecretKeySpec f(ECPrivateKey eCPrivateKey, ECPublicKey eCPublicKey) {
        return new Z1("SHA-256").b(ECDH.b(eCPublicKey, eCPrivateKey, null), 256, Z1.c(null), Z1.c(null), Z1.c(b5.c("3DS_LOA_SDK_MSIG_020200_00790".getBytes(C2760k.f28305a)).a()), C2807s.e(256), new byte[0]);
    }

    public static void g() {
        Security.removeProvider("SC");
    }

    public static String h(String str) {
        int iIndexOf = str.indexOf("-----BEGIN");
        return iIndexOf == -1 ? str : str.substring(str.indexOf("\n", iIndexOf), str.indexOf("-----END"));
    }

    public static P i() {
        try {
            Security.insertProviderAt(f26166a, 1);
            Provider[] providers = Security.getProviders();
            int length = providers.length;
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", providers[i10]);
                    keyPairGenerator.initialize(new ECGenParameterSpec("secp256r1"));
                    KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                    C2758j3 c2758j3 = C2758j3.f28295b;
                    String string = new V2.a(c2758j3, (ECPublicKey) keyPairGenerateKeyPair.getPublic()).a().e().toString();
                    V2.a aVar = new V2.a(c2758j3, (ECPublicKey) keyPairGenerateKeyPair.getPublic());
                    ECPrivateKey eCPrivateKey = (ECPrivateKey) keyPairGenerateKeyPair.getPrivate();
                    if (eCPrivateKey != null) {
                        aVar.f28049d = V2.f(eCPrivateKey.getParams().getCurve().getField().getFieldSize(), eCPrivateKey.getS());
                    }
                    P p10 = new P(string.getBytes(), aVar.a().e().toString().getBytes());
                    g();
                    return p10;
                } catch (Exception unused) {
                }
            }
            throw new RuntimeException("Neither of security providers were able to generate ephemeral key!");
        } catch (Throwable th) {
            g();
            throw th;
        }
    }

    public final String a(String str, String str2, String str3, byte[] bArr, byte[] bArr2) {
        String strE;
        JWEObject jWEObject;
        try {
            C2701a0 c2701a0 = f26166a;
            Security.insertProviderAt(c2701a0, 1);
            PublicKey publicKeyD = d(new String(bArr));
            boolean z10 = publicKeyD instanceof RSAPublicKey;
            C2841x3 c2841x3 = f26168c;
            if (!z10) {
                if (publicKeyD instanceof ECPublicKey) {
                    V2 v10 = (V2) AbstractC2722d3.b(new String(bArr2));
                    J2.a aVar = new J2.a(C2757j2.f28285j, c2841x3);
                    aVar.f27801m = v10.k();
                    int i10 = A.f26016a;
                    if (!TextUtils.isEmpty(str3)) {
                        aVar.f27800l = str3;
                    }
                    JWEObject jWEObject2 = new JWEObject(aVar.a(), new Payload(str));
                    I i11 = new I(v10, (ECPublicKey) publicKeyD, str2);
                    i11.f28875c.f27914d = c2701a0;
                    jWEObject2.c(i11);
                    jWEObject = jWEObject2;
                } else {
                    strE = null;
                }
                return strE;
            }
            J2.a aVar2 = new J2.a(C2757j2.f28280e, c2841x3);
            int i12 = A.f26016a;
            if (!TextUtils.isEmpty(str3)) {
                aVar2.f27800l = str3;
            }
            jWEObject = new JWEObject(aVar2.a(), new Payload(str));
            J1 j10 = new J1((RSAPublicKey) publicKeyD);
            j10.f28875c.f27914d = c2701a0;
            jWEObject.c(j10);
            strE = jWEObject.e();
            return strE;
        } finally {
            g();
        }
    }

    public final String b(String str, byte[] bArr) {
        F3 o10;
        StringBuilder sbQ = C1443e.q("Entered verifySignature, acsSignedContentStr: '", str, "', dsCaCertificatePem: '");
        sbQ.append(new String(bArr));
        sbQ.append("'");
        f26167b.a(sbQ.toString());
        try {
            try {
                Security.insertProviderAt(f26166a, 1);
                JWSObject jWSObjectC = JWSObject.c(str);
                C2847y3 c2847y3 = jWSObjectC.f26360b;
                List<Q4> list = c2847y3.f27724m;
                List<Q4> list2 = c2847y3.f27724m;
                if (list == null || list.size() < 1) {
                    throw new a(this, "No x5c certificates found in AcsSignedContent");
                }
                X509Certificate x509CertificateE = e(new Q4(h(new String(bArr))).a());
                ArrayList<X509Certificate> arrayList = new ArrayList();
                for (int i10 = 0; i10 < list2.size(); i10++) {
                    arrayList.add(e(list2.get(i10).a()));
                }
                if (!arrayList.contains(x509CertificateE)) {
                    arrayList.add(x509CertificateE);
                }
                Date date = new Date();
                for (X509Certificate x509Certificate : arrayList) {
                    if (date.before(x509Certificate.getNotBefore())) {
                        String str2 = "Attempt to use certificate '" + x509Certificate.getSerialNumber().toString() + "' before " + x509Certificate.getNotBefore().toString();
                        Log.e("MSJWE", str2);
                        throw new a(this, str2);
                    }
                    if (date.after(x509Certificate.getNotAfter())) {
                        String str3 = "Attempt to use certificate '" + x509Certificate.getSerialNumber().toString() + "' after " + x509Certificate.getNotAfter().toString();
                        Log.e("MSJWE", str3);
                        throw new a(this, str3);
                    }
                }
                int i11 = 0;
                while (i11 < arrayList.size() - 1) {
                    X509Certificate x509Certificate2 = (X509Certificate) arrayList.get(i11);
                    i11++;
                    x509Certificate2.verify(((X509Certificate) arrayList.get(i11)).getPublicKey());
                }
                PublicKey publicKey = ((X509Certificate) arrayList.get(0)).getPublicKey();
                if (publicKey instanceof RSAPublicKey) {
                    o10 = new C2840x2((RSAPublicKey) publicKey);
                } else {
                    if (!(publicKey instanceof ECPublicKey)) {
                        throw new IllegalArgumentException("Public key not supported, only RSAPublicKey and ECPublicKey allowed!");
                    }
                    o10 = new O2((ECPublicKey) publicKey);
                }
                if (!jWSObjectC.b(o10)) {
                    throw new a(this, "Failed to verify JWS");
                }
                Log.e("MSJWE", "Signature verified! Payload:" + jWSObjectC.f28711a.toString());
                String string = jWSObjectC.f28711a.toString();
                g();
                return string;
            } catch (Exception e10) {
                Log.e("MSJWE", "Failed to parse/verify the signature", e10);
                throw new a(this, "Failed to parse/verify the signature", e10);
            }
        } catch (Throwable th) {
            g();
            throw th;
        }
    }

    public final PublicKey d(String str) {
        try {
            AbstractC2722d3 abstractC2722d3B = AbstractC2722d3.b(str);
            if (abstractC2722d3B instanceof P1) {
                P1 p10 = (P1) abstractC2722d3B;
                try {
                    return (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(p10.f27900l.b(), p10.f27901m.b()));
                } catch (NoSuchAlgorithmException | InvalidKeySpecException e10) {
                    throw new C2827v1(e10.getMessage(), e10);
                }
            }
            if (abstractC2722d3B instanceof V2) {
                return ((V2) abstractC2722d3B).j();
            }
            byte[] bArrA = new Q4(h(str)).a();
            try {
                return e(bArrA).getPublicKey();
            } catch (Exception e11) {
                Log.d("MSJWE", "DS Public Key is not in X509 format", e11);
                X509EncodedKeySpec x509EncodedKeySpec = new X509EncodedKeySpec(bArrA);
                try {
                    return KeyFactory.getInstance("RSA").generatePublic(x509EncodedKeySpec);
                } catch (Exception e12) {
                    Log.d("MSJWE", "DS Public Key is not RSA key or is not in PEM format", e12);
                    try {
                        return KeyFactory.getInstance("EC").generatePublic(x509EncodedKeySpec);
                    } catch (Exception e13) {
                        Log.d("MSJWE", "DS Public Key is not EC key or is not in PEM format", e13);
                        throw new RuntimeException("Can not parse directory server public key");
                    }
                }
            }
        } catch (Exception e14) {
            Log.d("MSJWE", "DS Public Key is not in JWK format", e14);
        }
    }

    public final X509Certificate e(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            throw new RuntimeException("Failed to parse certificate!");
        }
        for (Provider provider : Security.getProviders()) {
            try {
                Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X.509", provider.getName()).generateCertificate(new ByteArrayInputStream(bArr));
                if ((certificateGenerateCertificate instanceof X509Certificate) && certificateGenerateCertificate.getPublicKey() != null) {
                    return (X509Certificate) certificateGenerateCertificate;
                }
            } catch (Exception unused) {
            }
        }
        throw new a(this, "Neither of security providers were able to parse certificate!");
    }
}
