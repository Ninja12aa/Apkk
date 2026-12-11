package com.google.firebase.analytics.connector.internal;

import Y2.W;
import android.os.Bundle;
import com.google.firebase.abt.FirebaseABTesting;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import g3.D0;
import n3.C1652c;
import n3.C1653d;
import n3.h;
import n3.m;

/* loaded from: classes.dex */
public final class zzc {
    public static final /* synthetic */ int zza = 0;
    private static final m zzb;
    private static final h zzc;
    private static final h zzd;
    private static final h zze;
    private static final h zzf;
    private static final h zzg;

    static {
        String[] strArr = {"_ac", FirebaseAnalytics.Event.CAMPAIGN_DETAILS, "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire"};
        int i5 = m.f11365U;
        Object[] objArr = new Object[15];
        objArr[0] = "_in";
        objArr[1] = "_xa";
        objArr[2] = "_xu";
        objArr[3] = "_aq";
        objArr[4] = "_aa";
        objArr[5] = "_ai";
        System.arraycopy(strArr, 0, objArr, 6, 9);
        zzb = m.p(15, objArr);
        C1653d c1653d = h.f11355T;
        Object[] objArr2 = {"_e", "_f", "_iap", "_s", "_au", "_ui", "_cd"};
        W.a(7, objArr2);
        zzc = h.o(7, objArr2);
        Object[] objArr3 = {"auto", "app", "am"};
        W.a(3, objArr3);
        zzd = h.o(3, objArr3);
        Object[] objArr4 = {"_r", "_dbg"};
        W.a(2, objArr4);
        zze = h.o(2, objArr4);
        C1652c c1652c = new C1652c(4);
        c1652c.b(D0.f9042l);
        c1652c.b(D0.f9043m);
        zzf = c1652c.e();
        Object[] objArr5 = {"^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$"};
        W.a(2, objArr5);
        zzg = h.o(2, objArr5);
    }

    public static boolean zza(String str) {
        return !zzd.contains(str);
    }

    public static boolean zzb(String str, Bundle bundle) {
        if (zzc.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        h hVar = zze;
        int size = hVar.size();
        int i5 = 0;
        while (i5 < size) {
            boolean containsKey = bundle.containsKey((String) hVar.get(i5));
            i5++;
            if (containsKey) {
                return false;
            }
        }
        return true;
    }

    public static boolean zzc(String str) {
        return !zzb.contains(str);
    }

    public static boolean zzd(String str, String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            return str.equals(Constants.ScionAnalytics.ORIGIN_FCM) || str.equals(FirebaseABTesting.OriginService.REMOTE_CONFIG);
        }
        if (Constants.ScionAnalytics.USER_PROPERTY_FIREBASE_LAST_NOTIFICATION.equals(str2)) {
            return str.equals(Constants.ScionAnalytics.ORIGIN_FCM) || str.equals(FirebaseABTesting.OriginService.INAPP_MESSAGING);
        }
        if (zzf.contains(str2)) {
            return false;
        }
        h hVar = zzg;
        int size = hVar.size();
        int i5 = 0;
        while (i5 < size) {
            boolean matches = str2.matches((String) hVar.get(i5));
            i5++;
            if (matches) {
                return false;
            }
        }
        return true;
    }

    public static boolean zze(String str, String str2, Bundle bundle) {
        char c6;
        if (!Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(str2)) {
            return true;
        }
        if (!zza(str) || bundle == null) {
            return false;
        }
        h hVar = zze;
        int size = hVar.size();
        int i5 = 0;
        while (i5 < size) {
            boolean containsKey = bundle.containsKey((String) hVar.get(i5));
            i5++;
            if (containsKey) {
                return false;
            }
        }
        int hashCode = str.hashCode();
        if (hashCode == 101200) {
            if (str.equals(Constants.ScionAnalytics.ORIGIN_FCM)) {
                c6 = 0;
            }
            c6 = 65535;
        } else if (hashCode != 101230) {
            if (hashCode == 3142703 && str.equals(FirebaseABTesting.OriginService.INAPP_MESSAGING)) {
                c6 = 2;
            }
            c6 = 65535;
        } else {
            if (str.equals("fdl")) {
                c6 = 1;
            }
            c6 = 65535;
        }
        if (c6 == 0) {
            bundle.putString("_cis", "fcm_integration");
            return true;
        }
        if (c6 == 1) {
            bundle.putString("_cis", "fdl_integration");
            return true;
        }
        if (c6 != 2) {
            return false;
        }
        bundle.putString("_cis", "fiam_integration");
        return true;
    }
}
