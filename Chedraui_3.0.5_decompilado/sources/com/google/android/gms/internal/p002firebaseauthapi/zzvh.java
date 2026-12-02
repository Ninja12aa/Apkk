package com.google.android.gms.internal.p002firebaseauthapi;

import android.app.Activity;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.util.DefaultClock;
import com.google.firebase.auth.PhoneAuthProvider;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: com.google.firebase:firebase-auth@@21.0.1 */
/* loaded from: classes.dex */
public final class zzvh {
    private static final Map<String, zzvg> zza = new ArrayMap();

    public static PhoneAuthProvider.OnVerificationStateChangedCallbacks zza(String str, PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks, zzux zzuxVar) {
        zze(str, zzuxVar);
        return new zzvf(onVerificationStateChangedCallbacks, str);
    }

    public static void zzc() {
        zza.clear();
    }

    public static boolean zzd(String str, PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks, Activity activity, Executor executor) {
        Map<String, zzvg> map = zza;
        if (map.containsKey(str)) {
            zzvg zzvgVar = map.get(str);
            if (DefaultClock.getInstance().currentTimeMillis() - zzvgVar.zzb < 120000) {
                zzux zzuxVar = zzvgVar.zza;
                if (zzuxVar == null) {
                    return true;
                }
                zzuxVar.zzi(onVerificationStateChangedCallbacks, activity, executor, str);
                return true;
            }
            zze(str, null);
            return false;
        }
        zze(str, null);
        return false;
    }

    private static void zze(String str, zzux zzuxVar) {
        zza.put(str, new zzvg(zzuxVar, DefaultClock.getInstance().currentTimeMillis()));
    }
}
