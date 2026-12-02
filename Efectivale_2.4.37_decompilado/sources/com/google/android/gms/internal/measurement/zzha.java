package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Build;
import android.os.UserManager;
import android.util.Log;
import androidx.annotation.GuardedBy;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class zzha {

    @GuardedBy
    private static UserManager zza;
    private static volatile boolean zzb = !zzb();

    private zzha() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x003f, code lost:
    
        if (r4.isUserRunning(android.os.Process.myUserHandle()) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0041, code lost:
    
        r8 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean zza(Context context) {
        int i6;
        boolean z6;
        if (zzb() && !zzb) {
            synchronized (zzha.class) {
                try {
                    if (!zzb) {
                        i6 = 1;
                        while (true) {
                            if (i6 <= 2) {
                                if (zza == null) {
                                    zza = (UserManager) context.getSystemService(UserManager.class);
                                }
                                UserManager userManager = zza;
                                if (userManager == null) {
                                    z6 = true;
                                    break;
                                }
                                if (userManager.isUserUnlocked()) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        z6 = false;
                        if (z6) {
                            zza = null;
                        }
                        if (z6) {
                            zzb = true;
                        }
                        if (!z6) {
                            return true;
                        }
                    }
                } catch (NullPointerException e6) {
                    Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e6);
                    zza = null;
                    i6++;
                } finally {
                }
            }
        }
        return false;
    }

    public static boolean zzb() {
        if (Build.VERSION.SDK_INT >= 24) {
            return true;
        }
        return false;
    }
}
