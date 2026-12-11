package H2;

import E2.n;
import F2.AbstractC0133i;
import F2.r;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import u.o0;

/* loaded from: classes.dex */
public final class f extends AbstractC0133i {

    /* renamed from: A, reason: collision with root package name */
    public final r f2012A;

    public f(Context context, Looper looper, o0 o0Var, r rVar, n nVar, n nVar2) {
        super(context, looper, 270, o0Var, nVar, nVar2);
        this.f2012A = rVar;
    }

    @Override // F2.AbstractC0129e, D2.c
    public final int a() {
        return 203400000;
    }

    @Override // F2.AbstractC0129e
    public final IInterface d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof c ? (c) queryLocalInterface : new c(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", 0);
    }

    @Override // F2.AbstractC0129e
    public final C2.d[] h() {
        return R2.d.f2995c;
    }

    @Override // F2.AbstractC0129e
    public final Bundle k() {
        r rVar = this.f2012A;
        rVar.getClass();
        Bundle bundle = new Bundle();
        String str = rVar.f1605b;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // F2.AbstractC0129e
    public final String o() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // F2.AbstractC0129e
    public final String p() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // F2.AbstractC0129e
    public final boolean q() {
        return true;
    }
}
