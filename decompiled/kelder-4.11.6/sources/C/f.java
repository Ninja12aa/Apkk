package C;

import B.C0009c0;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.internal.compat.quirk.CaptureFailedRetryQuirk;
import g3.J1;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public int f414a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f415b;

    /* renamed from: c, reason: collision with root package name */
    public final J1 f416c;

    /* renamed from: d, reason: collision with root package name */
    public final C0009c0 f417d;

    /* renamed from: e, reason: collision with root package name */
    public final Rect f418e;

    /* renamed from: f, reason: collision with root package name */
    public final Matrix f419f;

    /* renamed from: g, reason: collision with root package name */
    public final int f420g;

    /* renamed from: h, reason: collision with root package name */
    public final int f421h;

    /* renamed from: i, reason: collision with root package name */
    public final int f422i;
    public final List j;

    public f(Executor executor, J1 j12, C0009c0 c0009c0, Rect rect, Matrix matrix, int i5, int i6, int i7, List list) {
        this.f414a = ((CaptureFailedRetryQuirk) J.b.f2134a.c(CaptureFailedRetryQuirk.class)) == null ? 0 : 1;
        if (executor == null) {
            throw new NullPointerException("Null appExecutor");
        }
        this.f415b = executor;
        this.f416c = j12;
        this.f417d = c0009c0;
        this.f418e = rect;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.f419f = matrix;
        this.f420g = i5;
        this.f421h = i6;
        this.f422i = i7;
        if (list == null) {
            throw new NullPointerException("Null sessionConfigCameraCaptureCallbacks");
        }
        this.j = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f415b.equals(fVar.f415b)) {
                J1 j12 = fVar.f416c;
                J1 j13 = this.f416c;
                if (j13 != null ? j13.equals(j12) : j12 == null) {
                    C0009c0 c0009c0 = fVar.f417d;
                    C0009c0 c0009c02 = this.f417d;
                    if (c0009c02 != null ? c0009c02.equals(c0009c0) : c0009c0 == null) {
                        if (this.f418e.equals(fVar.f418e) && this.f419f.equals(fVar.f419f) && this.f420g == fVar.f420g && this.f421h == fVar.f421h && this.f422i == fVar.f422i && this.j.equals(fVar.j)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f415b.hashCode() ^ 1000003) * (-721379959);
        J1 j12 = this.f416c;
        int hashCode2 = (hashCode ^ (j12 == null ? 0 : j12.hashCode())) * 1000003;
        C0009c0 c0009c0 = this.f417d;
        return ((((((((((((hashCode2 ^ (c0009c0 != null ? c0009c0.hashCode() : 0)) * 1000003) ^ this.f418e.hashCode()) * 1000003) ^ this.f419f.hashCode()) * 1000003) ^ this.f420g) * 1000003) ^ this.f421h) * 1000003) ^ this.f422i) * 1000003) ^ this.j.hashCode();
    }

    public final String toString() {
        return "TakePictureRequest{appExecutor=" + this.f415b + ", inMemoryCallback=null, onDiskCallback=" + this.f416c + ", outputFileOptions=" + this.f417d + ", cropRect=" + this.f418e + ", sensorToBufferTransform=" + this.f419f + ", rotationDegrees=" + this.f420g + ", jpegQuality=" + this.f421h + ", captureMode=" + this.f422i + ", sessionConfigCameraCaptureCallbacks=" + this.j + "}";
    }
}
