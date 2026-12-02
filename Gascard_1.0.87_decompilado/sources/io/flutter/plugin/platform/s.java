package io.flutter.plugin.platform;

import android.graphics.Rect;
import android.view.SurfaceHolder;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s implements SurfaceHolder.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7944a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f7945b;

    public s(t tVar, float f2, Rect rect, int i6) {
        this.f7945b = tVar;
        this.f7944a = i6;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        throw null;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f7945b.f7960i0.remove(Integer.valueOf(this.f7944a));
        throw null;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i6, int i7, int i8) {
    }
}
