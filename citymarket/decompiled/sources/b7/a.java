package b7;

import aa.g;
import aa.k;
import android.content.Context;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final b f5258a = new b(null);

    /* renamed from: b7.a$a, reason: collision with other inner class name */
    public static final class C0095a {

        /* renamed from: a, reason: collision with root package name */
        private final Context f5259a;

        public C0095a(Context context) {
            k.f(context, "mContext");
            this.f5259a = context;
        }

        public final a a() {
            return new b7.b(this.f5259a);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(g gVar) {
            this();
        }

        public final C0095a a(Context context) {
            k.f(context, "context");
            return new C0095a(context);
        }
    }

    public abstract void a();

    public abstract c b();

    public abstract boolean c();

    public abstract void d(d dVar);
}
