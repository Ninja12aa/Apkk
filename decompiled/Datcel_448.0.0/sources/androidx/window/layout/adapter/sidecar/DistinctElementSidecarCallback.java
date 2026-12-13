package androidx.window.layout.adapter.sidecar;

import android.os.IBinder;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import e2.AbstractC0674a;
import e2.C0679f;
import java.util.WeakHashMap;
import kotlin.jvm.internal.k;

/* loaded from: classes.dex */
public class DistinctElementSidecarCallback implements SidecarInterface.SidecarCallback {

    /* renamed from: b, reason: collision with root package name */
    public SidecarDeviceState f9292b;

    /* renamed from: d, reason: collision with root package name */
    public final C0679f f9294d;

    /* renamed from: e, reason: collision with root package name */
    public final SidecarInterface.SidecarCallback f9295e;

    /* renamed from: a, reason: collision with root package name */
    public final Object f9291a = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final WeakHashMap f9293c = new WeakHashMap();

    public DistinctElementSidecarCallback(C0679f c0679f, SidecarInterface.SidecarCallback sidecarCallback) {
        this.f9294d = c0679f;
        this.f9295e = sidecarCallback;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x001f, code lost:
    
        if (e2.AbstractC0674a.b(r2) == e2.AbstractC0674a.b(r4)) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDeviceStateChanged(SidecarDeviceState sidecarDeviceState) {
        if (sidecarDeviceState == null) {
            return;
        }
        synchronized (this.f9291a) {
            try {
                C0679f c0679f = this.f9294d;
                SidecarDeviceState sidecarDeviceState2 = this.f9292b;
                c0679f.getClass();
                if (!k.a(sidecarDeviceState2, sidecarDeviceState)) {
                    if (sidecarDeviceState2 == null) {
                    }
                    this.f9292b = sidecarDeviceState;
                    this.f9295e.onDeviceStateChanged(sidecarDeviceState);
                }
            } finally {
            }
        }
    }

    public void onWindowLayoutChanged(IBinder iBinder, SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
        boolean b9;
        synchronized (this.f9291a) {
            try {
                SidecarWindowLayoutInfo sidecarWindowLayoutInfo2 = (SidecarWindowLayoutInfo) this.f9293c.get(iBinder);
                this.f9294d.getClass();
                if (k.a(sidecarWindowLayoutInfo2, sidecarWindowLayoutInfo)) {
                    b9 = true;
                } else {
                    if (sidecarWindowLayoutInfo2 != null && sidecarWindowLayoutInfo != null) {
                        b9 = C0679f.b(AbstractC0674a.c(sidecarWindowLayoutInfo2), AbstractC0674a.c(sidecarWindowLayoutInfo));
                    }
                    b9 = false;
                }
                if (b9) {
                    return;
                }
                this.f9293c.put(iBinder, sidecarWindowLayoutInfo);
                this.f9295e.onWindowLayoutChanged(iBinder, sidecarWindowLayoutInfo);
            } finally {
            }
        }
    }
}
