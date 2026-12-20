package androidx.camera.core;

import android.util.Rational;
import android.util.Size;

/* JADX INFO: compiled from: SurfaceOrientedMeteringPointFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class v0 extends k0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f13966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f13967c;

    public v0(float f10, float f11) {
        this.f13966b = f10;
        this.f13967c = f11;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public v0(float f10, float f11, UseCase useCase) {
        Rational rational;
        if (useCase == null) {
            rational = null;
        } else {
            Size sizeC = useCase.c();
            if (sizeC == null) {
                throw new IllegalStateException("UseCase " + useCase + " is not bound.");
            }
            rational = new Rational(sizeC.getWidth(), sizeC.getHeight());
        }
        super(rational);
        this.f13966b = f10;
        this.f13967c = f11;
    }
}
