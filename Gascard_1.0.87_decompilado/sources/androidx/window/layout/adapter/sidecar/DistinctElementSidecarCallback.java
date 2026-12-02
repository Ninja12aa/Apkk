package androidx.window.layout.adapter.sidecar;

import G5.i;
import Z0.b;
import Z0.g;
import android.os.IBinder;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class DistinctElementSidecarCallback implements SidecarInterface.SidecarCallback {

    /* renamed from: b, reason: collision with root package name */
    public SidecarDeviceState f6167b;

    /* renamed from: d, reason: collision with root package name */
    public final g f6169d;

    /* renamed from: e, reason: collision with root package name */
    public final SidecarInterface.SidecarCallback f6170e;

    /* renamed from: a, reason: collision with root package name */
    public final Object f6166a = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final WeakHashMap f6168c = new WeakHashMap();

    public DistinctElementSidecarCallback(g gVar, SidecarInterface.SidecarCallback sidecarCallback) {
        this.f6169d = gVar;
        this.f6170e = sidecarCallback;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x001f, code lost:
    
        if (Z0.b.b(r2) == Z0.b.b(r4)) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDeviceStateChanged(SidecarDeviceState sidecarDeviceState) {
        if (sidecarDeviceState == null) {
            return;
        }
        synchronized (this.f6166a) {
            try {
                g gVar = this.f6169d;
                SidecarDeviceState sidecarDeviceState2 = this.f6167b;
                gVar.getClass();
                if (!i.a(sidecarDeviceState2, sidecarDeviceState)) {
                    if (sidecarDeviceState2 == null) {
                    }
                    this.f6167b = sidecarDeviceState;
                    this.f6170e.onDeviceStateChanged(sidecarDeviceState);
                }
            } finally {
            }
        }
    }

    public void onWindowLayoutChanged(IBinder iBinder, SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
        boolean b6;
        synchronized (this.f6166a) {
            try {
                SidecarWindowLayoutInfo sidecarWindowLayoutInfo2 = (SidecarWindowLayoutInfo) this.f6168c.get(iBinder);
                this.f6169d.getClass();
                if (i.a(sidecarWindowLayoutInfo2, sidecarWindowLayoutInfo)) {
                    b6 = true;
                } else {
                    if (sidecarWindowLayoutInfo2 != null && sidecarWindowLayoutInfo != null) {
                        b6 = g.b(b.c(sidecarWindowLayoutInfo2), b.c(sidecarWindowLayoutInfo));
                    }
                    b6 = false;
                }
                if (b6) {
                    return;
                }
                this.f6168c.put(iBinder, sidecarWindowLayoutInfo);
                this.f6170e.onWindowLayoutChanged(iBinder, sidecarWindowLayoutInfo);
            } finally {
            }
        }
    }
}
