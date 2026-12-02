package u;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1741a implements w0 {

    /* renamed from: H, reason: collision with root package name */
    public final v.i f13201H;

    /* renamed from: L, reason: collision with root package name */
    public final Range f13202L;

    /* renamed from: Q, reason: collision with root package name */
    public a0.i f13204Q;

    /* renamed from: Y, reason: collision with root package name */
    public final boolean f13206Y;

    /* renamed from: M, reason: collision with root package name */
    public float f13203M = 1.0f;

    /* renamed from: X, reason: collision with root package name */
    public float f13205X = 1.0f;

    public C1741a(v.i iVar) {
        CameraCharacteristics.Key key;
        this.f13206Y = false;
        this.f13201H = iVar;
        key = CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE;
        this.f13202L = (Range) iVar.a(key);
        this.f13206Y = iVar.f();
    }

    @Override // u.w0
    public final void b(TotalCaptureResult totalCaptureResult) {
        CaptureRequest.Key key;
        Float f2;
        if (this.f13204Q != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            if (request != null) {
                key = CaptureRequest.CONTROL_ZOOM_RATIO;
                f2 = (Float) request.get(key);
            } else {
                f2 = null;
            }
            if (f2 != null) {
                if (this.f13205X == f2.floatValue()) {
                    this.f13204Q.a(null);
                    this.f13204Q = null;
                }
            }
        }
    }

    @Override // u.w0
    public final void d(float f2, a0.i iVar) {
        this.f13203M = f2;
        a0.i iVar2 = this.f13204Q;
        if (iVar2 != null) {
            iVar2.b(new Exception("There is a new zoomRatio being set"));
        }
        this.f13205X = this.f13203M;
        this.f13204Q = iVar;
    }

    @Override // u.w0
    public final Rect e() {
        Rect rect = (Rect) this.f13201H.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        rect.getClass();
        return rect;
    }

    @Override // u.w0
    public final float f() {
        return ((Float) this.f13202L.getUpper()).floatValue();
    }

    @Override // u.w0
    public final float g() {
        return ((Float) this.f13202L.getLower()).floatValue();
    }

    @Override // u.w0
    public final void h(B.M m6) {
        CaptureRequest.Key key;
        key = CaptureRequest.CONTROL_ZOOM_RATIO;
        Float valueOf = Float.valueOf(this.f13203M);
        H.T t6 = H.T.REQUIRED;
        m6.c(key, valueOf, t6);
        if (this.f13206Y) {
            H.O.l(m6, t6);
        }
    }

    @Override // u.w0
    public final void i() {
        this.f13203M = 1.0f;
        a0.i iVar = this.f13204Q;
        if (iVar != null) {
            iVar.b(new Exception("Camera is not active."));
            this.f13204Q = null;
        }
    }
}
