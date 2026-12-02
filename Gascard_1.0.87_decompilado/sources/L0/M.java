package L0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class M {

    /* renamed from: a, reason: collision with root package name */
    public int f1780a;

    /* renamed from: b, reason: collision with root package name */
    public int f1781b;

    /* renamed from: c, reason: collision with root package name */
    public int f1782c;

    /* renamed from: d, reason: collision with root package name */
    public int f1783d;

    /* renamed from: e, reason: collision with root package name */
    public int f1784e;

    public final boolean a() {
        int i6;
        int i7;
        int i8;
        int i9 = this.f1780a;
        int i10 = 2;
        if ((i9 & 7) != 0) {
            int i11 = this.f1783d;
            int i12 = this.f1781b;
            if (i11 > i12) {
                i8 = 1;
            } else if (i11 == i12) {
                i8 = 2;
            } else {
                i8 = 4;
            }
            if ((i8 & i9) == 0) {
                return false;
            }
        }
        if ((i9 & 112) != 0) {
            int i13 = this.f1783d;
            int i14 = this.f1782c;
            if (i13 > i14) {
                i7 = 1;
            } else if (i13 == i14) {
                i7 = 2;
            } else {
                i7 = 4;
            }
            if (((i7 << 4) & i9) == 0) {
                return false;
            }
        }
        if ((i9 & 1792) != 0) {
            int i15 = this.f1784e;
            int i16 = this.f1781b;
            if (i15 > i16) {
                i6 = 1;
            } else if (i15 == i16) {
                i6 = 2;
            } else {
                i6 = 4;
            }
            if (((i6 << 8) & i9) == 0) {
                return false;
            }
        }
        if ((i9 & 28672) != 0) {
            int i17 = this.f1784e;
            int i18 = this.f1782c;
            if (i17 > i18) {
                i10 = 1;
            } else if (i17 != i18) {
                i10 = 4;
            }
            if ((i9 & (i10 << 12)) == 0) {
                return false;
            }
        }
        return true;
    }
}
