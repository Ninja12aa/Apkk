package I;

import M.o;
import V.E;
import android.app.Activity;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import c0.C0719h;
import g3.J1;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements v0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2065a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2066b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2067c;

    public /* synthetic */ d(int i5, Object obj, Object obj2) {
        this.f2065a = i5;
        this.f2066b = obj;
        this.f2067c = obj2;
    }

    @Override // v0.a
    public final void accept(Object obj) {
        switch (this.f2065a) {
            case 0:
                ((Surface) this.f2066b).release();
                ((SurfaceTexture) this.f2067c).release();
                break;
            case 1:
                M.f fVar = (M.f) this.f2066b;
                fVar.getClass();
                o oVar = (o) this.f2067c;
                oVar.close();
                Surface surface = (Surface) fVar.f2394Z.remove(oVar);
                if (surface != null) {
                    M.h hVar = fVar.f2387S;
                    O.i.d((AtomicBoolean) hVar.f2403d, true);
                    O.i.c((Thread) hVar.f2405f);
                    hVar.j(surface, true);
                    break;
                }
                break;
            case 2:
                N.e eVar = (N.e) this.f2066b;
                eVar.getClass();
                o oVar2 = (o) this.f2067c;
                oVar2.close();
                Surface surface2 = (Surface) eVar.f2499Z.remove(oVar2);
                if (surface2 != null) {
                    N.c cVar = eVar.f2492S;
                    O.i.d((AtomicBoolean) cVar.f2403d, true);
                    O.i.c((Thread) cVar.f2405f);
                    cVar.j(surface2, true);
                    break;
                }
                break;
            case 3:
                Throwable th = (Throwable) obj;
                E e6 = (E) this.f2066b;
                if (e6.f3240T == null) {
                    if (th instanceof C0719h) {
                        e6.z(5);
                    } else {
                        e6.z(6);
                    }
                    e6.f3240T = th;
                    e6.J();
                    ((androidx.concurrent.futures.k) this.f2067c).b(null);
                    break;
                }
                break;
            default:
                q1.i this$0 = (q1.i) this.f2066b;
                kotlin.jvm.internal.l.f(this$0, "this$0");
                Activity activity = (Activity) this.f2067c;
                kotlin.jvm.internal.l.f(activity, "$activity");
                J1 j12 = this$0.f11535e;
                if (j12 != null) {
                    j12.i(activity, this$0.a(activity));
                    break;
                }
                break;
        }
    }
}
