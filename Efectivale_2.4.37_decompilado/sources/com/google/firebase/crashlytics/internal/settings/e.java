package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.CurrentTimeProvider;
import org.json.JSONObject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private final CurrentTimeProvider f10889a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(CurrentTimeProvider currentTimeProvider) {
        this.f10889a = currentTimeProvider;
    }

    private static SettingsJsonTransform a(int i6) {
        if (i6 != 3) {
            return new b();
        }
        return new f();
    }

    public u3.d b(JSONObject jSONObject) {
        return a(jSONObject.getInt("settings_version")).a(this.f10889a, jSONObject);
    }
}
