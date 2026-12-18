package j$.util.concurrent;

/* loaded from: classes2.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    public l[] f12411a;

    /* renamed from: b, reason: collision with root package name */
    public l f12412b = null;

    /* renamed from: c, reason: collision with root package name */
    public o f12413c;

    /* renamed from: d, reason: collision with root package name */
    public o f12414d;

    /* renamed from: e, reason: collision with root package name */
    public int f12415e;

    /* renamed from: f, reason: collision with root package name */
    public int f12416f;

    /* renamed from: g, reason: collision with root package name */
    public int f12417g;

    /* renamed from: h, reason: collision with root package name */
    public final int f12418h;

    public p(l[] lVarArr, int i6, int i7, int i8) {
        this.f12411a = lVarArr;
        this.f12418h = i6;
        this.f12415e = i7;
        this.f12416f = i7;
        this.f12417g = i8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final l a() {
        l[] lVarArr;
        int length;
        int i6;
        o oVar;
        o oVar2;
        l lVar = this.f12412b;
        if (lVar != null) {
            lVar = lVar.f12406d;
        }
        while (lVar == null) {
            if (this.f12416f >= this.f12417g || (lVarArr = this.f12411a) == null || (length = lVarArr.length) <= (i6 = this.f12415e) || i6 < 0) {
                this.f12412b = null;
                return null;
            }
            l k6 = ConcurrentHashMap.k(lVarArr, i6);
            if (k6 == null || k6.f12403a >= 0) {
                lVar = k6;
            } else if (k6 instanceof g) {
                this.f12411a = ((g) k6).f12396e;
                o oVar3 = this.f12414d;
                if (oVar3 == null) {
                    oVar2 = new Object();
                } else {
                    this.f12414d = oVar3.f12410d;
                    oVar2 = oVar3;
                }
                oVar2.f12409c = lVarArr;
                oVar2.f12407a = length;
                oVar2.f12408b = i6;
                oVar2.f12410d = this.f12413c;
                this.f12413c = oVar2;
                lVar = null;
            } else {
                lVar = k6 instanceof q ? ((q) k6).f12422f : null;
            }
            if (this.f12413c != null) {
                while (true) {
                    oVar = this.f12413c;
                    if (oVar == null) {
                        break;
                    }
                    int i7 = this.f12415e;
                    int i8 = oVar.f12407a;
                    int i9 = i7 + i8;
                    this.f12415e = i9;
                    if (i9 < length) {
                        break;
                    }
                    this.f12415e = oVar.f12408b;
                    this.f12411a = oVar.f12409c;
                    oVar.f12409c = null;
                    o oVar4 = oVar.f12410d;
                    oVar.f12410d = this.f12414d;
                    this.f12413c = oVar4;
                    this.f12414d = oVar;
                    length = i8;
                }
                if (oVar == null) {
                    int i10 = this.f12415e + this.f12418h;
                    this.f12415e = i10;
                    if (i10 >= length) {
                        int i11 = this.f12416f + 1;
                        this.f12416f = i11;
                        this.f12415e = i11;
                    }
                }
            } else {
                int i12 = i6 + this.f12418h;
                this.f12415e = i12;
                if (i12 >= length) {
                    int i13 = this.f12416f + 1;
                    this.f12416f = i13;
                    this.f12415e = i13;
                }
            }
        }
        this.f12412b = lVar;
        return lVar;
    }
}
