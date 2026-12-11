package S0;

import e.q;
import e.w;
import f5.B;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public c f3014a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3015b;

    public final void a() {
        c cVar = this.f3014a;
        if (cVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (!this.f3015b) {
            cVar.c(this, null);
        }
        g gVar = cVar.f3009b;
        gVar.getClass();
        if (equals(gVar.f3023h) && -1 == gVar.f3022g) {
            q qVar = gVar.f3021f;
            if (qVar == null) {
                qVar = gVar.c(-1);
            }
            gVar.f3021f = null;
            gVar.f3022g = 0;
            gVar.f3023h = null;
            if (qVar == null) {
                ((w) cVar.f3008a.f118T).f8508a.run();
            } else {
                qVar.f8498f.handleOnBackPressed();
            }
            h hVar = h.f3029a;
            B b2 = gVar.f3016a;
            b2.getClass();
            b2.L(null, hVar);
        }
        this.f3015b = false;
    }

    public void b(boolean z2) {
    }
}
