package g5;

import java.io.Serializable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class l implements Serializable {

    /* renamed from: b, reason: collision with root package name */
    public static final a f11908b = new a(null);

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b implements Serializable {

        /* renamed from: b, reason: collision with root package name */
        public final Throwable f11909b;

        public b(Throwable th) {
            s5.h.f(th, "exception");
            this.f11909b = th;
        }

        public boolean equals(Object obj) {
            if ((obj instanceof b) && s5.h.a(this.f11909b, ((b) obj).f11909b)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f11909b.hashCode();
        }

        public String toString() {
            return "Failure(" + this.f11909b + ')';
        }
    }

    public static final Throwable b(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).f11909b;
        }
        return null;
    }

    public static final boolean c(Object obj) {
        return obj instanceof b;
    }

    public static Object a(Object obj) {
        return obj;
    }
}
