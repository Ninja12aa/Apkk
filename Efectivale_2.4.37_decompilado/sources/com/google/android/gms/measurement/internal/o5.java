package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzaa;
import com.google.android.gms.internal.measurement.zzc;
import com.google.android.gms.internal.measurement.zzd;
import com.onesignal.outcomes.OSOutcomeConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class o5 extends d3 {

    /* renamed from: b, reason: collision with root package name */
    private final u9 f8510b;

    /* renamed from: e, reason: collision with root package name */
    private Boolean f8511e;

    /* renamed from: f, reason: collision with root package name */
    private String f8512f;

    public o5(u9 u9Var, String str) {
        t1.e.m(u9Var);
        this.f8510b = u9Var;
        this.f8512f = null;
    }

    private final void I0(zzq zzqVar, boolean z6) {
        t1.e.m(zzqVar);
        t1.e.g(zzqVar.f8911b);
        J0(zzqVar.f8911b, false);
        this.f8510b.h0().L(zzqVar.f8912e, zzqVar.f8927t);
    }

    private final void J0(String str, boolean z6) {
        boolean z7;
        if (!TextUtils.isEmpty(str)) {
            if (z6) {
                try {
                    if (this.f8511e == null) {
                        if ("com.google.android.gms".equals(this.f8512f) || a2.p.a(this.f8510b.f(), Binder.getCallingUid()) || com.google.android.gms.common.e.a(this.f8510b.f()).c(Binder.getCallingUid())) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        this.f8511e = Boolean.valueOf(z7);
                    }
                    if (this.f8511e.booleanValue()) {
                        return;
                    }
                } catch (SecurityException e6) {
                    this.f8510b.b().r().b("Measurement Service called with invalid calling package. appId", m3.z(str));
                    throw e6;
                }
            }
            if (this.f8512f == null && com.google.android.gms.common.d.k(this.f8510b.f(), Binder.getCallingUid(), str)) {
                this.f8512f = str;
            }
            if (str.equals(this.f8512f)) {
                return;
            } else {
                throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
            }
        }
        this.f8510b.b().r().a("Measurement Service called without app package");
        throw new SecurityException("Measurement Service called without app package");
    }

    private final void O(zzaw zzawVar, zzq zzqVar) {
        this.f8510b.e();
        this.f8510b.j(zzawVar, zzqVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzaw D0(zzaw zzawVar, zzq zzqVar) {
        zzau zzauVar;
        if ("_cmp".equals(zzawVar.f8900b) && (zzauVar = zzawVar.f8901e) != null && zzauVar.t0() != 0) {
            String z02 = zzawVar.f8901e.z0("_cis");
            if ("referrer broadcast".equals(z02) || "referrer API".equals(z02)) {
                this.f8510b.b().u().b("Event has been filtered ", zzawVar.toString());
                return new zzaw("_cmpx", zzawVar.f8901e, zzawVar.f8902f, zzawVar.f8903g);
            }
        }
        return zzawVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void F0(zzaw zzawVar, zzq zzqVar) {
        zzc zzcVar;
        if (!this.f8510b.a0().C(zzqVar.f8911b)) {
            O(zzawVar, zzqVar);
            return;
        }
        this.f8510b.b().v().b("EES config found for", zzqVar.f8911b);
        n4 a02 = this.f8510b.a0();
        String str = zzqVar.f8911b;
        if (TextUtils.isEmpty(str)) {
            zzcVar = null;
        } else {
            zzcVar = (zzc) a02.f8466j.c(str);
        }
        if (zzcVar != null) {
            try {
                Map I = this.f8510b.g0().I(zzawVar.f8901e.v0(), true);
                String a7 = s5.a(zzawVar.f8900b);
                if (a7 == null) {
                    a7 = zzawVar.f8900b;
                }
                if (zzcVar.zze(new zzaa(a7, zzawVar.f8903g, I))) {
                    if (zzcVar.zzg()) {
                        this.f8510b.b().v().b("EES edited event", zzawVar.f8900b);
                        O(this.f8510b.g0().A(zzcVar.zza().zzb()), zzqVar);
                    } else {
                        O(zzawVar, zzqVar);
                    }
                    if (zzcVar.zzf()) {
                        for (zzaa zzaaVar : zzcVar.zza().zzc()) {
                            this.f8510b.b().v().b("EES logging created event", zzaaVar.zzd());
                            O(this.f8510b.g0().A(zzaaVar), zzqVar);
                        }
                        return;
                    }
                    return;
                }
            } catch (zzd unused) {
                this.f8510b.b().r().c("EES error. appId, eventName", zzqVar.f8912e, zzawVar.f8900b);
            }
            this.f8510b.b().v().b("EES was not applied to event", zzawVar.f8900b);
            O(zzawVar, zzqVar);
            return;
        }
        this.f8510b.b().v().b("EES not loaded for", zzqVar.f8911b);
        O(zzawVar, zzqVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G0(String str, Bundle bundle) {
        l W = this.f8510b.W();
        W.h();
        W.i();
        byte[] zzbv = W.f8317b.g0().B(new q(W.f8546a, "", str, "dep", 0L, 0L, bundle)).zzbv();
        W.f8546a.b().v().c("Saving default event parameters, appId, data size", W.f8546a.D().d(str), Integer.valueOf(zzbv.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put(OSOutcomeConstants.APP_ID, str);
        contentValues.put("parameters", zzbv);
        try {
            if (W.P().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                W.f8546a.b().r().b("Failed to insert default event parameters (got -1). appId", m3.z(str));
            }
        } catch (SQLiteException e6) {
            W.f8546a.b().r().c("Error storing default event parameters. appId", m3.z(str), e6);
        }
    }

    final void H0(Runnable runnable) {
        t1.e.m(runnable);
        if (this.f8510b.a().C()) {
            runnable.run();
        } else {
            this.f8510b.a().z(runnable);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzee
    public final void N(zzaw zzawVar, zzq zzqVar) {
        t1.e.m(zzawVar);
        I0(zzqVar, false);
        H0(new h5(this, zzawVar, zzqVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzee
    public final void P(zzq zzqVar) {
        I0(zzqVar, false);
        H0(new m5(this, zzqVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzee
    public final List Q(String str, String str2, zzq zzqVar) {
        I0(zzqVar, false);
        String str3 = zzqVar.f8911b;
        t1.e.m(str3);
        try {
            return (List) this.f8510b.a().s(new c5(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e6) {
            this.f8510b.b().r().b("Failed to get conditional user properties", e6);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzee
    public final void U(long j6, String str, String str2, String str3) {
        H0(new n5(this, str2, str3, str, j6));
    }

    @Override // com.google.android.gms.measurement.internal.zzee
    public final void W(zzaw zzawVar, String str, String str2) {
        t1.e.m(zzawVar);
        t1.e.g(str);
        J0(str, true);
        H0(new i5(this, zzawVar, str));
    }

    @Override // com.google.android.gms.measurement.internal.zzee
    public final void X(zzlc zzlcVar, zzq zzqVar) {
        t1.e.m(zzlcVar);
        I0(zzqVar, false);
        H0(new k5(this, zzlcVar, zzqVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzee
    public final void c(zzq zzqVar) {
        I0(zzqVar, false);
        H0(new f5(this, zzqVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzee
    public final void e(final Bundle bundle, zzq zzqVar) {
        I0(zzqVar, false);
        final String str = zzqVar.f8911b;
        t1.e.m(str);
        H0(new Runnable() { // from class: com.google.android.gms.measurement.internal.w4
            @Override // java.lang.Runnable
            public final void run() {
                o5.this.G0(str, bundle);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.zzee
    public final List g(String str, String str2, String str3, boolean z6) {
        J0(str, true);
        try {
            List<z9> list = (List) this.f8510b.a().s(new b5(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (z9 z9Var : list) {
                if (!z6 && ba.W(z9Var.f8885c)) {
                }
                arrayList.add(new zzlc(z9Var));
            }
            return arrayList;
        } catch (InterruptedException e6) {
            e = e6;
            this.f8510b.b().r().c("Failed to get user properties as. appId", m3.z(str), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e7) {
            e = e7;
            this.f8510b.b().r().c("Failed to get user properties as. appId", m3.z(str), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzee
    public final void g0(zzq zzqVar) {
        t1.e.g(zzqVar.f8911b);
        t1.e.m(zzqVar.f8932y);
        g5 g5Var = new g5(this, zzqVar);
        t1.e.m(g5Var);
        if (this.f8510b.a().C()) {
            g5Var.run();
        } else {
            this.f8510b.a().A(g5Var);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzee
    public final List i0(String str, String str2, boolean z6, zzq zzqVar) {
        I0(zzqVar, false);
        String str3 = zzqVar.f8911b;
        t1.e.m(str3);
        try {
            List<z9> list = (List) this.f8510b.a().s(new a5(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (z9 z9Var : list) {
                if (!z6 && ba.W(z9Var.f8885c)) {
                }
                arrayList.add(new zzlc(z9Var));
            }
            return arrayList;
        } catch (InterruptedException e6) {
            e = e6;
            this.f8510b.b().r().c("Failed to query user properties. appId", m3.z(zzqVar.f8911b), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e7) {
            e = e7;
            this.f8510b.b().r().c("Failed to query user properties. appId", m3.z(zzqVar.f8911b), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzee
    public final void k(zzac zzacVar) {
        t1.e.m(zzacVar);
        t1.e.m(zzacVar.f8890f);
        t1.e.g(zzacVar.f8888b);
        J0(zzacVar.f8888b, true);
        H0(new z4(this, new zzac(zzacVar)));
    }

    @Override // com.google.android.gms.measurement.internal.zzee
    public final List m(zzq zzqVar, boolean z6) {
        I0(zzqVar, false);
        String str = zzqVar.f8911b;
        t1.e.m(str);
        try {
            List<z9> list = (List) this.f8510b.a().s(new l5(this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (z9 z9Var : list) {
                if (!z6 && ba.W(z9Var.f8885c)) {
                }
                arrayList.add(new zzlc(z9Var));
            }
            return arrayList;
        } catch (InterruptedException e6) {
            e = e6;
            this.f8510b.b().r().c("Failed to get user properties. appId", m3.z(zzqVar.f8911b), e);
            return null;
        } catch (ExecutionException e7) {
            e = e7;
            this.f8510b.b().r().c("Failed to get user properties. appId", m3.z(zzqVar.f8911b), e);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzee
    public final void m0(zzq zzqVar) {
        t1.e.g(zzqVar.f8911b);
        J0(zzqVar.f8911b, false);
        H0(new e5(this, zzqVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzee
    public final byte[] o(zzaw zzawVar, String str) {
        t1.e.g(str);
        t1.e.m(zzawVar);
        J0(str, true);
        this.f8510b.b().q().b("Log and bundle. event", this.f8510b.X().d(zzawVar.f8900b));
        long nanoTime = this.f8510b.c().nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) this.f8510b.a().t(new j5(this, zzawVar, str)).get();
            if (bArr == null) {
                this.f8510b.b().r().b("Log and bundle returned null. appId", m3.z(str));
                bArr = new byte[0];
            }
            this.f8510b.b().q().d("Log and bundle processed. event, size, time_ms", this.f8510b.X().d(zzawVar.f8900b), Integer.valueOf(bArr.length), Long.valueOf((this.f8510b.c().nanoTime() / 1000000) - nanoTime));
            return bArr;
        } catch (InterruptedException e6) {
            e = e6;
            this.f8510b.b().r().d("Failed to log and bundle. appId, event, error", m3.z(str), this.f8510b.X().d(zzawVar.f8900b), e);
            return null;
        } catch (ExecutionException e7) {
            e = e7;
            this.f8510b.b().r().d("Failed to log and bundle. appId, event, error", m3.z(str), this.f8510b.X().d(zzawVar.f8900b), e);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzee
    public final void o0(zzac zzacVar, zzq zzqVar) {
        t1.e.m(zzacVar);
        t1.e.m(zzacVar.f8890f);
        I0(zzqVar, false);
        zzac zzacVar2 = new zzac(zzacVar);
        zzacVar2.f8888b = zzqVar.f8911b;
        H0(new y4(this, zzacVar2, zzqVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzee
    public final String u(zzq zzqVar) {
        I0(zzqVar, false);
        return this.f8510b.j0(zzqVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzee
    public final List z(String str, String str2, String str3) {
        J0(str, true);
        try {
            return (List) this.f8510b.a().s(new d5(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e6) {
            this.f8510b.b().r().b("Failed to get conditional user properties as", e6);
            return Collections.EMPTY_LIST;
        }
    }
}
