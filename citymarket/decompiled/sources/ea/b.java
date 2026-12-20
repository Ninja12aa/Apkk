package ea;

import o9.b0;

/* loaded from: classes3.dex */
public class b implements Iterable, ba.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f27365d = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final int f27366a;

    /* renamed from: b, reason: collision with root package name */
    private final int f27367b;

    /* renamed from: c, reason: collision with root package name */
    private final int f27368c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final b a(int i10, int i11, int i12) {
            return new b(i10, i11, i12);
        }
    }

    public b(int i10, int i11, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i12 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f27366a = i10;
        this.f27367b = u9.c.b(i10, i11, i12);
        this.f27368c = i12;
    }

    public boolean equals(Object obj) {
        if (obj instanceof b) {
            if (!isEmpty() || !((b) obj).isEmpty()) {
                b bVar = (b) obj;
                if (this.f27366a != bVar.f27366a || this.f27367b != bVar.f27367b || this.f27368c != bVar.f27368c) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f27366a * 31) + this.f27367b) * 31) + this.f27368c;
    }

    public boolean isEmpty() {
        if (this.f27368c > 0) {
            if (this.f27366a <= this.f27367b) {
                return false;
            }
        } else if (this.f27366a >= this.f27367b) {
            return false;
        }
        return true;
    }

    public final int o() {
        return this.f27366a;
    }

    public final int q() {
        return this.f27367b;
    }

    public final int s() {
        return this.f27368c;
    }

    @Override // java.lang.Iterable
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public b0 iterator() {
        return new c(this.f27366a, this.f27367b, this.f27368c);
    }

    public String toString() {
        StringBuilder sb2;
        int i10;
        if (this.f27368c > 0) {
            sb2 = new StringBuilder();
            sb2.append(this.f27366a);
            sb2.append("..");
            sb2.append(this.f27367b);
            sb2.append(" step ");
            i10 = this.f27368c;
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f27366a);
            sb2.append(" downTo ");
            sb2.append(this.f27367b);
            sb2.append(" step ");
            i10 = -this.f27368c;
        }
        sb2.append(i10);
        return sb2.toString();
    }
}
