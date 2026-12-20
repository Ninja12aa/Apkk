package p380y;

import C.k;
import E.C0575p;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Log;
import android.util.Range;
import androidx.camera.camera2.compat.quirk.ControlZoomRatioRangeAssertionErrorQuirk;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.camera2.impl.InterfaceC1334q;
import androidx.camera.camera2.pipe.g;
import androidx.camera.core.h0;
import dagger.internal.d;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p174kotlin.jvm.internal.Intrinsics;
import p396z.c;

/* JADX INFO: compiled from: ZoomCompat_Bindings_Companion_ProvideZoomCompatFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class t implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<InterfaceC1334q> f37631a;

    private t(d<InterfaceC1334q> dVar) {
        this.f37631a = dVar;
    }

    public static s a(InterfaceC1334q cameraProperties) {
        Range range;
        Float fValueOf;
        Float fValueOf2;
        s.a.f37630a.getClass();
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        if ("robolectric".equals(Build.FINGERPRINT)) {
            o.f37622b.getClass();
            List<CameraCharacteristics.Key<Rect>> list = o.f37623c;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    CameraCharacteristics.Key key = (CameraCharacteristics.Key) it.next();
                    String str = C1306c.f12063a;
                    if (h0.e(5, "CXCP")) {
                        Log.w(C1306c.f12063a, "Failed to read " + key + " for zoom features.");
                    }
                    g f12302c = cameraProperties.getF12302c();
                    Intrinsics.c(key);
                    if (f12302c.l0(key) == null) {
                        return new o(cameraProperties);
                    }
                }
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            g f12302c2 = cameraProperties.getF12302c();
            Intrinsics.checkNotNullParameter(f12302c2, "<this>");
            try {
                CameraCharacteristics.Key CONTROL_ZOOM_RATIO_RANGE = CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE;
                Intrinsics.checkNotNullExpressionValue(CONTROL_ZOOM_RATIO_RANGE, "CONTROL_ZOOM_RATIO_RANGE");
                Range range2 = (Range) f12302c2.l0(CONTROL_ZOOM_RATIO_RANGE);
                if (range2 == null) {
                    String str2 = C1306c.f12063a;
                    if (h0.e(5, "CXCP")) {
                        Log.w(C1306c.f12063a, "Failed to read CONTROL_ZOOM_RATIO_RANGE for " + ((Object) C0575p.c(f12302c2.getF12756a())) + '!');
                    }
                    range = new Range(Float.valueOf(1.0f), Float.valueOf(1.0f));
                } else {
                    k kVar = k.f909a;
                    Object lower = range2.getLower();
                    Intrinsics.checkNotNullExpressionValue(lower, "getLower(...)");
                    float fFloatValue = ((Number) lower).floatValue();
                    kVar.getClass();
                    if (k.a(fFloatValue) || ((Number) range2.getLower()).floatValue() < 0.0f) {
                        String str3 = C1306c.f12063a;
                        if (h0.e(5, "CXCP")) {
                            Log.w(C1306c.f12063a, "Invalid lower zoom range detected: " + range2.getLower());
                        }
                        fValueOf = Float.valueOf(1.0f);
                    } else {
                        fValueOf = (Float) range2.getLower();
                    }
                    Object upper = range2.getUpper();
                    Intrinsics.checkNotNullExpressionValue(upper, "getUpper(...)");
                    if (k.a(((Number) upper).floatValue()) || ((Number) range2.getUpper()).floatValue() < 0.0f) {
                        String str4 = C1306c.f12063a;
                        if (h0.e(5, "CXCP")) {
                            Log.w(C1306c.f12063a, "Invalid upper zoom range detected: " + range2.getUpper());
                        }
                        fValueOf2 = Float.valueOf(1.0f);
                    } else {
                        fValueOf2 = (Float) range2.getUpper();
                    }
                    range = new Range(fValueOf, fValueOf2);
                }
            } catch (AssertionError e10) {
                c.f38130a.getClass();
                if (c.a(ControlZoomRatioRangeAssertionErrorQuirk.class) != null) {
                    String str5 = C1306c.f12063a;
                    if (h0.e(3, "CXCP")) {
                        Log.d(C1306c.f12063a, "Device is known to throw an exception while retrieving the value for CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE. CONTROL_ZOOM_RATIO_RANGE is not supported. [Manufacturer: " + Build.MANUFACTURER + ", Model: " + Build.MODEL + ", API Level: " + Build.VERSION.SDK_INT + "].");
                    }
                } else {
                    String str6 = C1306c.f12063a;
                    if (h0.e(6, "CXCP")) {
                        Log.e(C1306c.f12063a, "Exception thrown while retrieving the value for CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE on devices not known to throw exceptions during this operation. Please file an issue at https://issuetracker.google.com/issues/new?component=618491&template=1257717 with this error message [Manufacturer: " + Build.MANUFACTURER + ", Model: " + Build.MODEL + ", API Level: " + Build.VERSION.SDK_INT + "]. CONTROL_ZOOM_RATIO_RANGE is not available.", e10);
                    }
                }
                if (h0.e(5, "CXCP")) {
                    Log.w(C1306c.f12063a, "AssertionError: failed to get CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE", e10);
                }
                range = null;
            }
            if (range != null) {
                return new a(cameraProperties, range);
            }
        }
        return new g(cameraProperties);
    }

    @Override // Yc.a
    public final Object get() {
        return a(this.f37631a.get());
    }
}
