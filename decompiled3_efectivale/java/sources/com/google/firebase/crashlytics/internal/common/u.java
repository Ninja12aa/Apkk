package com.google.firebase.crashlytics.internal.common;

import android.content.Context;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class u {

    /* renamed from: a, reason: collision with root package name */
    private String f10527a;

    private static String b(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        if (installerPackageName == null) {
            return "";
        }
        return installerPackageName;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized String a(Context context) {
        String str;
        try {
            if (this.f10527a == null) {
                this.f10527a = b(context);
            }
            if ("".equals(this.f10527a)) {
                str = null;
            } else {
                str = this.f10527a;
            }
        } finally {
        }
        return str;
    }
}
