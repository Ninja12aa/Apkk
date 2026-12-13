package b5;

import C0.C0010c;
import g5.AbstractC0763f;
import g5.C0771n;

/* loaded from: classes.dex */
public final class o implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9453a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC0763f f9454b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0010c f9455c;

    public /* synthetic */ o(C0010c c0010c, AbstractC0763f abstractC0763f, int i9) {
        this.f9453a = i9;
        this.f9455c = c0010c;
        this.f9454b = abstractC0763f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9453a) {
            case 0:
                ((C0771n) this.f9455c.f819b).o(this.f9454b);
                break;
            default:
                ((C0771n) this.f9455c.f819b).f(this.f9454b);
                break;
        }
    }
}
