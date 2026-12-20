package ea;

/* loaded from: classes3.dex */
public final class d extends b implements ea.a {

    /* renamed from: e, reason: collision with root package name */
    public static final a f27373e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final d f27374f = new d(1, 0);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final d a() {
            return d.f27374f;
        }
    }

    public d(int i10, int i11) {
        super(i10, i11, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ea.a
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return v(((Number) comparable).intValue());
    }

    @Override // ea.b
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            if (!isEmpty() || !((d) obj).isEmpty()) {
                d dVar = (d) obj;
                if (o() != dVar.o() || q() != dVar.q()) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // ea.b
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (o() * 31) + q();
    }

    @Override // ea.b
    public boolean isEmpty() {
        return o() > q();
    }

    @Override // ea.b
    public String toString() {
        return o() + ".." + q();
    }

    public boolean v(int i10) {
        return o() <= i10 && i10 <= q();
    }

    @Override // ea.a
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public Integer m() {
        return Integer.valueOf(q());
    }

    @Override // ea.a
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public Integer l() {
        return Integer.valueOf(o());
    }
}
