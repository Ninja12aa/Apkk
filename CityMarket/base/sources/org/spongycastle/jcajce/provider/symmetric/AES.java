package org.spongycastle.jcajce.provider.symmetric;

import android.support.v4.media.session.c;
import java.io.IOException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.spec.IvParameterSpec;
import p107gc.C2701a0;
import p107gc.C2761k0;
import p107gc.C2775m2;
import p107gc.C2795p4;
import p107gc.C4;
import p107gc.F2;
import p107gc.InterfaceC2745h2;
import p107gc.InterfaceC2834w2;
import p107gc.L1;
import p107gc.V;
import p107gc.i5;

/* JADX INFO: loaded from: classes3.dex */
public final class AES {
    private static final Map<String, String> generalAesAttributes;

    public static class AlgParamsGCM extends i5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public C2795p4 f34125a;

        @Override // p107gc.i5
        public final AlgorithmParameterSpec a(Class cls) throws InvalidParameterSpecException {
            if (cls != AlgorithmParameterSpec.class && a.f34127a != cls) {
                if (cls == C2775m2.class) {
                    return new C2775m2(C2761k0.d(this.f34125a.f28376a), this.f34125a.f28377b * 8);
                }
                if (cls == IvParameterSpec.class) {
                    return new IvParameterSpec(C2761k0.d(this.f34125a.f28376a));
                }
                throw new InvalidParameterSpecException("AlgorithmParameterSpec not recognized: ".concat(cls.getName()));
            }
            Class cls2 = a.f34127a;
            if (cls2 == null) {
                return new C2775m2(C2761k0.d(this.f34125a.f28376a), this.f34125a.f28377b * 8);
            }
            try {
                C2795p4 c2795p4E = C2795p4.e(this.f34125a.c());
                return (AlgorithmParameterSpec) cls2.getConstructor(Integer.TYPE, byte[].class).newInstance(Integer.valueOf(c2795p4E.f28377b * 8), C2761k0.d(c2795p4E.f28376a));
            } catch (NoSuchMethodException unused) {
                throw new InvalidParameterSpecException("No constructor found!");
            } catch (Exception e10) {
                throw new InvalidParameterSpecException(c.i(e10, new StringBuilder("Construction failed: ")));
            }
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded() {
            return this.f34125a.d();
        }

        @Override // java.security.AlgorithmParametersSpi
        public final byte[] engineGetEncoded(String str) throws IOException {
            if (str == null || str.equals("ASN.1")) {
                return this.f34125a.d();
            }
            throw new IOException("unknown format specified");
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(AlgorithmParameterSpec algorithmParameterSpec) throws InvalidParameterSpecException {
            Class cls = a.f34127a;
            if (cls != null && cls.isInstance(algorithmParameterSpec)) {
                try {
                    this.f34125a = new C2795p4((byte[]) cls.getDeclaredMethod("getIV", null).invoke(algorithmParameterSpec, null), ((Integer) cls.getDeclaredMethod("getTLen", null).invoke(algorithmParameterSpec, null)).intValue() / 8);
                } catch (Exception unused) {
                    throw new InvalidParameterSpecException("Cannot process GCMParameterSpec");
                }
            } else {
                if (!(algorithmParameterSpec instanceof C2775m2)) {
                    throw new InvalidParameterSpecException("AlgorithmParameterSpec class not recognized: ".concat(algorithmParameterSpec.getClass().getName()));
                }
                C2775m2 c2775m2 = (C2775m2) algorithmParameterSpec;
                this.f34125a = new C2795p4(c2775m2.getIV(), c2775m2.f28338b / 8);
            }
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr) {
            this.f34125a = C2795p4.e(bArr);
        }

        @Override // java.security.AlgorithmParametersSpi
        public final void engineInit(byte[] bArr, String str) throws IOException {
            if (str != null && !str.equals("ASN.1")) {
                throw new IOException("unknown format specified");
            }
            this.f34125a = C2795p4.e(bArr);
        }

        @Override // java.security.AlgorithmParametersSpi
        public final String engineToString() {
            return "GCM";
        }
    }

    public static class ECB extends We.a {
        public ECB() {
            super(new V() { // from class: org.spongycastle.jcajce.provider.symmetric.AES.ECB.1
                @Override // p107gc.V
                public final F2 get() {
                    return new F2();
                }
            });
        }
    }

    public static class Mappings extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final String f34126a = AES.class.getName();

        @Override // p107gc.AbstractC2731f0
        public final void configure(InterfaceC2745h2 interfaceC2745h2) {
            String str = f34126a;
            C2701a0 c2701a0 = (C2701a0) interfaceC2745h2;
            c2701a0.d("AlgorithmParameters.AES", str.concat("$AlgParams"));
            c2701a0.d("Alg.Alias.AlgorithmParameters.2.16.840.1.101.3.4.2", "AES");
            c2701a0.d("Alg.Alias.AlgorithmParameters.2.16.840.1.101.3.4.22", "AES");
            c2701a0.d("Alg.Alias.AlgorithmParameters.2.16.840.1.101.3.4.42", "AES");
            StringBuilder sb2 = new StringBuilder("Alg.Alias.AlgorithmParameters.");
            C4 c10 = InterfaceC2834w2.f28476o;
            sb2.append(c10);
            c2701a0.d(sb2.toString(), "AES");
            StringBuilder sb3 = new StringBuilder("Alg.Alias.AlgorithmParameters.");
            C4 c11 = InterfaceC2834w2.f28484w;
            sb3.append(c11);
            c2701a0.d(sb3.toString(), "AES");
            StringBuilder sb4 = new StringBuilder("Alg.Alias.AlgorithmParameters.");
            C4 c12 = InterfaceC2834w2.f28455E;
            sb4.append(c12);
            c2701a0.d(sb4.toString(), "AES");
            c2701a0.d("AlgorithmParameters.GCM", str.concat("$AlgParamsGCM"));
            StringBuilder sb5 = new StringBuilder("Alg.Alias.AlgorithmParameters.");
            C4 c13 = InterfaceC2834w2.f28480s;
            sb5.append(c13);
            c2701a0.d(sb5.toString(), "GCM");
            StringBuilder sb6 = new StringBuilder("Alg.Alias.AlgorithmParameters.");
            C4 c14 = InterfaceC2834w2.f28451A;
            sb6.append(c14);
            c2701a0.d(sb6.toString(), "GCM");
            StringBuilder sb7 = new StringBuilder("Alg.Alias.AlgorithmParameters.");
            C4 c15 = InterfaceC2834w2.f28459I;
            sb7.append(c15);
            c2701a0.d(sb7.toString(), "GCM");
            c2701a0.d("AlgorithmParameters.CCM", str.concat("$AlgParamsCCM"));
            StringBuilder sb8 = new StringBuilder("Alg.Alias.AlgorithmParameters.");
            C4 c16 = InterfaceC2834w2.f28481t;
            sb8.append(c16);
            c2701a0.d(sb8.toString(), "CCM");
            StringBuilder sb9 = new StringBuilder("Alg.Alias.AlgorithmParameters.");
            C4 c17 = InterfaceC2834w2.f28452B;
            sb9.append(c17);
            c2701a0.d(sb9.toString(), "CCM");
            StringBuilder sb10 = new StringBuilder("Alg.Alias.AlgorithmParameters.");
            C4 c18 = InterfaceC2834w2.f28460J;
            sb10.append(c18);
            c2701a0.d(sb10.toString(), "CCM");
            c2701a0.d("AlgorithmParameterGenerator.AES", str.concat("$AlgParamGen"));
            c2701a0.d("Alg.Alias.AlgorithmParameterGenerator.2.16.840.1.101.3.4.2", "AES");
            c2701a0.d("Alg.Alias.AlgorithmParameterGenerator.2.16.840.1.101.3.4.22", "AES");
            c2701a0.d("Alg.Alias.AlgorithmParameterGenerator.2.16.840.1.101.3.4.42", "AES");
            c2701a0.d("Alg.Alias.AlgorithmParameterGenerator." + c10, "AES");
            c2701a0.d("Alg.Alias.AlgorithmParameterGenerator." + c11, "AES");
            c2701a0.d("Alg.Alias.AlgorithmParameterGenerator." + c12, "AES");
            c2701a0.g("Cipher.AES", AES.generalAesAttributes);
            c2701a0.d("Cipher.AES", str.concat("$ECB"));
            c2701a0.d("Alg.Alias.Cipher.2.16.840.1.101.3.4.2", "AES");
            c2701a0.d("Alg.Alias.Cipher.2.16.840.1.101.3.4.22", "AES");
            c2701a0.d("Alg.Alias.Cipher.2.16.840.1.101.3.4.42", "AES");
            C4 c19 = InterfaceC2834w2.f28475n;
            c2701a0.c("Cipher", c19, str.concat("$ECB"));
            C4 c20 = InterfaceC2834w2.f28483v;
            c2701a0.c("Cipher", c20, str.concat("$ECB"));
            C4 c21 = InterfaceC2834w2.f28454D;
            c2701a0.c("Cipher", c21, str.concat("$ECB"));
            c2701a0.c("Cipher", c10, str.concat("$CBC"));
            c2701a0.c("Cipher", c11, str.concat("$CBC"));
            c2701a0.c("Cipher", c12, str.concat("$CBC"));
            C4 c22 = InterfaceC2834w2.f28477p;
            c2701a0.c("Cipher", c22, str.concat("$OFB"));
            C4 c23 = InterfaceC2834w2.f28485x;
            c2701a0.c("Cipher", c23, str.concat("$OFB"));
            C4 c24 = InterfaceC2834w2.f28456F;
            c2701a0.c("Cipher", c24, str.concat("$OFB"));
            C4 c25 = InterfaceC2834w2.f28478q;
            c2701a0.c("Cipher", c25, str.concat("$CFB"));
            C4 c26 = InterfaceC2834w2.f28486y;
            c2701a0.c("Cipher", c26, str.concat("$CFB"));
            C4 c27 = InterfaceC2834w2.f28457G;
            c2701a0.c("Cipher", c27, str.concat("$CFB"));
            c2701a0.g("Cipher.AESWRAP", AES.generalAesAttributes);
            c2701a0.d("Cipher.AESWRAP", str.concat("$Wrap"));
            C4 c28 = InterfaceC2834w2.f28479r;
            c2701a0.c("Alg.Alias.Cipher", c28, "AESWRAP");
            C4 c29 = InterfaceC2834w2.f28487z;
            c2701a0.c("Alg.Alias.Cipher", c29, "AESWRAP");
            C4 c30 = InterfaceC2834w2.f28458H;
            c2701a0.c("Alg.Alias.Cipher", c30, "AESWRAP");
            c2701a0.d("Alg.Alias.Cipher.AESKW", "AESWRAP");
            c2701a0.g("Cipher.AESWRAPPAD", AES.generalAesAttributes);
            c2701a0.d("Cipher.AESWRAPPAD", str.concat("$WrapPad"));
            C4 c31 = InterfaceC2834w2.f28482u;
            c2701a0.c("Alg.Alias.Cipher", c31, "AESWRAPPAD");
            C4 c32 = InterfaceC2834w2.f28453C;
            c2701a0.c("Alg.Alias.Cipher", c32, "AESWRAPPAD");
            C4 c33 = InterfaceC2834w2.f28461K;
            c2701a0.c("Alg.Alias.Cipher", c33, "AESWRAPPAD");
            c2701a0.d("Alg.Alias.Cipher.AESKWP", "AESWRAPPAD");
            c2701a0.d("Cipher.AESRFC3211WRAP", str.concat("$RFC3211Wrap"));
            c2701a0.d("Cipher.AESRFC5649WRAP", str.concat("$RFC5649Wrap"));
            c2701a0.d("AlgorithmParameterGenerator.CCM", str.concat("$AlgParamGenCCM"));
            c2701a0.d("Alg.Alias.AlgorithmParameterGenerator." + c16, "CCM");
            c2701a0.d("Alg.Alias.AlgorithmParameterGenerator." + c17, "CCM");
            c2701a0.d("Alg.Alias.AlgorithmParameterGenerator." + c18, "CCM");
            c2701a0.g("Cipher.CCM", AES.generalAesAttributes);
            c2701a0.d("Cipher.CCM", str.concat("$CCM"));
            c2701a0.c("Alg.Alias.Cipher", c16, "CCM");
            c2701a0.c("Alg.Alias.Cipher", c17, "CCM");
            c2701a0.c("Alg.Alias.Cipher", c18, "CCM");
            c2701a0.d("AlgorithmParameterGenerator.GCM", str.concat("$AlgParamGenGCM"));
            c2701a0.d("Alg.Alias.AlgorithmParameterGenerator." + c13, "GCM");
            c2701a0.d("Alg.Alias.AlgorithmParameterGenerator." + c14, "GCM");
            c2701a0.d("Alg.Alias.AlgorithmParameterGenerator." + c15, "GCM");
            c2701a0.g("Cipher.GCM", AES.generalAesAttributes);
            c2701a0.d("Cipher.GCM", str.concat("$GCM"));
            c2701a0.c("Alg.Alias.Cipher", c13, "GCM");
            c2701a0.c("Alg.Alias.Cipher", c14, "GCM");
            c2701a0.c("Alg.Alias.Cipher", c15, "GCM");
            c2701a0.d("KeyGenerator.AES", str.concat("$KeyGen"));
            c2701a0.d("KeyGenerator.2.16.840.1.101.3.4.2", str.concat("$KeyGen128"));
            c2701a0.d("KeyGenerator.2.16.840.1.101.3.4.22", str.concat("$KeyGen192"));
            c2701a0.d("KeyGenerator.2.16.840.1.101.3.4.42", str.concat("$KeyGen256"));
            c2701a0.c("KeyGenerator", c19, str.concat("$KeyGen128"));
            c2701a0.c("KeyGenerator", c10, str.concat("$KeyGen128"));
            c2701a0.c("KeyGenerator", c22, str.concat("$KeyGen128"));
            c2701a0.c("KeyGenerator", c25, str.concat("$KeyGen128"));
            c2701a0.c("KeyGenerator", c20, str.concat("$KeyGen192"));
            c2701a0.c("KeyGenerator", c11, str.concat("$KeyGen192"));
            c2701a0.c("KeyGenerator", c23, str.concat("$KeyGen192"));
            c2701a0.c("KeyGenerator", c26, str.concat("$KeyGen192"));
            c2701a0.c("KeyGenerator", c21, str.concat("$KeyGen256"));
            c2701a0.c("KeyGenerator", c12, str.concat("$KeyGen256"));
            c2701a0.c("KeyGenerator", c24, str.concat("$KeyGen256"));
            c2701a0.c("KeyGenerator", c27, str.concat("$KeyGen256"));
            c2701a0.d("KeyGenerator.AESWRAP", str.concat("$KeyGen"));
            c2701a0.c("KeyGenerator", c28, str.concat("$KeyGen128"));
            c2701a0.c("KeyGenerator", c29, str.concat("$KeyGen192"));
            c2701a0.c("KeyGenerator", c30, str.concat("$KeyGen256"));
            c2701a0.c("KeyGenerator", c13, str.concat("$KeyGen128"));
            c2701a0.c("KeyGenerator", c14, str.concat("$KeyGen192"));
            c2701a0.c("KeyGenerator", c15, str.concat("$KeyGen256"));
            c2701a0.c("KeyGenerator", c16, str.concat("$KeyGen128"));
            c2701a0.c("KeyGenerator", c17, str.concat("$KeyGen192"));
            c2701a0.c("KeyGenerator", c18, str.concat("$KeyGen256"));
            c2701a0.d("KeyGenerator.AESWRAPPAD", str.concat("$KeyGen"));
            c2701a0.c("KeyGenerator", c31, str.concat("$KeyGen128"));
            c2701a0.c("KeyGenerator", c32, str.concat("$KeyGen192"));
            c2701a0.c("KeyGenerator", c33, str.concat("$KeyGen256"));
            c2701a0.d("Mac.AESCMAC", str.concat("$AESCMAC"));
            c2701a0.d("Mac.AESCCMMAC", str.concat("$AESCCMMAC"));
            c2701a0.d("Alg.Alias.Mac." + c16.f27645a, "AESCCMMAC");
            c2701a0.d("Alg.Alias.Mac." + c17.f27645a, "AESCCMMAC");
            c2701a0.d("Alg.Alias.Mac." + c18.f27645a, "AESCCMMAC");
            C4 c34 = L1.f27835a;
            c2701a0.c("Alg.Alias.Cipher", c34, "PBEWITHSHAAND128BITAES-CBC-BC");
            C4 c35 = L1.f27836b;
            c2701a0.c("Alg.Alias.Cipher", c35, "PBEWITHSHAAND192BITAES-CBC-BC");
            C4 c36 = L1.f27837c;
            c2701a0.c("Alg.Alias.Cipher", c36, "PBEWITHSHAAND256BITAES-CBC-BC");
            C4 c37 = L1.f27838d;
            c2701a0.c("Alg.Alias.Cipher", c37, "PBEWITHSHA256AND128BITAES-CBC-BC");
            C4 c38 = L1.f27839e;
            c2701a0.c("Alg.Alias.Cipher", c38, "PBEWITHSHA256AND192BITAES-CBC-BC");
            C4 c39 = L1.f27840f;
            c2701a0.c("Alg.Alias.Cipher", c39, "PBEWITHSHA256AND256BITAES-CBC-BC");
            c2701a0.d("Cipher.PBEWITHSHAAND128BITAES-CBC-BC", str.concat("$PBEWithSHA1AESCBC128"));
            c2701a0.d("Cipher.PBEWITHSHAAND192BITAES-CBC-BC", str.concat("$PBEWithSHA1AESCBC192"));
            c2701a0.d("Cipher.PBEWITHSHAAND256BITAES-CBC-BC", str.concat("$PBEWithSHA1AESCBC256"));
            c2701a0.d("Cipher.PBEWITHSHA256AND128BITAES-CBC-BC", str.concat("$PBEWithSHA256AESCBC128"));
            c2701a0.d("Cipher.PBEWITHSHA256AND192BITAES-CBC-BC", str.concat("$PBEWithSHA256AESCBC192"));
            c2701a0.d("Cipher.PBEWITHSHA256AND256BITAES-CBC-BC", str.concat("$PBEWithSHA256AESCBC256"));
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHA1AND128BITAES-CBC-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHA1AND192BITAES-CBC-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHA1AND256BITAES-CBC-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHA-1AND128BITAES-CBC-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHA-1AND192BITAES-CBC-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHA-1AND256BITAES-CBC-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHAAND128BITAES-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHAAND192BITAES-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHAAND256BITAES-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHA1AND128BITAES-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHA1AND192BITAES-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHA1AND256BITAES-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHA-1AND128BITAES-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHA-1AND192BITAES-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHA-1AND256BITAES-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHA-256AND128BITAES-CBC-BC", "PBEWITHSHA256AND128BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHA-256AND192BITAES-CBC-BC", "PBEWITHSHA256AND192BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHA-256AND256BITAES-CBC-BC", "PBEWITHSHA256AND256BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHA256AND128BITAES-BC", "PBEWITHSHA256AND128BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHA256AND192BITAES-BC", "PBEWITHSHA256AND192BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHA256AND256BITAES-BC", "PBEWITHSHA256AND256BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHA-256AND128BITAES-BC", "PBEWITHSHA256AND128BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHA-256AND192BITAES-BC", "PBEWITHSHA256AND192BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.Cipher.PBEWITHSHA-256AND256BITAES-BC", "PBEWITHSHA256AND256BITAES-CBC-BC");
            c2701a0.d("Cipher.PBEWITHMD5AND128BITAES-CBC-OPENSSL", str.concat("$PBEWithAESCBC"));
            c2701a0.d("Cipher.PBEWITHMD5AND192BITAES-CBC-OPENSSL", str.concat("$PBEWithAESCBC"));
            c2701a0.d("Cipher.PBEWITHMD5AND256BITAES-CBC-OPENSSL", str.concat("$PBEWithAESCBC"));
            c2701a0.d("SecretKeyFactory.AES", str.concat("$KeyFactory"));
            c2701a0.c("SecretKeyFactory", InterfaceC2834w2.f28474m, str.concat("$KeyFactory"));
            c2701a0.d("SecretKeyFactory.PBEWITHMD5AND128BITAES-CBC-OPENSSL", str.concat("$PBEWithMD5And128BitAESCBCOpenSSL"));
            c2701a0.d("SecretKeyFactory.PBEWITHMD5AND192BITAES-CBC-OPENSSL", str.concat("$PBEWithMD5And192BitAESCBCOpenSSL"));
            c2701a0.d("SecretKeyFactory.PBEWITHMD5AND256BITAES-CBC-OPENSSL", str.concat("$PBEWithMD5And256BitAESCBCOpenSSL"));
            c2701a0.d("SecretKeyFactory.PBEWITHSHAAND128BITAES-CBC-BC", str.concat("$PBEWithSHAAnd128BitAESBC"));
            c2701a0.d("SecretKeyFactory.PBEWITHSHAAND192BITAES-CBC-BC", str.concat("$PBEWithSHAAnd192BitAESBC"));
            c2701a0.d("SecretKeyFactory.PBEWITHSHAAND256BITAES-CBC-BC", str.concat("$PBEWithSHAAnd256BitAESBC"));
            c2701a0.d("SecretKeyFactory.PBEWITHSHA256AND128BITAES-CBC-BC", str.concat("$PBEWithSHA256And128BitAESBC"));
            c2701a0.d("SecretKeyFactory.PBEWITHSHA256AND192BITAES-CBC-BC", str.concat("$PBEWithSHA256And192BitAESBC"));
            c2701a0.d("SecretKeyFactory.PBEWITHSHA256AND256BITAES-CBC-BC", str.concat("$PBEWithSHA256And256BitAESBC"));
            c2701a0.d("Alg.Alias.SecretKeyFactory.PBEWITHSHA1AND128BITAES-CBC-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.SecretKeyFactory.PBEWITHSHA1AND192BITAES-CBC-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.SecretKeyFactory.PBEWITHSHA1AND256BITAES-CBC-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.SecretKeyFactory.PBEWITHSHA-1AND128BITAES-CBC-BC", "PBEWITHSHAAND128BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.SecretKeyFactory.PBEWITHSHA-1AND192BITAES-CBC-BC", "PBEWITHSHAAND192BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.SecretKeyFactory.PBEWITHSHA-1AND256BITAES-CBC-BC", "PBEWITHSHAAND256BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND128BITAES-CBC-BC", "PBEWITHSHA256AND128BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND192BITAES-CBC-BC", "PBEWITHSHA256AND192BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND256BITAES-CBC-BC", "PBEWITHSHA256AND256BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND128BITAES-BC", "PBEWITHSHA256AND128BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND192BITAES-BC", "PBEWITHSHA256AND192BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.SecretKeyFactory.PBEWITHSHA-256AND256BITAES-BC", "PBEWITHSHA256AND256BITAES-CBC-BC");
            c2701a0.c("Alg.Alias.SecretKeyFactory", c34, "PBEWITHSHAAND128BITAES-CBC-BC");
            c2701a0.c("Alg.Alias.SecretKeyFactory", c35, "PBEWITHSHAAND192BITAES-CBC-BC");
            c2701a0.c("Alg.Alias.SecretKeyFactory", c36, "PBEWITHSHAAND256BITAES-CBC-BC");
            c2701a0.c("Alg.Alias.SecretKeyFactory", c37, "PBEWITHSHA256AND128BITAES-CBC-BC");
            c2701a0.c("Alg.Alias.SecretKeyFactory", c38, "PBEWITHSHA256AND192BITAES-CBC-BC");
            c2701a0.c("Alg.Alias.SecretKeyFactory", c39, "PBEWITHSHA256AND256BITAES-CBC-BC");
            c2701a0.d("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND128BITAES-CBC-BC", "PKCS12PBE");
            c2701a0.d("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND192BITAES-CBC-BC", "PKCS12PBE");
            c2701a0.d("Alg.Alias.AlgorithmParameters.PBEWITHSHAAND256BITAES-CBC-BC", "PKCS12PBE");
            c2701a0.d("Alg.Alias.AlgorithmParameters.PBEWITHSHA256AND128BITAES-CBC-BC", "PKCS12PBE");
            c2701a0.d("Alg.Alias.AlgorithmParameters.PBEWITHSHA256AND192BITAES-CBC-BC", "PKCS12PBE");
            c2701a0.d("Alg.Alias.AlgorithmParameters.PBEWITHSHA256AND256BITAES-CBC-BC", "PKCS12PBE");
            c2701a0.d("Alg.Alias.AlgorithmParameters.PBEWITHSHA1AND128BITAES-CBC-BC", "PKCS12PBE");
            c2701a0.d("Alg.Alias.AlgorithmParameters.PBEWITHSHA1AND192BITAES-CBC-BC", "PKCS12PBE");
            c2701a0.d("Alg.Alias.AlgorithmParameters.PBEWITHSHA1AND256BITAES-CBC-BC", "PKCS12PBE");
            c2701a0.d("Alg.Alias.AlgorithmParameters.PBEWITHSHA-1AND128BITAES-CBC-BC", "PKCS12PBE");
            c2701a0.d("Alg.Alias.AlgorithmParameters.PBEWITHSHA-1AND192BITAES-CBC-BC", "PKCS12PBE");
            c2701a0.d("Alg.Alias.AlgorithmParameters.PBEWITHSHA-1AND256BITAES-CBC-BC", "PKCS12PBE");
            c2701a0.d("Alg.Alias.AlgorithmParameters.PBEWITHSHA-256AND128BITAES-CBC-BC", "PKCS12PBE");
            c2701a0.d("Alg.Alias.AlgorithmParameters.PBEWITHSHA-256AND192BITAES-CBC-BC", "PKCS12PBE");
            c2701a0.d("Alg.Alias.AlgorithmParameters.PBEWITHSHA-256AND256BITAES-CBC-BC", "PKCS12PBE");
            c2701a0.d("Alg.Alias.AlgorithmParameters." + c34.f27645a, "PKCS12PBE");
            c2701a0.d("Alg.Alias.AlgorithmParameters." + c35.f27645a, "PKCS12PBE");
            c2701a0.d("Alg.Alias.AlgorithmParameters." + c36.f27645a, "PKCS12PBE");
            c2701a0.d("Alg.Alias.AlgorithmParameters." + c37.f27645a, "PKCS12PBE");
            c2701a0.d("Alg.Alias.AlgorithmParameters." + c38.f27645a, "PKCS12PBE");
            c2701a0.d("Alg.Alias.AlgorithmParameters." + c39.f27645a, "PKCS12PBE");
            String strConcat = str.concat("$AESGMAC");
            String strConcat2 = str.concat("$KeyGen128");
            c2701a0.d("Mac.AES-GMAC", strConcat);
            c2701a0.d("Alg.Alias.Mac.AESGMAC", "AES-GMAC");
            c2701a0.d("KeyGenerator.AES-GMAC", strConcat2);
            c2701a0.d("Alg.Alias.KeyGenerator.AESGMAC", "AES-GMAC");
            String strConcat3 = str.concat("$Poly1305");
            String strConcat4 = str.concat("$Poly1305KeyGen");
            c2701a0.d("Mac.POLY1305-AES", strConcat3);
            c2701a0.d("Alg.Alias.Mac.POLY1305AES", "POLY1305-AES");
            c2701a0.d("KeyGenerator.POLY1305-AES", strConcat4);
            c2701a0.d("Alg.Alias.KeyGenerator.POLY1305AES", "POLY1305-AES");
        }
    }

    static {
        HashMap map = new HashMap();
        generalAesAttributes = map;
        map.put("SupportedKeyClasses", "javax.crypto.SecretKey");
        map.put("SupportedKeyFormats", "RAW");
    }

    private AES() {
    }
}
