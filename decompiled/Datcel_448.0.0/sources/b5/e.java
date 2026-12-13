package b5;

import g5.C0764g;
import g5.C0771n;
import j5.C0870h;
import j5.C0875m;
import o5.s;

/* loaded from: classes.dex */
public final class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9432a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f9433b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0870h f9434c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f9435d;

    public /* synthetic */ e(g gVar, s sVar, C0870h c0870h, int i9) {
        this.f9432a = i9;
        this.f9435d = gVar;
        this.f9433b = sVar;
        this.f9434c = c0870h;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9432a) {
            case 0:
                g gVar = this.f9435d;
                ((C0771n) gVar.f819b).s((C0764g) gVar.f820c, this.f9433b, (C0875m) this.f9434c.f13396b);
                break;
            default:
                g gVar2 = this.f9435d;
                ((C0771n) gVar2.f819b).s(((C0764g) gVar2.f820c).v(o5.c.f14662d), this.f9433b, (C0875m) this.f9434c.f13396b);
                break;
        }
    }
}
