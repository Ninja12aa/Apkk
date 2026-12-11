package V3;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: e, reason: collision with root package name */
    public static final e f3544e = new e(f.f3549b, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f3545a;

    /* renamed from: b, reason: collision with root package name */
    public final f f3546b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3547c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3548d;

    public e(f fVar, int i5, int i6, int i7) {
        this.f3546b = fVar;
        this.f3545a = i5;
        this.f3547c = i6;
        this.f3548d = i7;
    }

    public final e a(int i5) {
        f fVar = this.f3546b;
        int i6 = this.f3545a;
        int i7 = this.f3548d;
        if (i6 == 4 || i6 == 2) {
            int[] iArr = c.f3538c[i6];
            i6 = 0;
            int i8 = iArr[0];
            int i9 = 65535 & i8;
            int i10 = i8 >> 16;
            fVar.getClass();
            i7 += i10;
            fVar = new d(fVar, i9, i10);
        }
        int i11 = this.f3547c;
        int i12 = (i11 == 0 || i11 == 31) ? 18 : i11 == 62 ? 9 : 8;
        int i13 = i11 + 1;
        e eVar = new e(fVar, i6, i13, i7 + i12);
        return i13 == 2078 ? eVar.b(i5 + 1) : eVar;
    }

    public final e b(int i5) {
        int i6 = this.f3547c;
        if (i6 == 0) {
            return this;
        }
        f fVar = this.f3546b;
        fVar.getClass();
        return new e(new a(fVar, i5 - i6, i6), this.f3545a, 0, this.f3548d);
    }

    public final boolean c(e eVar) {
        int i5;
        int i6 = this.f3548d + (c.f3538c[this.f3545a][eVar.f3545a] >> 16);
        int i7 = eVar.f3547c;
        if (i7 > 0 && ((i5 = this.f3547c) == 0 || i5 > i7)) {
            i6 += 10;
        }
        return i6 <= eVar.f3548d;
    }

    public final e d(int i5, int i6) {
        int i7 = this.f3548d;
        f fVar = this.f3546b;
        int i8 = this.f3545a;
        if (i5 != i8) {
            int i9 = c.f3538c[i8][i5];
            int i10 = 65535 & i9;
            int i11 = i9 >> 16;
            fVar.getClass();
            i7 += i11;
            fVar = new d(fVar, i10, i11);
        }
        int i12 = i5 == 2 ? 4 : 5;
        fVar.getClass();
        return new e(new d(fVar, i6, i12), i5, 0, i7 + i12);
    }

    public final e e(int i5, int i6) {
        int i7 = this.f3545a;
        int i8 = i7 == 2 ? 4 : 5;
        int i9 = c.f3540e[i7][i5];
        f fVar = this.f3546b;
        fVar.getClass();
        return new e(new d(new d(fVar, i9, i8), i6, 5), i7, 0, this.f3548d + i8 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", c.f3537b[this.f3545a], Integer.valueOf(this.f3548d), Integer.valueOf(this.f3547c));
    }
}
