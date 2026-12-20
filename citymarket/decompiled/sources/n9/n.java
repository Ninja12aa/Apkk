package n9;

import java.io.Serializable;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public abstract class n implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public static final a f31755a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public static final class b implements Serializable {

        /* renamed from: a, reason: collision with root package name */
        public final Throwable f31756a;

        public b(Throwable th) {
            aa.k.f(th, "exception");
            this.f31756a = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof b) && aa.k.a(this.f31756a, ((b) obj).f31756a);
        }

        public int hashCode() {
            return this.f31756a.hashCode();
        }

        public String toString() {
            return "Failure(" + this.f31756a + PolyshapeWriter.KEY_ARG_END;
        }
    }

    public static Object a(Object obj) {
        return obj;
    }

    public static final Throwable b(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).f31756a;
        }
        return null;
    }

    public static final boolean c(Object obj) {
        return obj instanceof b;
    }

    public static final boolean d(Object obj) {
        return !(obj instanceof b);
    }
}
