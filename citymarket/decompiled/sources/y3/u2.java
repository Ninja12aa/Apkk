package y3;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;

/* loaded from: classes.dex */
public abstract class u2 {

    /* renamed from: b, reason: collision with root package name */
    public static String f36350b;

    /* renamed from: c, reason: collision with root package name */
    public static w2 f36351c;

    /* renamed from: a, reason: collision with root package name */
    public static final b f36349a = new b(null);

    /* renamed from: d, reason: collision with root package name */
    private static final w2 f36352d = new a();

    public static final class a implements w2 {
        a() {
        }

        @Override // y3.w2
        public void a(String str, int i10) {
            aa.k.f(str, ImagesContract.URL);
            if (i10 == 0) {
                u3.g0.f34456a.v(u2.f36349a.c());
            }
            b bVar = u2.f36349a;
            bVar.b().a(bVar.c(), i10);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(aa.g gVar) {
            this();
        }

        public final void a(String str, w2 w2Var) {
            boolean G;
            aa.k.f(str, ImagesContract.URL);
            aa.k.f(w2Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            G = ha.r.G(str, "://", false, 2, null);
            if (!G) {
                str = "http://" + str;
            }
            e(str);
            d(w2Var);
            new Thread(new v2(c(), u2.f36352d), "Background").start();
        }

        public final w2 b() {
            w2 w2Var = u2.f36351c;
            if (w2Var != null) {
                return w2Var;
            }
            aa.k.s("actualListener");
            return null;
        }

        public final String c() {
            String str = u2.f36350b;
            if (str != null) {
                return str;
            }
            aa.k.s("serverUrl");
            return null;
        }

        public final void d(w2 w2Var) {
            aa.k.f(w2Var, "<set-?>");
            u2.f36351c = w2Var;
        }

        public final void e(String str) {
            aa.k.f(str, "<set-?>");
            u2.f36350b = str;
        }
    }

    public static final void b(String str, w2 w2Var) {
        f36349a.a(str, w2Var);
    }
}
