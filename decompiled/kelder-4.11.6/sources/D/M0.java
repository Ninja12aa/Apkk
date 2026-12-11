package D;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import java.util.ArrayList;
import java.util.HashSet;
import t.C1737a;
import u.C1753E;
import u.C1758a0;
import x.AbstractC1845a;
import y.AbstractC1890d;

/* loaded from: classes.dex */
public final class M0 extends L0 {
    public static M0 e(a1 a1Var, Size size) {
        int i5 = 2;
        if (((u.U) a1Var.g(a1.f1051u, null)) == null) {
            throw new IllegalStateException("Implementation is missing option unpacker for " + ((String) a1Var.g(I.l.f2101E, a1Var.toString())));
        }
        M0 m0 = new M0();
        Q0 q0 = (Q0) a1Var.g(a1.f1049s, null);
        C0111v0 c0111v0 = C0111v0.f1184U;
        int i6 = Q0.a().f976g.f954c;
        if (q0 != null) {
            i6 = q0.f976g.f954c;
            for (CameraDevice.StateCallback stateCallback : q0.f972c) {
                ArrayList arrayList = m0.f933c;
                if (!arrayList.contains(stateCallback)) {
                    arrayList.add(stateCallback);
                }
            }
            for (CameraCaptureSession.StateCallback stateCallback2 : q0.f973d) {
                ArrayList arrayList2 = m0.f934d;
                if (!arrayList2.contains(stateCallback2)) {
                    arrayList2.add(stateCallback2);
                }
            }
            m0.f932b.a(q0.f976g.f956e);
            c0111v0 = q0.f976g.f953b;
        }
        N n4 = m0.f932b;
        n4.getClass();
        n4.f944e = C0100p0.v(c0111v0);
        if (a1Var instanceof C0117y0) {
            Rational rational = AbstractC1890d.f12639a;
            if (((PreviewPixelHDRnetQuirk) AbstractC1845a.f12383a.c(PreviewPixelHDRnetQuirk.class)) != null && !AbstractC1890d.f12639a.equals(new Rational(size.getWidth(), size.getHeight()))) {
                C0100p0 s6 = C0100p0.s();
                s6.x(C1737a.J(CaptureRequest.TONEMAP_MODE), 2);
                m0.f932b.c(new C1737a(i5, C0111v0.q(s6)));
            }
        }
        m0.f932b.f942c = ((Integer) a1Var.g(C1737a.f11773U, Integer.valueOf(i6))).intValue();
        CameraDevice.StateCallback stateCallback3 = (CameraDevice.StateCallback) a1Var.g(C1737a.f11775W, new u.Z());
        ArrayList arrayList3 = m0.f933c;
        if (!arrayList3.contains(stateCallback3)) {
            arrayList3.add(stateCallback3);
        }
        CameraCaptureSession.StateCallback stateCallback4 = (CameraCaptureSession.StateCallback) a1Var.g(C1737a.f11776X, new u.X());
        ArrayList arrayList4 = m0.f934d;
        if (!arrayList4.contains(stateCallback4)) {
            arrayList4.add(stateCallback4);
        }
        m0.a(new C1758a0((CameraCaptureSession.CaptureCallback) a1Var.g(C1737a.f11777Y, new C1753E())));
        int j = a1Var.j();
        if (j != 0) {
            N n5 = m0.f932b;
            n5.getClass();
            if (j != 0) {
                ((C0100p0) n5.f944e).x(a1.f1048C, Integer.valueOf(j));
            }
        }
        int r6 = a1Var.r();
        if (r6 != 0) {
            N n6 = m0.f932b;
            n6.getClass();
            if (r6 != 0) {
                ((C0100p0) n6.f944e).x(a1.f1047B, Integer.valueOf(r6));
            }
        }
        C0100p0 s7 = C0100p0.s();
        C0073c c0073c = C1737a.f11778Z;
        s7.x(c0073c, (String) a1Var.g(c0073c, null));
        C0073c c0073c2 = C1737a.f11774V;
        Long l6 = (Long) a1Var.g(c0073c2, -1L);
        l6.getClass();
        s7.x(c0073c2, l6);
        m0.f932b.c(s7);
        m0.f932b.c(A.g.d(a1Var).c());
        return m0;
    }

    public final void a(AbstractC0097o abstractC0097o) {
        this.f932b.b(abstractC0097o);
        ArrayList arrayList = this.f935e;
        if (arrayList.contains(abstractC0097o)) {
            return;
        }
        arrayList.add(abstractC0097o);
    }

    public final void b(S s6) {
        this.f932b.c(s6);
    }

    public final void c(X x6, B.E e6, int i5) {
        C.l a3 = C0087j.a(x6);
        if (e6 == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        a3.f433W = e6;
        a3.f432V = Integer.valueOf(i5);
        this.f931a.add(a3.b());
        ((HashSet) this.f932b.f943d).add(x6);
    }

    public final Q0 d() {
        return new Q0(new ArrayList(this.f931a), new ArrayList(this.f933c), new ArrayList(this.f934d), new ArrayList(this.f935e), this.f932b.d(), this.f936f, this.f937g, this.f938h);
    }
}
