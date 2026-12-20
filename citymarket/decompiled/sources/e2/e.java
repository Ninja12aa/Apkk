package e2;

/* loaded from: classes.dex */
public class e {

    /* renamed from: c, reason: collision with root package name */
    public static final e f26639c = new e(null, null);

    /* renamed from: d, reason: collision with root package name */
    public static final e f26640d = new e(a.none, null);

    /* renamed from: e, reason: collision with root package name */
    public static final e f26641e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f26642f;

    /* renamed from: g, reason: collision with root package name */
    public static final e f26643g;

    /* renamed from: h, reason: collision with root package name */
    public static final e f26644h;

    /* renamed from: i, reason: collision with root package name */
    public static final e f26645i;

    /* renamed from: j, reason: collision with root package name */
    public static final e f26646j;

    /* renamed from: k, reason: collision with root package name */
    public static final e f26647k;

    /* renamed from: a, reason: collision with root package name */
    private a f26648a;

    /* renamed from: b, reason: collision with root package name */
    private b f26649b;

    public enum a {
        none,
        xMinYMin,
        xMidYMin,
        xMaxYMin,
        xMinYMid,
        xMidYMid,
        xMaxYMid,
        xMinYMax,
        xMidYMax,
        xMaxYMax
    }

    public enum b {
        meet,
        slice
    }

    static {
        a aVar = a.xMidYMid;
        b bVar = b.meet;
        f26641e = new e(aVar, bVar);
        a aVar2 = a.xMinYMin;
        f26642f = new e(aVar2, bVar);
        f26643g = new e(a.xMaxYMax, bVar);
        f26644h = new e(a.xMidYMin, bVar);
        f26645i = new e(a.xMidYMax, bVar);
        b bVar2 = b.slice;
        f26646j = new e(aVar, bVar2);
        f26647k = new e(aVar2, bVar2);
    }

    e(a aVar, b bVar) {
        this.f26648a = aVar;
        this.f26649b = bVar;
    }

    public a a() {
        return this.f26648a;
    }

    public b b() {
        return this.f26649b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f26648a == eVar.f26648a && this.f26649b == eVar.f26649b;
    }

    public String toString() {
        return this.f26648a + " " + this.f26649b;
    }
}
