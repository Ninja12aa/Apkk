package V;

import D.AbstractC0097o;
import D.InterfaceC0110v;
import D.M0;
import X2.AbstractC0329u;
import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class K extends AbstractC0097o {

    /* renamed from: a, reason: collision with root package name */
    public boolean f3288a = true;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f3289b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.concurrent.futures.k f3290c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ M0 f3291d;

    public K(AtomicBoolean atomicBoolean, androidx.concurrent.futures.k kVar, M0 m0) {
        this.f3289b = atomicBoolean;
        this.f3290c = kVar;
        this.f3291d = m0;
    }

    @Override // D.AbstractC0097o
    public final void b(int i5, InterfaceC0110v interfaceC0110v) {
        Object obj;
        if (this.f3288a) {
            this.f3288a = false;
            B5.a.b("VideoCapture", "cameraCaptureResult timestampNs = " + interfaceC0110v.c() + ", current system uptimeMs = " + SystemClock.uptimeMillis() + ", current system realtimeMs = " + SystemClock.elapsedRealtime());
        }
        AtomicBoolean atomicBoolean = this.f3289b;
        if (atomicBoolean.get() || (obj = interfaceC0110v.b().f1006a.get("androidx.camera.video.VideoCapture.streamUpdate")) == null) {
            return;
        }
        int intValue = ((Integer) obj).intValue();
        androidx.concurrent.futures.k kVar = this.f3290c;
        if (intValue == kVar.hashCode() && kVar.b(null) && !atomicBoolean.getAndSet(true)) {
            AbstractC0329u.d().execute(new J(0, this, this.f3291d));
        }
    }
}
