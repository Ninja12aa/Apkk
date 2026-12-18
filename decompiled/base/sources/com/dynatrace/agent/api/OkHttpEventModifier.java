package com.dynatrace.agent.api;

import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONObject;

/* loaded from: classes.dex */
public interface OkHttpEventModifier {
    JSONObject modifyEvent(Request request, Throwable th);

    JSONObject modifyEvent(Request request, Response response);
}
