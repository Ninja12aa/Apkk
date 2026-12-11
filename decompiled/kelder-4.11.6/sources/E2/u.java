package E2;

import B.C0009c0;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    public final int f1396a;

    public u(int i5) {
        this.f1396a = i5;
    }

    public static Status h(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    public abstract C2.d[] a(n nVar);

    public abstract boolean b(n nVar);

    public abstract int c(n nVar);

    public abstract void d(Status status);

    public abstract void e(RuntimeException runtimeException);

    public abstract void f(C0009c0 c0009c0, boolean z2);

    public abstract void g(n nVar);
}
