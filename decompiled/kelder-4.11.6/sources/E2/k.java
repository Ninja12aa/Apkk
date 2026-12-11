package E2;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Looper;
import h0.C1435f;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class k implements DialogInterface.OnCancelListener {

    /* renamed from: S, reason: collision with root package name */
    public final Object f1354S;

    /* renamed from: T, reason: collision with root package name */
    public volatile boolean f1355T;

    /* renamed from: U, reason: collision with root package name */
    public final AtomicReference f1356U;

    /* renamed from: V, reason: collision with root package name */
    public final R2.f f1357V;

    /* renamed from: W, reason: collision with root package name */
    public final C2.f f1358W;

    /* renamed from: X, reason: collision with root package name */
    public final C1435f f1359X;

    /* renamed from: Y, reason: collision with root package name */
    public final C0123d f1360Y;

    public k(f fVar, C0123d c0123d) {
        C2.f fVar2 = C2.f.f819e;
        this.f1354S = fVar;
        this.f1356U = new AtomicReference(null);
        this.f1357V = new R2.f(Looper.getMainLooper(), 0);
        this.f1358W = fVar2;
        this.f1359X = new C1435f(0);
        this.f1360Y = c0123d;
        fVar.a(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [E2.f, java.lang.Object] */
    public final Activity a() {
        Activity c6 = this.f1354S.c();
        F2.C.h(c6);
        return c6;
    }

    public final void b(Bundle bundle) {
        if (bundle != null) {
            this.f1356U.set(bundle.getBoolean("resolving_error", false) ? new C(new C2.b(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution"), null), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    public final void c() {
        this.f1355T = false;
        C0123d c0123d = this.f1360Y;
        c0123d.getClass();
        synchronized (C0123d.f1332r) {
            try {
                if (c0123d.f1343k == this) {
                    c0123d.f1343k = null;
                    c0123d.f1344l.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        if (this.f1359X.isEmpty()) {
            return;
        }
        this.f1360Y.e(this);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        C2.b bVar = new C2.b(13, null, null);
        AtomicReference atomicReference = this.f1356U;
        C c6 = (C) atomicReference.get();
        int i5 = c6 == null ? -1 : c6.f1315a;
        atomicReference.set(null);
        this.f1360Y.h(bVar, i5);
    }
}
