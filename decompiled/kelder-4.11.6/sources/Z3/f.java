package Z3;

/* loaded from: classes.dex */
public class f {

    /* renamed from: i, reason: collision with root package name */
    public static final f[] f5087i = {new f(false, 3, 5, 8, 8, 1, 3, 5), new f(false, 5, 7, 10, 10, 1, 5, 7), new f(true, 5, 7, 16, 6, 1, 5, 7), new f(false, 8, 10, 12, 12, 1, 8, 10), new f(true, 10, 11, 14, 6, 2, 10, 11), new f(false, 12, 12, 14, 14, 1, 12, 12), new f(true, 16, 14, 24, 10, 1, 16, 14), new f(false, 18, 14, 16, 16, 1, 18, 14), new f(false, 22, 18, 18, 18, 1, 22, 18), new f(true, 22, 18, 16, 10, 2, 22, 18), new f(false, 30, 20, 20, 20, 1, 30, 20), new f(true, 32, 24, 16, 14, 2, 32, 24), new f(false, 36, 24, 22, 22, 1, 36, 24), new f(false, 44, 28, 24, 24, 1, 44, 28), new f(true, 49, 28, 22, 14, 2, 49, 28), new f(false, 62, 36, 14, 14, 4, 62, 36), new f(false, 86, 42, 16, 16, 4, 86, 42), new f(false, 114, 48, 18, 18, 4, 114, 48), new f(false, 144, 56, 20, 20, 4, 144, 56), new f(false, 174, 68, 22, 22, 4, 174, 68), new f(false, 204, 84, 24, 24, 4, 102, 42), new f(false, 280, 112, 14, 14, 16, 140, 56), new f(false, 368, 144, 16, 16, 16, 92, 36), new f(false, 456, 192, 18, 18, 16, 114, 48), new f(false, 576, 224, 20, 20, 16, 144, 56), new f(false, 696, 272, 22, 22, 16, 174, 68), new f(false, 816, 336, 24, 24, 16, 136, 56), new f(false, 1050, 408, 18, 18, 36, 175, 68), new f(false, 1304, 496, 20, 20, 36, 163, 62), new a(false, 1558, 620, 22, 22, 36, -1, 62)};

    /* renamed from: a, reason: collision with root package name */
    public final boolean f5088a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5089b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5090c;

    /* renamed from: d, reason: collision with root package name */
    public final int f5091d;

    /* renamed from: e, reason: collision with root package name */
    public final int f5092e;

    /* renamed from: f, reason: collision with root package name */
    public final int f5093f;

    /* renamed from: g, reason: collision with root package name */
    public final int f5094g;

    /* renamed from: h, reason: collision with root package name */
    public final int f5095h;

    public f(boolean z2, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        this.f5088a = z2;
        this.f5089b = i5;
        this.f5090c = i6;
        this.f5091d = i7;
        this.f5092e = i8;
        this.f5093f = i9;
        this.f5094g = i10;
        this.f5095h = i11;
    }

    public static f e(int i5, g gVar) {
        f[] fVarArr = f5087i;
        for (int i6 = 0; i6 < 30; i6++) {
            f fVar = fVarArr[i6];
            if (!(gVar == g.f5097T && fVar.f5088a) && ((gVar != g.f5098U || fVar.f5088a) && i5 <= fVar.f5089b)) {
                return fVar;
            }
        }
        throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: ".concat(String.valueOf(i5)));
    }

    public int a(int i5) {
        return this.f5094g;
    }

    public final int b() {
        int i5 = 1;
        int i6 = this.f5093f;
        if (i6 != 1) {
            i5 = 2;
            if (i6 != 2 && i6 != 4) {
                if (i6 == 16) {
                    return 4;
                }
                if (i6 == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i5;
    }

    public int c() {
        return this.f5089b / this.f5094g;
    }

    public final int d() {
        int i5 = this.f5093f;
        if (i5 == 1 || i5 == 2) {
            return 1;
        }
        if (i5 == 4) {
            return 2;
        }
        if (i5 == 16) {
            return 4;
        }
        if (i5 == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f5088a ? "Rectangular Symbol:" : "Square Symbol:");
        sb.append(" data region ");
        int i5 = this.f5091d;
        sb.append(i5);
        sb.append('x');
        int i6 = this.f5092e;
        sb.append(i6);
        sb.append(", symbol size ");
        sb.append((b() * i5) + (b() << 1));
        sb.append('x');
        sb.append((d() * i6) + (d() << 1));
        sb.append(", symbol data size ");
        sb.append(b() * i5);
        sb.append('x');
        sb.append(d() * i6);
        sb.append(", codewords ");
        sb.append(this.f5089b);
        sb.append('+');
        sb.append(this.f5090c);
        return sb.toString();
    }
}
