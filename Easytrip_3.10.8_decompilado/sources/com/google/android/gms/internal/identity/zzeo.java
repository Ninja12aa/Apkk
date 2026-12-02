package com.google.android.gms.internal.identity;

import com.freshchat.consumer.sdk.beans.config.DefaultRefreshIntervals;
import com.huawei.location.lite.common.config.ConfigManager;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import lib.android.paypal.com.magnessdk.g;

/* compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* loaded from: classes2.dex */
public final class zzeo {
    private static final SimpleDateFormat zza = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.ROOT);
    private static final SimpleDateFormat zzb = new SimpleDateFormat("MM-dd HH:mm:ss", Locale.ROOT);
    private static final StringBuilder zzc = new StringBuilder(33);

    public static String zza(long j) {
        if (j >= 0) {
            return zza.format(new Date(j));
        }
        return Long.toString(j);
    }

    public static String zzb(long j) {
        String sb;
        StringBuilder sb2 = zzc;
        synchronized (sb2) {
            sb2.setLength(0);
            zzc(j, sb2);
            sb = sb2.toString();
        }
        return sb;
    }

    public static StringBuilder zzc(long j, StringBuilder sb) {
        if (j == 0) {
            sb.append("0s");
            return sb;
        }
        sb.ensureCapacity(sb.length() + 27);
        boolean z = false;
        if (j < 0) {
            sb.append("-");
            if (j != Long.MIN_VALUE) {
                j = -j;
            } else {
                j = Long.MAX_VALUE;
                z = true;
            }
        }
        if (j >= ConfigManager.EXPIRED_TIME) {
            sb.append(j / ConfigManager.EXPIRED_TIME);
            sb.append("d");
            j %= ConfigManager.EXPIRED_TIME;
        }
        if (true == z) {
            j = 25975808;
        }
        if (j >= 3600000) {
            sb.append(j / 3600000);
            sb.append("h");
            j %= 3600000;
        }
        if (j >= DefaultRefreshIntervals.ACTIVE_CONV_MAX_FETCH_INTERVAL) {
            sb.append(j / DefaultRefreshIntervals.ACTIVE_CONV_MAX_FETCH_INTERVAL);
            sb.append("m");
            j %= DefaultRefreshIntervals.ACTIVE_CONV_MAX_FETCH_INTERVAL;
        }
        if (j >= 1000) {
            sb.append(j / 1000);
            sb.append(g.q1);
            j %= 1000;
        }
        if (j > 0) {
            sb.append(j);
            sb.append("ms");
        }
        return sb;
    }
}
