package u;

import B.C0028p;
import D.C0100p0;
import D.C0111v0;
import X2.K3;
import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Build;
import android.util.Log;
import android.util.Rational;
import androidx.camera.camera2.internal.compat.quirk.AfRegionFlipHorizontallyQuirk;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import t.C1737a;

/* loaded from: classes.dex */
public final class l0 {

    /* renamed from: u, reason: collision with root package name */
    public static final MeteringRectangle[] f12025u = new MeteringRectangle[0];

    /* renamed from: a, reason: collision with root package name */
    public final C1772l f12026a;

    /* renamed from: b, reason: collision with root package name */
    public final G.k f12027b;

    /* renamed from: c, reason: collision with root package name */
    public final G.e f12028c;

    /* renamed from: f, reason: collision with root package name */
    public final i1.n f12031f;

    /* renamed from: i, reason: collision with root package name */
    public ScheduledFuture f12034i;
    public ScheduledFuture j;

    /* renamed from: o, reason: collision with root package name */
    public MeteringRectangle[] f12039o;

    /* renamed from: p, reason: collision with root package name */
    public MeteringRectangle[] f12040p;

    /* renamed from: q, reason: collision with root package name */
    public MeteringRectangle[] f12041q;

    /* renamed from: r, reason: collision with root package name */
    public androidx.concurrent.futures.k f12042r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f12043s;

    /* renamed from: t, reason: collision with root package name */
    public k0 f12044t;

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f12029d = false;

    /* renamed from: e, reason: collision with root package name */
    public volatile Rational f12030e = null;

    /* renamed from: g, reason: collision with root package name */
    public boolean f12032g = false;

    /* renamed from: h, reason: collision with root package name */
    public Integer f12033h = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f12035k = 0;

    /* renamed from: l, reason: collision with root package name */
    public boolean f12036l = false;

    /* renamed from: m, reason: collision with root package name */
    public int f12037m = 1;

    /* renamed from: n, reason: collision with root package name */
    public h0 f12038n = null;

    public l0(C1772l c1772l, G.e eVar, G.k kVar, B.D d4) {
        MeteringRectangle[] meteringRectangleArr = f12025u;
        this.f12039o = meteringRectangleArr;
        this.f12040p = meteringRectangleArr;
        this.f12041q = meteringRectangleArr;
        this.f12042r = null;
        this.f12043s = false;
        this.f12044t = null;
        this.f12026a = c1772l;
        this.f12027b = kVar;
        this.f12028c = eVar;
        this.f12031f = new i1.n(26, d4);
    }

    public final void a(boolean z2, boolean z6) {
        if (this.f12029d) {
            D.N n4 = new D.N();
            n4.f941b = true;
            n4.f942c = this.f12037m;
            C0100p0 s6 = C0100p0.s();
            if (z2) {
                s6.x(C1737a.J(CaptureRequest.CONTROL_AF_TRIGGER), 2);
            }
            if (z6) {
                s6.x(C1737a.J(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER), 2);
            }
            n4.c(new C1737a(2, C0111v0.q(s6)));
            this.f12026a.A(Collections.singletonList(n4.d()));
        }
    }

    public final void b() {
        C1772l c1772l = this.f12026a;
        c1772l.y(null);
        c1772l.y(this.f12038n);
        androidx.concurrent.futures.k kVar = this.f12042r;
        if (kVar != null) {
            kVar.d(new C0028p("Cancelled by cancelFocusAndMetering()", 0));
            this.f12042r = null;
        }
        ScheduledFuture scheduledFuture = this.f12034i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f12034i = null;
        }
        ScheduledFuture scheduledFuture2 = this.j;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(true);
            this.j = null;
        }
        if (this.f12039o.length > 0) {
            a(true, false);
        }
        MeteringRectangle[] meteringRectangleArr = f12025u;
        this.f12039o = meteringRectangleArr;
        this.f12040p = meteringRectangleArr;
        this.f12041q = meteringRectangleArr;
        this.f12032g = false;
        c1772l.B();
    }

    public final ListenableFuture c(boolean z2) {
        int i5 = Build.VERSION.SDK_INT;
        H.n nVar = H.n.f1756U;
        if (i5 < 28) {
            Log.d("FocusMeteringControl", "CONTROL_AE_MODE_ON_EXTERNAL_FLASH is not supported in API " + i5);
            return nVar;
        }
        if (C1772l.t(this.f12026a.f12005e, 5) != 5) {
            Log.d("FocusMeteringControl", "CONTROL_AE_MODE_ON_EXTERNAL_FLASH is not supported in this device");
            return nVar;
        }
        Log.d("FocusMeteringControl", "enableExternalFlashAeMode: CONTROL_AE_MODE_ON_EXTERNAL_FLASH supported");
        return K3.a(new j0(this, z2, 0));
    }

    public final List d(List list, int i5, Rational rational, Rect rect, int i6) {
        if (list.isEmpty() || i5 == 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        Rational rational2 = new Rational(rect.width(), rect.height());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            B.o0 o0Var = (B.o0) it.next();
            if (arrayList.size() == i5) {
                break;
            }
            float f6 = o0Var.f253a;
            if (f6 >= 0.0f && f6 <= 1.0f) {
                float f7 = o0Var.f254b;
                if (f7 >= 0.0f && f7 <= 1.0f) {
                    PointF pointF = (i6 == 1 && ((B.D) this.f12031f.f9994T).b(AfRegionFlipHorizontallyQuirk.class)) ? new PointF(1.0f - f6, f7) : new PointF(f6, f7);
                    if (!rational.equals(rational2)) {
                        if (rational.compareTo(rational2) > 0) {
                            float doubleValue = (float) (rational.doubleValue() / rational2.doubleValue());
                            pointF.y = (1.0f / doubleValue) * (((float) ((doubleValue - 1.0d) / 2.0d)) + pointF.y);
                        } else {
                            float doubleValue2 = (float) (rational2.doubleValue() / rational.doubleValue());
                            pointF.x = (1.0f / doubleValue2) * (((float) ((doubleValue2 - 1.0d) / 2.0d)) + pointF.x);
                        }
                    }
                    int width = (int) ((pointF.x * rect.width()) + rect.left);
                    int height = (int) ((pointF.y * rect.height()) + rect.top);
                    int width2 = ((int) (rect.width() * 0.15f)) / 2;
                    int height2 = ((int) (0.15f * rect.height())) / 2;
                    Rect rect2 = new Rect(width - width2, height - height2, width + width2, height + height2);
                    rect2.left = Math.min(Math.max(rect2.left, rect.left), rect.right);
                    rect2.right = Math.min(Math.max(rect2.right, rect.left), rect.right);
                    rect2.top = Math.min(Math.max(rect2.top, rect.top), rect.bottom);
                    rect2.bottom = Math.min(Math.max(rect2.bottom, rect.top), rect.bottom);
                    MeteringRectangle meteringRectangle = new MeteringRectangle(rect2, 1000);
                    if (meteringRectangle.getWidth() != 0 && meteringRectangle.getHeight() != 0) {
                        arrayList.add(meteringRectangle);
                    }
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final void e(androidx.concurrent.futures.k kVar) {
        B5.a.b("FocusMeteringControl", "triggerAePrecapture");
        if (!this.f12029d) {
            kVar.d(new C0028p("Camera is not active.", 0));
            return;
        }
        D.N n4 = new D.N();
        n4.f942c = this.f12037m;
        n4.f941b = true;
        C0100p0 s6 = C0100p0.s();
        s6.x(C1737a.J(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER), 1);
        n4.c(new C1737a(2, C0111v0.q(s6)));
        n4.b(new L(1, kVar));
        this.f12026a.A(Collections.singletonList(n4.d()));
    }

    public final void f(boolean z2) {
        if (this.f12029d) {
            D.N n4 = new D.N();
            n4.f942c = this.f12037m;
            n4.f941b = true;
            C0100p0 s6 = C0100p0.s();
            s6.x(C1737a.J(CaptureRequest.CONTROL_AF_TRIGGER), 1);
            if (z2) {
                CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
                Integer valueOf = Integer.valueOf(C1772l.t(this.f12026a.f12005e, 1));
                s6.w(C1737a.J(key), D.Q.f965T, valueOf);
            }
            n4.c(new C1737a(2, C0111v0.q(s6)));
            n4.b(new C.k(1));
            this.f12026a.A(Collections.singletonList(n4.d()));
        }
    }
}
