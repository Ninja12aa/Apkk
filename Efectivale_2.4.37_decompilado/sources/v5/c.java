package v5;

import kotlin.ranges.ClosedRange;
import kotlin.ranges.OpenEndRange;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class c extends v5.a implements ClosedRange, OpenEndRange {

    /* renamed from: h, reason: collision with root package name */
    public static final a f15350h = new a(null);

    /* renamed from: i, reason: collision with root package name */
    private static final c f15351i = new c(1, 0);

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        public final c a() {
            return c.f15351i;
        }

        private a() {
        }
    }

    public c(int i6, int i7) {
        super(i6, i7, 1);
    }

    @Override // v5.a
    public boolean equals(Object obj) {
        if (obj instanceof c) {
            if (!isEmpty() || !((c) obj).isEmpty()) {
                c cVar = (c) obj;
                if (a() == cVar.a() && b() == cVar.b()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public Integer f() {
        return Integer.valueOf(b());
    }

    public Integer g() {
        return Integer.valueOf(a());
    }

    @Override // v5.a
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (a() * 31) + b();
    }

    @Override // v5.a
    public boolean isEmpty() {
        if (a() > b()) {
            return true;
        }
        return false;
    }

    @Override // v5.a
    public String toString() {
        return a() + ".." + b();
    }
}
