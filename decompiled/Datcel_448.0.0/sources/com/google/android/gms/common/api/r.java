package com.google.android.gms.common.api;

import java.util.HashMap;
import java.util.Locale;
import org.apache.tika.utils.StringUtils;
import r4.AbstractC1209a;

/* loaded from: classes.dex */
public final class r extends j {
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:10:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x005a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r(int i9) {
        super(new Status(i9, String.format(r1, "Install Error(%d): %s", r2, r3), null, null));
        String str;
        Locale locale = Locale.getDefault();
        Integer valueOf = Integer.valueOf(i9);
        HashMap hashMap = AbstractC1209a.f15733a;
        Integer valueOf2 = Integer.valueOf(i9);
        if (hashMap.containsKey(valueOf2)) {
            HashMap hashMap2 = AbstractC1209a.f15734b;
            if (hashMap2.containsKey(valueOf2)) {
                str = ((String) hashMap.get(valueOf2)) + " (https://developer.android.com/reference/com/google/android/play/core/install/model/InstallErrorCode#" + ((String) hashMap2.get(valueOf2)) + ")";
                if (i9 != 0) {
                    throw new IllegalArgumentException("errorCode should not be 0.");
                }
                return;
            }
        }
        str = StringUtils.EMPTY;
        if (i9 != 0) {
        }
    }
}
