package A4;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: e, reason: collision with root package name */
    public static final f f52e = new f(g.f57b, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f53a;

    /* renamed from: b, reason: collision with root package name */
    public final g f54b;

    /* renamed from: c, reason: collision with root package name */
    public final int f55c;

    /* renamed from: d, reason: collision with root package name */
    public final int f56d;

    public f(g gVar, int i6, int i7, int i8) {
        this.f54b = gVar;
        this.f53a = i6;
        this.f55c = i7;
        this.f56d = i8;
    }

    public final f a(int i6) {
        int i7;
        g gVar = this.f54b;
        int i8 = this.f53a;
        int i9 = this.f56d;
        if (i8 == 4 || i8 == 2) {
            int[] iArr = d.f47b[i8];
            i8 = 0;
            int i10 = iArr[0];
            int i11 = 65535 & i10;
            int i12 = i10 >> 16;
            gVar.getClass();
            i9 += i12;
            gVar = new e(gVar, i11, i12);
        }
        int i13 = this.f55c;
        if (i13 != 0 && i13 != 31) {
            if (i13 == 62) {
                i7 = 9;
            } else {
                i7 = 8;
            }
        } else {
            i7 = 18;
        }
        int i14 = i13 + 1;
        f fVar = new f(gVar, i8, i14, i9 + i7);
        if (i14 == 2078) {
            return fVar.b(i6 + 1);
        }
        return fVar;
    }

    public final f b(int i6) {
        int i7 = this.f55c;
        if (i7 == 0) {
            return this;
        }
        g gVar = this.f54b;
        gVar.getClass();
        return new f(new a(gVar, i6 - i7, i7), this.f53a, 0, this.f56d);
    }

    public final boolean c(f fVar) {
        int i6;
        int i7 = this.f56d + (d.f47b[this.f53a][fVar.f53a] >> 16);
        int i8 = fVar.f55c;
        if (i8 > 0 && ((i6 = this.f55c) == 0 || i6 > i8)) {
            i7 += 10;
        }
        if (i7 <= fVar.f56d) {
            return true;
        }
        return false;
    }

    public final f d(int i6, int i7) {
        int i8;
        int i9 = this.f56d;
        g gVar = this.f54b;
        int i10 = this.f53a;
        if (i6 != i10) {
            int i11 = d.f47b[i10][i6];
            int i12 = 65535 & i11;
            int i13 = i11 >> 16;
            gVar.getClass();
            i9 += i13;
            gVar = new e(gVar, i12, i13);
        }
        if (i6 == 2) {
            i8 = 4;
        } else {
            i8 = 5;
        }
        gVar.getClass();
        return new f(new e(gVar, i7, i8), i6, 0, i9 + i8);
    }

    public final f e(int i6, int i7) {
        int i8;
        int i9 = this.f53a;
        if (i9 == 2) {
            i8 = 4;
        } else {
            i8 = 5;
        }
        int i10 = d.f49d[i9][i6];
        g gVar = this.f54b;
        gVar.getClass();
        return new f(new e(new e(gVar, i10, i8), i7, 5), i9, 0, this.f56d + i8 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", d.f46a[this.f53a], Integer.valueOf(this.f56d), Integer.valueOf(this.f55c));
    }
}
