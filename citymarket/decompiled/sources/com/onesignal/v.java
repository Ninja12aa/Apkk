package com.onesignal;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes3.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    private final Context f25619a;

    /* renamed from: b, reason: collision with root package name */
    private final Intent f25620b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f25621c;

    public v(Context context, Intent intent, boolean z10) {
        aa.k.f(context, "context");
        this.f25619a = context;
        this.f25620b = intent;
        this.f25621c = z10;
    }

    private final Intent a() {
        Intent launchIntentForPackage;
        if (!this.f25621c || (launchIntentForPackage = this.f25619a.getPackageManager().getLaunchIntentForPackage(this.f25619a.getPackageName())) == null) {
            return null;
        }
        aa.k.e(launchIntentForPackage, "context.packageManager.g…           ?: return null");
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.setFlags(270532608);
        return launchIntentForPackage;
    }

    public final Intent b() {
        Intent intent = this.f25620b;
        return intent != null ? intent : a();
    }
}
