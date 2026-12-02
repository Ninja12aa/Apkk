package io.sentry.android.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.IScopes;
import io.sentry.SentryLevel;
import java.nio.charset.Charset;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class I0 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final IScopes f8927a;

    /* renamed from: b, reason: collision with root package name */
    public final SentryAndroidOptions f8928b;

    /* renamed from: c, reason: collision with root package name */
    public final io.sentry.android.core.internal.util.g f8929c = new io.sentry.android.core.internal.util.g(60000, 0);

    /* renamed from: d, reason: collision with root package name */
    public final char[] f8930d = new char[64];

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SystemEventsBreadcrumbsIntegration f8931e;

    public I0(SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration, IScopes iScopes, SentryAndroidOptions sentryAndroidOptions) {
        this.f8931e = systemEventsBreadcrumbsIntegration;
        this.f8927a = iScopes;
        this.f8928b = sentryAndroidOptions;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        H0 h0;
        Bundle extras;
        int i6;
        Integer num;
        String action = intent.getAction();
        boolean equals = "android.intent.action.BATTERY_CHANGED".equals(action);
        SentryAndroidOptions sentryAndroidOptions = this.f8928b;
        String str = null;
        if (equals) {
            if (!this.f8929c.a()) {
                Float b6 = V.b(intent, sentryAndroidOptions);
                if (b6 != null) {
                    num = Integer.valueOf(b6.intValue());
                } else {
                    num = null;
                }
                h0 = new H0(num, V.d(intent, sentryAndroidOptions));
                SystemEventsBreadcrumbsIntegration systemEventsBreadcrumbsIntegration = this.f8931e;
                if (h0.equals(systemEventsBreadcrumbsIntegration.f8999e0)) {
                    return;
                } else {
                    systemEventsBreadcrumbsIntegration.f8999e0 = h0;
                }
            } else {
                return;
            }
        } else {
            h0 = null;
        }
        Breadcrumb breadcrumb = new Breadcrumb(System.currentTimeMillis());
        breadcrumb.setType("system");
        breadcrumb.setCategory("device.event");
        if (action != null) {
            int length = action.length();
            char[] cArr = this.f8930d;
            int length2 = cArr.length;
            int i7 = length - 1;
            while (true) {
                if (i7 < 0) {
                    break;
                }
                char charAt = action.charAt(i7);
                if (charAt == '.') {
                    str = new String(cArr, length2, cArr.length - length2);
                    break;
                }
                if (length2 == 0) {
                    Charset charset = io.sentry.util.p.f10414a;
                    int lastIndexOf = action.lastIndexOf(".");
                    if (lastIndexOf >= 0 && action.length() > (i6 = lastIndexOf + 1)) {
                        str = action.substring(i6);
                    }
                } else {
                    length2--;
                    cArr[length2] = charAt;
                    i7--;
                }
            }
            str = action;
        }
        if (str != null) {
            breadcrumb.setData("action", str);
        }
        if (h0 != null) {
            Integer num2 = h0.f8923a;
            if (num2 != null) {
                breadcrumb.setData("level", num2);
            }
            Boolean bool = h0.f8924b;
            if (bool != null) {
                breadcrumb.setData("charging", bool);
            }
        } else if (sentryAndroidOptions.isEnableSystemEventBreadcrumbsExtras() && (extras = intent.getExtras()) != null && !extras.isEmpty()) {
            HashMap hashMap = new HashMap(extras.size());
            for (String str2 : extras.keySet()) {
                try {
                    Object obj = extras.get(str2);
                    if (obj != null) {
                        hashMap.put(str2, obj.toString());
                    }
                } catch (Throwable th) {
                    sentryAndroidOptions.getLogger().C(SentryLevel.ERROR, th, "%s key of the %s action threw an error.", str2, action);
                }
            }
            breadcrumb.setData("extras", hashMap);
        }
        breadcrumb.setLevel(SentryLevel.INFO);
        Hint hint = new Hint();
        hint.set("android:intent", intent);
        this.f8927a.addBreadcrumb(breadcrumb, hint);
    }
}
