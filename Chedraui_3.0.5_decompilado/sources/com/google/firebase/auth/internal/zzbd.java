package com.google.firebase.auth.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.internal.p002firebaseauthapi.zzto;
import com.google.android.gms.internal.p002firebaseauthapi.zzxq;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes2.dex */
public final class zzbd {
    static final long zza = 3600000;
    private static final List<String> zzb = new ArrayList(Arrays.asList("firebaseAppName", "firebaseUserUid", "operation", "tenantId", "verifyAssertionRequest", "statusCode", "statusMessage", "timestamp"));
    private static final zzbd zzc = new zzbd();
    private Task<AuthResult> zzd;
    private Task<String> zze;
    private long zzf = 0;

    private zzbd() {
    }

    public static zzbd zzc() {
        return zzc;
    }

    private static final void zzf(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor edit = sharedPreferences.edit();
        Iterator<String> it = zzb.iterator();
        while (it.hasNext()) {
            edit.remove(it.next());
        }
        edit.commit();
    }

    public final Task<AuthResult> zza() {
        if (DefaultClock.getInstance().currentTimeMillis() - this.zzf < zza) {
            return this.zzd;
        }
        return null;
    }

    public final Task<String> zzb() {
        if (DefaultClock.getInstance().currentTimeMillis() - this.zzf < zza) {
            return this.zze;
        }
        return null;
    }

    public final void zzd(Context context) {
        Preconditions.checkNotNull(context);
        zzf(context.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0));
        this.zzd = null;
        this.zzf = 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x007f, code lost:
    
        if (r4.equals("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN") == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zze(FirebaseAuth firebaseAuth) {
        Preconditions.checkNotNull(firebaseAuth);
        SharedPreferences sharedPreferences = firebaseAuth.getApp().getApplicationContext().getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0);
        if (firebaseAuth.getApp().getName().equals(sharedPreferences.getString("firebaseAppName", ""))) {
            if (sharedPreferences.contains("verifyAssertionRequest")) {
                zzxq zzxqVar = (zzxq) SafeParcelableSerializer.deserializeFromString(sharedPreferences.getString("verifyAssertionRequest", ""), zzxq.CREATOR);
                String string = sharedPreferences.getString("operation", "");
                String string2 = sharedPreferences.getString("tenantId", null);
                String string3 = sharedPreferences.getString("firebaseUserUid", "");
                this.zzf = sharedPreferences.getLong("timestamp", 0L);
                if (string2 != null) {
                    firebaseAuth.setTenantId(string2);
                    zzxqVar.zzf(string2);
                }
                int hashCode = string.hashCode();
                if (hashCode == -98509410) {
                    if (string.equals("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE")) {
                        r2 = 2;
                    }
                    r2 = 65535;
                } else if (hashCode != 175006864) {
                    if (hashCode == 1450464913) {
                    }
                    r2 = 65535;
                } else {
                    if (string.equals("com.google.firebase.auth.internal.NONGMSCORE_LINK")) {
                        r2 = 1;
                    }
                    r2 = 65535;
                }
                if (r2 == 0) {
                    this.zzd = firebaseAuth.signInWithCredential(com.google.firebase.auth.zze.zzb(zzxqVar));
                } else if (r2 != 1) {
                    if (r2 != 2) {
                        this.zzd = null;
                    } else if (firebaseAuth.getCurrentUser().getUid().equals(string3)) {
                        this.zzd = firebaseAuth.zzf(firebaseAuth.getCurrentUser(), com.google.firebase.auth.zze.zzb(zzxqVar));
                    } else {
                        this.zzd = null;
                    }
                } else if (firebaseAuth.getCurrentUser().getUid().equals(string3)) {
                    this.zzd = firebaseAuth.zzd(firebaseAuth.getCurrentUser(), com.google.firebase.auth.zze.zzb(zzxqVar));
                } else {
                    this.zzd = null;
                }
                zzf(sharedPreferences);
                return;
            }
            if (sharedPreferences.contains("recaptchaToken")) {
                String string4 = sharedPreferences.getString("recaptchaToken", "");
                String string5 = sharedPreferences.getString("operation", "");
                this.zzf = sharedPreferences.getLong("timestamp", 0L);
                if (((string5.hashCode() == -214796028 && string5.equals("com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA")) ? (char) 0 : (char) 65535) != 0) {
                    this.zze = null;
                } else {
                    this.zze = Tasks.forResult(string4);
                }
                zzf(sharedPreferences);
                return;
            }
            if (sharedPreferences.contains("statusCode")) {
                Status status = new Status(sharedPreferences.getInt("statusCode", 17062), sharedPreferences.getString("statusMessage", ""));
                this.zzf = sharedPreferences.getLong("timestamp", 0L);
                zzf(sharedPreferences);
                this.zzd = Tasks.forException(zzto.zza(status));
            }
        }
    }
}
