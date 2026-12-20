package n9;

import com.medallia.digital.mobilesdk.j3;

/* loaded from: classes3.dex */
public final class f implements Comparable {

    /* renamed from: e, reason: collision with root package name */
    public static final a f31746e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    public static final f f31747f = g.a();

    /* renamed from: a, reason: collision with root package name */
    private final int f31748a;

    /* renamed from: b, reason: collision with root package name */
    private final int f31749b;

    /* renamed from: c, reason: collision with root package name */
    private final int f31750c;

    /* renamed from: d, reason: collision with root package name */
    private final int f31751d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public f(int i10, int i11, int i12) {
        this.f31748a = i10;
        this.f31749b = i11;
        this.f31750c = i12;
        this.f31751d = b(i10, i11, i12);
    }

    private final int b(int i10, int i11, int i12) {
        if (new ea.d(0, j3.f23711c).v(i10) && new ea.d(0, j3.f23711c).v(i11) && new ea.d(0, j3.f23711c).v(i12)) {
            return (i10 << 16) + (i11 << 8) + i12;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i10 + '.' + i11 + '.' + i12).toString());
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(f fVar) {
        aa.k.f(fVar, "other");
        return this.f31751d - fVar.f31751d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        f fVar = obj instanceof f ? (f) obj : null;
        return fVar != null && this.f31751d == fVar.f31751d;
    }

    public int hashCode() {
        return this.f31751d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f31748a);
        sb2.append('.');
        sb2.append(this.f31749b);
        sb2.append('.');
        sb2.append(this.f31750c);
        return sb2.toString();
    }
}
