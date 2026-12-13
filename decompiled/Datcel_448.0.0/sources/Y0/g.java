package Y0;

import C0.O;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import v0.a0;

/* loaded from: classes.dex */
public final class g implements C {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f7676b;

    public g(l lVar) {
        this.f7676b = lVar;
    }

    @Override // Y0.C
    public final void b() {
        l lVar = this.f7676b;
        Surface surface = lVar.f7717i1;
        if (surface != null) {
            E0.h hVar = lVar.f7705U0;
            Handler handler = hVar.f1923a;
            if (handler != null) {
                handler.post(new D2.a(hVar, surface, SystemClock.elapsedRealtime()));
            }
            lVar.f7720l1 = true;
        }
    }

    @Override // Y0.C
    public final void c() {
        l lVar = this.f7676b;
        if (lVar.f7717i1 != null) {
            lVar.b1(0, 1);
        }
    }

    @Override // Y0.C
    public final void d() {
        O o8 = this.f7676b.f4237T;
        if (o8 != null) {
            o8.a();
        }
    }

    @Override // Y0.C
    public final void a(a0 a0Var) {
    }
}
