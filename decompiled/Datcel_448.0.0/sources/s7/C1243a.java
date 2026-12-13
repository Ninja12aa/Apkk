package s7;

import C0.InterfaceC0028v;
import C0.L;
import O6.n;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import io.flutter.plugin.platform.f;

/* renamed from: s7.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1243a implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16045a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final View f16046b;

    public C1243a(Context context, InterfaceC0028v interfaceC0028v) {
        SurfaceView surfaceView = new SurfaceView(context);
        this.f16046b = surfaceView;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 == 28) {
            surfaceView.getHolder().addCallback(new n(interfaceC0028v, 1));
            return;
        }
        if (i9 <= 25) {
            surfaceView.setZOrderMediaOverlay(true);
        }
        L l = (L) interfaceC0028v;
        l.Y();
        SurfaceHolder holder = surfaceView.getHolder();
        l.Y();
        if (holder == null) {
            l.Y();
            l.J();
            l.Q(null);
            l.F(0, 0);
            return;
        }
        l.J();
        l.f658S = true;
        l.f657R = holder;
        holder.addCallback(l.f691w);
        Surface surface = holder.getSurface();
        if (surface == null || !surface.isValid()) {
            l.Q(null);
            l.F(0, 0);
        } else {
            l.Q(surface);
            Rect surfaceFrame = holder.getSurfaceFrame();
            l.F(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // io.flutter.plugin.platform.f
    public final void a() {
        switch (this.f16045a) {
            case 0:
                ((SurfaceView) this.f16046b).getHolder().getSurface().release();
                break;
        }
    }

    @Override // io.flutter.plugin.platform.f
    public final View getView() {
        switch (this.f16045a) {
            case 0:
                return (SurfaceView) this.f16046b;
            default:
                return this.f16046b;
        }
    }

    public C1243a(View view) {
        this.f16046b = view;
    }

    private final void b() {
    }
}
