package p070e6;

import B6.f;
import B6.o;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: BottomAppBarTopEdgeTreatment.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends f implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f26747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f26748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f26749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f26750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f26751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f26752f = -1.0f;

    public e(float f10, float f11, float f12) {
        this.f26748b = f10;
        this.f26747a = f11;
        c(f12);
        this.f26751e = 0.0f;
    }

    @Override // B6.f
    public final void a(float f10, float f11, float f12, @NonNull o oVar) {
        float f13;
        float f14;
        float f15 = this.f26749c;
        if (f15 == 0.0f) {
            oVar.d(f10, 0.0f);
            return;
        }
        float f16 = ((this.f26748b * 2.0f) + f15) / 2.0f;
        float f17 = f12 * this.f26747a;
        float f18 = f11 + this.f26751e;
        float f19 = ((1.0f - f12) * f16) + (this.f26750d * f12);
        if (f19 / f16 >= 1.0f) {
            oVar.d(f10, 0.0f);
            return;
        }
        float f20 = this.f26752f;
        float f21 = f20 * f12;
        boolean z10 = f20 == -1.0f || Math.abs((f20 * 2.0f) - f15) < 0.1f;
        if (z10) {
            f13 = f19;
            f14 = 0.0f;
        } else {
            f14 = 1.75f;
            f13 = 0.0f;
        }
        float f22 = f16 + f17;
        float f23 = f13 + f17;
        float fSqrt = (float) Math.sqrt((f22 * f22) - (f23 * f23));
        float f24 = f18 - fSqrt;
        float f25 = f18 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f23));
        float f26 = (90.0f - degrees) + f14;
        oVar.d(f24, 0.0f);
        float f27 = f17 * 2.0f;
        oVar.a(f24 - f17, 0.0f, f24 + f17, f27, 270.0f, degrees);
        if (z10) {
            oVar.a(f18 - f16, (-f16) - f13, f18 + f16, f16 - f13, 180.0f - f26, (f26 * 2.0f) - 180.0f);
        } else {
            float f28 = this.f26748b;
            float f29 = f21 * 2.0f;
            float f30 = f18 - f16;
            oVar.a(f30, -(f21 + f28), f30 + f28 + f29, f28 + f21, 180.0f - f26, ((f26 * 2.0f) - 180.0f) / 2.0f);
            float f31 = f18 + f16;
            float f32 = this.f26748b;
            oVar.d(f31 - ((f32 / 2.0f) + f21), f32 + f21);
            float f33 = this.f26748b;
            oVar.a(f31 - (f29 + f33), -(f21 + f33), f31, f33 + f21, 90.0f, f26 - 90.0f);
        }
        oVar.a(f25 - f17, 0.0f, f25 + f17, f27, 270.0f - degrees, degrees);
        oVar.d(f10, 0.0f);
    }

    public final void c(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.f26750d = f10;
    }
}
