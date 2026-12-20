package com.google.android.gms.measurement.internal;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import androidx.core.content.a;
import java.io.IOException;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class zzam extends zzgj {
    private long zza;
    private String zzb;
    private AccountManager zzc;
    private Boolean zzd;
    private long zze;

    zzam(zzfp zzfpVar) {
        super(zzfpVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzgj
    protected final boolean zza() {
        Calendar calendar = Calendar.getInstance();
        this.zza = TimeUnit.MINUTES.convert(calendar.get(15) + calendar.get(16), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        String lowerCase = language.toLowerCase(locale2);
        String lowerCase2 = locale.getCountry().toLowerCase(locale2);
        StringBuilder sb2 = new StringBuilder(String.valueOf(lowerCase).length() + 1 + String.valueOf(lowerCase2).length());
        sb2.append(lowerCase);
        sb2.append("-");
        sb2.append(lowerCase2);
        this.zzb = sb2.toString();
        return false;
    }

    public final long zzb() {
        zzv();
        return this.zza;
    }

    public final String zzc() {
        zzv();
        return this.zzb;
    }

    final long zzd() {
        zzg();
        return this.zze;
    }

    final void zze() {
        zzg();
        this.zzd = null;
        this.zze = 0L;
    }

    final boolean zzf() {
        zzg();
        long currentTimeMillis = this.zzs.zzay().currentTimeMillis();
        if (currentTimeMillis - this.zze > 86400000) {
            this.zzd = null;
        }
        Boolean bool = this.zzd;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (a.checkSelfPermission(this.zzs.zzax(), "android.permission.GET_ACCOUNTS") != 0) {
            this.zzs.zzau().zzf().zza("Permission error checking for dasher/unicorn accounts");
        } else {
            if (this.zzc == null) {
                this.zzc = AccountManager.get(this.zzs.zzax());
            }
            try {
                Account[] result = this.zzc.getAccountsByTypeAndFeatures("com.google", new String[]{"service_HOSTED"}, null, null).getResult();
                if (result != null && result.length > 0) {
                    this.zzd = Boolean.TRUE;
                    this.zze = currentTimeMillis;
                    return true;
                }
                Account[] result2 = this.zzc.getAccountsByTypeAndFeatures("com.google", new String[]{"service_uca"}, null, null).getResult();
                if (result2 != null && result2.length > 0) {
                    this.zzd = Boolean.TRUE;
                    this.zze = currentTimeMillis;
                    return true;
                }
            } catch (AuthenticatorException e10) {
                e = e10;
                this.zzs.zzau().zzc().zzb("Exception checking account types", e);
                this.zze = currentTimeMillis;
                this.zzd = Boolean.FALSE;
                return false;
            } catch (OperationCanceledException e11) {
                e = e11;
                this.zzs.zzau().zzc().zzb("Exception checking account types", e);
                this.zze = currentTimeMillis;
                this.zzd = Boolean.FALSE;
                return false;
            } catch (IOException e12) {
                e = e12;
                this.zzs.zzau().zzc().zzb("Exception checking account types", e);
                this.zze = currentTimeMillis;
                this.zzd = Boolean.FALSE;
                return false;
            }
        }
        this.zze = currentTimeMillis;
        this.zzd = Boolean.FALSE;
        return false;
    }
}
