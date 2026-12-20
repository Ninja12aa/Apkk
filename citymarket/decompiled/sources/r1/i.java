package r1;

/* loaded from: classes.dex */
public class i implements c {

    /* renamed from: a, reason: collision with root package name */
    private final String f33234a;

    /* renamed from: b, reason: collision with root package name */
    private final a f33235b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f33236c;

    public enum a {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static a b(int i10) {
            return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? MERGE : EXCLUDE_INTERSECTIONS : INTERSECT : SUBTRACT : ADD : MERGE;
        }
    }

    public i(String str, a aVar, boolean z10) {
        this.f33234a = str;
        this.f33235b = aVar;
        this.f33236c = z10;
    }

    @Override // r1.c
    public m1.c a(com.airbnb.lottie.o oVar, k1.i iVar, s1.b bVar) {
        if (oVar.z()) {
            return new m1.l(this);
        }
        w1.f.c("Animation contains merge paths but they are disabled.");
        return null;
    }

    public a b() {
        return this.f33235b;
    }

    public String c() {
        return this.f33234a;
    }

    public boolean d() {
        return this.f33236c;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f33235b + '}';
    }
}
