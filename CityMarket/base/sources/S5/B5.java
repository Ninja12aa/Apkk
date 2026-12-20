package S5;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.V6;
import java.util.Objects;
import p227o5.C3125b;
import p275r5.AbstractC3234c;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class B5 implements ServiceConnection, AbstractC3234c.a, AbstractC3234c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f6766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile G2 f6767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H5 f6768c;

    public B5(H5 h10) {
        Objects.requireNonNull(h10);
        this.f6768c = h10;
    }

    @Override // p275r5.AbstractC3234c.b
    public final void l(@NonNull C3125b c3125b) {
        H5 h10 = this.f6768c;
        V6 v10 = h10.f7124a.f7581g;
        C1178s3.m(v10);
        v10.m();
        N2 n10 = h10.f7124a.f7580f;
        if (n10 == null || !n10.f7139b) {
            n10 = null;
        }
        if (n10 != null) {
            n10.f7003n.b(c3125b, "Service connection failed");
        }
        synchronized (this) {
            this.f6766a = false;
            this.f6767b = null;
        }
        V6 v11 = this.f6768c.f7124a.f7581g;
        C1178s3.m(v11);
        v11.q(new A5(this, c3125b));
    }

    @Override // p275r5.AbstractC3234c.a
    public final void onConnected() {
        V6 v10 = this.f6768c.f7124a.f7581g;
        C1178s3.m(v10);
        v10.m();
        synchronized (this) {
            try {
                C3247p.h(this.f6767b);
                InterfaceC1219y2 interfaceC1219y2 = (InterfaceC1219y2) this.f6767b.y();
                V6 v11 = this.f6768c.f7124a.f7581g;
                C1178s3.m(v11);
                v11.q(new RunnableC1208w5(this, interfaceC1219y2));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f6767b = null;
                this.f6766a = false;
            }
        }
    }

    @Override // p275r5.AbstractC3234c.a
    public final void onConnectionSuspended(int i10) {
        C1178s3 c1178s3 = this.f6768c.f7124a;
        V6 v10 = c1178s3.f7581g;
        C1178s3.m(v10);
        v10.m();
        N2 n10 = c1178s3.f7580f;
        C1178s3.m(n10);
        n10.f7002m.a("Service connection suspended");
        V6 v11 = c1178s3.f7581g;
        C1178s3.m(v11);
        v11.q(new RunnableC1215x5(this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        V6 v10 = this.f6768c.f7124a.f7581g;
        C1178s3.m(v10);
        v10.m();
        synchronized (this) {
            if (iBinder == null) {
                this.f6766a = false;
                N2 n10 = this.f6768c.f7124a.f7580f;
                C1178s3.m(n10);
                n10.f6995f.a("Service connected with null binder");
                return;
            }
            InterfaceC1219y2 c1205w2 = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    c1205w2 = iInterfaceQueryLocalInterface instanceof InterfaceC1219y2 ? (InterfaceC1219y2) iInterfaceQueryLocalInterface : new C1205w2(iBinder);
                    N2 n11 = this.f6768c.f7124a.f7580f;
                    C1178s3.m(n11);
                    n11.f7003n.a("Bound to IMeasurementService interface");
                } else {
                    N2 n12 = this.f6768c.f7124a.f7580f;
                    C1178s3.m(n12);
                    n12.f6995f.b(interfaceDescriptor, "Got binder with a wrong descriptor");
                }
            } catch (RemoteException unused) {
                N2 n13 = this.f6768c.f7124a.f7580f;
                C1178s3.m(n13);
                n13.f6995f.a("Service connect failed to get IMeasurementService");
            }
            if (c1205w2 == null) {
                this.f6766a = false;
                try {
                    p355w5.a aVarB = p355w5.a.b();
                    H5 h10 = this.f6768c;
                    aVarB.c(h10.f7124a.f7575a, h10.f6899c);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                V6 v11 = this.f6768c.f7124a.f7581g;
                C1178s3.m(v11);
                v11.q(new RunnableC1194u5(this, c1205w2));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C1178s3 c1178s3 = this.f6768c.f7124a;
        V6 v10 = c1178s3.f7581g;
        C1178s3.m(v10);
        v10.m();
        N2 n10 = c1178s3.f7580f;
        C1178s3.m(n10);
        n10.f7002m.a("Service disconnected");
        V6 v11 = c1178s3.f7581g;
        C1178s3.m(v11);
        v11.q(new RunnableC1201v5(this, componentName));
    }
}
