package u;

import B.E0;
import H.C0079i;
import H.C0081j;
import H.C0090n0;
import H.C0094p0;
import H.C0099s0;
import H.C0111y0;
import H.G0;
import H.R0;
import O2.AbstractC0161a6;
import O2.O0;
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
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1759t extends CameraDevice.StateCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13387a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final Object f13388b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f13389c;

    public C1759t(Executor executor, CameraDevice.StateCallback stateCallback) {
        this.f13389c = executor;
        this.f13388b = stateCallback;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        switch (this.f13387a) {
            case 0:
                ((C1737A) this.f13389c).u("openCameraConfigAndClose camera closed", null);
                ((a0.i) this.f13388b).a(null);
                return;
            default:
                ((Executor) this.f13389c).execute(new v.j(this, cameraDevice, 0));
                return;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.f13387a) {
            case 0:
                ((C1737A) this.f13389c).u("openCameraConfigAndClose camera disconnected", null);
                ((a0.i) this.f13388b).a(null);
                return;
            default:
                ((Executor) this.f13389c).execute(new v.j(this, cameraDevice, 1));
                return;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i6) {
        switch (this.f13387a) {
            case 0:
                ((C1737A) this.f13389c).u("openCameraConfigAndClose camera error " + i6, null);
                ((a0.i) this.f13388b).a(null);
                return;
            default:
                ((Executor) this.f13389c).execute(new J0.a(this, cameraDevice, i6, 7));
                return;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        int i6 = this.f13387a;
        Object obj = this.f13389c;
        switch (i6) {
            case 0:
                C1737A c1737a = (C1737A) obj;
                J.i iVar = c1737a.f13091M;
                c1737a.u("openCameraConfigAndClose camera opened", null);
                T t6 = new T(c1737a.f13086C0, new C0111y0(Collections.EMPTY_LIST), false);
                SurfaceTexture surfaceTexture = new SurfaceTexture(0);
                surfaceTexture.setDefaultBufferSize(640, 480);
                Surface surface = new Surface(surfaceTexture);
                E0 e02 = new E0(surface);
                K.i.d(e02.f1260e).a(new RunnableC1758s(surface, 0, surfaceTexture), O0.a());
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                HashSet hashSet = new HashSet();
                C0090n0 k6 = C0090n0.k();
                ArrayList arrayList = new ArrayList();
                C0094p0 a6 = C0094p0.a();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                C0079i a7 = C0081j.a(e02);
                a7.f1330X = B.E.f107d;
                linkedHashSet.add(a7.b());
                c1737a.u("Start configAndClose.", null);
                ArrayList arrayList5 = new ArrayList(linkedHashSet);
                ArrayList arrayList6 = new ArrayList(arrayList2);
                ArrayList arrayList7 = new ArrayList(arrayList3);
                ArrayList arrayList8 = new ArrayList(arrayList4);
                ArrayList arrayList9 = new ArrayList(hashSet);
                C0099s0 c6 = C0099s0.c(k6);
                ArrayList arrayList10 = new ArrayList(arrayList);
                R0 r02 = R0.f1215b;
                ArrayMap arrayMap = new ArrayMap();
                ArrayMap arrayMap2 = a6.f1216a;
                for (String str : arrayMap2.keySet()) {
                    arrayMap.put(str, arrayMap2.get(str));
                }
                G0 g02 = new G0(arrayList5, arrayList6, arrayList7, arrayList8, new H.S(arrayList9, c6, 1, arrayList10, false, new R0(arrayMap), null), null, null, 0, null);
                l3.q qVar = c1737a.f13116w0;
                K.b g6 = K.i.g(K.d.b(AbstractC0161a6.a(new K.g(t6.m(g02, cameraDevice, new o0((C0111y0) qVar.f11528X, (C0111y0) qVar.f11529Y, (f0) qVar.f11527Q, (J.i) qVar.f11524H, (J.c) qVar.f11525L, (Handler) qVar.f11526M)), 1))), new A.h(t6, 28, e02), iVar);
                Objects.requireNonNull(cameraDevice);
                g6.a(new androidx.lifecycle.G(26, cameraDevice), iVar);
                return;
            default:
                ((Executor) obj).execute(new v.j(this, cameraDevice, 2));
                return;
        }
    }

    public C1759t(C1737A c1737a, a0.i iVar) {
        this.f13389c = c1737a;
        this.f13388b = iVar;
    }
}
