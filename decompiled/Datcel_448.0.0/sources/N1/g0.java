package N1;

/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4575a;

    /* renamed from: b, reason: collision with root package name */
    public int f4576b;

    /* renamed from: c, reason: collision with root package name */
    public int f4577c;

    /* renamed from: d, reason: collision with root package name */
    public int f4578d;

    /* renamed from: e, reason: collision with root package name */
    public int f4579e;

    /* renamed from: f, reason: collision with root package name */
    public int f4580f;

    public boolean a() {
        int i9 = this.f4576b;
        int i10 = 2;
        if ((i9 & 7) != 0) {
            int i11 = this.f4579e;
            int i12 = this.f4577c;
            if (((i11 > i12 ? 1 : i11 == i12 ? 2 : 4) & i9) == 0) {
                return false;
            }
        }
        if ((i9 & 112) != 0) {
            int i13 = this.f4579e;
            int i14 = this.f4578d;
            if ((((i13 > i14 ? 1 : i13 == i14 ? 2 : 4) << 4) & i9) == 0) {
                return false;
            }
        }
        if ((i9 & 1792) != 0) {
            int i15 = this.f4580f;
            int i16 = this.f4577c;
            if ((((i15 > i16 ? 1 : i15 == i16 ? 2 : 4) << 8) & i9) == 0) {
                return false;
            }
        }
        if ((i9 & 28672) != 0) {
            int i17 = this.f4580f;
            int i18 = this.f4578d;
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

    public boolean b(int i9) {
        if (i9 != -1) {
            return this.f4578d == (i9 % 3) * 3;
        }
        return false;
    }

    public void c() {
        this.f4580f = (this.f4578d / 3) + ((this.f4579e / 30) * 3);
    }

    public String toString() {
        switch (this.f4575a) {
            case 2:
                return this.f4580f + "|" + this.f4579e;
            default:
                return super.toString();
        }
    }

    public g0(int i9, int i10, int i11, int i12, int i13) {
        this.f4575a = i13;
        switch (i13) {
            case 2:
                this.f4580f = -1;
                this.f4576b = i9;
                this.f4577c = i10;
                this.f4578d = i11;
                this.f4579e = i12;
                break;
            default:
                this.f4576b = i9;
                this.f4577c = i12;
                this.f4578d = i10;
                this.f4579e = i11;
                this.f4580f = i10 + i11;
                break;
        }
    }

    public g0(int i9, long j9, int i10, int i11, int i12, int i13) {
        this.f4575a = 3;
        this.f4576b = i9;
        this.f4577c = i10;
        this.f4578d = i11;
        this.f4579e = i12;
        this.f4580f = i13;
    }
}
