package O6;

import android.os.Build;
import android.view.SurfaceHolder;

/* loaded from: classes.dex */
public final class M implements SurfaceHolder.Callback2 {

    /* renamed from: a, reason: collision with root package name */
    public final o f5060a;

    /* renamed from: b, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.j f5061b;

    /* renamed from: c, reason: collision with root package name */
    public final n f5062c;

    /* renamed from: d, reason: collision with root package name */
    public final C0201b f5063d = new C0201b(this, 2);

    /* renamed from: e, reason: collision with root package name */
    public final L f5064e;

    public M(n nVar, o oVar, io.flutter.embedding.engine.renderer.j jVar) {
        boolean z8 = Build.VERSION.SDK_INT < 26;
        this.f5064e = z8 ? new E0.x(this, 12) : new D0.n(this, 12);
        this.f5062c = nVar;
        this.f5061b = jVar;
        this.f5060a = oVar;
        if (z8) {
            oVar.setAlpha(0.0f);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i9, int i10, int i11) {
        n nVar = this.f5062c;
        if (nVar != null) {
            nVar.surfaceChanged(surfaceHolder, i9, i10, i11);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        n nVar = this.f5062c;
        if (nVar != null) {
            nVar.surfaceCreated(surfaceHolder);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        n nVar = this.f5062c;
        if (nVar != null) {
            nVar.surfaceDestroyed(surfaceHolder);
        }
    }

    @Override // android.view.SurfaceHolder.Callback2
    public final void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        io.flutter.embedding.engine.renderer.j jVar = this.f5061b;
        if (jVar == null) {
            return;
        }
        jVar.a(new K(this, runnable));
    }

    @Override // android.view.SurfaceHolder.Callback2
    public final void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }
}
