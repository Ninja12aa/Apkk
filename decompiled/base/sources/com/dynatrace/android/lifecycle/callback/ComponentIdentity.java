package com.dynatrace.android.lifecycle.callback;

/* loaded from: classes.dex */
public class ComponentIdentity {
    private final String componentName;
    private final int uniqueId;

    public ComponentIdentity(String str, int i) {
        this.componentName = str;
        this.uniqueId = i;
    }

    public String getComponentName() {
        return this.componentName;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ComponentIdentity componentIdentity = (ComponentIdentity) obj;
            if (this.uniqueId != componentIdentity.uniqueId) {
                return false;
            }
            String str = this.componentName;
            if (str != null) {
                return str.equals(componentIdentity.componentName);
            }
            if (componentIdentity.componentName == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.componentName;
        return ((str != null ? str.hashCode() : 0) * 31) + this.uniqueId;
    }

    public String toString() {
        return "ComponentIdentity{componentName='" + this.componentName + "', uniqueId=" + this.uniqueId + '}';
    }
}
