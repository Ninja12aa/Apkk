package md;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.Provider;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class a extends Provider {

    /* renamed from: a, reason: collision with root package name */
    private static String f31439a = "BouncyCastle Post-Quantum Security Provider v1.65";

    /* renamed from: b, reason: collision with root package name */
    public static String f31440b = "BCPQC";

    /* renamed from: c, reason: collision with root package name */
    private static final Map f31441c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private static final String[] f31442d = {"Rainbow", "McEliece", "SPHINCS", "LMS", "NH", "XMSS", "QTESLA"};

    /* renamed from: md.a$a, reason: collision with other inner class name */
    class C0262a implements PrivilegedAction {
        C0262a() {
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            a.this.d();
            return null;
        }
    }

    static class b implements PrivilegedAction {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f31444a;

        b(String str) {
            this.f31444a = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                return Class.forName(this.f31444a);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public a() {
        super(f31440b, 1.65d, f31439a);
        AccessController.doPrivileged(new C0262a());
    }

    private void b(String str, String[] strArr) {
        for (int i10 = 0; i10 != strArr.length; i10++) {
            Class c10 = c(a.class, str + strArr[i10] + "$Mappings");
            if (c10 != null) {
                try {
                    android.support.v4.media.session.b.a(c10.newInstance());
                    throw null;
                } catch (Exception e10) {
                    throw new InternalError("cannot create instance of " + str + strArr[i10] + "$Mappings : " + e10);
                }
            }
        }
    }

    static Class c(Class cls, String str) {
        try {
            ClassLoader classLoader = cls.getClassLoader();
            return classLoader != null ? classLoader.loadClass(str) : (Class) AccessController.doPrivileged(new b(str));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        b("org.bouncycastle.pqc.jcajce.provider.", f31442d);
    }
}
