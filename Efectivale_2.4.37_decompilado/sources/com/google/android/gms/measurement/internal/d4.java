package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.internal.measurement.zzbq;
import com.google.android.gms.internal.measurement.zzbr;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d4 implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    private final String f8181a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ e4 f8182b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d4(e4 e4Var, String str) {
        this.f8182b = e4Var;
        this.f8181a = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder != null) {
            try {
                zzbr zzb = zzbq.zzb(iBinder);
                if (zzb == null) {
                    this.f8182b.f8219a.b().w().a("Install Referrer Service implementation was not found");
                    return;
                } else {
                    this.f8182b.f8219a.b().v().a("Install Referrer Service connected");
                    this.f8182b.f8219a.a().z(new c4(this, zzb, this));
                    return;
                }
            } catch (RuntimeException e6) {
                this.f8182b.f8219a.b().w().b("Exception occurred while calling Install Referrer API", e6);
                return;
            }
        }
        this.f8182b.f8219a.b().w().a("Install Referrer connection returned with null binder");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f8182b.f8219a.b().v().a("Install Referrer Service disconnected");
    }
}
