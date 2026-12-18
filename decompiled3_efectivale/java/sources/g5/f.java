package g5;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class f implements Comparable {

    /* renamed from: h, reason: collision with root package name */
    public static final a f11896h = new a(null);

    /* renamed from: i, reason: collision with root package name */
    public static final f f11897i = g.a();

    /* renamed from: b, reason: collision with root package name */
    private final int f11898b;

    /* renamed from: e, reason: collision with root package name */
    private final int f11899e;

    /* renamed from: f, reason: collision with root package name */
    private final int f11900f;

    /* renamed from: g, reason: collision with root package name */
    private final int f11901g;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        private a() {
        }
    }

    public f(int i6, int i7, int i8) {
        this.f11898b = i6;
        this.f11899e = i7;
        this.f11900f = i8;
        this.f11901g = b(i6, i7, i8);
    }

    private final int b(int i6, int i7, int i8) {
        if (i6 >= 0 && i6 < 256 && i7 >= 0 && i7 < 256 && i8 >= 0 && i8 < 256) {
            return (i6 << 16) + (i7 << 8) + i8;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i6 + '.' + i7 + '.' + i8).toString());
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(f fVar) {
        s5.h.f(fVar, "other");
        return this.f11901g - fVar.f11901g;
    }

    public boolean equals(Object obj) {
        f fVar;
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            fVar = (f) obj;
        } else {
            fVar = null;
        }
        if (fVar != null && this.f11901g == fVar.f11901g) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f11901g;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f11898b);
        sb.append('.');
        sb.append(this.f11899e);
        sb.append('.');
        sb.append(this.f11900f);
        return sb.toString();
    }
}
