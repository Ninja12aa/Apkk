package b5;

import C0.C0010c;
import g5.C0771n;

/* loaded from: classes.dex */
public final class p implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f9456a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0010c f9457b;

    public p(C0010c c0010c, boolean z8) {
        this.f9457b = c0010c;
        this.f9456a = z8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0010c c0010c = this.f9457b;
        ((C0771n) c0010c.f819b).k(c0010c.k(), this.f9456a, false);
    }
}
