package u;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class Y extends CameraDevice.StateCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11923a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11924b;

    public Y(o0 o0Var) {
        this.f11923a = 1;
        this.f11924b = o0Var;
    }

    public void a() {
        ArrayList g2;
        synchronized (((o0) this.f11924b).f12062b) {
            g2 = ((o0) this.f11924b).g();
            ((LinkedHashSet) ((o0) this.f11924b).f12065e).clear();
            ((LinkedHashSet) ((o0) this.f11924b).f12063c).clear();
            ((LinkedHashSet) ((o0) this.f11924b).f12064d).clear();
        }
        Iterator it = g2.iterator();
        while (it.hasNext()) {
            w0 w0Var = (w0) it.next();
            synchronized (w0Var.f12125a) {
                try {
                    List list = w0Var.f12134k;
                    if (list != null) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            ((D.X) it2.next()).b();
                        }
                        w0Var.f12134k = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            w0Var.f12144u.f();
        }
    }

    public void b() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (((o0) this.f11924b).f12062b) {
            linkedHashSet.addAll((LinkedHashSet) ((o0) this.f11924b).f12065e);
            linkedHashSet.addAll((LinkedHashSet) ((o0) this.f11924b).f12063c);
        }
        ((G.k) ((o0) this.f11924b).f12061a).execute(new com.facebook.appevents.b(18, linkedHashSet));
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        switch (this.f11923a) {
            case 0:
                Iterator it = ((ArrayList) this.f11924b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onClosed(cameraDevice);
                }
                break;
            default:
                b();
                a();
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.f11923a) {
            case 0:
                Iterator it = ((ArrayList) this.f11924b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onDisconnected(cameraDevice);
                }
                break;
            default:
                b();
                a();
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i5) {
        switch (this.f11923a) {
            case 0:
                Iterator it = ((ArrayList) this.f11924b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onError(cameraDevice, i5);
                }
                return;
            default:
                b();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                synchronized (((o0) this.f11924b).f12062b) {
                    linkedHashSet.addAll((LinkedHashSet) ((o0) this.f11924b).f12065e);
                    linkedHashSet.addAll((LinkedHashSet) ((o0) this.f11924b).f12063c);
                }
                ((G.k) ((o0) this.f11924b).f12061a).execute(new V.r(linkedHashSet, i5, 4));
                a();
                return;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        switch (this.f11923a) {
            case 0:
                Iterator it = ((ArrayList) this.f11924b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onOpened(cameraDevice);
                }
                break;
        }
    }

    public Y(ArrayList arrayList) {
        this.f11923a = 0;
        this.f11924b = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CameraDevice.StateCallback stateCallback = (CameraDevice.StateCallback) it.next();
            if (!(stateCallback instanceof Z)) {
                ((ArrayList) this.f11924b).add(stateCallback);
            }
        }
    }

    private final void c(CameraDevice cameraDevice) {
    }
}
