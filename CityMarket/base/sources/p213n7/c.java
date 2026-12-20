package p213n7;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.C1860s6;
import com.google.android.gms.internal.measurement.D5;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.common.collect.V;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.concurrent.ConcurrentHashMap;
import p229o7.b;
import p229o7.d;
import p229o7.f;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class c implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile c f33666c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppMeasurementSdk f33667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f33668b;

    public c(AppMeasurementSdk appMeasurementSdk) {
        C3247p.h(appMeasurementSdk);
        this.f33667a = appMeasurementSdk;
        this.f33668b = new ConcurrentHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0088  */
    @Override // p213n7.a
    public final void a(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) {
        if (b.f33940c.contains(str) || b.f33939b.contains(str2)) {
            return;
        }
        V v10 = b.f33941d;
        int i10 = v10.f20805d;
        byte b10 = 0;
        int i11 = 0;
        while (i11 < i10) {
            boolean zContainsKey = bundle.containsKey((String) v10.get(i11));
            i11++;
            if (zContainsKey) {
                return;
            }
        }
        if ("_cmp".equals(str2)) {
            if (b.f33940c.contains(str)) {
                return;
            }
            V v11 = b.f33941d;
            int i12 = v11.f20805d;
            int i13 = 0;
            while (i13 < i12) {
                boolean zContainsKey2 = bundle.containsKey((String) v11.get(i13));
                i13++;
                if (zContainsKey2) {
                    return;
                }
            }
            int iHashCode = str.hashCode();
            if (iHashCode != 101200) {
                if (iHashCode != 101230) {
                    if (iHashCode == 3142703 && str.equals("fiam")) {
                        b10 = 2;
                    } else {
                        b10 = -1;
                    }
                } else if (str.equals("fdl")) {
                    b10 = 1;
                } else {
                    b10 = -1;
                }
            } else if (!str.equals("fcm")) {
                b10 = -1;
            }
            if (b10 == 0) {
                bundle.putString("_cis", "fcm_integration");
            } else if (b10 == 1) {
                bundle.putString("_cis", "fdl_integration");
            } else if (b10 != 2) {
                return;
            } else {
                bundle.putString("_cis", "fiam_integration");
            }
        }
        if ("clx".equals(str) && Constants.FIREBASE_APPLICATION_EXCEPTION.equals(str2)) {
            bundle.putLong("_r", 1L);
        }
        this.f33667a.logEvent(str, str2, bundle);
    }

    @Override // p213n7.a
    @NonNull
    public final b b(@NonNull String str, @NonNull p277r7.c cVar) {
        Object fVar;
        if (!b.f33940c.contains(str)) {
            boolean zIsEmpty = str.isEmpty();
            ConcurrentHashMap concurrentHashMap = this.f33668b;
            if (zIsEmpty || !concurrentHashMap.containsKey(str) || concurrentHashMap.get(str) == null) {
                boolean zEquals = "fiam".equals(str);
                AppMeasurementSdk appMeasurementSdk = this.f33667a;
                if (zEquals) {
                    fVar = new d(appMeasurementSdk, cVar);
                } else {
                    fVar = "clx".equals(str) ? new f(appMeasurementSdk, cVar) : null;
                }
                if (fVar != null) {
                    concurrentHashMap.put(str, fVar);
                    return new b(this, str);
                }
            }
        }
        return null;
    }

    @Override // p213n7.a
    public final void c(@NonNull String str) {
        if (b.f33940c.contains("fcm")) {
            return;
        }
        C1860s6 c1860s6 = this.f33667a.f19461a;
        c1860s6.getClass();
        c1860s6.a(new D5(c1860s6, "fcm", "_ln", str, true));
    }
}
