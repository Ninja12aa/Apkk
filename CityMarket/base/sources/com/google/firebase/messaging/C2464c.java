package com.google.firebase.messaging;

import android.annotation.TargetApi;
import android.content.res.Resources;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.google.firebase.messaging.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CommonNotificationBuilder.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2464c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f22323a = new AtomicInteger((int) SystemClock.elapsedRealtime());

    /* JADX INFO: renamed from: com.google.firebase.messaging.c$a */
    /* JADX INFO: compiled from: CommonNotificationBuilder.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p238p0.w f22324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f22325b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f22326c;

        public a(p238p0.w wVar, String str, int i10) {
            this.f22324a = wVar;
            this.f22325b = str;
            this.f22326c = i10;
        }
    }

    private C2464c() {
    }

    @TargetApi(26)
    public static boolean a(Resources resources, int i10) {
        if (Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            if (!(resources.getDrawable(i10, null) instanceof AdaptiveIconDrawable)) {
                return true;
            }
            Log.e("FirebaseMessaging", "Adaptive icons cannot be used in notifications. Ignoring icon id: " + i10);
            return false;
        } catch (Resources.NotFoundException unused) {
            Log.e("FirebaseMessaging", "Couldn't find resource " + i10 + ", treating it as an invalid icon");
            return false;
        }
    }
}
