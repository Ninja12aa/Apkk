package com.genexus.android.core.externalobjects;

import w4.a;

/* loaded from: classes.dex */
public final class PermissionsAPIOffline {
    public static final PermissionsAPIOffline INSTANCE = new PermissionsAPIOffline();

    private PermissionsAPIOffline() {
    }

    public final int getStatus(String str) {
        aa.k.f(str, "key");
        a.k kVar = (a.k) w4.a.f35432a.get(str);
        if (kVar == null) {
            return 1;
        }
        return i2.d.a((String[]) kVar.b().toArray(new String[0]));
    }
}
