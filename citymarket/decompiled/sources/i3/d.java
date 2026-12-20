package i3;

import aa.k;
import n9.l;

/* loaded from: classes.dex */
final class d implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    private final int f29235a;

    /* renamed from: b, reason: collision with root package name */
    private final a f29236b;

    /* renamed from: c, reason: collision with root package name */
    private final float f29237c;

    /* renamed from: d, reason: collision with root package name */
    private final float f29238d;

    public enum a {
        Exact,
        Lower,
        Higher,
        Unknown;

        public final boolean b() {
            return this == Lower || this == Higher;
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29244a;

        static {
            int[] iArr = new int[a.values().length];
            iArr[a.Exact.ordinal()] = 1;
            iArr[a.Lower.ordinal()] = 2;
            iArr[a.Higher.ordinal()] = 3;
            iArr[a.Unknown.ordinal()] = 4;
            f29244a = iArr;
        }
    }

    public d(c cVar, float f10) {
        a aVar;
        k.f(cVar, "imageFile");
        this.f29235a = cVar.c().N0();
        float a10 = cVar.a();
        this.f29237c = a10;
        this.f29238d = Math.abs(a10 - f10);
        if (!Float.isNaN(a10)) {
            if (a10 == f10) {
                aVar = a.Exact;
            } else if (a10 < f10) {
                aVar = a.Lower;
            } else if (a10 > f10) {
                aVar = a.Higher;
            }
            this.f29236b = aVar;
        }
        aVar = a.Unknown;
        this.f29236b = aVar;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(d dVar) {
        int ordinal;
        k.f(dVar, "other");
        int i10 = this.f29235a - dVar.f29235a;
        if (i10 != 0) {
            return i10;
        }
        if ((!this.f29236b.b() || !dVar.f29236b.b()) && (ordinal = (-this.f29236b.ordinal()) + dVar.f29236b.ordinal()) != 0) {
            return ordinal;
        }
        int i11 = b.f29244a[this.f29236b.ordinal()];
        if (i11 == 1) {
            return 0;
        }
        if (i11 == 2 || i11 == 3) {
            float f10 = this.f29238d;
            float f11 = dVar.f29238d;
            return f10 == f11 ? this.f29236b.ordinal() - dVar.f29236b.ordinal() : -Float.compare(f10, f11);
        }
        if (i11 == 4) {
            return 0;
        }
        throw new l();
    }
}
