package com.google.android.libraries.places.internal;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.i0;
import androidx.lifecycle.t;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import java.util.List;

/* loaded from: classes2.dex */
public final class zzgf extends i0 {
    private final zzfs zza;
    private final zzgi zzb;
    private final zzgj zzc;
    private Runnable zze;
    private final Handler zzd = new Handler(Looper.getMainLooper());
    private final t zzf = new t();

    /* synthetic */ zzgf(zzfs zzfsVar, zzgi zzgiVar, zzgj zzgjVar, zzge zzgeVar) {
        this.zza = zzfsVar;
        this.zzb = zzgiVar;
        this.zzc = zzgjVar;
    }

    private static Status zzn(Exception exc) {
        return exc instanceof ApiException ? ((ApiException) exc).getStatus() : new Status(13, exc.getMessage());
    }

    private final void zzo(zzfn zzfnVar) {
        if (zzfnVar.equals(this.zzf.f())) {
            return;
        }
        this.zzf.n(zzfnVar);
    }

    private static boolean zzp(Status status) {
        return status.isCanceled() || status.getStatusCode() == 9012 || status.getStatusCode() == 9011;
    }

    @Override // androidx.lifecycle.i0
    protected final void onCleared() {
        try {
            this.zza.zzc();
            this.zzd.removeCallbacks(this.zze);
            this.zzb.zzo();
            this.zzc.zza(this.zzb);
        } catch (Error | RuntimeException e10) {
            zzev.zzb(e10);
            throw e10;
        }
    }

    public final LiveData zza() {
        return this.zzf;
    }

    final /* synthetic */ void zzb(String str, Task task) {
        zzfn zzq;
        if (task.isCanceled()) {
            return;
        }
        Exception exception = task.getException();
        if (exception == null) {
            this.zzb.zzp();
            List<AutocompletePrediction> autocompletePredictions = ((FindAutocompletePredictionsResponse) task.getResult()).getAutocompletePredictions();
            zzq = autocompletePredictions.isEmpty() ? zzfn.zzh(str) : zzfn.zzj(autocompletePredictions);
        } else {
            this.zzb.zzr();
            Status zzn = zzn(exception);
            zzq = zzp(zzn) ? zzfn.zzq(zzn) : zzfn.zzi(str, zzn);
        }
        zzo(zzq);
    }

    final /* synthetic */ void zzc(AutocompletePrediction autocompletePrediction, Task task) {
        zzfn zzq;
        if (task.isCanceled()) {
            return;
        }
        Exception exception = task.getException();
        if (exception == null) {
            this.zzb.zzq();
            zzq = zzfn.zzn(((FetchPlaceResponse) task.getResult()).getPlace());
        } else {
            this.zzb.zzs();
            Status zzn = zzn(exception);
            zzq = zzp(zzn) ? zzfn.zzq(zzn) : zzfn.zzm(autocompletePrediction, zzn);
        }
        zzo(zzq);
    }

    final /* synthetic */ void zzd(final String str) {
        this.zza.zzb(str).addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.libraries.places.internal.zzgb
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                zzgf.this.zzb(str, task);
            }
        });
    }

    public final void zze(Bundle bundle) {
        if (bundle == null) {
            this.zzf.n(zzfn.zzo());
        }
    }

    public final void zzf(final AutocompletePrediction autocompletePrediction, int i10) {
        this.zzb.zzu(i10);
        Task zza = this.zza.zza(autocompletePrediction);
        if (!zza.isComplete()) {
            zzo(zzfn.zzg());
        }
        zza.addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.libraries.places.internal.zzga
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                zzgf.this.zzc(autocompletePrediction, task);
            }
        });
    }

    public final void zzg() {
        this.zzb.zzv();
    }

    public final void zzh() {
        this.zzb.zzl();
    }

    public final void zzi() {
        this.zzb.zzm();
    }

    public final void zzj() {
        this.zzb.zzn();
        zzo(zzfn.zzl());
    }

    public final void zzk() {
        this.zzb.zzw();
        zzm("");
    }

    public final void zzl(String str) {
        this.zza.zzc();
        zzm(str);
        zzo(zzfn.zzp());
    }

    public final void zzm(final String str) {
        zzfn zzg;
        this.zzb.zzt(str);
        this.zzd.removeCallbacks(this.zze);
        if (str.isEmpty()) {
            this.zza.zzc();
            zzg = zzfn.zzk();
        } else {
            Runnable runnable = new Runnable() { // from class: com.google.android.libraries.places.internal.zzgc
                @Override // java.lang.Runnable
                public final void run() {
                    zzgf.this.zzd(str);
                }
            };
            this.zze = runnable;
            this.zzd.postDelayed(runnable, 100L);
            zzg = zzfn.zzg();
        }
        zzo(zzg);
    }
}
