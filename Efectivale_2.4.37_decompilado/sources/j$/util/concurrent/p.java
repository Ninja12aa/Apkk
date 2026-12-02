package j$.util.concurrent;

/* loaded from: classes2.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    public l[] f12414a;

    /* renamed from: b, reason: collision with root package name */
    public l f12415b = null;

    /* renamed from: c, reason: collision with root package name */
    public o f12416c;

    /* renamed from: d, reason: collision with root package name */
    public o f12417d;

    /* renamed from: e, reason: collision with root package name */
    public int f12418e;

    /* renamed from: f, reason: collision with root package name */
    public int f12419f;

    /* renamed from: g, reason: collision with root package name */
    public int f12420g;

    /* renamed from: h, reason: collision with root package name */
    public final int f12421h;

    public p(l[] lVarArr, int i6, int i7, int i8) {
        this.f12414a = lVarArr;
        this.f12421h = i6;
        this.f12418e = i7;
        this.f12419f = i7;
        this.f12420g = i8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final l a() {
        l[] lVarArr;
        int length;
        int i6;
        o oVar;
        o oVar2;
        l lVar = this.f12415b;
        if (lVar != null) {
            lVar = lVar.f12409d;
        }
        while (lVar == null) {
            if (this.f12419f >= this.f12420g || (lVarArr = this.f12414a) == null || (length = lVarArr.length) <= (i6 = this.f12418e) || i6 < 0) {
                this.f12415b = null;
                return null;
            }
            l k6 = ConcurrentHashMap.k(lVarArr, i6);
            if (k6 == null || k6.f12406a >= 0) {
                lVar = k6;
            } else if (k6 instanceof g) {
                this.f12414a = ((g) k6).f12399e;
                o oVar3 = this.f12417d;
                if (oVar3 == null) {
                    oVar2 = new Object();
                } else {
                    this.f12417d = oVar3.f12413d;
                    oVar2 = oVar3;
                }
                oVar2.f12412c = lVarArr;
                oVar2.f12410a = length;
                oVar2.f12411b = i6;
                oVar2.f12413d = this.f12416c;
                this.f12416c = oVar2;
                lVar = null;
            } else {
                lVar = k6 instanceof q ? ((q) k6).f12425f : null;
            }
            if (this.f12416c != null) {
                while (true) {
                    oVar = this.f12416c;
                    if (oVar == null) {
                        break;
                    }
                    int i7 = this.f12418e;
                    int i8 = oVar.f12410a;
                    int i9 = i7 + i8;
                    this.f12418e = i9;
                    if (i9 < length) {
                        break;
                    }
                    this.f12418e = oVar.f12411b;
                    this.f12414a = oVar.f12412c;
                    oVar.f12412c = null;
                    o oVar4 = oVar.f12413d;
                    oVar.f12413d = this.f12417d;
                    this.f12416c = oVar4;
                    this.f12417d = oVar;
                    length = i8;
                }
                if (oVar == null) {
                    int i10 = this.f12418e + this.f12421h;
                    this.f12418e = i10;
                    if (i10 >= length) {
                        int i11 = this.f12419f + 1;
                        this.f12419f = i11;
                        this.f12418e = i11;
                    }
                }
            } else {
                int i12 = i6 + this.f12421h;
                this.f12418e = i12;
                if (i12 >= length) {
                    int i13 = this.f12419f + 1;
                    this.f12419f = i13;
                    this.f12418e = i13;
                }
            }
        }
        this.f12415b = lVar;
        return lVar;
    }
}
