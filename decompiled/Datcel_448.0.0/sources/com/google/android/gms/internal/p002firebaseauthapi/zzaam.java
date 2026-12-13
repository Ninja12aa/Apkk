package com.google.android.gms.internal.p002firebaseauthapi;

import X4.C0305e;
import X4.F;
import X4.K;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.D;
import r2.AbstractC1195i;

/* loaded from: classes.dex */
public final class zzaam {
    private final zzafl zza;

    public zzaam(zzafl zzaflVar) {
        D.g(zzaflVar);
        this.zza = zzaflVar;
    }

    public final void zzb(String str, String str2, zzaeg zzaegVar) {
        D.d(str);
        D.d(str2);
        D.g(zzaegVar);
        zza(str, new zzace(this, str2, zzaegVar));
    }

    public final void zzc(String str, String str2, zzaeg zzaegVar) {
        D.d(str);
        D.d(str2);
        D.g(zzaegVar);
        zza(str, new zzacd(this, str2, zzaegVar));
    }

    public final void zzd(String str, String str2, zzaeg zzaegVar) {
        D.d(str);
        D.g(zzaegVar);
        this.zza.zza(new zzahu(str, null, str2), new zzaav(this, zzaegVar));
    }

    public final void zze(String str, String str2, zzaeg zzaegVar) {
        D.d(str);
        D.g(zzaegVar);
        this.zza.zza(new zzagk(str, str2), new zzaat(this, zzaegVar));
    }

    public final void zzf(String str, zzaeg zzaegVar) {
        D.d(str);
        D.g(zzaegVar);
        zza(str, new zzabi(this, zzaegVar));
    }

    public static void zza(zzaam zzaamVar, zzaiv zzaivVar, zzaeg zzaegVar, zzafk zzafkVar) {
        Status w9;
        if (zzaivVar.zzo()) {
            K zzb = zzaivVar.zzb();
            String zzc = zzaivVar.zzc();
            String zzj = zzaivVar.zzj();
            if (zzaivVar.zzm()) {
                w9 = new Status(17012, null, null, null);
            } else {
                w9 = AbstractC1195i.w(zzaivVar.zzd());
            }
            zzaegVar.zza(new zzaak(w9, zzb, zzc, zzj));
            return;
        }
        zzaamVar.zza(new zzahn(zzaivVar.zzi(), zzaivVar.zze(), Long.valueOf(zzaivVar.zza()), "Bearer"), zzaivVar.zzh(), zzaivVar.zzg(), Boolean.valueOf(zzaivVar.zzn()), zzaivVar.zzb(), zzaegVar, zzafkVar);
    }

    public final void zzf(String str, String str2, zzaeg zzaegVar) {
        D.d(str);
        D.d(str2);
        D.g(zzaegVar);
        zza(str2, new zzabh(this, str, zzaegVar));
    }

    private final void zzd(zzahe zzaheVar, zzaeg zzaegVar) {
        D.g(zzaheVar);
        D.g(zzaegVar);
        this.zza.zza(zzaheVar, new zzaca(this, zzaegVar));
    }

    public final void zzb(String str, zzaeg zzaegVar) {
        D.d(str);
        D.g(zzaegVar);
        this.zza.zza(new zzahb(str), new zzaal(this, zzaegVar));
    }

    public final void zzc(String str, zzaeg zzaegVar) {
        D.d(str);
        D.g(zzaegVar);
        zza(str, new zzabt(this, zzaegVar));
    }

    public final void zze(String str, zzaeg zzaegVar) {
        D.g(zzaegVar);
        this.zza.zza(new zzaie(str), new zzabz(this, zzaegVar));
    }

    public final void zzc(zzahe zzaheVar, zzaeg zzaegVar) {
        zzd(zzaheVar, zzaegVar);
    }

    public final void zzd(String str, zzaeg zzaegVar) {
        D.g(zzaegVar);
        this.zza.zza(str, new zzabx(this, zzaegVar));
    }

    public final void zzb(zzahe zzaheVar, zzaeg zzaegVar) {
        D.d(zzaheVar.zzc());
        D.g(zzaegVar);
        this.zza.zza(zzaheVar, new zzaaw(this, zzaegVar));
    }

    public final void zzb(String str, String str2, String str3, String str4, zzaeg zzaegVar) {
        D.d(str);
        D.d(str2);
        D.g(zzaegVar);
        this.zza.zza(new zzaiw(str, str2, str3, str4), new zzaan(this, zzaegVar));
    }

    public static /* synthetic */ void zza(zzaam zzaamVar, zzaeg zzaegVar, zzaie zzaieVar, zzafk zzafkVar) {
        D.g(zzaegVar);
        D.g(zzaieVar);
        D.g(zzafkVar);
        zzaamVar.zza.zza(zzaieVar, new zzabb(zzaamVar, zzaegVar, zzafkVar));
    }

    public static /* synthetic */ void zza(zzaam zzaamVar, zzaeg zzaegVar, zzahn zzahnVar, zzaid zzaidVar, zzafk zzafkVar) {
        D.g(zzaegVar);
        D.g(zzahnVar);
        D.g(zzaidVar);
        D.g(zzafkVar);
        zzaamVar.zza.zza(new zzaha(zzahnVar.zzc()), new zzaas(zzaamVar, zzafkVar, zzaegVar, zzahnVar, zzaidVar));
    }

    public static /* synthetic */ void zza(zzaam zzaamVar, zzaeg zzaegVar, zzahn zzahnVar, zzahc zzahcVar, zzaid zzaidVar, zzafk zzafkVar) {
        D.g(zzaegVar);
        D.g(zzahnVar);
        D.g(zzahcVar);
        D.g(zzaidVar);
        D.g(zzafkVar);
        zzaamVar.zza.zza(zzaidVar, new zzaar(zzaamVar, zzaidVar, zzahcVar, zzaegVar, zzahnVar, zzafkVar));
    }

    public final void zza(String str, String str2, zzaeg zzaegVar) {
        D.d(str);
        D.g(zzaegVar);
        zzaid zzaidVar = new zzaid();
        zzaidVar.zze(str);
        zzaidVar.zzh(str2);
        this.zza.zza(zzaidVar, new zzacg(this, zzaegVar));
    }

    public final void zza(zzahu zzahuVar, zzaeg zzaegVar) {
        D.d(zzahuVar.zzb());
        D.g(zzaegVar);
        this.zza.zza(zzahuVar, new zzaax(this, zzaegVar));
    }

    public final void zza(String str, String str2, String str3, String str4, zzaeg zzaegVar) {
        D.d(str);
        D.d(str2);
        D.g(zzaegVar);
        this.zza.zza(new zzaie(str, str2, null, str3, str4, null), new zzaao(this, zzaegVar));
    }

    public final void zza(String str, zzaeg zzaegVar) {
        D.d(str);
        D.g(zzaegVar);
        zza(str, new zzabv(this, zzaegVar));
    }

    private final void zza(String str, zzafn<zzahn> zzafnVar) {
        D.g(zzafnVar);
        D.d(str);
        zzahn zzb = zzahn.zzb(str);
        if (zzb.zzg()) {
            zzafnVar.zza((zzafn<zzahn>) zzb);
        } else {
            this.zza.zza(new zzahb(zzb.zzd()), new zzacf(this, zzafnVar));
        }
    }

    public final void zza(zzagr zzagrVar, String str, zzaeg zzaegVar) {
        D.g(zzagrVar);
        D.g(zzaegVar);
        zza(str, new zzabn(this, zzagrVar, zzaegVar));
    }

    public final void zza(zzagt zzagtVar, zzaeg zzaegVar) {
        D.g(zzagtVar);
        D.g(zzaegVar);
        this.zza.zza(zzagtVar, new zzabp(this, zzaegVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(zzagp zzagpVar, zzaeg zzaegVar) {
        D.g(zzagpVar);
        D.g(zzaegVar);
        this.zza.zza(zzagpVar, new zzaap(this, zzaegVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(zzahn zzahnVar, String str, String str2, Boolean bool, K k2, zzaeg zzaegVar, zzafk zzafkVar) {
        D.g(zzahnVar);
        D.g(zzafkVar);
        D.g(zzaegVar);
        this.zza.zza(new zzaha(zzahnVar.zzc()), new zzaau(this, zzafkVar, str2, str, bool, k2, zzaegVar, zzahnVar));
    }

    public final void zza(zzahg zzahgVar, zzaeg zzaegVar) {
        D.g(zzahgVar);
        D.g(zzaegVar);
        this.zza.zza(zzahgVar, new zzabu(this, zzaegVar));
    }

    public final void zza(zzahl zzahlVar, zzaeg zzaegVar) {
        D.g(zzahlVar);
        D.g(zzaegVar);
        this.zza.zza(zzahlVar, new zzabr(this, zzaegVar));
    }

    public final void zza(String str, String str2, String str3, String str4, String str5, zzaeg zzaegVar) {
        D.d(str);
        D.d(str2);
        D.d(str3);
        D.g(zzaegVar);
        zza(str3, new zzabc(this, str, str2, str4, str5, zzaegVar));
    }

    public final void zza(String str, zzait zzaitVar, zzaeg zzaegVar) {
        D.d(str);
        D.g(zzaitVar);
        D.g(zzaegVar);
        zza(str, new zzabg(this, zzaitVar, zzaegVar));
    }

    public final void zza(String str, zzaiy zzaiyVar, zzaeg zzaegVar) {
        D.d(str);
        D.g(zzaiyVar);
        D.g(zzaegVar);
        zza(str, new zzabe(this, zzaiyVar, zzaegVar));
    }

    public final void zza(zzahw zzahwVar, zzaeg zzaegVar) {
        this.zza.zza(zzahwVar, new zzacc(this, zzaegVar));
    }

    public final void zza(zzahe zzaheVar, zzaeg zzaegVar) {
        D.d(zzaheVar.zzd());
        D.g(zzaegVar);
        zzd(zzaheVar, zzaegVar);
    }

    public final void zza(zzaib zzaibVar, zzaeg zzaegVar) {
        D.d(zzaibVar.zzd());
        D.g(zzaegVar);
        this.zza.zza(zzaibVar, new zzaba(this, zzaegVar));
    }

    public final void zza(zzait zzaitVar, zzaeg zzaegVar) {
        D.g(zzaitVar);
        D.g(zzaegVar);
        zzaitVar.zzb(true);
        this.zza.zza(zzaitVar, new zzabl(this, zzaegVar));
    }

    public final void zza(zzaiu zzaiuVar, zzaeg zzaegVar) {
        D.g(zzaiuVar);
        D.g(zzaegVar);
        this.zza.zza(zzaiuVar, new zzaay(this, zzaegVar));
    }

    public final void zza(C0305e c0305e, String str, zzaeg zzaegVar) {
        D.g(c0305e);
        D.g(zzaegVar);
        if (c0305e.f7553e) {
            zza(c0305e.f7552d, new zzaaq(this, c0305e, str, zzaegVar));
        } else {
            zza(new zzagp(c0305e, null, str), zzaegVar);
        }
    }

    public final void zza(zzaiy zzaiyVar, zzaeg zzaegVar) {
        D.g(zzaiyVar);
        D.g(zzaegVar);
        this.zza.zza(zzaiyVar, new zzaaz(this, zzaegVar));
    }

    public final void zza(zzaig zzaigVar, zzaeg zzaegVar) {
        D.g(zzaigVar);
        D.g(zzaegVar);
        this.zza.zza(zzaigVar, new zzabo(this, zzaigVar, zzaegVar));
    }

    public final void zza(zzaii zzaiiVar, zzaeg zzaegVar) {
        D.g(zzaiiVar);
        D.g(zzaegVar);
        this.zza.zza(zzaiiVar, new zzabs(this, zzaegVar));
    }

    public final void zza(String str, String str2, String str3, zzaeg zzaegVar) {
        D.d(str);
        D.d(str2);
        D.g(zzaegVar);
        zza(str, new zzabj(this, str2, str3, zzaegVar));
    }

    public final void zza(String str, F f9, zzaeg zzaegVar) {
        D.d(str);
        D.g(f9);
        D.g(zzaegVar);
        zza(str, new zzacb(this, f9, zzaegVar));
    }
}
