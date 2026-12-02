package H;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import java.util.ArrayList;
import java.util.HashSet;
import t.C1688a;
import x.AbstractC1880a;
import y.AbstractC1911d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class B0 extends A0 {
    /* JADX WARN: Type inference failed for: r0v4, types: [H.A0, H.B0] */
    public static B0 d(W0 w02, Size size) {
        if (((u.H) w02.h(W0.f1247v, null)) != null) {
            ?? a02 = new A0();
            G0 g02 = (G0) w02.h(W0.f1245t, null);
            C0099s0 c0099s0 = C0099s0.f1366M;
            int i6 = G0.a().f1167g.f1221c;
            if (g02 != null) {
                i6 = g02.f1167g.f1221c;
                for (CameraDevice.StateCallback stateCallback : g02.f1163c) {
                    ArrayList arrayList = a02.f1135c;
                    if (!arrayList.contains(stateCallback)) {
                        arrayList.add(stateCallback);
                    }
                }
                for (CameraCaptureSession.StateCallback stateCallback2 : g02.f1164d) {
                    ArrayList arrayList2 = a02.f1136d;
                    if (!arrayList2.contains(stateCallback2)) {
                        arrayList2.add(stateCallback2);
                    }
                }
                a02.f1134b.a(g02.f1167g.f1222d);
                c0099s0 = g02.f1167g.f1220b;
            }
            B.w0 w0Var = a02.f1134b;
            w0Var.getClass();
            w0Var.f328Q = C0090n0.p(c0099s0);
            int i7 = 0;
            if (w02 instanceof C0101t0) {
                Rational rational = AbstractC1911d.f14092a;
                if (((PreviewPixelHDRnetQuirk) AbstractC1880a.f13997a.b(PreviewPixelHDRnetQuirk.class)) != null && !AbstractC1911d.f14092a.equals(new Rational(size.getWidth(), size.getHeight()))) {
                    C0090n0 k6 = C0090n0.k();
                    k6.r(C1688a.Y(CaptureRequest.TONEMAP_MODE), 2);
                    a02.f1134b.c(new A.j(i7, C0099s0.c(k6)));
                }
            }
            a02.f1134b.f325H = ((Integer) w02.h(C1688a.f12855M, Integer.valueOf(i6))).intValue();
            CameraDevice.StateCallback stateCallback3 = (CameraDevice.StateCallback) w02.h(C1688a.f12857X, new CameraDevice.StateCallback());
            ArrayList arrayList3 = a02.f1135c;
            if (!arrayList3.contains(stateCallback3)) {
                arrayList3.add(stateCallback3);
            }
            CameraCaptureSession.StateCallback stateCallback4 = (CameraCaptureSession.StateCallback) w02.h(C1688a.f12858Y, new CameraCaptureSession.StateCallback());
            ArrayList arrayList4 = a02.f1136d;
            if (!arrayList4.contains(stateCallback4)) {
                arrayList4.add(stateCallback4);
            }
            u.O o6 = new u.O((CameraCaptureSession.CaptureCallback) w02.h(C1688a.f12859Z, new CameraCaptureSession.CaptureCallback()));
            a02.f1134b.b(o6);
            ArrayList arrayList5 = a02.f1137e;
            if (!arrayList5.contains(o6)) {
                arrayList5.add(o6);
            }
            C0075g c0075g = W0.f1242F;
            Integer num = (Integer) w02.h(c0075g, 0);
            int intValue = num.intValue();
            if (intValue != 0) {
                B.w0 w0Var2 = a02.f1134b;
                w0Var2.getClass();
                if (intValue != 0) {
                    ((C0090n0) w0Var2.f328Q).r(c0075g, num);
                }
            }
            int D4 = w02.D();
            if (D4 != 0) {
                B.w0 w0Var3 = a02.f1134b;
                w0Var3.getClass();
                if (D4 != 0) {
                    ((C0090n0) w0Var3.f328Q).r(W0.f1241E, Integer.valueOf(D4));
                }
            }
            C0090n0 k7 = C0090n0.k();
            C0075g c0075g2 = C1688a.f12860a0;
            k7.r(c0075g2, (String) w02.h(c0075g2, null));
            C0075g c0075g3 = C1688a.f12856Q;
            Long l4 = (Long) w02.h(c0075g3, -1L);
            l4.getClass();
            k7.r(c0075g3, l4);
            a02.f1134b.c(k7);
            a02.f1134b.c(A.i.d(w02).c());
            return a02;
        }
        throw new IllegalStateException("Implementation is missing option unpacker for " + ((String) w02.h(L.l.f1741K, w02.toString())));
    }

    public final void a(U u6) {
        this.f1134b.c(u6);
    }

    public final void b(Y y2, B.E e5, int i6) {
        C0079i a6 = C0081j.a(y2);
        if (e5 != null) {
            a6.f1330X = e5;
            a6.f1328M = Integer.valueOf(i6);
            this.f1133a.add(a6.b());
            ((HashSet) this.f1134b.f327M).add(y2);
            return;
        }
        throw new NullPointerException("Null dynamicRange");
    }

    public final G0 c() {
        return new G0(new ArrayList(this.f1133a), new ArrayList(this.f1135c), new ArrayList(this.f1136d), new ArrayList(this.f1137e), this.f1134b.d(), this.f1138f, this.f1139g, this.f1140h, this.f1141i);
    }
}
