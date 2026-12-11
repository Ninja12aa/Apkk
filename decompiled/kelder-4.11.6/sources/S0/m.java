package S0;

import X2.T2;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import e.C1276a;
import e.q;
import f5.B;

/* loaded from: classes.dex */
public final class m implements OnBackAnimationCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f3037a;

    public m(k kVar) {
        this.f3037a = kVar;
    }

    public final void onBackCancelled() {
        k kVar = this.f3037a;
        c cVar = kVar.f3014a;
        if (cVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (!kVar.f3015b) {
            cVar.c(kVar, null);
        }
        g gVar = cVar.f3009b;
        gVar.getClass();
        if (kVar.equals(gVar.f3023h) && -1 == gVar.f3022g) {
            q qVar = gVar.f3021f;
            if (qVar == null) {
                qVar = gVar.c(-1);
            }
            gVar.f3021f = null;
            gVar.f3022g = 0;
            gVar.f3023h = null;
            if (qVar != null) {
                qVar.f8498f.handleOnBackCancelled();
            }
            h hVar = h.f3029a;
            B b2 = gVar.f3016a;
            b2.getClass();
            b2.L(null, hVar);
        }
        kVar.f3015b = false;
    }

    public final void onBackInvoked() {
        this.f3037a.a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        kotlin.jvm.internal.l.f(backEvent, "backEvent");
        k kVar = this.f3037a;
        b a3 = T2.a(backEvent);
        kVar.getClass();
        c cVar = kVar.f3014a;
        if (cVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (kVar.f3015b) {
            g gVar = cVar.f3009b;
            gVar.getClass();
            if (kVar.equals(gVar.f3023h) && -1 == gVar.f3022g) {
                q qVar = gVar.f3021f;
                if (qVar == null) {
                    qVar = gVar.c(-1);
                }
                if (qVar != null) {
                    qVar.f8498f.handleOnBackProgressed(new C1276a(a3));
                }
                i iVar = new i(a3);
                B b2 = gVar.f3016a;
                b2.getClass();
                b2.L(null, iVar);
            }
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        kotlin.jvm.internal.l.f(backEvent, "backEvent");
        k kVar = this.f3037a;
        b a3 = T2.a(backEvent);
        kVar.getClass();
        c cVar = kVar.f3014a;
        if (cVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (kVar.f3015b) {
            return;
        }
        cVar.c(kVar, a3);
        kVar.f3015b = true;
    }
}
