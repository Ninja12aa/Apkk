package v5;

import kotlin.collections.b0;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a implements Iterable, KMappedMarker {

    /* renamed from: g, reason: collision with root package name */
    public static final C0172a f15342g = new C0172a(null);

    /* renamed from: b, reason: collision with root package name */
    private final int f15343b;

    /* renamed from: e, reason: collision with root package name */
    private final int f15344e;

    /* renamed from: f, reason: collision with root package name */
    private final int f15345f;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: v5.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0172a {
        public /* synthetic */ C0172a(s5.f fVar) {
            this();
        }

        public final a a(int i6, int i7, int i8) {
            return new a(i6, i7, i8);
        }

        private C0172a() {
        }
    }

    public a(int i6, int i7, int i8) {
        if (i8 != 0) {
            if (i8 != Integer.MIN_VALUE) {
                this.f15343b = i6;
                this.f15344e = m5.c.b(i6, i7, i8);
                this.f15345f = i8;
                return;
            }
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        throw new IllegalArgumentException("Step must be non-zero.");
    }

    public final int a() {
        return this.f15343b;
    }

    public final int b() {
        return this.f15344e;
    }

    public final int c() {
        return this.f15345f;
    }

    @Override // java.lang.Iterable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public b0 iterator() {
        return new b(this.f15343b, this.f15344e, this.f15345f);
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            if (!isEmpty() || !((a) obj).isEmpty()) {
                a aVar = (a) obj;
                if (this.f15343b == aVar.f15343b && this.f15344e == aVar.f15344e && this.f15345f == aVar.f15345f) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f15343b * 31) + this.f15344e) * 31) + this.f15345f;
    }

    public boolean isEmpty() {
        if (this.f15345f > 0) {
            if (this.f15343b <= this.f15344e) {
                return false;
            }
            return true;
        }
        if (this.f15343b >= this.f15344e) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb;
        int i6;
        if (this.f15345f > 0) {
            sb = new StringBuilder();
            sb.append(this.f15343b);
            sb.append("..");
            sb.append(this.f15344e);
            sb.append(" step ");
            i6 = this.f15345f;
        } else {
            sb = new StringBuilder();
            sb.append(this.f15343b);
            sb.append(" downTo ");
            sb.append(this.f15344e);
            sb.append(" step ");
            i6 = -this.f15345f;
        }
        sb.append(i6);
        return sb.toString();
    }
}
