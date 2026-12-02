package V4;

import android.os.Build;
import android.view.SurfaceHolder;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class N implements SurfaceHolder.Callback2 {

    /* renamed from: a, reason: collision with root package name */
    public final C0640n f4688a;

    /* renamed from: b, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.l f4689b;

    /* renamed from: c, reason: collision with root package name */
    public final SurfaceHolderCallbackC0639m f4690c;

    /* renamed from: d, reason: collision with root package name */
    public final C0631e f4691d = new C0631e(2, this);

    /* renamed from: e, reason: collision with root package name */
    public final M f4692e;

    public N(SurfaceHolderCallbackC0639m surfaceHolderCallbackC0639m, C0640n c0640n, io.flutter.embedding.engine.renderer.l lVar) {
        boolean z3;
        M fVar;
        if (Build.VERSION.SDK_INT < 26) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            fVar = new A.j(20, this);
        } else {
            fVar = new A2.f(18, this);
        }
        this.f4692e = fVar;
        this.f4690c = surfaceHolderCallbackC0639m;
        this.f4689b = lVar;
        this.f4688a = c0640n;
        if (z3) {
            c0640n.setAlpha(0.0f);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i6, int i7, int i8) {
        SurfaceHolderCallbackC0639m surfaceHolderCallbackC0639m = this.f4690c;
        if (surfaceHolderCallbackC0639m != null) {
            surfaceHolderCallbackC0639m.surfaceChanged(surfaceHolder, i6, i7, i8);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        SurfaceHolderCallbackC0639m surfaceHolderCallbackC0639m = this.f4690c;
        if (surfaceHolderCallbackC0639m != null) {
            surfaceHolderCallbackC0639m.surfaceCreated(surfaceHolder);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        SurfaceHolderCallbackC0639m surfaceHolderCallbackC0639m = this.f4690c;
        if (surfaceHolderCallbackC0639m != null) {
            surfaceHolderCallbackC0639m.surfaceDestroyed(surfaceHolder);
        }
    }

    @Override // android.view.SurfaceHolder.Callback2
    public final void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        io.flutter.embedding.engine.renderer.l lVar = this.f4689b;
        if (lVar == null) {
            return;
        }
        lVar.a(new L(this, runnable));
    }

    @Override // android.view.SurfaceHolder.Callback2
    public final void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }
}
