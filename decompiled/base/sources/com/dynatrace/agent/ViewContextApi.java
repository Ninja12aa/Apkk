package com.dynatrace.agent;

import org.json.JSONObject;

/* compiled from: ViewContextApi.kt */
/* loaded from: classes.dex */
public interface ViewContextApi {
    void startView(String str);

    void startView(JSONObject jSONObject);

    void stopView();
}
