package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.os.Bundle;
import com.google.android.gms.common.api.internal.C0542a;
import com.google.android.gms.tasks.Task;
import k3.C0907b;

/* loaded from: classes.dex */
public interface zzg {
    /* synthetic */ C0542a getApiKey();

    Task zza(zzbw zzbwVar);

    Task zzb(C0907b c0907b);

    Task zzc(Account account, String str, Bundle bundle);

    Task zzd(Account account);

    Task zze(String str);
}
