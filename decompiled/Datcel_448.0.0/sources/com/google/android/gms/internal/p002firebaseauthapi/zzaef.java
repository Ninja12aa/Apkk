package com.google.android.gms.internal.p002firebaseauthapi;

import Q4.i;
import X4.B;
import X4.F;
import X4.s;
import X4.u;
import X4.y;
import Y4.E;
import android.content.Context;
import com.google.android.gms.common.internal.D;
import java.util.concurrent.ScheduledExecutorService;
import x3.C1439a;

/* loaded from: classes.dex */
public final class zzaef {
    private static final C1439a zza = new C1439a("FirebaseAuth", "FirebaseAuthFallback:");
    private final zzaam zzb;
    private final zzafu zzc;

    public zzaef(i iVar, ScheduledExecutorService scheduledExecutorService) {
        D.g(iVar);
        iVar.b();
        Context context = iVar.f5448a;
        D.g(context);
        this.zzb = new zzaam(new zzaet(iVar, zzaeu.zza()));
        this.zzc = new zzafu(context, scheduledExecutorService);
    }

    public final void zza(String str, String str2, zzaed zzaedVar) {
        D.d(str);
        D.g(zzaedVar);
        this.zzb.zza(str, str2, new zzaeg(zzaedVar, zza));
    }

    public final void zzb(String str, String str2, zzaed zzaedVar) {
        D.d(str);
        D.d(str2);
        D.g(zzaedVar);
        this.zzb.zzb(str, str2, new zzaeg(zzaedVar, zza));
    }

    public final void zzc(String str, String str2, zzaed zzaedVar) {
        D.d(str);
        D.d(str2);
        D.g(zzaedVar);
        this.zzb.zzc(str, str2, new zzaeg(zzaedVar, zza));
    }

    public final void zzd(String str, String str2, zzaed zzaedVar) {
        D.d(str);
        D.g(zzaedVar);
        this.zzb.zzd(str, str2, new zzaeg(zzaedVar, zza));
    }

    public final void zze(String str, String str2, zzaed zzaedVar) {
        D.d(str);
        this.zzb.zze(str, str2, new zzaeg(zzaedVar, zza));
    }

    public final void zzf(String str, String str2, zzaed zzaedVar) {
        D.d(str);
        D.d(str2);
        D.g(zzaedVar);
        this.zzb.zzf(str, str2, new zzaeg(zzaedVar, zza));
    }

    public final void zze(String str, zzaed zzaedVar) {
        D.d(str);
        D.g(zzaedVar);
        this.zzb.zzf(str, new zzaeg(zzaedVar, zza));
    }

    public final void zza(zzahu zzahuVar, zzaed zzaedVar) {
        D.g(zzahuVar);
        D.d(zzahuVar.zzb());
        D.g(zzaedVar);
        this.zzb.zza(zzahuVar, new zzaeg(zzaedVar, zza));
    }

    public final void zzd(String str, zzaed zzaedVar) {
        D.g(zzaedVar);
        this.zzb.zze(str, new zzaeg(zzaedVar, zza));
    }

    public final void zzb(String str, zzaed zzaedVar) {
        D.d(str);
        D.g(zzaedVar);
        this.zzb.zzb(str, new zzaeg(zzaedVar, zza));
    }

    public final void zzc(String str, zzaed zzaedVar) {
        D.d(str);
        D.g(zzaedVar);
        this.zzb.zzc(str, new zzaeg(zzaedVar, zza));
    }

    public final void zza(String str, String str2, String str3, String str4, zzaed zzaedVar) {
        D.d(str);
        D.d(str2);
        D.g(zzaedVar);
        this.zzb.zza(str, str2, str3, str4, new zzaeg(zzaedVar, zza));
    }

    public final void zzb(zzahe zzaheVar, zzaed zzaedVar) {
        D.g(zzaheVar);
        D.d(zzaheVar.zzc());
        D.g(zzaedVar);
        this.zzb.zzb(zzaheVar, new zzaeg(zzaedVar, zza));
    }

    public final void zzc(zzahe zzaheVar, zzaed zzaedVar) {
        D.g(zzaheVar);
        this.zzb.zzc(zzaheVar, new zzaeg(zzaedVar, zza));
    }

    public final void zza(String str, zzaed zzaedVar) {
        D.d(str);
        D.g(zzaedVar);
        this.zzb.zza(str, new zzaeg(zzaedVar, zza));
    }

    public final void zzb(String str, String str2, String str3, String str4, zzaed zzaedVar) {
        D.d(str);
        D.d(str2);
        D.g(zzaedVar);
        this.zzb.zzb(str, str2, str3, str4, new zzaeg(zzaedVar, zza));
    }

    public final void zza(s sVar, String str, String str2, String str3, zzaed zzaedVar) {
        zzagr zza2;
        D.g(sVar);
        D.e(str, "cachedTokenState should not be empty.");
        D.g(zzaedVar);
        if (sVar instanceof y) {
            u uVar = ((y) sVar).f7584a;
            String str4 = uVar.f7568a;
            D.g(str4);
            String str5 = uVar.f7569b;
            D.g(str5);
            zza2 = zzagv.zza(str, str4, str5, str2, str3);
        } else if (sVar instanceof B) {
            B b9 = (B) sVar;
            E e9 = b9.f7479b;
            D.g(e9);
            D.d(str2);
            String str6 = e9.f7905f;
            D.d(str6);
            String str7 = b9.f7478a;
            D.d(str7);
            zza2 = zzagx.zza(str, str2, str6, str7, str3);
        } else {
            throw new IllegalArgumentException("multiFactorAssertion must be either PhoneMultiFactorAssertion or TotpMultiFactorAssertion.");
        }
        this.zzb.zza(zza2, str, new zzaeg(zzaedVar, zza));
    }

    public final void zza(String str, s sVar, String str2, zzaed zzaedVar) {
        D.d(str);
        D.g(sVar);
        D.g(zzaedVar);
        if (sVar instanceof y) {
            zzaam zzaamVar = this.zzb;
            u uVar = ((y) sVar).f7584a;
            String str3 = uVar.f7568a;
            D.g(str3);
            String str4 = uVar.f7569b;
            D.g(str4);
            zzaamVar.zza(zzagu.zza(str, str3, str4, str2), new zzaeg(zzaedVar, zza));
            return;
        }
        if (sVar instanceof B) {
            B b9 = (B) sVar;
            zzaam zzaamVar2 = this.zzb;
            String str5 = b9.f7478a;
            D.d(str5);
            String str6 = b9.f7480c;
            D.d(str6);
            zzaamVar2.zza(zzagw.zza(str, str5, str2, str6), new zzaeg(zzaedVar, zza));
            return;
        }
        throw new IllegalArgumentException("multiFactorAssertion must be either PhoneMultiFactorAssertion or TotpMultiFactorAssertion.");
    }

    public final void zza(zzahg zzahgVar, zzaed zzaedVar) {
        D.g(zzahgVar);
        this.zzb.zza(zzahgVar, new zzaeg(zzaedVar, zza));
    }

    public final void zza(zzahl zzahlVar, zzaed zzaedVar) {
        D.g(zzahlVar);
        this.zzb.zza(zzahlVar, new zzaeg(zzaedVar, zza));
    }

    public final void zza(String str, String str2, String str3, String str4, String str5, zzaed zzaedVar) {
        D.d(str);
        D.d(str2);
        D.d(str3);
        D.g(zzaedVar);
        this.zzb.zza(str, str2, str3, str4, str5, new zzaeg(zzaedVar, zza));
    }

    public final void zza(String str, zzait zzaitVar, zzaed zzaedVar) {
        D.d(str);
        D.g(zzaitVar);
        D.g(zzaedVar);
        this.zzb.zza(str, zzaitVar, new zzaeg(zzaedVar, zza));
    }

    public final void zza(zzahr zzahrVar, zzaed zzaedVar) {
        D.g(zzaedVar);
        D.g(zzahrVar);
        String zzb = zzahrVar.zzb();
        D.d(zzb);
        this.zzb.zza(zzb, zzahrVar.zza(), new zzaeg(zzaedVar, zza));
    }

    public final void zza(zzahw zzahwVar, zzaed zzaedVar) {
        D.g(zzahwVar);
        this.zzb.zza(zzahwVar, new zzaeg(zzaedVar, zza));
    }

    public final void zza(zzahe zzaheVar, zzaed zzaedVar) {
        D.g(zzaheVar);
        D.d(zzaheVar.zzd());
        D.g(zzaedVar);
        this.zzb.zza(zzaheVar, new zzaeg(zzaedVar, zza));
    }

    public final void zza(zzaib zzaibVar, zzaed zzaedVar) {
        D.g(zzaedVar);
        D.g(zzaibVar);
        String zzd = zzaibVar.zzd();
        zzaeg zzaegVar = new zzaeg(zzaedVar, zza);
        if (this.zzc.zzc(zzd)) {
            if (zzaibVar.zze()) {
                this.zzc.zzb(zzd);
            } else {
                this.zzc.zzb(zzaegVar, zzd);
                return;
            }
        }
        long zzb = zzaibVar.zzb();
        boolean zzf = zzaibVar.zzf();
        if (zza(zzb, zzf)) {
            zzaibVar.zza(new zzage(this.zzc.zzb()));
        }
        this.zzc.zza(zzd, zzaegVar, zzb, zzf);
        this.zzb.zza(zzaibVar, this.zzc.zza(zzaegVar, zzd));
    }

    public final void zza(zzaif zzaifVar, zzaed zzaedVar) {
        D.g(zzaifVar);
        D.g(zzaedVar);
        this.zzb.zzd(zzaifVar.zza(), new zzaeg(zzaedVar, zza));
    }

    public final void zza(zzait zzaitVar, zzaed zzaedVar) {
        D.g(zzaitVar);
        D.g(zzaedVar);
        this.zzb.zza(zzaitVar, new zzaeg(zzaedVar, zza));
    }

    public final void zza(zzaiu zzaiuVar, zzaed zzaedVar) {
        D.g(zzaiuVar);
        D.g(zzaedVar);
        this.zzb.zza(zzaiuVar, new zzaeg(zzaedVar, zza));
    }

    public final void zza(zzagp zzagpVar, zzaed zzaedVar) {
        D.g(zzaedVar);
        D.g(zzagpVar.zzb());
        this.zzb.zza(zzagpVar.zzb(), zzagpVar.zzc(), new zzaeg(zzaedVar, zza));
    }

    public final void zza(zzaai zzaaiVar, zzaed zzaedVar) {
        D.g(zzaedVar);
        D.g(zzaaiVar);
        u zza2 = zzaaiVar.zza();
        D.g(zza2);
        this.zzb.zza(zzafo.zza(zza2), new zzaeg(zzaedVar, zza));
    }

    public final void zza(String str, String str2, String str3, long j9, boolean z8, boolean z9, String str4, String str5, String str6, boolean z10, zzaed zzaedVar) {
        D.e(str, "idToken should not be empty.");
        D.g(zzaedVar);
        zzaeg zzaegVar = new zzaeg(zzaedVar, zza);
        if (this.zzc.zzc(str2)) {
            if (z8) {
                this.zzc.zzb(str2);
            } else {
                this.zzc.zzb(zzaegVar, str2);
                return;
            }
        }
        zzaik zza2 = zzaik.zza(str, str2, str3, str4, str5, str6, null);
        if (zza(j9, z10)) {
            zza2.zza(new zzage(this.zzc.zzb()));
        }
        this.zzc.zza(str2, zzaegVar, j9, z10);
        this.zzb.zza(zza2, this.zzc.zza(zzaegVar, str2));
    }

    public final void zza(zzaah zzaahVar, zzaed zzaedVar) {
        D.g(zzaahVar);
        D.g(zzaedVar);
        String str = zzaahVar.zzb().f7588d;
        zzaeg zzaegVar = new zzaeg(zzaedVar, zza);
        if (this.zzc.zzc(str)) {
            if (zzaahVar.zzh()) {
                this.zzc.zzb(str);
            } else {
                this.zzc.zzb(zzaegVar, str);
                return;
            }
        }
        long zza2 = zzaahVar.zza();
        boolean zzi = zzaahVar.zzi();
        zzaii zza3 = zzaii.zza(zzaahVar.zze(), zzaahVar.zzb().f7585a, zzaahVar.zzb().f7588d, zzaahVar.zzd(), zzaahVar.zzg(), zzaahVar.zzf(), zzaahVar.zzc());
        if (zza(zza2, zzi)) {
            zza3.zza(new zzage(this.zzc.zzb()));
        }
        this.zzc.zza(str, zzaegVar, zza2, zzi);
        this.zzb.zza(zza3, this.zzc.zza(zzaegVar, str));
    }

    public final void zza(zzaim zzaimVar, zzaed zzaedVar) {
        D.g(zzaedVar);
        this.zzb.zza(zzaimVar, new zzaeg(zzaedVar, zza));
    }

    public final void zza(String str, String str2, String str3, zzaed zzaedVar) {
        D.e(str, "cachedTokenState should not be empty.");
        D.e(str2, "uid should not be empty.");
        D.g(zzaedVar);
        this.zzb.zza(str, str2, str3, new zzaeg(zzaedVar, zza));
    }

    public final void zza(String str, F f9, zzaed zzaedVar) {
        D.d(str);
        D.g(f9);
        D.g(zzaedVar);
        this.zzb.zza(str, f9, new zzaeg(zzaedVar, zza));
    }

    private static boolean zza(long j9, boolean z8) {
        if (j9 > 0 && z8) {
            return true;
        }
        zza.f("App hash will not be appended to the request.", new Object[0]);
        return false;
    }
}
