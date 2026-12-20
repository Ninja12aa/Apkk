package gb;

import com.google.firebase.messaging.Constants;

/* loaded from: classes3.dex */
public final class n extends h {

    /* renamed from: j, reason: collision with root package name */
    public static final a f28250j = new a(null);

    /* renamed from: h, reason: collision with root package name */
    private final Class f28251h;

    /* renamed from: i, reason: collision with root package name */
    private final Class f28252i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public static /* synthetic */ m b(a aVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = "com.android.org.conscrypt";
            }
            return aVar.a(str);
        }

        public final m a(String str) {
            aa.k.f(str, Constants.FirelogAnalytics.PARAM_PACKAGE_NAME);
            try {
                Class<?> cls = Class.forName(str + ".OpenSSLSocketImpl");
                Class<?> cls2 = Class.forName(str + ".OpenSSLSocketFactoryImpl");
                Class<?> cls3 = Class.forName(str + ".SSLParametersImpl");
                aa.k.e(cls3, "paramsClass");
                return new n(cls, cls2, cls3);
            } catch (Exception e10) {
                fb.m.f27882c.g().k("unable to load android socket classes", 5, e10);
                return null;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Class cls, Class cls2, Class cls3) {
        super(cls);
        aa.k.f(cls, "sslSocketClass");
        aa.k.f(cls2, "sslSocketFactoryClass");
        aa.k.f(cls3, "paramClass");
        this.f28251h = cls2;
        this.f28252i = cls3;
    }
}
