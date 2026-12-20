package S5;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.t5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1187t5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f7632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f7634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E6 f7635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f7636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ H5 f7637f;

    public RunnableC1187t5(H5 h10, AtomicReference atomicReference, String str, String str2, String str3, E6 e10, boolean z10) {
        this.f7632a = atomicReference;
        this.f7633b = str2;
        this.f7634c = str3;
        this.f7635d = e10;
        this.f7636e = z10;
        Objects.requireNonNull(h10);
        this.f7637f = h10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        AtomicReference atomicReference2 = this.f7632a;
        synchronized (atomicReference2) {
            try {
                try {
                    H5 h10 = this.f7637f;
                    InterfaceC1219y2 interfaceC1219y2 = h10.f6900d;
                    if (interfaceC1219y2 == null) {
                        N2 n10 = h10.f7124a.f7580f;
                        C1178s3.m(n10);
                        n10.f6995f.d("(legacy) Failed to get user properties; not connected to service", null, this.f7633b, this.f7634c);
                        atomicReference2.set(Collections.emptyList());
                        atomicReference2.notify();
                        return;
                    }
                    if (TextUtils.isEmpty(null)) {
                        E6 e10 = this.f7635d;
                        C3247p.h(e10);
                        atomicReference2.set(interfaceC1219y2.m2(this.f7633b, this.f7634c, this.f7636e, e10));
                    } else {
                        atomicReference2.set(interfaceC1219y2.H(null, this.f7633b, this.f7634c, this.f7636e));
                    }
                    h10.u();
                    atomicReference = this.f7632a;
                    atomicReference.notify();
                } catch (RemoteException e11) {
                    N2 n11 = this.f7637f.f7124a.f7580f;
                    C1178s3.m(n11);
                    n11.f6995f.d("(legacy) Failed to get user properties; remote exception", null, this.f7633b, e11);
                    this.f7632a.set(Collections.emptyList());
                    atomicReference = this.f7632a;
                }
            } catch (Throwable th) {
                this.f7632a.notify();
                throw th;
            }
        }
    }
}
