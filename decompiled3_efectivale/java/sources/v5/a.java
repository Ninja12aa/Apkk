package v5;

import kotlin.collections.b0;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a implements Iterable, KMappedMarker {

    /* renamed from: g, reason: collision with root package name */
    public static final C0172a f15328g = new C0172a(null);

    /* renamed from: b, reason: collision with root package name */
    private final int f15329b;

    /* renamed from: e, reason: collision with root package name */
    private final int f15330e;

    /* renamed from: f, reason: collision with root package name */
    private final int f15331f;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
                this.f15329b = i6;
                this.f15330e = m5.c.b(i6, i7, i8);
                this.f15331f = i8;
                return;
            }
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        throw new IllegalArgumentException("Step must be non-zero.");
    }

    public final int a() {
        return this.f15329b;
    }

    public final int b() {
        return this.f15330e;
    }

    public final int c() {
        return this.f15331f;
    }

    @Override // java.lang.Iterable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public b0 iterator() {
        return new b(this.f15329b, this.f15330e, this.f15331f);
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            if (!isEmpty() || !((a) obj).isEmpty()) {
                a aVar = (a) obj;
                if (this.f15329b == aVar.f15329b && this.f15330e == aVar.f15330e && this.f15331f == aVar.f15331f) {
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
        return (((this.f15329b * 31) + this.f15330e) * 31) + this.f15331f;
    }

    public boolean isEmpty() {
        if (this.f15331f > 0) {
            if (this.f15329b <= this.f15330e) {
                return false;
            }
            return true;
        }
        if (this.f15329b >= this.f15330e) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb;
        int i6;
        if (this.f15331f > 0) {
            sb = new StringBuilder();
            sb.append(this.f15329b);
            sb.append("..");
            sb.append(this.f15330e);
            sb.append(" step ");
            i6 = this.f15331f;
        } else {
            sb = new StringBuilder();
            sb.append(this.f15329b);
            sb.append(" downTo ");
            sb.append(this.f15330e);
            sb.append(" step ");
            i6 = -this.f15331f;
        }
        sb.append(i6);
        return sb.toString();
    }
}
