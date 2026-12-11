package u;

import B.C0028p;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.util.Range;
import v.C1800i;

/* renamed from: u.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1759b implements B0 {

    /* renamed from: S, reason: collision with root package name */
    public final C1800i f11926S;

    /* renamed from: T, reason: collision with root package name */
    public final Range f11927T;

    /* renamed from: V, reason: collision with root package name */
    public androidx.concurrent.futures.k f11929V;

    /* renamed from: X, reason: collision with root package name */
    public final boolean f11931X;

    /* renamed from: U, reason: collision with root package name */
    public float f11928U = 1.0f;

    /* renamed from: W, reason: collision with root package name */
    public float f11930W = 1.0f;

    public C1759b(C1800i c1800i) {
        CameraCharacteristics.Key key;
        CameraCharacteristics.Key key2;
        boolean z2 = false;
        this.f11931X = false;
        this.f11926S = c1800i;
        key = CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE;
        this.f11927T = (Range) c1800i.a(key);
        if (Build.VERSION.SDK_INT >= 34) {
            i1.n nVar = c1800i.f12219b;
            key2 = CameraCharacteristics.CONTROL_AVAILABLE_SETTINGS_OVERRIDES;
            int[] iArr = (int[]) ((CameraCharacteristics) nVar.f9994T).get(key2);
            if (iArr != null) {
                int length = iArr.length;
                int i5 = 0;
                while (true) {
                    if (i5 >= length) {
                        break;
                    }
                    if (iArr[i5] == 1) {
                        z2 = true;
                        break;
                    }
                    i5++;
                }
            }
        }
        this.f11931X = z2;
    }

    @Override // u.B0
    public final void a(TotalCaptureResult totalCaptureResult) {
        CaptureRequest.Key key;
        Float f6;
        if (this.f11929V != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            if (request == null) {
                f6 = null;
            } else {
                key = CaptureRequest.CONTROL_ZOOM_RATIO;
                f6 = (Float) request.get(key);
            }
            if (f6 == null) {
                return;
            }
            if (this.f11930W == f6.floatValue()) {
                this.f11929V.b(null);
                this.f11929V = null;
            }
        }
    }

    @Override // u.B0
    public final void b(float f6, androidx.concurrent.futures.k kVar) {
        this.f11928U = f6;
        androidx.concurrent.futures.k kVar2 = this.f11929V;
        if (kVar2 != null) {
            kVar2.d(new C0028p("There is a new zoomRatio being set", 0));
        }
        this.f11930W = this.f11928U;
        this.f11929V = kVar;
    }

    @Override // u.B0
    public final void c(A.g gVar) {
        CaptureRequest.Key key;
        CaptureRequest.Key key2;
        key = CaptureRequest.CONTROL_ZOOM_RATIO;
        gVar.e(key, Float.valueOf(this.f11928U));
        if (!this.f11931X || Build.VERSION.SDK_INT < 34) {
            return;
        }
        key2 = CaptureRequest.CONTROL_SETTINGS_OVERRIDE;
        gVar.e(key2, 1);
    }

    @Override // u.B0
    public final Rect d() {
        Rect rect = (Rect) this.f11926S.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        rect.getClass();
        return rect;
    }

    @Override // u.B0
    public final float f() {
        return ((Float) this.f11927T.getUpper()).floatValue();
    }

    @Override // u.B0
    public final float j() {
        return ((Float) this.f11927T.getLower()).floatValue();
    }

    @Override // u.B0
    public final void l() {
        this.f11928U = 1.0f;
        androidx.concurrent.futures.k kVar = this.f11929V;
        if (kVar != null) {
            kVar.d(new C0028p("Camera is not active.", 0));
            this.f11929V = null;
        }
    }
}
