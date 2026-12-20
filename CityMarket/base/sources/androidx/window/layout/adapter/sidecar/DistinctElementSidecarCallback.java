package androidx.window.layout.adapter.sidecar;

import android.os.IBinder;
import androidx.annotation.NonNull;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class DistinctElementSidecarCallback implements SidecarInterface.SidecarCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f15989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SidecarDeviceState f15990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakHashMap f15991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final K1.a f15992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SidecarInterface.SidecarCallback f15993e;

    public DistinctElementSidecarCallback(@NonNull K1.a aVar, @NonNull SidecarInterface.SidecarCallback sidecarCallback) {
        this.f15989a = new Object();
        this.f15991c = new WeakHashMap();
        this.f15992d = aVar;
        this.f15993e = sidecarCallback;
    }

    public DistinctElementSidecarCallback(@NonNull SidecarInterface.SidecarCallback sidecarCallback) {
        this.f15989a = new Object();
        this.f15991c = new WeakHashMap();
        this.f15992d = new K1.a();
        this.f15993e = sidecarCallback;
    }

    public void onDeviceStateChanged(@NonNull SidecarDeviceState sidecarDeviceState) {
        if (sidecarDeviceState == null) {
            return;
        }
        synchronized (this.f15989a) {
            try {
                K1.a aVar = this.f15992d;
                SidecarDeviceState sidecarDeviceState2 = this.f15990b;
                aVar.getClass();
                if (K1.a.a(sidecarDeviceState2, sidecarDeviceState)) {
                    return;
                }
                this.f15990b = sidecarDeviceState;
                this.f15993e.onDeviceStateChanged(sidecarDeviceState);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onWindowLayoutChanged(@NonNull IBinder iBinder, @NonNull SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
        synchronized (this.f15989a) {
            try {
                SidecarWindowLayoutInfo sidecarWindowLayoutInfo2 = (SidecarWindowLayoutInfo) this.f15991c.get(iBinder);
                this.f15992d.getClass();
                if (K1.a.d(sidecarWindowLayoutInfo2, sidecarWindowLayoutInfo)) {
                    return;
                }
                this.f15991c.put(iBinder, sidecarWindowLayoutInfo);
                this.f15993e.onWindowLayoutChanged(iBinder, sidecarWindowLayoutInfo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
