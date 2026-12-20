package p150j7;

import com.google.crypto.tink.config.internal.TinkFipsUtil;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import p150j7.j;

/* JADX INFO: compiled from: EngineFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class i<T_WRAPPER extends j<JcePrimitiveT>, JcePrimitiveT> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i<j.a, Cipher> f30617b = new i<>(new j.a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i<j.e, Mac> f30618c = new i<>(new j.e());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i<j.c, KeyFactory> f30619d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<JcePrimitiveT> f30620a;

    /* JADX INFO: compiled from: EngineFactory.java */
    public static class a<JcePrimitiveT> implements d<JcePrimitiveT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j<JcePrimitiveT> f30621a;

        private a(j<JcePrimitiveT> jVar) {
            this.f30621a = jVar;
        }

        public /* synthetic */ a(j jVar, int i10) {
            this(jVar);
        }

        @Override // j7.i.d
        public final JcePrimitiveT a(String str) {
            String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL"};
            i<j.a, Cipher> iVar = i.f30617b;
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < 2; i10++) {
                Provider provider = Security.getProvider(strArr[i10]);
                if (provider != null) {
                    arrayList.add(provider);
                }
            }
            Iterator it = arrayList.iterator();
            Exception exc = null;
            while (true) {
                boolean zHasNext = it.hasNext();
                j<JcePrimitiveT> jVar = this.f30621a;
                if (!zHasNext) {
                    return jVar.a(str, null);
                }
                try {
                    return jVar.a(str, (Provider) it.next());
                } catch (Exception e10) {
                    if (exc == null) {
                        exc = e10;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: EngineFactory.java */
    public static class b<JcePrimitiveT> implements d<JcePrimitiveT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j<JcePrimitiveT> f30622a;

        private b(j<JcePrimitiveT> jVar) {
            this.f30622a = jVar;
        }

        public /* synthetic */ b(j jVar, int i10) {
            this(jVar);
        }

        @Override // j7.i.d
        public final JcePrimitiveT a(String str) {
            return this.f30622a.a(str, null);
        }
    }

    /* JADX INFO: compiled from: EngineFactory.java */
    public static class c<JcePrimitiveT> implements d<JcePrimitiveT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j<JcePrimitiveT> f30623a;

        private c(j<JcePrimitiveT> jVar) {
            this.f30623a = jVar;
        }

        public /* synthetic */ c(j jVar, int i10) {
            this(jVar);
        }

        @Override // j7.i.d
        public final JcePrimitiveT a(String str) throws GeneralSecurityException {
            String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};
            i<j.a, Cipher> iVar = i.f30617b;
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < 3; i10++) {
                Provider provider = Security.getProvider(strArr[i10]);
                if (provider != null) {
                    arrayList.add(provider);
                }
            }
            Iterator it = arrayList.iterator();
            Exception exc = null;
            while (it.hasNext()) {
                try {
                    return this.f30623a.a(str, (Provider) it.next());
                } catch (Exception e10) {
                    if (exc == null) {
                        exc = e10;
                    }
                }
            }
            throw new GeneralSecurityException("No good Provider found.", exc);
        }
    }

    /* JADX INFO: compiled from: EngineFactory.java */
    public interface d<JcePrimitiveT> {
        JcePrimitiveT a(String str);
    }

    static {
        new i(new j.g());
        new i(new j.f());
        new i(new j.b());
        new i(new j.d());
        f30619d = new i<>(new j.c());
    }

    public i(T_WRAPPER t_wrapper) {
        int i10 = 0;
        if (TinkFipsUtil.f21137b.get()) {
            this.f30620a = new c(t_wrapper, i10);
        } else if ("The Android Project".equals(System.getProperty("java.vendor"))) {
            this.f30620a = new a(t_wrapper, i10);
        } else {
            this.f30620a = new b(t_wrapper, i10);
        }
    }
}
