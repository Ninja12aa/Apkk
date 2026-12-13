package com.google.android.gms.internal.p002firebaseauthapi;

import X4.t;
import Y4.M;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.TaskCompletionSource;
import r2.AbstractC1198l;

/* loaded from: classes.dex */
final class zzaeb extends zzaex<String, M> {
    private final String zzu;
    private final String zzv;

    public zzaeb(String str, String str2) {
        super(4);
        D.e(str, "code cannot be null or empty");
        this.zzu = str;
        this.zzv = str2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final String zza() {
        return "verifyPasswordResetCode";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaex
    public final void zzb() {
        char c3 = 5;
        char c9 = 3;
        zzahx zzahxVar = this.zzm;
        if (zzahxVar.zzg()) {
            zzahxVar.zzc();
        } else {
            zzahxVar.zzb();
        }
        zzahxVar.zzb();
        if (zzahxVar.zzh()) {
            String zzd = zzahxVar.zzd();
            zzd.getClass();
            switch (zzd) {
                case "REVERT_SECOND_FACTOR_ADDITION":
                    c3 = 6;
                    break;
                case "PASSWORD_RESET":
                    c3 = 0;
                    break;
                case "VERIFY_EMAIL":
                    c3 = 1;
                    break;
                case "VERIFY_AND_CHANGE_EMAIL":
                    break;
                case "EMAIL_SIGNIN":
                    c3 = 4;
                    break;
                case "RECOVER_EMAIL":
                    c3 = 2;
                    break;
                default:
                    c3 = 3;
                    break;
            }
            if (c3 != 4 && c3 != 3) {
                if (zzahxVar.zzf()) {
                    String zzb = zzahxVar.zzb();
                    t F5 = AbstractC1198l.F(zzahxVar.zza());
                    D.d(zzb);
                    D.g(F5);
                } else if (zzahxVar.zzg()) {
                    String zzc = zzahxVar.zzc();
                    String zzb2 = zzahxVar.zzb();
                    D.d(zzc);
                    D.d(zzb2);
                } else if (zzahxVar.zze()) {
                    D.d(zzahxVar.zzb());
                }
            }
            c9 = c3;
        }
        if (c9 != 0) {
            zza(new Status(17499, null, null, null));
        } else {
            zzb(this.zzm.zzb());
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzafi
    public final void zza(TaskCompletionSource taskCompletionSource, zzaef zzaefVar) {
        this.zzg = new zzafh(this, taskCompletionSource);
        zzaefVar.zzd(this.zzu, this.zzv, this.zzb);
    }
}
