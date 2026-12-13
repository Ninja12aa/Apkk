package w3;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.internal.InterfaceC0547f;
import com.google.android.gms.common.api.internal.InterfaceC0556o;
import com.google.android.gms.common.internal.AbstractC0576k;
import com.google.android.gms.common.internal.C0573h;
import com.google.android.gms.common.internal.v;
import com.google.android.gms.internal.base.zad;
import u3.C1285d;

/* renamed from: w3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1417c extends AbstractC0576k {

    /* renamed from: a, reason: collision with root package name */
    public final v f17291a;

    public C1417c(Context context, Looper looper, C0573h c0573h, v vVar, InterfaceC0547f interfaceC0547f, InterfaceC0556o interfaceC0556o) {
        super(context, looper, 270, c0573h, interfaceC0547f, interfaceC0556o);
        this.f17291a = vVar;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return queryLocalInterface instanceof C1415a ? (C1415a) queryLocalInterface : new C1415a(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final C1285d[] getApiFeatures() {
        return zad.zab;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final Bundle getGetServiceRequestExtraArgs() {
        this.f17291a.getClass();
        return new Bundle();
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 203400000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final String getStartServiceAction() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0571f
    public final boolean getUseDynamicLookup() {
        return true;
    }
}
