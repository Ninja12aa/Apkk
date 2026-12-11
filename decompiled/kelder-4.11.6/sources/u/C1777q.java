package u;

import D.C0087j;
import D.C0100p0;
import D.C0103r0;
import D.C0111v0;
import D.Q0;
import D.V0;
import X2.AbstractC0329u;
import X2.K3;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.util.ArrayMap;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Objects;
import v.RunnableC1801j;

/* renamed from: u.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1777q extends CameraDevice.StateCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12074a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final Object f12075b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f12076c;

    public C1777q(G.k kVar, CameraDevice.StateCallback stateCallback) {
        this.f12076c = kVar;
        this.f12075b = stateCallback;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        switch (this.f12074a) {
            case 0:
                ((C1785z) this.f12076c).t("openCameraConfigAndClose camera closed", null);
                ((androidx.concurrent.futures.k) this.f12075b).b(null);
                break;
            default:
                ((G.k) this.f12076c).execute(new RunnableC1801j(this, cameraDevice, 0));
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.f12074a) {
            case 0:
                ((C1785z) this.f12076c).t("openCameraConfigAndClose camera disconnected", null);
                ((androidx.concurrent.futures.k) this.f12075b).b(null);
                break;
            default:
                ((G.k) this.f12076c).execute(new RunnableC1801j(this, cameraDevice, 1));
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i5) {
        switch (this.f12074a) {
            case 0:
                ((C1785z) this.f12076c).t("openCameraConfigAndClose camera error " + i5, null);
                ((androidx.concurrent.futures.k) this.f12075b).b(null);
                break;
            default:
                ((G.k) this.f12076c).execute(new Y0.a(this, cameraDevice, i5, 7));
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        Object obj = this.f12076c;
        switch (this.f12074a) {
            case 0:
                C1785z c1785z = (C1785z) obj;
                c1785z.t("openCameraConfigAndClose camera opened", null);
                e0 e0Var = new e0(c1785z.f12191w0, new B.D(Collections.EMPTY_LIST), false);
                SurfaceTexture surfaceTexture = new SurfaceTexture(0);
                surfaceTexture.setDefaultBufferSize(640, 480);
                Surface surface = new Surface(surfaceTexture);
                B.A0 a02 = new B.A0(surface);
                H.l.f(a02.f1019e).addListener(new e.c(15, surface, surfaceTexture), AbstractC0329u.a());
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                HashSet hashSet = new HashSet();
                C0100p0 s6 = C0100p0.s();
                ArrayList arrayList = new ArrayList();
                C0103r0 a3 = C0103r0.a();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                B.E e6 = B.E.f71d;
                C.l a6 = C0087j.a(a02);
                a6.f433W = e6;
                linkedHashSet.add(a6.b());
                c1785z.t("Start configAndClose.", null);
                ArrayList arrayList5 = new ArrayList(linkedHashSet);
                ArrayList arrayList6 = new ArrayList(arrayList2);
                ArrayList arrayList7 = new ArrayList(arrayList3);
                ArrayList arrayList8 = new ArrayList(arrayList4);
                ArrayList arrayList9 = new ArrayList(hashSet);
                C0111v0 q2 = C0111v0.q(s6);
                ArrayList arrayList10 = new ArrayList(arrayList);
                V0 v02 = V0.f1005b;
                ArrayMap arrayMap = new ArrayMap();
                ArrayMap arrayMap2 = a3.f1006a;
                for (String str : arrayMap2.keySet()) {
                    arrayMap.put(str, arrayMap2.get(str));
                }
                Q0 q0 = new Q0(arrayList5, arrayList6, arrayList7, arrayList8, new D.O(arrayList9, q2, 1, false, arrayList10, false, new V0(arrayMap), null), null, null, null);
                o0 o0Var = c1785z.q0;
                G.e eVar = (G.e) o0Var.f12062b;
                o0 o0Var2 = (o0) o0Var.f12064d;
                G.k kVar = (G.k) o0Var.f12061a;
                H.d a7 = H.d.a(K3.a(new H.h(e0Var.l(q0, cameraDevice, new w0((B.D) o0Var.f12065e, (B.D) o0Var.f12066f, o0Var2, kVar, eVar, (Handler) o0Var.f12063c)), 0)));
                A.f fVar = new A.f(21, e0Var, a02);
                a7.getClass();
                G.k kVar2 = c1785z.f12166U;
                H.b j = H.l.j(a7, fVar, kVar2);
                Objects.requireNonNull(cameraDevice);
                j.addListener(new com.facebook.appevents.b(13, cameraDevice), kVar2);
                break;
            default:
                ((G.k) obj).execute(new RunnableC1801j(this, cameraDevice, 2));
                break;
        }
    }

    public C1777q(C1785z c1785z, androidx.concurrent.futures.k kVar) {
        this.f12076c = c1785z;
        this.f12075b = kVar;
    }
}
