package I0;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class e extends T0.e {

    /* renamed from: w, reason: collision with root package name */
    public byte[] f3026w;

    /* renamed from: x, reason: collision with root package name */
    public volatile boolean f3027x;

    /* renamed from: y, reason: collision with root package name */
    public byte[] f3028y;

    @Override // W0.k
    public final void a() {
        try {
            this.f6384v.z(this.f6377b);
            int i9 = 0;
            int i10 = 0;
            while (i9 != -1 && !this.f3027x) {
                byte[] bArr = this.f3026w;
                if (bArr.length < i10 + 16384) {
                    this.f3026w = Arrays.copyOf(bArr, bArr.length + 16384);
                }
                i9 = this.f6384v.read(this.f3026w, i10, 16384);
                if (i9 != -1) {
                    i10 += i9;
                }
            }
            if (!this.f3027x) {
                this.f3028y = Arrays.copyOf(this.f3026w, i10);
            }
            D2.e.g(this.f6384v);
        } catch (Throwable th) {
            D2.e.g(this.f6384v);
            throw th;
        }
    }

    @Override // W0.k
    public final void b() {
        this.f3027x = true;
    }
}
