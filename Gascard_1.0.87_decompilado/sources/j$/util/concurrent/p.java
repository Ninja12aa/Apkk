package j$.util.concurrent;

/* loaded from: classes2.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    public l[] f10849a;

    /* renamed from: b, reason: collision with root package name */
    public l f10850b = null;

    /* renamed from: c, reason: collision with root package name */
    public o f10851c;

    /* renamed from: d, reason: collision with root package name */
    public o f10852d;

    /* renamed from: e, reason: collision with root package name */
    public int f10853e;

    /* renamed from: f, reason: collision with root package name */
    public int f10854f;

    /* renamed from: g, reason: collision with root package name */
    public int f10855g;

    /* renamed from: h, reason: collision with root package name */
    public final int f10856h;

    public p(l[] lVarArr, int i6, int i7, int i8) {
        this.f10849a = lVarArr;
        this.f10856h = i6;
        this.f10853e = i7;
        this.f10854f = i7;
        this.f10855g = i8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final l a() {
        l[] lVarArr;
        int length;
        int i6;
        o oVar;
        o oVar2;
        l lVar = this.f10850b;
        if (lVar != null) {
            lVar = lVar.f10844d;
        }
        while (lVar == null) {
            if (this.f10854f >= this.f10855g || (lVarArr = this.f10849a) == null || (length = lVarArr.length) <= (i6 = this.f10853e) || i6 < 0) {
                this.f10850b = null;
                return null;
            }
            l k6 = ConcurrentHashMap.k(lVarArr, i6);
            if (k6 == null || k6.f10841a >= 0) {
                lVar = k6;
            } else if (k6 instanceof g) {
                this.f10849a = ((g) k6).f10835e;
                o oVar3 = this.f10852d;
                if (oVar3 == null) {
                    oVar2 = new Object();
                } else {
                    this.f10852d = oVar3.f10848d;
                    oVar2 = oVar3;
                }
                oVar2.f10847c = lVarArr;
                oVar2.f10845a = length;
                oVar2.f10846b = i6;
                oVar2.f10848d = this.f10851c;
                this.f10851c = oVar2;
                lVar = null;
            } else {
                lVar = k6 instanceof q ? ((q) k6).f10860f : null;
            }
            if (this.f10851c != null) {
                while (true) {
                    oVar = this.f10851c;
                    if (oVar == null) {
                        break;
                    }
                    int i7 = this.f10853e;
                    int i8 = oVar.f10845a;
                    int i9 = i7 + i8;
                    this.f10853e = i9;
                    if (i9 < length) {
                        break;
                    }
                    this.f10853e = oVar.f10846b;
                    this.f10849a = oVar.f10847c;
                    oVar.f10847c = null;
                    o oVar4 = oVar.f10848d;
                    oVar.f10848d = this.f10852d;
                    this.f10851c = oVar4;
                    this.f10852d = oVar;
                    length = i8;
                }
                if (oVar == null) {
                    int i10 = this.f10853e + this.f10856h;
                    this.f10853e = i10;
                    if (i10 >= length) {
                        int i11 = this.f10854f + 1;
                        this.f10854f = i11;
                        this.f10853e = i11;
                    }
                }
            } else {
                int i12 = i6 + this.f10856h;
                this.f10853e = i12;
                if (i12 >= length) {
                    int i13 = this.f10854f + 1;
                    this.f10854f = i13;
                    this.f10853e = i13;
                }
            }
        }
        this.f10850b = lVar;
        return lVar;
    }
}
