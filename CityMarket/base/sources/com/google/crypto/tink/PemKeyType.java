package com.google.crypto.tink;

import B.l;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.google.crypto.tink.subtle.Enums$HashType;
import java.io.BufferedReader;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.interfaces.ECKey;
import java.security.interfaces.RSAKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.EncodedKeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import p055d7.C2680b;
import p150j7.i;
import p150j7.j;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'RSA_PSS_2048_SHA256' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class PemKeyType {
    private static final /* synthetic */ PemKeyType[] $VALUES;
    public static final PemKeyType ECDSA_P256_SHA256;
    public static final PemKeyType ECDSA_P384_SHA384;
    public static final PemKeyType ECDSA_P521_SHA512;
    public static final PemKeyType ED25519;
    public static final PemKeyType ML_DSA_44;
    public static final PemKeyType ML_DSA_65;
    public static final PemKeyType ML_DSA_87;
    public static final PemKeyType RSA_PSS_2048_SHA256;
    public static final PemKeyType RSA_PSS_3072_SHA256;
    public static final PemKeyType RSA_PSS_4096_SHA256;
    public static final PemKeyType RSA_PSS_4096_SHA512;
    public static final PemKeyType RSA_SIGN_PKCS1_2048_SHA256;
    public static final PemKeyType RSA_SIGN_PKCS1_3072_SHA256;
    public static final PemKeyType RSA_SIGN_PKCS1_4096_SHA256;
    public static final PemKeyType RSA_SIGN_PKCS1_4096_SHA512;
    public final String algorithm;
    public final Enums$HashType hash;
    public final int keySizeInBits;
    public final String keyType;

    private static /* synthetic */ PemKeyType[] $values() {
        return new PemKeyType[]{RSA_PSS_2048_SHA256, RSA_PSS_3072_SHA256, RSA_PSS_4096_SHA256, RSA_PSS_4096_SHA512, RSA_SIGN_PKCS1_2048_SHA256, RSA_SIGN_PKCS1_3072_SHA256, RSA_SIGN_PKCS1_4096_SHA256, RSA_SIGN_PKCS1_4096_SHA512, ECDSA_P256_SHA256, ECDSA_P384_SHA384, ECDSA_P521_SHA512, ED25519, ML_DSA_44, ML_DSA_65, ML_DSA_87};
    }

    static {
        Enums$HashType enums$HashType = Enums$HashType.SHA256;
        RSA_PSS_2048_SHA256 = new PemKeyType("RSA_PSS_2048_SHA256", 0, "RSA", "RSASSA-PSS", 2048, enums$HashType);
        RSA_PSS_3072_SHA256 = new PemKeyType("RSA_PSS_3072_SHA256", 1, "RSA", "RSASSA-PSS", 3072, enums$HashType);
        RSA_PSS_4096_SHA256 = new PemKeyType("RSA_PSS_4096_SHA256", 2, "RSA", "RSASSA-PSS", 4096, enums$HashType);
        Enums$HashType enums$HashType2 = Enums$HashType.SHA512;
        RSA_PSS_4096_SHA512 = new PemKeyType("RSA_PSS_4096_SHA512", 3, "RSA", "RSASSA-PSS", 4096, enums$HashType2);
        RSA_SIGN_PKCS1_2048_SHA256 = new PemKeyType("RSA_SIGN_PKCS1_2048_SHA256", 4, "RSA", "RSASSA-PKCS1-v1_5", 2048, enums$HashType);
        RSA_SIGN_PKCS1_3072_SHA256 = new PemKeyType("RSA_SIGN_PKCS1_3072_SHA256", 5, "RSA", "RSASSA-PKCS1-v1_5", 3072, enums$HashType);
        RSA_SIGN_PKCS1_4096_SHA256 = new PemKeyType("RSA_SIGN_PKCS1_4096_SHA256", 6, "RSA", "RSASSA-PKCS1-v1_5", 4096, enums$HashType);
        RSA_SIGN_PKCS1_4096_SHA512 = new PemKeyType("RSA_SIGN_PKCS1_4096_SHA512", 7, "RSA", "RSASSA-PKCS1-v1_5", 4096, enums$HashType2);
        ECDSA_P256_SHA256 = new PemKeyType("ECDSA_P256_SHA256", 8, "EC", "ECDSA", 256, enums$HashType);
        ECDSA_P384_SHA384 = new PemKeyType("ECDSA_P384_SHA384", 9, "EC", "ECDSA", 384, Enums$HashType.SHA384);
        ECDSA_P521_SHA512 = new PemKeyType("ECDSA_P521_SHA512", 10, "EC", "ECDSA", 521, enums$HashType2);
        ED25519 = new PemKeyType("ED25519", 11, "EdDSA", "EdDSA", 256);
        ML_DSA_44 = new PemKeyType("ML_DSA_44", 12, "ML-DSA", "ML-DSA", 10496);
        ML_DSA_65 = new PemKeyType("ML_DSA_65", 13, "ML-DSA", "ML-DSA", 15616);
        ML_DSA_87 = new PemKeyType("ML_DSA_87", 14, "ML-DSA", "ML-DSA", 20736);
        $VALUES = $values();
    }

    private PemKeyType(String str, int i10, String str2, String str3, int i11) {
        this(str, i10, str2, str3, i11, null);
    }

    private PemKeyType(String str, int i10, String str2, String str3, int i11, Enums$HashType enums$HashType) {
        super(str, i10);
        this.keyType = str2;
        this.algorithm = str3;
        this.keySizeInBits = i11;
        this.hash = enums$HashType;
    }

    private Key getPrivateKey(byte[] bArr) {
        i<j.c, KeyFactory> iVar = i.f30619d;
        return validate(iVar.f30620a.a(this.keyType).generatePrivate(new PKCS8EncodedKeySpec(bArr)));
    }

    private Key getPublicKey(byte[] bArr) {
        i<j.c, KeyFactory> iVar = i.f30619d;
        return validate(iVar.f30620a.a(this.keyType).generatePublic(new X509EncodedKeySpec(bArr)));
    }

    private Key validate(Key key) throws GeneralSecurityException {
        if (this.keyType.equals("RSA")) {
            int iBitLength = ((RSAKey) key).getModulus().bitLength();
            if (iBitLength != this.keySizeInBits) {
                throw new GeneralSecurityException(String.format("invalid RSA key size, want %d got %d", Integer.valueOf(this.keySizeInBits), Integer.valueOf(iBitLength)));
            }
        } else {
            ECParameterSpec params = ((ECKey) key).getParams();
            if (!C2680b.b(params, C2680b.f26517a) && !C2680b.b(params, C2680b.f26518b) && !C2680b.b(params, C2680b.f26519c)) {
                throw new GeneralSecurityException(l.k("unsupport EC spec: ", params.toString()));
            }
            int iA = EllipticCurves.a(params.getCurve());
            if (iA != this.keySizeInBits) {
                throw new GeneralSecurityException(String.format("invalid EC key size, want %d got %d", Integer.valueOf(this.keySizeInBits), Integer.valueOf(iA)));
            }
        }
        return key;
    }

    public static PemKeyType valueOf(String str) {
        return (PemKeyType) Enum.valueOf(PemKeyType.class, str);
    }

    public static PemKeyType[] values() {
        return (PemKeyType[]) $VALUES.clone();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    public Key readKey(BufferedReader bufferedReader) {
        EncodedKeySpec pKCS8EncodedKeySpec;
        String strSubstring;
        int iIndexOf;
        if (this.keyType.equals("ML-DSA") || this.keyType.equals("EdDSA")) {
            throw new UnsupportedOperationException("readKey is not supported for ML-DSA and EdDSA.");
        }
        try {
            String line = bufferedReader.readLine();
            while (line != null && !line.startsWith("-----BEGIN ")) {
                line = bufferedReader.readLine();
            }
            if (line != null && (iIndexOf = (strSubstring = line.trim().substring(11)).indexOf("-----")) >= 0) {
                String strSubstring2 = strSubstring.substring(0, iIndexOf);
                String str = "-----END " + strSubstring2 + "-----";
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    String line2 = bufferedReader.readLine();
                    if (line2 == null) {
                        break;
                    }
                    if (line2.indexOf(":") <= 0) {
                        if (line2.contains(str)) {
                            break;
                        }
                        sb2.append(line2);
                    }
                }
                byte[] bArrA = p150j7.e.a(sb2.toString());
                if (strSubstring2.contains("PUBLIC KEY")) {
                    pKCS8EncodedKeySpec = new X509EncodedKeySpec(bArrA);
                } else if (strSubstring2.contains("PRIVATE KEY")) {
                    pKCS8EncodedKeySpec = new PKCS8EncodedKeySpec(bArrA);
                } else {
                    pKCS8EncodedKeySpec = null;
                }
            } else {
                pKCS8EncodedKeySpec = null;
            }
        } catch (IOException unused) {
        }
        if (pKCS8EncodedKeySpec == null) {
            return null;
        }
        try {
            if (pKCS8EncodedKeySpec instanceof X509EncodedKeySpec) {
                return getPublicKey(pKCS8EncodedKeySpec.getEncoded());
            }
            if (pKCS8EncodedKeySpec instanceof PKCS8EncodedKeySpec) {
                return getPrivateKey(pKCS8EncodedKeySpec.getEncoded());
            }
            return null;
        } catch (IllegalArgumentException | GeneralSecurityException unused2) {
        }
    }
}
