package B6;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: CutCornerTreatment.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f368a;

    public e() {
        this.f368a = -1.0f;
    }

    @Deprecated
    public e(float f10) {
        this.f368a = f10;
    }

    @Override // B6.d
    public final void a(@NonNull o oVar, float f10, float f11) {
        oVar.e(0.0f, f11 * f10, 180.0f, 90.0f);
        double d10 = f11;
        double d11 = f10;
        oVar.d((float) (Math.sin(Math.toRadians(90.0f)) * d10 * d11), (float) (Math.sin(Math.toRadians(0.0f)) * d10 * d11));
    }
}
