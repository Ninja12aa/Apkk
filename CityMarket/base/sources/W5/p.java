package W5;

import androidx.annotation.NonNull;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class p<T> implements InterfaceC1242g, InterfaceC1241f, InterfaceC1240e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8925a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K f8927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8930f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Exception f8931g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8932h;

    public p(int i10, K k10) {
        this.f8926b = i10;
        this.f8927c = k10;
    }

    public final void a() {
        int i10 = this.f8928d + this.f8929e + this.f8930f;
        int i11 = this.f8926b;
        if (i10 == i11) {
            Exception exc = this.f8931g;
            K k10 = this.f8927c;
            if (exc == null) {
                if (this.f8932h) {
                    k10.q();
                    return;
                } else {
                    k10.n(null);
                    return;
                }
            }
            int i12 = this.f8929e;
            int length = String.valueOf(i12).length();
            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + length + 8 + 24);
            sb2.append(i12);
            sb2.append(" out of ");
            sb2.append(i11);
            sb2.append(" underlying tasks failed");
            k10.p(new ExecutionException(sb2.toString(), this.f8931g));
        }
    }

    @Override // W5.InterfaceC1240e
    public final void b() {
        synchronized (this.f8925a) {
            this.f8930f++;
            this.f8932h = true;
            a();
        }
    }

    @Override // W5.InterfaceC1241f
    public final void onFailure(@NonNull Exception exc) {
        synchronized (this.f8925a) {
            this.f8929e++;
            this.f8931g = exc;
            a();
        }
    }

    @Override // W5.InterfaceC1242g
    public final void onSuccess(T t10) {
        synchronized (this.f8925a) {
            this.f8928d++;
            a();
        }
    }
}
