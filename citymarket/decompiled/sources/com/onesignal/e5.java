package com.onesignal;

import org.json.JSONException;

/* loaded from: classes3.dex */
class e5 extends b5 {
    e5(String str, boolean z10) {
        super(str, z10);
    }

    private int A() {
        int d10 = i().d("subscribableStatus", 1);
        if (d10 < -2) {
            return d10;
        }
        if (i().c("androidPermission", true)) {
            return !i().c("userSubscribePref", true) ? -2 : 1;
        }
        return 0;
    }

    @Override // com.onesignal.b5
    protected void a() {
        try {
            t("notification_types", Integer.valueOf(A()));
        } catch (JSONException unused) {
        }
    }

    @Override // com.onesignal.b5
    b5 p(String str) {
        return new e5(str, false);
    }
}
