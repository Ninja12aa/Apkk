package B6;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: RoundedCornerTreatment.java */
/* JADX INFO: loaded from: classes.dex */
public class k extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f414a;

    public k() {
        this.f414a = -1.0f;
    }

    @Deprecated
    public k(float f10) {
        this.f414a = f10;
    }

    @Override // B6.d
    public final void a(@NonNull o oVar, float f10, float f11) {
        oVar.e(0.0f, f11 * f10, 180.0f, 90.0f);
        float f12 = f11 * 2.0f * f10;
        oVar.a(0.0f, 0.0f, f12, f12, 180.0f, 90.0f);
    }
}
