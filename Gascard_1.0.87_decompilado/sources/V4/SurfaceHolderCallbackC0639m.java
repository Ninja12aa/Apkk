package V4;

import android.view.SurfaceHolder;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: V4.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class SurfaceHolderCallbackC0639m implements SurfaceHolder.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0640n f4731a;

    public SurfaceHolderCallbackC0639m(C0640n c0640n) {
        this.f4731a = c0640n;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i6, int i7, int i8) {
        C0640n c0640n = this.f4731a;
        io.flutter.embedding.engine.renderer.l lVar = c0640n.f4734M;
        if (lVar != null && !c0640n.f4733L) {
            if (lVar != null) {
                lVar.f7794a.onSurfaceChanged(i7, i8);
                return;
            }
            throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        C0640n c0640n = this.f4731a;
        c0640n.f4732H = true;
        if (c0640n.f4734M != null && !c0640n.f4733L) {
            c0640n.c();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        C0640n c0640n = this.f4731a;
        c0640n.f4732H = false;
        io.flutter.embedding.engine.renderer.l lVar = c0640n.f4734M;
        if (lVar != null && !c0640n.f4733L) {
            if (lVar != null) {
                lVar.j();
                return;
            }
            throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
        }
    }
}
