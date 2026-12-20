package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.G;
import org.json.JSONObject;

/* JADX INFO: compiled from: SettingsJsonParser.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f22090a;

    public g(G g10) {
        this.f22090a = g10;
    }

    public final d a(JSONObject jSONObject) {
        h lVar;
        int i10 = jSONObject.getInt("settings_version");
        if (i10 != 3) {
            p293s7.f.f35828b.c("Could not determine SettingsJsonTransform for settings version " + i10 + ". Using default settings values.", null);
            lVar = new b();
        } else {
            lVar = new l();
        }
        return lVar.a(this.f22090a, jSONObject);
    }
}
