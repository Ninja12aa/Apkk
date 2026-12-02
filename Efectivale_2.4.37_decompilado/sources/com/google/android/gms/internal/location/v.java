package com.google.android.gms.internal.location;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.internal.ConnectionCallbacks;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.OnConnectionFailedListener;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.location.LocationRequest;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class v extends com.google.android.gms.common.internal.b {
    private final k.g I;
    private final k.g J;
    private final k.g K;

    public v(Context context, Looper looper, t1.c cVar, ConnectionCallbacks connectionCallbacks, OnConnectionFailedListener onConnectionFailedListener) {
        super(context, looper, 23, cVar, connectionCallbacks, onConnectionFailedListener);
        this.I = new k.g();
        this.J = new k.g();
        this.K = new k.g();
    }

    private final boolean r0(Feature feature) {
        Feature feature2;
        Feature[] p6 = p();
        if (p6 == null) {
            return false;
        }
        int length = p6.length;
        int i6 = 0;
        while (true) {
            if (i6 < length) {
                feature2 = p6[i6];
                if (feature.t0().equals(feature2.t0())) {
                    break;
                }
                i6++;
            } else {
                feature2 = null;
                break;
            }
        }
        if (feature2 == null || feature2.u0() < feature.u0()) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final Feature[] A() {
        return m2.o.f13680l;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final String J() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final String K() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final void R(int i6) {
        super.R(i6);
        synchronized (this.I) {
            this.I.clear();
        }
        synchronized (this.J) {
            this.J.clear();
        }
        synchronized (this.K) {
            this.K.clear();
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final boolean X() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final int o() {
        return 11717000;
    }

    public final void q0(ListenerHolder.a aVar, boolean z6, com.google.android.gms.tasks.d dVar) {
        synchronized (this.I) {
            try {
                u uVar = (u) this.I.remove(aVar);
                if (uVar == null) {
                    dVar.c(Boolean.FALSE);
                    return;
                }
                uVar.G0();
                if (z6) {
                    if (r0(m2.o.f13678j)) {
                        ((zzo) I()).I(zzdb.t0(null, uVar, null, null), new o(this, Boolean.TRUE, dVar));
                    } else {
                        ((zzo) I()).y(new zzdf(2, null, uVar, null, null, new q(Boolean.TRUE, dVar), null));
                    }
                } else {
                    dVar.c(Boolean.TRUE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void s0(LastLocationRequest lastLocationRequest, com.google.android.gms.tasks.d dVar) {
        D();
        if (r0(m2.o.f13674f)) {
            ((zzo) I()).t(lastLocationRequest, new p(this, dVar));
        } else {
            dVar.c(((zzo) I()).zzd());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0046 A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:4:0x001a, B:8:0x0028, B:9:0x003d, B:11:0x0046, B:12:0x0081, B:16:0x0059, B:17:0x0030), top: B:3:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[Catch: all -> 0x002e, TryCatch #0 {all -> 0x002e, blocks: (B:4:0x001a, B:8:0x0028, B:9:0x003d, B:11:0x0046, B:12:0x0081, B:16:0x0059, B:17:0x0030), top: B:3:0x001a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t0(zzcs zzcsVar, LocationRequest locationRequest, com.google.android.gms.tasks.d dVar) {
        u uVar;
        ListenerHolder zza = zzcsVar.zza();
        ListenerHolder.a b7 = zza.b();
        b7.getClass();
        boolean r02 = r0(m2.o.f13678j);
        synchronized (this.I) {
            try {
                u uVar2 = (u) this.I.get(b7);
                if (uVar2 != null && !r02) {
                    uVar2.F0(zza);
                    uVar = uVar2;
                    uVar2 = null;
                    D();
                    String a7 = b7.a();
                    if (!r02) {
                        ((zzo) I()).x0(zzdb.t0(uVar2, uVar, null, a7), locationRequest, new o(this, null, dVar));
                    } else {
                        zzo zzoVar = (zzo) I();
                        LocationRequest.a aVar = new LocationRequest.a(locationRequest);
                        aVar.f(null);
                        zzoVar.y(new zzdf(1, zzdd.t0(null, aVar.a()), uVar, null, null, new r(dVar, uVar), a7));
                    }
                }
                u uVar3 = new u(zzcsVar);
                this.I.put(b7, uVar3);
                uVar = uVar3;
                D();
                String a72 = b7.a();
                if (!r02) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final /* synthetic */ IInterface x(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        if (queryLocalInterface instanceof zzo) {
            return (zzo) queryLocalInterface;
        }
        return new r0(iBinder);
    }
}
