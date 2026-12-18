package com.dynatrace.agent.view;

import com.dynatrace.android.agent.util.Utility;
import org.json.JSONObject;

/* compiled from: NavigationEvent.kt */
/* loaded from: classes.dex */
public final class NavigationEvent {
    private final String detectedSourceName;
    private final boolean isAutoSendable;
    private boolean isClosed;
    private final String sourceName;
    private final long startTime;
    private ViewContext viewContext;

    public NavigationEvent(String str, String str2, long j, boolean z) {
        this.sourceName = str;
        this.detectedSourceName = str2;
        this.startTime = j;
        this.isAutoSendable = z;
    }

    public final boolean isAutoSendable() {
        return this.isAutoSendable;
    }

    public final NavigationEvent enrichWithViewContext(ViewContext viewContext) {
        this.viewContext = viewContext;
        return this;
    }

    public final NavigationEvent close() {
        this.isClosed = true;
        return this;
    }

    public final boolean isClosed() {
        return this.isClosed;
    }

    public final JSONObject toJson() {
        String name;
        String detectedName;
        ViewContext viewContext = this.viewContext;
        if (!this.isClosed) {
            Utility.devLog("dtxNavigation", "Cannot convert incomplete NavigationEvent to JSON");
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("start_time", this.startTime);
        jSONObject.put("duration", 0);
        jSONObject.put("characteristics.has_navigation", true);
        String str = this.sourceName;
        if (str != null) {
            jSONObject.put("view.source.name", str);
        }
        String str2 = this.detectedSourceName;
        if (str2 != null) {
            jSONObject.put("view.source.detected_name", str2);
        }
        if (viewContext != null) {
            jSONObject.put("view.instance_id", viewContext.getId());
        }
        if (viewContext != null && (detectedName = viewContext.getDetectedName()) != null) {
            jSONObject.put("view.detected_name", detectedName);
        }
        if (viewContext != null && (name = viewContext.getName()) != null) {
            jSONObject.put("view.name", name);
        }
        return jSONObject;
    }
}
