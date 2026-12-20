package org.emvco.threeds.core;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MessageExtension {
    private Boolean criticalityIndicator;
    private Map<String, Object> data;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f34112id;
    private String name;

    public Boolean getCriticalityIndicator() {
        return this.criticalityIndicator;
    }

    public Map<String, Object> getData() {
        return this.data;
    }

    public String getId() {
        return this.f34112id;
    }

    public String getName() {
        return this.name;
    }

    public void setCriticalityIndicator(Boolean bool) {
        this.criticalityIndicator = bool;
    }

    public void setData(Map<String, Object> map) {
        this.data = map;
    }

    public void setId(String str) {
        this.f34112id = str;
    }

    public void setName(String str) {
        this.name = str;
    }
}
