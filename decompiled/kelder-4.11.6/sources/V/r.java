package V;

import B.AbstractC0020i;
import D.AbstractC0097o;
import c0.C0734w;
import c0.C0736y;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.ScheduledFuture;
import u.AbstractC1781v;
import u.w0;

/* loaded from: classes.dex */
public final /* synthetic */ class r implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f3396S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ int f3397T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f3398U;

    public /* synthetic */ r(Object obj, int i5, int i6) {
        this.f3396S = i6;
        this.f3398U = obj;
        this.f3397T = i5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScheduledFuture scheduledFuture;
        C0736y c0736y;
        switch (this.f3396S) {
            case 0:
                E e6 = (E) this.f3398U;
                int i5 = e6.f3254d0;
                int i6 = this.f3397T;
                e6.f3254d0 = i6;
                if (i5 == i6) {
                    B5.a.b("Recorder", "Video source transitions to the same state: ".concat(AbstractC0020i.w(i6)));
                    return;
                }
                B5.a.b("Recorder", "Video source has transitioned to state: ".concat(AbstractC0020i.w(i6)));
                if (i6 != 3) {
                    if (i6 != 2 || (scheduledFuture = e6.f3242V) == null || !scheduledFuture.cancel(false) || (c0736y = e6.f3224D) == null) {
                        return;
                    }
                    E.q(c0736y);
                    return;
                }
                if (e6.f3275z != null) {
                    e6.f3243W = true;
                    C0193i c0193i = e6.f3264o;
                    if (c0193i != null) {
                        e6.r(c0193i, 4, null);
                        return;
                    }
                    return;
                }
                C c6 = e6.f3250b0;
                if (c6 != null) {
                    if (!c6.f3199d) {
                        c6.f3199d = true;
                        ScheduledFuture scheduledFuture2 = c6.f3201f;
                        if (scheduledFuture2 != null) {
                            scheduledFuture2.cancel(false);
                            c6.f3201f = null;
                        }
                    }
                    e6.f3250b0 = null;
                }
                e6.u(false);
                return;
            case 1:
                Y.m mVar = (Y.m) this.f3398U;
                int i7 = mVar.f4113l;
                int i8 = this.f3397T;
                if (i7 == i8) {
                    return;
                }
                int i9 = mVar.f4110h;
                mVar.f4113l = (i8 / i9) * i9;
                StringBuilder g2 = AbstractC1781v.g(i7, "Update buffer size from ", " to ");
                g2.append(mVar.f4113l);
                B5.a.b("BufferedAudioStream", g2.toString());
                return;
            case 2:
                C0734w c0734w = (C0734w) this.f3398U;
                boolean z2 = c0734w.j;
                C0736y c0736y2 = c0734w.f6483k;
                if (z2) {
                    B5.a.h(c0736y2.f6495a, "Receives input frame after codec is reset.");
                    return;
                }
                switch (AbstractC1781v.j(c0736y2.f6494D)) {
                    case 0:
                    case 7:
                    case 8:
                        return;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        c0736y2.f6504k.offer(Integer.valueOf(this.f3397T));
                        c0736y2.c();
                        return;
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(android.support.v4.media.session.a.B(c0736y2.f6494D)));
                }
            case 3:
                ((AbstractC0097o) this.f3398U).a(this.f3397T);
                return;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.f3398U;
                int i10 = this.f3397T;
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    w0 w0Var = (w0) it.next();
                    if (i10 == 5) {
                        synchronized (w0Var.f12139p) {
                            try {
                                if (w0Var.m() && w0Var.f12140q != null) {
                                    w0Var.l("Close DeferrableSurfaces for CameraDevice error.");
                                    Iterator it2 = w0Var.f12140q.iterator();
                                    while (it2.hasNext()) {
                                        ((D.X) it2.next()).a();
                                    }
                                }
                            } finally {
                            }
                        }
                    } else {
                        w0Var.getClass();
                    }
                }
                return;
        }
    }
}
