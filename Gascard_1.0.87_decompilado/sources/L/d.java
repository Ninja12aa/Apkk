package L;

import android.app.Activity;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import m0.InterfaceC1392a;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements InterfaceC1392a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1708a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1709b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1710c;

    public /* synthetic */ d(Object obj, int i6, Object obj2) {
        this.f1708a = i6;
        this.f1709b = obj;
        this.f1710c = obj2;
    }

    @Override // m0.InterfaceC1392a
    public final void accept(Object obj) {
        switch (this.f1708a) {
            case 0:
                Surface surface = (Surface) this.f1709b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.f1710c;
                surface.release();
                surfaceTexture.release();
                return;
            case 1:
                P.c cVar = (P.c) this.f1709b;
                P.m mVar = (P.m) this.f1710c;
                mVar.close();
                Surface surface2 = (Surface) cVar.f3334h.remove(mVar);
                if (surface2 != null) {
                    P.e eVar = cVar.f3327a;
                    R.i.d(eVar.f3339a, true);
                    R.i.c(eVar.f3341c);
                    eVar.i(surface2, true);
                    return;
                }
                return;
            case 2:
                Q.e eVar2 = (Q.e) this.f1709b;
                P.m mVar2 = (P.m) this.f1710c;
                mVar2.close();
                Surface surface3 = (Surface) eVar2.f3849h.remove(mVar2);
                if (surface3 != null) {
                    Q.c cVar2 = eVar2.f3842a;
                    R.i.d(cVar2.f3339a, true);
                    R.i.c(cVar2.f3341c);
                    cVar2.i(surface3, true);
                    return;
                }
                return;
            default:
                Z0.i iVar = (Z0.i) this.f1709b;
                Activity activity = (Activity) this.f1710c;
                G5.i.f("this$0", iVar);
                G5.i.f("$activity", activity);
                C1567k c1567k = iVar.f5312e;
                if (c1567k != null) {
                    c1567k.E(activity, iVar.a(activity));
                    return;
                }
                return;
        }
    }
}
