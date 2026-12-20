package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.G;
import com.google.firebase.crashlytics.internal.common.a0;
import org.json.JSONObject;

/* JADX INFO: compiled from: DefaultSettingsJsonTransform.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements h {
    public static d b(G g10) {
        d.c cVar = new d.c(8, 4);
        d.a aVar = new d.a(true, false, false);
        ((a0) g10).getClass();
        return new d(System.currentTimeMillis() + ((long) 3600000), cVar, aVar, 0, 3600, 10.0d, 1.2d, 60, new d.b(false));
    }

    @Override // com.google.firebase.crashlytics.internal.settings.h
    public final d a(G g10, JSONObject jSONObject) {
        return b(g10);
    }
}
