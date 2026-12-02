package B1;

import G5.i;
import I1.g;
import O2.U7;
import java.util.List;
import u1.C1770e;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f649H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ String f650L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ C1770e f651M;

    public /* synthetic */ b(String str, C1770e c1770e, int i6) {
        this.f649H = i6;
        this.f650L = str;
        this.f651M = c1770e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = g.f1467a;
        int i6 = this.f649H;
        C1770e c1770e = this.f651M;
        String str = this.f650L;
        switch (i6) {
            case 0:
                if (!R1.a.b(e.class)) {
                    try {
                        e.f655a.c(str, c1770e);
                        return;
                    } catch (Throwable th) {
                        R1.a.a(th, e.class);
                        return;
                    }
                }
                return;
            default:
                if (!R1.a.b(I1.b.class)) {
                    try {
                        i.f("$applicationId", str);
                        i.f("$event", c1770e);
                        List a6 = U7.a(c1770e);
                        if (!R1.a.b(g.class)) {
                            try {
                                gVar.b(I1.d.CUSTOM_APP_EVENTS, str, a6);
                                return;
                            } catch (Throwable th2) {
                                R1.a.a(th2, g.class);
                                return;
                            }
                        }
                        return;
                    } catch (Throwable th3) {
                        R1.a.a(th3, I1.b.class);
                        return;
                    }
                }
                return;
        }
    }
}
