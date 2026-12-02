package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.measurement.zzcb;
import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.internal.measurement.zzci;
import com.google.android.gms.internal.measurement.zzck;
import com.google.android.gms.internal.measurement.zzcl;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@DynamiteApi
/* loaded from: classes.dex */
public class AppMeasurementDynamiteService extends zzcb {

    /* renamed from: b, reason: collision with root package name */
    v4 f8020b = null;

    /* renamed from: e, reason: collision with root package name */
    private final Map f8021e = new k.a();

    private final void O(zzcf zzcfVar, String str) {
        zzb();
        this.f8020b.N().J(zzcfVar, str);
    }

    private final void zzb() {
        if (this.f8020b != null) {
        } else {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void beginAdUnitExposure(@NonNull String str, long j6) {
        zzb();
        this.f8020b.y().l(str, j6);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void clearConditionalUserProperty(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) {
        zzb();
        this.f8020b.I().o(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void clearMeasurementEnabled(long j6) {
        zzb();
        this.f8020b.I().I(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void endAdUnitExposure(@NonNull String str, long j6) {
        zzb();
        this.f8020b.y().m(str, j6);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void generateEventId(zzcf zzcfVar) {
        zzb();
        long r02 = this.f8020b.N().r0();
        zzb();
        this.f8020b.N().I(zzcfVar, r02);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getAppInstanceId(zzcf zzcfVar) {
        zzb();
        this.f8020b.a().z(new v6(this, zzcfVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getCachedAppInstanceId(zzcf zzcfVar) {
        zzb();
        O(zzcfVar, this.f8020b.I().V());
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getConditionalUserProperties(String str, String str2, zzcf zzcfVar) {
        zzb();
        this.f8020b.a().z(new ca(this, zzcfVar, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getCurrentScreenClass(zzcf zzcfVar) {
        zzb();
        O(zzcfVar, this.f8020b.I().W());
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getCurrentScreenName(zzcf zzcfVar) {
        zzb();
        O(zzcfVar, this.f8020b.I().X());
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getGmpAppId(zzcf zzcfVar) {
        String str;
        zzb();
        z6 I = this.f8020b.I();
        if (I.f8546a.O() != null) {
            str = I.f8546a.O();
        } else {
            try {
                str = e7.b(I.f8546a.f(), "google_app_id", I.f8546a.R());
            } catch (IllegalStateException e6) {
                I.f8546a.b().r().b("getGoogleAppId failed with exception", e6);
                str = null;
            }
        }
        O(zzcfVar, str);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getMaxUserProperties(String str, zzcf zzcfVar) {
        zzb();
        this.f8020b.I().Q(str);
        zzb();
        this.f8020b.N().H(zzcfVar, 25);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getTestFlag(zzcf zzcfVar, int i6) {
        zzb();
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 != 4) {
                            return;
                        }
                        this.f8020b.N().D(zzcfVar, this.f8020b.I().R().booleanValue());
                        return;
                    }
                    this.f8020b.N().H(zzcfVar, this.f8020b.I().T().intValue());
                    return;
                }
                ba N = this.f8020b.N();
                double doubleValue = this.f8020b.I().S().doubleValue();
                Bundle bundle = new Bundle();
                bundle.putDouble("r", doubleValue);
                try {
                    zzcfVar.zzd(bundle);
                    return;
                } catch (RemoteException e6) {
                    N.f8546a.b().w().b("Error returning double value to wrapper", e6);
                    return;
                }
            }
            this.f8020b.N().I(zzcfVar, this.f8020b.I().U().longValue());
            return;
        }
        this.f8020b.N().J(zzcfVar, this.f8020b.I().Y());
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void getUserProperties(String str, String str2, boolean z6, zzcf zzcfVar) {
        zzb();
        this.f8020b.a().z(new u8(this, zzcfVar, str, str2, z6));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void initForTests(@NonNull Map map) {
        zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void initialize(IObjectWrapper iObjectWrapper, zzcl zzclVar, long j6) {
        v4 v4Var = this.f8020b;
        if (v4Var == null) {
            this.f8020b = v4.H((Context) t1.e.m((Context) com.google.android.gms.dynamic.b.E0(iObjectWrapper)), zzclVar, Long.valueOf(j6));
        } else {
            v4Var.b().w().a("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void isDataCollectionEnabled(zzcf zzcfVar) {
        zzb();
        this.f8020b.a().z(new da(this, zzcfVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void logEvent(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle, boolean z6, boolean z7, long j6) {
        zzb();
        this.f8020b.I().s(str, str2, bundle, z6, z7, j6);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void logEventAndBundle(String str, String str2, Bundle bundle, zzcf zzcfVar, long j6) {
        Bundle bundle2;
        zzb();
        t1.e.g(str2);
        if (bundle != null) {
            bundle2 = new Bundle(bundle);
        } else {
            bundle2 = new Bundle();
        }
        bundle2.putString("_o", "app");
        this.f8020b.a().z(new u7(this, zzcfVar, new zzaw(str2, new zzau(bundle), "app", j6), str));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void logHealthData(int i6, @NonNull String str, @NonNull IObjectWrapper iObjectWrapper, @NonNull IObjectWrapper iObjectWrapper2, @NonNull IObjectWrapper iObjectWrapper3) {
        Object E0;
        Object E02;
        zzb();
        Object obj = null;
        if (iObjectWrapper == null) {
            E0 = null;
        } else {
            E0 = com.google.android.gms.dynamic.b.E0(iObjectWrapper);
        }
        if (iObjectWrapper2 == null) {
            E02 = null;
        } else {
            E02 = com.google.android.gms.dynamic.b.E0(iObjectWrapper2);
        }
        if (iObjectWrapper3 != null) {
            obj = com.google.android.gms.dynamic.b.E0(iObjectWrapper3);
        }
        this.f8020b.b().F(i6, true, false, str, E0, E02, obj);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityCreated(@NonNull IObjectWrapper iObjectWrapper, @NonNull Bundle bundle, long j6) {
        zzb();
        y6 y6Var = this.f8020b.I().f8866c;
        if (y6Var != null) {
            this.f8020b.I().p();
            y6Var.onActivityCreated((Activity) com.google.android.gms.dynamic.b.E0(iObjectWrapper), bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityDestroyed(@NonNull IObjectWrapper iObjectWrapper, long j6) {
        zzb();
        y6 y6Var = this.f8020b.I().f8866c;
        if (y6Var != null) {
            this.f8020b.I().p();
            y6Var.onActivityDestroyed((Activity) com.google.android.gms.dynamic.b.E0(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityPaused(@NonNull IObjectWrapper iObjectWrapper, long j6) {
        zzb();
        y6 y6Var = this.f8020b.I().f8866c;
        if (y6Var != null) {
            this.f8020b.I().p();
            y6Var.onActivityPaused((Activity) com.google.android.gms.dynamic.b.E0(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityResumed(@NonNull IObjectWrapper iObjectWrapper, long j6) {
        zzb();
        y6 y6Var = this.f8020b.I().f8866c;
        if (y6Var != null) {
            this.f8020b.I().p();
            y6Var.onActivityResumed((Activity) com.google.android.gms.dynamic.b.E0(iObjectWrapper));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivitySaveInstanceState(IObjectWrapper iObjectWrapper, zzcf zzcfVar, long j6) {
        zzb();
        y6 y6Var = this.f8020b.I().f8866c;
        Bundle bundle = new Bundle();
        if (y6Var != null) {
            this.f8020b.I().p();
            y6Var.onActivitySaveInstanceState((Activity) com.google.android.gms.dynamic.b.E0(iObjectWrapper), bundle);
        }
        try {
            zzcfVar.zzd(bundle);
        } catch (RemoteException e6) {
            this.f8020b.b().w().b("Error returning bundle value to wrapper", e6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityStarted(@NonNull IObjectWrapper iObjectWrapper, long j6) {
        zzb();
        if (this.f8020b.I().f8866c != null) {
            this.f8020b.I().p();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void onActivityStopped(@NonNull IObjectWrapper iObjectWrapper, long j6) {
        zzb();
        if (this.f8020b.I().f8866c != null) {
            this.f8020b.I().p();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void performAction(Bundle bundle, zzcf zzcfVar, long j6) {
        zzb();
        zzcfVar.zzd(null);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void registerOnMeasurementEventListener(zzci zzciVar) {
        zzgz zzgzVar;
        zzb();
        synchronized (this.f8021e) {
            try {
                zzgzVar = (zzgz) this.f8021e.get(Integer.valueOf(zzciVar.zzd()));
                if (zzgzVar == null) {
                    zzgzVar = new fa(this, zzciVar);
                    this.f8021e.put(Integer.valueOf(zzciVar.zzd()), zzgzVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f8020b.I().x(zzgzVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void resetAnalyticsData(long j6) {
        zzb();
        this.f8020b.I().y(j6);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setConditionalUserProperty(@NonNull Bundle bundle, long j6) {
        zzb();
        if (bundle == null) {
            this.f8020b.b().r().a("Conditional user property must not be null");
        } else {
            this.f8020b.I().E(bundle, j6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setConsent(@NonNull final Bundle bundle, final long j6) {
        zzb();
        final z6 I = this.f8020b.I();
        I.f8546a.a().A(new Runnable() { // from class: com.google.android.gms.measurement.internal.y5
            @Override // java.lang.Runnable
            public final void run() {
                z6 z6Var = z6.this;
                Bundle bundle2 = bundle;
                long j7 = j6;
                if (TextUtils.isEmpty(z6Var.f8546a.B().t())) {
                    z6Var.F(bundle2, 0, j7);
                } else {
                    z6Var.f8546a.b().x().a("Using developer consent only; google app id found");
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setConsentThirdParty(@NonNull Bundle bundle, long j6) {
        zzb();
        this.f8020b.I().F(bundle, -20, j6);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setCurrentScreen(@NonNull IObjectWrapper iObjectWrapper, @NonNull String str, @NonNull String str2, long j6) {
        zzb();
        this.f8020b.K().D((Activity) com.google.android.gms.dynamic.b.E0(iObjectWrapper), str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setDataCollectionEnabled(boolean z6) {
        zzb();
        z6 I = this.f8020b.I();
        I.i();
        I.f8546a.a().z(new u6(I, z6));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setDefaultEventParameters(@NonNull Bundle bundle) {
        final Bundle bundle2;
        zzb();
        final z6 I = this.f8020b.I();
        if (bundle == null) {
            bundle2 = null;
        } else {
            bundle2 = new Bundle(bundle);
        }
        I.f8546a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.z5
            @Override // java.lang.Runnable
            public final void run() {
                z6.this.q(bundle2);
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setEventInterceptor(zzci zzciVar) {
        zzb();
        ea eaVar = new ea(this, zzciVar);
        if (this.f8020b.a().C()) {
            this.f8020b.I().H(eaVar);
        } else {
            this.f8020b.a().z(new v9(this, eaVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setInstanceIdProvider(zzck zzckVar) {
        zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setMeasurementEnabled(boolean z6, long j6) {
        zzb();
        this.f8020b.I().I(Boolean.valueOf(z6));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setMinimumSessionDuration(long j6) {
        zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setSessionTimeoutDuration(long j6) {
        zzb();
        z6 I = this.f8020b.I();
        I.f8546a.a().z(new d6(I, j6));
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setUserId(@NonNull final String str, long j6) {
        zzb();
        final z6 I = this.f8020b.I();
        if (str != null && TextUtils.isEmpty(str)) {
            I.f8546a.b().w().a("User ID must be non-empty or null");
        } else {
            I.f8546a.a().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.a6
                @Override // java.lang.Runnable
                public final void run() {
                    z6 z6Var = z6.this;
                    if (z6Var.f8546a.B().w(str)) {
                        z6Var.f8546a.B().v();
                    }
                }
            });
            I.L(null, "_id", str, true, j6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void setUserProperty(@NonNull String str, @NonNull String str2, @NonNull IObjectWrapper iObjectWrapper, boolean z6, long j6) {
        zzb();
        this.f8020b.I().L(str, str2, com.google.android.gms.dynamic.b.E0(iObjectWrapper), z6, j6);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public void unregisterOnMeasurementEventListener(zzci zzciVar) {
        zzgz zzgzVar;
        zzb();
        synchronized (this.f8021e) {
            zzgzVar = (zzgz) this.f8021e.remove(Integer.valueOf(zzciVar.zzd()));
        }
        if (zzgzVar == null) {
            zzgzVar = new fa(this, zzciVar);
        }
        this.f8020b.I().N(zzgzVar);
    }
}
