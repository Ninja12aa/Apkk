package u;

import O2.AbstractC0161a6;
import i2.C1050e;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1746f implements a0.k {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f13237H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ C1752l f13238L;

    public /* synthetic */ C1746f(C1752l c1752l, int i6) {
        this.f13237H = i6;
        this.f13238L = c1752l;
    }

    @Override // a0.k
    public final Object d(final a0.i iVar) {
        switch (this.f13237H) {
            case 0:
                final C1752l c1752l = this.f13238L;
                final int i6 = 1;
                c1752l.f13290c.execute(new Runnable() { // from class: u.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i6) {
                            case 0:
                                iVar.a(Boolean.valueOf(c1752l.f13308v));
                                return;
                            default:
                                C1752l c1752l2 = c1752l;
                                K.i.e(AbstractC0161a6.a(new C1050e(c1752l2, c1752l2.x())), iVar);
                                return;
                        }
                    }
                });
                return "updateSessionConfigAsync";
            default:
                final C1752l c1752l2 = this.f13238L;
                try {
                    final int i7 = 0;
                    c1752l2.f13290c.execute(new Runnable() { // from class: u.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i7) {
                                case 0:
                                    iVar.a(Boolean.valueOf(c1752l2.f13308v));
                                    return;
                                default:
                                    C1752l c1752l22 = c1752l2;
                                    K.i.e(AbstractC0161a6.a(new C1050e(c1752l22, c1752l22.x())), iVar);
                                    return;
                            }
                        }
                    });
                    return "isRepeatingRequestAvailable";
                } catch (RejectedExecutionException unused) {
                    iVar.b(new RuntimeException("Unable to check if repeating request is available. Camera executor shut down."));
                    return "isRepeatingRequestAvailable";
                }
        }
    }
}
