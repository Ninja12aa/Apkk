package O;

import android.util.Range;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: renamed from: O.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AdapterCameraControl.java */
/* JADX INFO: loaded from: classes.dex */
public class C0952c extends androidx.camera.core.impl.k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.camera.core.impl.h f5332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l0 f5333d;

    public C0952c(androidx.camera.core.impl.h hVar, l0 l0Var) {
        super(hVar);
        this.f5332c = hVar;
        this.f5333d = l0Var;
    }

    @Override // androidx.camera.core.impl.k, androidx.camera.core.InterfaceC1427n
    public final ListenableFuture<Void> c(float f10) {
        Range rangeA;
        l0 l0Var = this.f5333d;
        if (!Q.p.a(l0Var, 0)) {
            IllegalStateException illegalStateException = new IllegalStateException("Zoom is not supported");
            R.g.a aVar = R.g.f6424a;
            return new R.j.a(illegalStateException);
        }
        androidx.camera.core.impl.h hVar = this.f5332c;
        if (l0Var != null && (rangeA = l0.a()) != null) {
            if (f10 > 1.0f || f10 < 0.0f) {
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Requested linearZoom " + f10 + " is not within valid range [0..1]");
                R.g.a aVar2 = R.g.f6424a;
                return new R.j.a(illegalArgumentException);
            }
            float fFloatValue = ((Float) rangeA.getLower()).floatValue();
            float fFloatValue2 = ((Float) rangeA.getUpper()).floatValue();
            if (f10 == 1.0f) {
                fFloatValue = fFloatValue2;
            } else if (f10 != 0.0f) {
                double d10 = 1.0f / fFloatValue;
                double d11 = 1.0d / (((((double) (1.0f / fFloatValue2)) - d10) * ((double) f10)) + d10);
                double d12 = fFloatValue;
                double d13 = fFloatValue2;
                if (d11 < d12) {
                    d11 = d12;
                } else if (d11 > d13) {
                    d11 = d13;
                }
                fFloatValue = (float) d11;
            }
            return hVar.e(fFloatValue);
        }
        return hVar.c(f10);
    }

    @Override // androidx.camera.core.impl.k, androidx.camera.core.InterfaceC1427n
    public final ListenableFuture<Void> e(float f10) {
        Range rangeA;
        l0 l0Var = this.f5333d;
        if (!Q.p.a(l0Var, 0)) {
            IllegalStateException illegalStateException = new IllegalStateException("Zoom is not supported");
            R.g.a aVar = R.g.f6424a;
            return new R.j.a(illegalStateException);
        }
        if (l0Var == null || (rangeA = l0.a()) == null || (f10 >= ((Float) rangeA.getLower()).floatValue() && f10 <= ((Float) rangeA.getUpper()).floatValue())) {
            return this.f5332c.e(f10);
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Requested zoomRatio " + f10 + " is not within valid range [" + rangeA.getLower() + " , " + rangeA.getUpper() + "]");
        R.g.a aVar2 = R.g.f6424a;
        return new R.j.a(illegalArgumentException);
    }

    @Override // androidx.camera.core.impl.k, androidx.camera.core.InterfaceC1427n
    public final ListenableFuture<Void> h(boolean z10) {
        if (Q.p.a(this.f5333d, 6)) {
            return this.f5332c.h(z10);
        }
        IllegalStateException illegalStateException = new IllegalStateException("Torch is not supported");
        R.g.a aVar = R.g.f6424a;
        return new R.j.a(illegalStateException);
    }

    @Override // androidx.camera.core.impl.k, androidx.camera.core.InterfaceC1427n
    public final ListenableFuture<androidx.camera.core.I> l(androidx.camera.core.H h10) {
        boolean z10;
        l0 l0Var = this.f5333d;
        if (l0Var != null) {
            androidx.camera.core.H.a aVar = new androidx.camera.core.H.a(h10);
            boolean z11 = true;
            if (h10.f13470a.isEmpty() || Q.p.a(l0Var, 1, 2)) {
                z10 = false;
            } else {
                aVar.a(1);
                z10 = true;
            }
            if (!h10.f13471b.isEmpty() && !Q.p.a(l0Var, 3)) {
                aVar.a(2);
                z10 = true;
            }
            if (h10.f13472c.isEmpty() || Q.p.a(l0Var, 4)) {
                z11 = z10;
            } else {
                aVar.a(4);
            }
            if (z11) {
                androidx.camera.core.H h11 = new androidx.camera.core.H(aVar);
                h10 = (h11.f13470a.isEmpty() && h11.f13471b.isEmpty() && h11.f13472c.isEmpty()) ? null : new androidx.camera.core.H(aVar);
            }
        }
        if (h10 != null) {
            return this.f5332c.l(h10);
        }
        IllegalStateException illegalStateException = new IllegalStateException("FocusMetering is not supported");
        R.g.a aVar2 = R.g.f6424a;
        return new R.j.a(illegalStateException);
    }
}
