package p107gc;

import android.support.v4.media.session.c;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: gc.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2701a0 extends Provider implements InterfaceC2745h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f28117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f28118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f28119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f28120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f28121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f28122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f28123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f28124h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f28125i;

    /* JADX INFO: renamed from: gc.a0$a */
    public class a implements PrivilegedAction {
        public a() {
        }

        @Override // java.security.PrivilegedAction
        public final Object run() {
            String[] strArr = C2701a0.f28123g;
            C2701a0 c2701a0 = C2701a0.this;
            c2701a0.h("org.spongycastle.jcajce.provider.digest.", strArr);
            c2701a0.h("org.spongycastle.jcajce.provider.symmetric.", C2701a0.f28118b);
            c2701a0.h("org.spongycastle.jcajce.provider.symmetric.", C2701a0.f28119c);
            c2701a0.h("org.spongycastle.jcajce.provider.symmetric.", C2701a0.f28120d);
            c2701a0.h("org.spongycastle.jcajce.provider.asymmetric.", C2701a0.f28121e);
            c2701a0.h("org.spongycastle.jcajce.provider.asymmetric.", C2701a0.f28122f);
            c2701a0.h("org.spongycastle.jcajce.provider.keystore.", C2701a0.f28124h);
            c2701a0.h("org.spongycastle.jcajce.provider.drbg.", C2701a0.f28125i);
            c2701a0.a(m5.f28348d, new C2724e());
            c2701a0.a(m5.f28349e, new C2715c2());
            c2701a0.a(m5.f28350f, new X1());
            c2701a0.a(m5.f28351g, new C2769l2());
            c2701a0.a(m5.f28346b, new C2714c1());
            c2701a0.a(m5.f28347c, new C2808s0());
            c2701a0.a(m5.f28345a, new R2());
            c2701a0.put("X509Store.CERTIFICATE/COLLECTION", "org.spongycastle.jce.provider.X509StoreCertCollection");
            c2701a0.put("X509Store.ATTRIBUTECERTIFICATE/COLLECTION", "org.spongycastle.jce.provider.X509StoreAttrCertCollection");
            c2701a0.put("X509Store.CRL/COLLECTION", "org.spongycastle.jce.provider.X509StoreCRLCollection");
            c2701a0.put("X509Store.CERTIFICATEPAIR/COLLECTION", "org.spongycastle.jce.provider.X509StoreCertPairCollection");
            c2701a0.put("X509Store.CERTIFICATE/LDAP", "org.spongycastle.jce.provider.X509StoreLDAPCerts");
            c2701a0.put("X509Store.CRL/LDAP", "org.spongycastle.jce.provider.X509StoreLDAPCRLs");
            c2701a0.put("X509Store.ATTRIBUTECERTIFICATE/LDAP", "org.spongycastle.jce.provider.X509StoreLDAPAttrCerts");
            c2701a0.put("X509Store.CERTIFICATEPAIR/LDAP", "org.spongycastle.jce.provider.X509StoreLDAPCertPairs");
            c2701a0.put("X509StreamParser.CERTIFICATE", "org.spongycastle.jce.provider.X509CertParser");
            c2701a0.put("X509StreamParser.ATTRIBUTECERTIFICATE", "org.spongycastle.jce.provider.X509AttrCertParser");
            c2701a0.put("X509StreamParser.CRL", "org.spongycastle.jce.provider.X509CRLParser");
            c2701a0.put("X509StreamParser.CERTIFICATEPAIR", "org.spongycastle.jce.provider.X509CertPairParser");
            c2701a0.put("Cipher.BROKENPBEWITHMD5ANDDES", "org.spongycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithMD5AndDES");
            c2701a0.put("Cipher.BROKENPBEWITHSHA1ANDDES", "org.spongycastle.jce.provider.BrokenJCEBlockCipher$BrokePBEWithSHA1AndDES");
            c2701a0.put("Cipher.OLDPBEWITHSHAANDTWOFISH-CBC", "org.spongycastle.jce.provider.BrokenJCEBlockCipher$OldPBEWithSHAAndTwofish");
            c2701a0.put("CertPathValidator.RFC3281", "org.spongycastle.jce.provider.PKIXAttrCertPathValidatorSpi");
            c2701a0.put("CertPathBuilder.RFC3281", "org.spongycastle.jce.provider.PKIXAttrCertPathBuilderSpi");
            c2701a0.put("CertPathValidator.RFC3280", "org.spongycastle.jce.provider.PKIXCertPathValidatorSpi");
            c2701a0.put("CertPathBuilder.RFC3280", "org.spongycastle.jce.provider.PKIXCertPathBuilderSpi");
            c2701a0.put("CertPathValidator.PKIX", "org.spongycastle.jce.provider.PKIXCertPathValidatorSpi");
            c2701a0.put("CertPathBuilder.PKIX", "org.spongycastle.jce.provider.PKIXCertPathBuilderSpi");
            c2701a0.put("CertStore.Collection", "org.spongycastle.jce.provider.CertStoreCollectionSpi");
            c2701a0.put("CertStore.LDAP", "org.spongycastle.jce.provider.X509LDAPCertStoreSpi");
            c2701a0.put("CertStore.Multi", "org.spongycastle.jce.provider.MultiCertStoreSpi");
            c2701a0.put("Alg.Alias.CertStore.X509LDAP", "LDAP");
            return null;
        }
    }

    static {
        new C2737g0();
        f28117a = new HashMap();
        f28118b = new String[0];
        f28119c = new String[0];
        f28120d = new String[]{"AES"};
        f28121e = new String[]{"X509"};
        f28122f = new String[]{"EC", "RSA"};
        f28123g = new String[]{"SHA256"};
        f28124h = new String[0];
        f28125i = new String[0];
    }

    public C2701a0() {
        super("SC", 1.58d, "BouncyCastle Security Provider v1.58");
        AccessController.doPrivileged(new a());
    }

    public final void a(C4 c10, C0 c11) {
        HashMap map = f28117a;
        synchronized (map) {
            map.put(c10, c11);
        }
    }

    public final void c(String str, C4 c10, String str2) {
        d(str + "." + c10, str2);
        d(str + ".OID." + c10, str2);
    }

    public final void d(String str, String str2) {
        if (containsKey(str)) {
            throw new IllegalStateException(c.k("duplicate provider key (", str, ") found"));
        }
        put(str, str2);
    }

    public final void g(String str, Map<String, String> map) {
        for (String str2 : map.keySet()) {
            String strL = Dc.a.l(str, " ", str2);
            if (containsKey(strL)) {
                throw new IllegalStateException(c.k("duplicate provider attribute key (", strL, ") found"));
            }
            put(strL, map.get(str2));
        }
    }

    public final void h(String str, String[] strArr) {
        for (int i10 = 0; i10 != strArr.length; i10++) {
            StringBuilder sbN = c.n(str);
            sbN.append(strArr[i10]);
            sbN.append("$Mappings");
            Class clsA = C2851z1.a(C2701a0.class, sbN.toString());
            if (clsA != null) {
                try {
                    ((AbstractC2731f0) clsA.newInstance()).configure(this);
                } catch (Exception e10) {
                    throw new InternalError("cannot create instance of " + str + strArr[i10] + "$Mappings : " + e10);
                }
            }
        }
    }
}
