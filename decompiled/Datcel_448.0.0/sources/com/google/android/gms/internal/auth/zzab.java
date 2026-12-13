package com.google.android.gms.internal.auth;

import O6.B;
import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.AbstractC0562v;
import com.google.android.gms.common.api.internal.InterfaceC0559s;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import k3.AbstractC0911f;
import k3.C0907b;
import u3.C1285d;
import x3.C1439a;

/* loaded from: classes.dex */
final class zzab extends l implements zzg {
    private static final h zza;
    private static final a zzb;
    private static final i zzc;
    private static final C1439a zzd;
    private final Context zze;

    static {
        h hVar = new h();
        zza = hVar;
        zzv zzvVar = new zzv();
        zzb = zzvVar;
        zzc = new i("GoogleAuthService.API", zzvVar, hVar);
        zzd = new C1439a("Auth", "GoogleAuthServiceClient");
    }

    public zzab(Context context) {
        super(context, null, zzc, e.m, k.f10088c);
        this.zze = context;
    }

    public static void zzf(Status status, Object obj, TaskCompletionSource taskCompletionSource) {
        if (status.h() ? taskCompletionSource.trySetResult(obj) : taskCompletionSource.trySetException(D.k(status))) {
            return;
        }
        zzd.f("The task is already complete.", new Object[0]);
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zza(final zzbw zzbwVar) {
        B a2 = AbstractC0562v.a();
        a2.f5049e = new C1285d[]{AbstractC0911f.f13684c};
        a2.f5048d = new InterfaceC0559s() { // from class: com.google.android.gms.internal.auth.zzt
            @Override // com.google.android.gms.common.api.internal.InterfaceC0559s
            public final void accept(Object obj, Object obj2) {
                zzab zzabVar = zzab.this;
                ((zzp) ((zzi) obj).getService()).zzd(new zzx(zzabVar, (TaskCompletionSource) obj2), zzbwVar);
            }
        };
        a2.f5046b = 1513;
        return doWrite(a2.a());
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zzb(final C0907b c0907b) {
        D.h(c0907b, "request cannot be null.");
        B a2 = AbstractC0562v.a();
        a2.f5049e = new C1285d[]{AbstractC0911f.f13683b};
        a2.f5048d = new InterfaceC0559s() { // from class: com.google.android.gms.internal.auth.zzu
            @Override // com.google.android.gms.common.api.internal.InterfaceC0559s
            public final void accept(Object obj, Object obj2) {
                zzab zzabVar = zzab.this;
                C0907b c0907b2 = c0907b;
                ((zzp) ((zzi) obj).getService()).zze(new zzz(zzabVar, (TaskCompletionSource) obj2), c0907b2);
            }
        };
        a2.f5046b = 1515;
        return doWrite(a2.a());
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zzc(final Account account, final String str, final Bundle bundle) {
        D.h(account, "Account name cannot be null!");
        D.e(str, "Scope cannot be null!");
        B a2 = AbstractC0562v.a();
        a2.f5049e = new C1285d[]{AbstractC0911f.f13684c};
        a2.f5048d = new InterfaceC0559s() { // from class: com.google.android.gms.internal.auth.zzs
            @Override // com.google.android.gms.common.api.internal.InterfaceC0559s
            public final void accept(Object obj, Object obj2) {
                zzab zzabVar = zzab.this;
                ((zzp) ((zzi) obj).getService()).zzf(new zzw(zzabVar, (TaskCompletionSource) obj2), account, str, bundle);
            }
        };
        a2.f5046b = 1512;
        return doWrite(a2.a());
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zzd(final Account account) {
        D.h(account, "account cannot be null.");
        B a2 = AbstractC0562v.a();
        a2.f5049e = new C1285d[]{AbstractC0911f.f13683b};
        a2.f5048d = new InterfaceC0559s() { // from class: com.google.android.gms.internal.auth.zzr
            @Override // com.google.android.gms.common.api.internal.InterfaceC0559s
            public final void accept(Object obj, Object obj2) {
                zzab zzabVar = zzab.this;
                ((zzp) ((zzi) obj).getService()).zzg(new zzaa(zzabVar, (TaskCompletionSource) obj2), account);
            }
        };
        a2.f5046b = 1517;
        return doWrite(a2.a());
    }

    @Override // com.google.android.gms.internal.auth.zzg
    public final Task zze(final String str) {
        D.h(str, "Client package name cannot be null!");
        B a2 = AbstractC0562v.a();
        a2.f5049e = new C1285d[]{AbstractC0911f.f13683b};
        a2.f5048d = new InterfaceC0559s() { // from class: com.google.android.gms.internal.auth.zzq
            @Override // com.google.android.gms.common.api.internal.InterfaceC0559s
            public final void accept(Object obj, Object obj2) {
                zzab zzabVar = zzab.this;
                ((zzp) ((zzi) obj).getService()).zzh(new zzy(zzabVar, (TaskCompletionSource) obj2), str);
            }
        };
        a2.f5046b = 1514;
        return doWrite(a2.a());
    }
}
