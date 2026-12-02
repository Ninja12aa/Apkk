package L2;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import u.f0;
import v2.AbstractC1844f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h extends AbstractC1844f {

    /* renamed from: A, reason: collision with root package name */
    public final Y.k f1881A;

    /* renamed from: y, reason: collision with root package name */
    public final Y.k f1882y;

    /* renamed from: z, reason: collision with root package name */
    public final Y.k f1883z;

    public h(Context context, Looper looper, f0 f0Var, u2.t tVar, u2.t tVar2) {
        super(context, looper, 23, f0Var, tVar, tVar2, 0);
        this.f1882y = new Y.k(0);
        this.f1883z = new Y.k(0);
        this.f1881A = new Y.k(0);
    }

    @Override // v2.AbstractC1844f, t2.InterfaceC1708d
    public final int f() {
        return 11717000;
    }

    @Override // v2.AbstractC1844f
    public final IInterface n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        if (queryLocalInterface instanceof w) {
            return (w) queryLocalInterface;
        }
        return new H2.a(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", 3);
    }

    @Override // v2.AbstractC1844f
    public final s2.d[] o() {
        return T2.i.f4258a;
    }

    @Override // v2.AbstractC1844f
    public final String r() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // v2.AbstractC1844f
    public final String s() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // v2.AbstractC1844f
    public final void u() {
        System.currentTimeMillis();
        synchronized (this.f1882y) {
            this.f1882y.clear();
        }
        synchronized (this.f1883z) {
            this.f1883z.clear();
        }
        synchronized (this.f1881A) {
            this.f1881A.clear();
        }
    }

    @Override // v2.AbstractC1844f
    public final boolean v() {
        return true;
    }
}
