package u2;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class r implements DialogInterface.OnCancelListener {

    /* renamed from: H, reason: collision with root package name */
    public final Object f13547H;

    /* renamed from: L, reason: collision with root package name */
    public volatile boolean f13548L;

    /* renamed from: M, reason: collision with root package name */
    public final AtomicReference f13549M;

    /* renamed from: Q, reason: collision with root package name */
    public final I2.e f13550Q;

    /* renamed from: X, reason: collision with root package name */
    public final s2.e f13551X;

    /* renamed from: Y, reason: collision with root package name */
    public final Y.g f13552Y;

    /* renamed from: Z, reason: collision with root package name */
    public final C1807f f13553Z;

    public r(InterfaceC1810i interfaceC1810i, C1807f c1807f) {
        s2.e eVar = s2.e.f12777d;
        this.f13547H = interfaceC1810i;
        this.f13549M = new AtomicReference(null);
        this.f13550Q = new I2.e(Looper.getMainLooper(), 0);
        this.f13551X = eVar;
        this.f13552Y = new Y.g(0);
        this.f13553Z = c1807f;
        interfaceC1810i.d(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, u2.i] */
    public final Activity a() {
        Activity h6 = this.f13547H.h();
        v2.v.g(h6);
        return h6;
    }

    public final void b(Bundle bundle) {
        if (bundle != null) {
            C1799I c1799i = null;
            if (bundle.getBoolean("resolving_error", false)) {
                c1799i = new C1799I(new s2.b(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution"), null), bundle.getInt("failed_client_id", -1));
            }
            this.f13549M.set(c1799i);
        }
    }

    public final void c() {
        this.f13548L = false;
        C1807f c1807f = this.f13553Z;
        c1807f.getClass();
        synchronized (C1807f.f13518r) {
            try {
                if (c1807f.f13529k == this) {
                    c1807f.f13529k = null;
                    c1807f.f13530l.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        if (!this.f13552Y.isEmpty()) {
            this.f13553Z.a(this);
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        int i6;
        s2.b bVar = new s2.b(13, null, null);
        AtomicReference atomicReference = this.f13549M;
        C1799I c1799i = (C1799I) atomicReference.get();
        if (c1799i == null) {
            i6 = -1;
        } else {
            i6 = c1799i.f13501a;
        }
        atomicReference.set(null);
        this.f13553Z.h(bVar, i6);
    }
}
