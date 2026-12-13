package Y0;

import java.util.Arrays;

/* renamed from: Y0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0321d {

    /* renamed from: a, reason: collision with root package name */
    public long f7663a;

    /* renamed from: b, reason: collision with root package name */
    public long f7664b;

    /* renamed from: c, reason: collision with root package name */
    public long f7665c;

    /* renamed from: d, reason: collision with root package name */
    public long f7666d;

    /* renamed from: e, reason: collision with root package name */
    public long f7667e;

    /* renamed from: f, reason: collision with root package name */
    public long f7668f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f7669g = new boolean[15];

    /* renamed from: h, reason: collision with root package name */
    public int f7670h;

    public final boolean a() {
        return this.f7666d > 15 && this.f7670h == 0;
    }

    public final void b(long j9) {
        long j10 = this.f7666d;
        if (j10 == 0) {
            this.f7663a = j9;
        } else if (j10 == 1) {
            long j11 = j9 - this.f7663a;
            this.f7664b = j11;
            this.f7668f = j11;
            this.f7667e = 1L;
        } else {
            long j12 = j9 - this.f7665c;
            int i9 = (int) (j10 % 15);
            long abs = Math.abs(j12 - this.f7664b);
            boolean[] zArr = this.f7669g;
            if (abs <= 1000000) {
                this.f7667e++;
                this.f7668f += j12;
                if (zArr[i9]) {
                    zArr[i9] = false;
                    this.f7670h--;
                }
            } else if (!zArr[i9]) {
                zArr[i9] = true;
                this.f7670h++;
            }
        }
        this.f7666d++;
        this.f7665c = j9;
    }

    public final void c() {
        this.f7666d = 0L;
        this.f7667e = 0L;
        this.f7668f = 0L;
        this.f7670h = 0;
        Arrays.fill(this.f7669g, false);
    }
}
