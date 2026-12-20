package bd;

import cd.e;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.util.HashMap;
import java.util.Map;
import nc.n;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import sd.c;
import ud.f;
import ud.g;

/* loaded from: classes3.dex */
public final class a extends Provider {

    /* renamed from: a, reason: collision with root package name */
    private static String f5320a = "BouncyCastle Security Provider v1.65";

    /* renamed from: b, reason: collision with root package name */
    public static final yc.a f5321b = new b();

    /* renamed from: c, reason: collision with root package name */
    private static final Map f5322c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private static final String[] f5323d = {"PBEPBKDF1", "PBEPBKDF2", "PBEPKCS12", "TLSKDF", "SCRYPT"};

    /* renamed from: e, reason: collision with root package name */
    private static final String[] f5324e = {"SipHash", "SipHash128", "Poly1305"};

    /* renamed from: f, reason: collision with root package name */
    private static final String[] f5325f = {"AES", "ARC4", "ARIA", "Blowfish", "Camellia", "CAST5", "CAST6", "ChaCha", "DES", "DESede", "GOST28147", "Grainv1", "Grain128", "HC128", "HC256", "IDEA", "Noekeon", "RC2", "RC5", "RC6", "Rijndael", "Salsa20", "SEED", "Serpent", "Shacal2", "Skipjack", "SM4", "TEA", "Twofish", "Threefish", "VMPC", "VMPCKSA3", "XTEA", "XSalsa20", "OpenSSLPBKDF", "DSTU7624", "GOST3412_2015", "Zuc"};

    /* renamed from: g, reason: collision with root package name */
    private static final String[] f5326g = {"X509", "IES"};

    /* renamed from: h, reason: collision with root package name */
    private static final String[] f5327h = {"DSA", "DH", "EC", "RSA", "GOST", "ECGOST", "ElGamal", "DSTU4145", "GM", "EdEC"};

    /* renamed from: i, reason: collision with root package name */
    private static final String[] f5328i = {"GOST3411", "Keccak", MessageDigestAlgorithms.MD2, "MD4", MessageDigestAlgorithms.MD5, "SHA1", "RIPEMD128", "RIPEMD160", "RIPEMD256", "RIPEMD320", "SHA224", "SHA256", "SHA384", "SHA512", "SHA3", "Skein", "SM3", "Tiger", "Whirlpool", "Blake2b", "Blake2s", "DSTU7564", "Haraka"};

    /* renamed from: j, reason: collision with root package name */
    private static final String[] f5329j = {"BC", "BCFKS", "PKCS12"};

    /* renamed from: k, reason: collision with root package name */
    private static final String[] f5330k = {"DRBG"};

    /* renamed from: bd.a$a, reason: collision with other inner class name */
    class C0098a implements PrivilegedAction {
        C0098a() {
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            a.this.e();
            return null;
        }
    }

    public a() {
        super("BC", 1.65d, f5320a);
        AccessController.doPrivileged(new C0098a());
    }

    private void c(String str, String[] strArr) {
        for (int i10 = 0; i10 != strArr.length; i10++) {
            Class a10 = zc.a.a(a.class, str + strArr[i10] + "$Mappings");
            if (a10 != null) {
                try {
                    android.support.v4.media.session.b.a(a10.newInstance());
                    throw null;
                } catch (Exception e10) {
                    throw new InternalError("cannot create instance of " + str + strArr[i10] + "$Mappings : " + e10);
                }
            }
        }
    }

    private void d() {
        b(e.f5978r, new c());
        b(e.f5982v, new pd.c());
        b(e.f5983w, new f());
        b(pc.a.f32836a, new f());
        b(e.F, new g());
        b(pc.a.f32837b, new g());
        b(e.f5973m, new od.f());
        b(e.f5974n, new od.e());
        b(e.f5961a, new rd.c());
        b(e.X, new qd.c());
        b(e.Y, new qd.c());
        b(sc.a.F0, new nd.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        c("org.bouncycastle.jcajce.provider.digest.", f5328i);
        c("org.bouncycastle.jcajce.provider.symmetric.", f5323d);
        c("org.bouncycastle.jcajce.provider.symmetric.", f5324e);
        c("org.bouncycastle.jcajce.provider.symmetric.", f5325f);
        c("org.bouncycastle.jcajce.provider.asymmetric.", f5326g);
        c("org.bouncycastle.jcajce.provider.asymmetric.", f5327h);
        c("org.bouncycastle.jcajce.provider.keystore.", f5329j);
        c("org.bouncycastle.jcajce.provider.drbg.", f5330k);
        d();
        put("X509Store.CERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertCollection");
        put("X509Store.ATTRIBUTECERTIFICATE/COLLECTION", "org.bouncycastle.jce.provider.X509StoreAttrCertCollection");
        put("X509Store.CRL/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCRLCollection");
        put("X509Store.CERTIFICATEPAIR/COLLECTION", "org.bouncycastle.jce.provider.X509StoreCertPairCollection");
        put("X509Store.CERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCerts");
        put("X509Store.CRL/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCRLs");
        put("X509Store.ATTRIBUTECERTIFICATE/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPAttrCerts");
        put("X509Store.CERTIFICATEPAIR/LDAP", "org.bouncycastle.jce.provider.X509StoreLDAPCertPairs");
        put("X509StreamParser.CERTIFICATE", "org.bouncycastle.jce.provider.X509CertParser");
        put("X509StreamParser.ATTRIBUTECERTIFICATE", "org.bouncycastle.jce.provider.X509AttrCertParser");
        put("X509StreamParser.CRL", "org.bouncycastle.jce.provider.X509CRLParser");
        put("X509StreamParser.CERTIFICATEPAIR", "org.bouncycastle.jce.provider.X509CertPairParser");
        put("Cipher.BROKENPBEWITHMD5ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithMD5AndDES");
        put("Cipher.BROKENPBEWITHSHA1ANDDES", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithSHA1AndDES");
        put("Cipher.OLDPBEWITHSHAANDTWOFISH-CBC", "org.bouncycastle.jce.provider.BrokenJCEBlockCipher$OldPBEWithSHAAndTwofish");
        put("CertPathValidator.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathValidatorSpi");
        put("CertPathBuilder.RFC3281", "org.bouncycastle.jce.provider.PKIXAttrCertPathBuilderSpi");
        put("CertPathValidator.RFC3280", "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi");
        put("CertPathBuilder.RFC3280", "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi");
        put("CertPathValidator.PKIX", "org.bouncycastle.jce.provider.PKIXCertPathValidatorSpi");
        put("CertPathBuilder.PKIX", "org.bouncycastle.jce.provider.PKIXCertPathBuilderSpi");
        put("CertStore.Collection", "org.bouncycastle.jce.provider.CertStoreCollectionSpi");
        put("CertStore.LDAP", "org.bouncycastle.jce.provider.X509LDAPCertStoreSpi");
        put("CertStore.Multi", "org.bouncycastle.jce.provider.MultiCertStoreSpi");
        put("Alg.Alias.CertStore.X509LDAP", "LDAP");
    }

    public void b(n nVar, ad.a aVar) {
        Map map = f5322c;
        synchronized (map) {
            map.put(nVar, aVar);
        }
    }
}
