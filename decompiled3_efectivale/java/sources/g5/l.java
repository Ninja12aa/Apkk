package g5;

import java.io.Serializable;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class l implements Serializable {

    /* renamed from: b, reason: collision with root package name */
    public static final a f11905b = new a(null);

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class b implements Serializable {

        /* renamed from: b, reason: collision with root package name */
        public final Throwable f11906b;

        public b(Throwable th) {
            s5.h.f(th, "exception");
            this.f11906b = th;
        }

        public boolean equals(Object obj) {
            if ((obj instanceof b) && s5.h.a(this.f11906b, ((b) obj).f11906b)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f11906b.hashCode();
        }

        public String toString() {
            return "Failure(" + this.f11906b + ')';
        }
    }

    public static final Throwable b(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).f11906b;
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
