package H1;

import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final a1.I f2652a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f2653b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2654c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2655d;

    /* renamed from: e, reason: collision with root package name */
    public int f2656e;

    /* renamed from: f, reason: collision with root package name */
    public int f2657f;

    /* renamed from: g, reason: collision with root package name */
    public long f2658g;

    /* renamed from: h, reason: collision with root package name */
    public long f2659h;

    public m(a1.I i9) {
        this.f2652a = i9;
    }

    public final void a(byte[] bArr, int i9, int i10) {
        if (this.f2654c) {
            int i11 = this.f2657f;
            int i12 = (i9 + 1) - i11;
            if (i12 >= i10) {
                this.f2657f = (i10 - i9) + i11;
            } else {
                this.f2655d = ((bArr[i12] & 192) >> 6) == 0;
                this.f2654c = false;
            }
        }
    }

    public final void b(int i9, long j9, boolean z8) {
        AbstractC1506a.i(this.f2659h != -9223372036854775807L);
        if (this.f2656e == 182 && z8 && this.f2653b) {
            this.f2652a.b(this.f2659h, this.f2655d ? 1 : 0, (int) (j9 - this.f2658g), i9, null);
        }
        if (this.f2656e != 179) {
            this.f2658g = j9;
        }
    }
}
