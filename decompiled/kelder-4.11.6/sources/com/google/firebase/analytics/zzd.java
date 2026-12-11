package com.google.firebase.analytics;

import F2.C;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.internal.measurement.B3;
import com.google.android.gms.internal.measurement.C0886l3;
import com.google.android.gms.internal.measurement.C0896m3;
import com.google.android.gms.internal.measurement.C0906n3;
import com.google.android.gms.internal.measurement.C0915o3;
import com.google.android.gms.internal.measurement.C0959t3;
import com.google.android.gms.internal.measurement.C0986w3;
import com.google.android.gms.internal.measurement.C1004y3;
import com.google.android.gms.internal.measurement.C1013z3;
import com.google.android.gms.internal.measurement.C3;
import com.google.android.gms.internal.measurement.F3;
import com.google.android.gms.internal.measurement.T2;
import g3.E0;
import g3.F0;
import g3.U0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class zzd implements U0 {
    final /* synthetic */ F3 zza;

    public zzd(F3 f32) {
        this.zza = f32;
    }

    @Override // g3.U0
    public final void zza(String str, String str2, Bundle bundle) {
        F3 f32 = this.zza;
        f32.getClass();
        f32.c(new C1013z3(f32, null, null, str, str2, bundle, true, true));
    }

    public final void zzb(String str, String str2, Bundle bundle, long j, long j6) {
        F3 f32 = this.zza;
        Long valueOf = Long.valueOf(j);
        f32.getClass();
        f32.c(new C1013z3(f32, valueOf, 0L, str, str2, bundle, true, false));
    }

    @Override // g3.U0
    public final Map zzd(String str, String str2, boolean z2) {
        return this.zza.a(str, str2, z2);
    }

    public final void zze(E0 e02) {
        F3 f32 = this.zza;
        f32.getClass();
        B3 b32 = new B3(e02);
        if (f32.f6832f != null) {
            try {
                f32.f6832f.setEventInterceptor(b32);
                return;
            } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                Log.w("FA", "Failed to set event interceptor on calling thread. Trying again on the dynamite thread.");
            }
        }
        f32.c(new C0915o3(f32, b32));
    }

    public final void zzf(F0 f02) {
        this.zza.f(f02);
    }

    public final void zzg(F0 f02) {
        Pair pair;
        F3 f32 = this.zza;
        f32.getClass();
        C.h(f02);
        ArrayList arrayList = f32.f6829c;
        synchronized (arrayList) {
            int i5 = 0;
            while (true) {
                try {
                    if (i5 >= arrayList.size()) {
                        pair = null;
                        break;
                    } else {
                        if (f02.equals(((Pair) arrayList.get(i5)).first)) {
                            pair = (Pair) arrayList.get(i5);
                            break;
                        }
                        i5++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (pair == null) {
                Log.w("FA", "OnEventListener had not been registered.");
                return;
            }
            arrayList.remove(pair);
            C3 c32 = (C3) pair.second;
            if (f32.f6832f != null) {
                try {
                    f32.f6832f.unregisterOnMeasurementEventListener(c32);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w("FA", "Failed to unregister event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            f32.c(new C1004y3(f32, c32, 1));
        }
    }

    @Override // g3.U0
    public final String zzh() {
        F3 f32 = this.zza;
        f32.getClass();
        T2 t22 = new T2();
        f32.c(new C0959t3(f32, t22, 3));
        return t22.e(500L);
    }

    @Override // g3.U0
    public final String zzi() {
        F3 f32 = this.zza;
        f32.getClass();
        T2 t22 = new T2();
        f32.c(new C0959t3(f32, t22, 4));
        return t22.e(500L);
    }

    @Override // g3.U0
    public final String zzj() {
        F3 f32 = this.zza;
        f32.getClass();
        T2 t22 = new T2();
        f32.c(new C0959t3(f32, t22, 1));
        return t22.e(50L);
    }

    @Override // g3.U0
    public final String zzk() {
        F3 f32 = this.zza;
        f32.getClass();
        T2 t22 = new T2();
        f32.c(new C0959t3(f32, t22, 0));
        return t22.e(500L);
    }

    @Override // g3.U0
    public final long zzl() {
        return this.zza.h();
    }

    @Override // g3.U0
    public final void zzm(String str) {
        F3 f32 = this.zza;
        f32.getClass();
        f32.c(new C0906n3(f32, str, 1));
    }

    @Override // g3.U0
    public final void zzn(String str) {
        F3 f32 = this.zza;
        f32.getClass();
        f32.c(new C0906n3(f32, str, 2));
    }

    @Override // g3.U0
    public final void zzo(Bundle bundle) {
        F3 f32 = this.zza;
        f32.getClass();
        f32.c(new C0886l3(f32, bundle, 0));
    }

    @Override // g3.U0
    public final void zzp(String str, String str2, Bundle bundle) {
        F3 f32 = this.zza;
        f32.getClass();
        f32.c(new C0896m3(f32, str, str2, bundle));
    }

    @Override // g3.U0
    public final List zzq(String str, String str2) {
        return this.zza.g(str, str2);
    }

    @Override // g3.U0
    public final int zzr(String str) {
        return this.zza.b(str);
    }

    public final Object zzx(int i5) {
        F3 f32 = this.zza;
        f32.getClass();
        T2 t22 = new T2();
        f32.c(new C0986w3(f32, t22, i5));
        return T2.J(t22.f(15000L), Object.class);
    }
}
