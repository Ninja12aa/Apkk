package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.G;
import com.google.firebase.crashlytics.internal.common.a0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SettingsV3JsonTransform.java */
/* JADX INFO: loaded from: classes.dex */
public class l implements h {
    @Override // com.google.firebase.crashlytics.internal.settings.h
    public final d a(G g10, JSONObject jSONObject) throws JSONException {
        long jCurrentTimeMillis;
        int iOptInt = jSONObject.optInt("settings_version", 0);
        int iOptInt2 = jSONObject.optInt("cache_duration", 3600);
        double dOptDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double dOptDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int iOptInt3 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        d.c cVar = jSONObject.has("session") ? new d.c(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8), 4) : new d.c(new JSONObject().optInt("max_custom_exception_events", 8), 4);
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        d.a aVar = new d.a(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false));
        long j10 = iOptInt2;
        if (jSONObject.has("expires_at")) {
            jCurrentTimeMillis = jSONObject.optLong("expires_at");
        } else {
            ((a0) g10).getClass();
            jCurrentTimeMillis = (j10 * 1000) + System.currentTimeMillis();
        }
        return new d(jCurrentTimeMillis, cVar, aVar, iOptInt, iOptInt2, dOptDouble, dOptDouble2, iOptInt3, jSONObject.has("profiling") ? new d.b(jSONObject.getJSONObject("profiling").optBoolean("heap_dump_collection_enabled", false)) : new d.b(new JSONObject().optBoolean("heap_dump_collection_enabled", false)));
    }
}
