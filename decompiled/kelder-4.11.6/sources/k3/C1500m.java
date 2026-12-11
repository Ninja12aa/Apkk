package k3;

import java.util.concurrent.ExecutionException;

/* renamed from: k3.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1500m implements InterfaceC1493f, InterfaceC1492e, InterfaceC1490c {

    /* renamed from: S, reason: collision with root package name */
    public final Object f10498S = new Object();

    /* renamed from: T, reason: collision with root package name */
    public final int f10499T;

    /* renamed from: U, reason: collision with root package name */
    public final C1504q f10500U;

    /* renamed from: V, reason: collision with root package name */
    public int f10501V;

    /* renamed from: W, reason: collision with root package name */
    public int f10502W;

    /* renamed from: X, reason: collision with root package name */
    public int f10503X;

    /* renamed from: Y, reason: collision with root package name */
    public Exception f10504Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f10505Z;

    public C1500m(int i5, C1504q c1504q) {
        this.f10499T = i5;
        this.f10500U = c1504q;
    }

    public final void a() {
        int i5 = this.f10501V + this.f10502W + this.f10503X;
        int i6 = this.f10499T;
        if (i5 == i6) {
            Exception exc = this.f10504Y;
            C1504q c1504q = this.f10500U;
            if (exc == null) {
                if (this.f10505Z) {
                    c1504q.r();
                    return;
                } else {
                    c1504q.o(null);
                    return;
                }
            }
            int i7 = this.f10502W;
            int length = String.valueOf(i7).length();
            StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + length + 8 + 24);
            sb.append(i7);
            sb.append(" out of ");
            sb.append(i6);
            sb.append(" underlying tasks failed");
            c1504q.q(new ExecutionException(sb.toString(), this.f10504Y));
        }
    }

    @Override // k3.InterfaceC1490c
    public final void onCanceled() {
        synchronized (this.f10498S) {
            this.f10503X++;
            this.f10505Z = true;
            a();
        }
    }

    @Override // k3.InterfaceC1492e
    public final void onFailure(Exception exc) {
        synchronized (this.f10498S) {
            this.f10502W++;
            this.f10504Y = exc;
            a();
        }
    }

    @Override // k3.InterfaceC1493f
    public final void onSuccess(Object obj) {
        synchronized (this.f10498S) {
            this.f10501V++;
            a();
        }
    }
}
