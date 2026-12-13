package C0;

import android.os.SystemClock;
import v0.C1344G;
import y0.AbstractC1527v;
import y0.C1523r;

/* loaded from: classes.dex */
public final class A0 implements Z {

    /* renamed from: a, reason: collision with root package name */
    public final C1523r f612a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f613b;

    /* renamed from: c, reason: collision with root package name */
    public long f614c;

    /* renamed from: d, reason: collision with root package name */
    public long f615d;

    /* renamed from: e, reason: collision with root package name */
    public C1344G f616e = C1344G.f16763d;

    public A0(C1523r c1523r) {
        this.f612a = c1523r;
    }

    @Override // C0.Z
    public final void D(C1344G c1344g) {
        if (this.f613b) {
            a(F());
        }
        this.f616e = c1344g;
    }

    @Override // C0.Z
    public final long F() {
        long j9 = this.f614c;
        if (!this.f613b) {
            return j9;
        }
        this.f612a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.f615d;
        return this.f616e.f16764a == 1.0f ? AbstractC1527v.M(elapsedRealtime) + j9 : (elapsedRealtime * r4.f16766c) + j9;
    }

    public final void a(long j9) {
        this.f614c = j9;
        if (this.f613b) {
            this.f612a.getClass();
            this.f615d = SystemClock.elapsedRealtime();
        }
    }

    public final void b() {
        if (this.f613b) {
            return;
        }
        this.f612a.getClass();
        this.f615d = SystemClock.elapsedRealtime();
        this.f613b = true;
    }

    @Override // C0.Z
    public final C1344G z() {
        return this.f616e;
    }
}
