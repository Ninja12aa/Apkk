package com.dynatrace.agent.view;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewContext.kt */
/* loaded from: classes.dex */
public final class ViewContext {
    private final String detectedName;
    private final String id;
    private final String name;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ViewContext)) {
            return false;
        }
        ViewContext viewContext = (ViewContext) obj;
        return Intrinsics.areEqual(this.id, viewContext.id) && Intrinsics.areEqual(this.name, viewContext.name) && Intrinsics.areEqual(this.detectedName, viewContext.detectedName);
    }

    public int hashCode() {
        int hashCode = this.id.hashCode() * 31;
        String str = this.name;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.detectedName;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ViewContext(id=" + this.id + ", name=" + this.name + ", detectedName=" + this.detectedName + ')';
    }

    public ViewContext(String id, String str, String str2) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.name = str;
        this.detectedName = str2;
    }

    public final String getDetectedName() {
        return this.detectedName;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }
}
