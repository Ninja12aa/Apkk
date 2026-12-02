package V4;

import O2.L5;
import android.graphics.Region;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import io.flutter.embedding.engine.FlutterJNI;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: V4.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0640n extends SurfaceView implements io.flutter.embedding.engine.renderer.o {

    /* renamed from: H, reason: collision with root package name */
    public boolean f4732H;

    /* renamed from: L, reason: collision with root package name */
    public boolean f4733L;

    /* renamed from: M, reason: collision with root package name */
    public io.flutter.embedding.engine.renderer.l f4734M;

    /* renamed from: Q, reason: collision with root package name */
    public final boolean f4735Q;

    /* renamed from: a0, reason: collision with root package name */
    public final N f4736a0;

    public C0640n(AbstractActivityC0630d abstractActivityC0630d, boolean z3) {
        super(abstractActivityC0630d, null);
        this.f4732H = false;
        this.f4733L = false;
        this.f4735Q = false;
        N n6 = new N(new SurfaceHolderCallbackC0639m(this), this, this.f4734M);
        this.f4736a0 = n6;
        if (z3) {
            getHolder().setFormat(-2);
            setZOrderOnTop(true);
        }
        this.f4735Q = L5.a(getContext());
        getHolder().addCallback(n6);
    }

    @Override // io.flutter.embedding.engine.renderer.o
    public final void a() {
        if (this.f4734M != null) {
            if (getWindowToken() != null) {
                io.flutter.embedding.engine.renderer.l lVar = this.f4734M;
                if (lVar != null) {
                    lVar.j();
                } else {
                    throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
                }
            }
            this.f4736a0.f4692e.v();
            this.f4734M = null;
            return;
        }
        Log.w("FlutterSurfaceView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
    }

    @Override // io.flutter.embedding.engine.renderer.o
    public final void b(io.flutter.embedding.engine.renderer.l lVar) {
        io.flutter.embedding.engine.renderer.l lVar2 = this.f4734M;
        if (lVar2 != null) {
            lVar2.j();
        }
        this.f4734M = lVar;
        this.f4736a0.f4692e.N(lVar);
        resume();
    }

    public final void c() {
        if (this.f4734M != null && getHolder() != null) {
            io.flutter.embedding.engine.renderer.l lVar = this.f4734M;
            Surface surface = getHolder().getSurface();
            boolean z3 = this.f4733L;
            FlutterJNI flutterJNI = lVar.f7794a;
            if (!z3) {
                lVar.j();
            }
            lVar.f7796c = surface;
            if (z3) {
                flutterJNI.onSurfaceWindowChanged(surface);
                return;
            } else {
                flutterJNI.onSurfaceCreated(surface);
                return;
            }
        }
        throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getHolder() are non-null.");
    }

    @Override // android.view.SurfaceView, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (getAlpha() < 1.0f) {
            return false;
        }
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        int i6 = iArr[0];
        region.op(i6, iArr[1], (getRight() + i6) - getLeft(), (getBottom() + iArr[1]) - getTop(), Region.Op.DIFFERENCE);
        return true;
    }

    @Override // io.flutter.embedding.engine.renderer.o
    public io.flutter.embedding.engine.renderer.l getAttachedRenderer() {
        return this.f4734M;
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onMeasure(int i6, int i7) {
        int i8;
        if (this.f4735Q) {
            int mode = View.MeasureSpec.getMode(i6);
            int size = View.MeasureSpec.getSize(i6);
            int mode2 = View.MeasureSpec.getMode(i7);
            int size2 = View.MeasureSpec.getSize(i7);
            int i9 = 0;
            if (mode2 == 0) {
                i8 = 1;
            } else {
                i8 = 0;
            }
            int max = Math.max(size2, i8);
            if (mode == 0) {
                i9 = 1;
            }
            setMeasuredDimension(Math.max(size, i9), max);
            return;
        }
        super.onMeasure(i6, i7);
    }

    @Override // io.flutter.embedding.engine.renderer.o
    public final void pause() {
        if (this.f4734M == null) {
            Log.w("FlutterSurfaceView", "pause() invoked when no FlutterRenderer was attached.");
        } else {
            this.f4733L = true;
        }
    }

    @Override // io.flutter.embedding.engine.renderer.o
    public final void resume() {
        if (this.f4734M == null) {
            Log.w("FlutterSurfaceView", "resume() invoked when no FlutterRenderer was attached.");
            return;
        }
        this.f4736a0.f4692e.H();
        if (this.f4732H) {
            c();
        }
        this.f4733L = false;
    }
}
