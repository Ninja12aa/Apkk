package x2;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import s2.d;
import u.f0;
import u2.t;
import v2.AbstractC1844f;
import v2.n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: x2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1887c extends AbstractC1844f {

    /* renamed from: y, reason: collision with root package name */
    public final n f14043y;

    public C1887c(Context context, Looper looper, f0 f0Var, n nVar, t tVar, t tVar2) {
        super(context, looper, 270, f0Var, tVar, tVar2, 0);
        this.f14043y = nVar;
    }

    @Override // v2.AbstractC1844f, t2.InterfaceC1708d
    public final int f() {
        return 203400000;
    }

    @Override // v2.AbstractC1844f
    public final IInterface n(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof C1885a) {
            return (C1885a) queryLocalInterface;
        }
        return new H2.a(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", 1);
    }

    @Override // v2.AbstractC1844f
    public final d[] o() {
        return I2.b.f1471b;
    }

    @Override // v2.AbstractC1844f
    public final Bundle p() {
        n nVar = this.f14043y;
        nVar.getClass();
        Bundle bundle = new Bundle();
        String str = nVar.f13804H;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // v2.AbstractC1844f
    public final String r() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // v2.AbstractC1844f
    public final String s() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // v2.AbstractC1844f
    public final boolean t() {
        return true;
    }
}
