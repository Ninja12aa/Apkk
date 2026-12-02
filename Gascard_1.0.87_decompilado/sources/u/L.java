package u;

import android.hardware.camera2.CameraDevice;
import io.flutter.plugin.platform.RunnableC1060f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class L extends CameraDevice.StateCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13142a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f13143b;

    public L(f0 f0Var) {
        this.f13142a = 1;
        this.f13143b = f0Var;
    }

    public void a() {
        ArrayList k6;
        synchronized (((f0) this.f13143b).f13240L) {
            k6 = ((f0) this.f13143b).k();
            ((LinkedHashSet) ((f0) this.f13143b).f13243X).clear();
            ((LinkedHashSet) ((f0) this.f13143b).f13241M).clear();
            ((LinkedHashSet) ((f0) this.f13143b).f13242Q).clear();
        }
        Iterator it = k6.iterator();
        while (it.hasNext()) {
            o0 o0Var = (o0) it.next();
            synchronized (o0Var.f13340a) {
                try {
                    List list = o0Var.f13349k;
                    if (list != null) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            ((H.Y) it2.next()).b();
                        }
                        o0Var.f13349k = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            o0Var.f13359u.f();
        }
    }

    public void b() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (((f0) this.f13143b).f13240L) {
            linkedHashSet.addAll((LinkedHashSet) ((f0) this.f13143b).f13243X);
            linkedHashSet.addAll((LinkedHashSet) ((f0) this.f13143b).f13241M);
        }
        ((J.i) ((f0) this.f13143b).f13239H).execute(new androidx.lifecycle.G(29, linkedHashSet));
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        switch (this.f13142a) {
            case 0:
                Iterator it = ((ArrayList) this.f13143b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onClosed(cameraDevice);
                }
                return;
            default:
                b();
                a();
                return;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.f13142a) {
            case 0:
                Iterator it = ((ArrayList) this.f13143b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onDisconnected(cameraDevice);
                }
                return;
            default:
                b();
                a();
                return;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i6) {
        switch (this.f13142a) {
            case 0:
                Iterator it = ((ArrayList) this.f13143b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onError(cameraDevice, i6);
                }
                return;
            default:
                b();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                synchronized (((f0) this.f13143b).f13240L) {
                    linkedHashSet.addAll((LinkedHashSet) ((f0) this.f13143b).f13243X);
                    linkedHashSet.addAll((LinkedHashSet) ((f0) this.f13143b).f13241M);
                }
                ((J.i) ((f0) this.f13143b).f13239H).execute(new RunnableC1060f(linkedHashSet, i6, 2));
                a();
                return;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        switch (this.f13142a) {
            case 0:
                Iterator it = ((ArrayList) this.f13143b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onOpened(cameraDevice);
                }
                return;
            default:
                return;
        }
    }

    public L(ArrayList arrayList) {
        this.f13142a = 0;
        this.f13143b = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CameraDevice.StateCallback stateCallback = (CameraDevice.StateCallback) it.next();
            if (!(stateCallback instanceof M)) {
                ((ArrayList) this.f13143b).add(stateCallback);
            }
        }
    }

    private final void c(CameraDevice cameraDevice) {
    }
}
