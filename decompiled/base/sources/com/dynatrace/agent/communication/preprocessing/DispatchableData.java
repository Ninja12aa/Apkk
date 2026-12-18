package com.dynatrace.agent.communication.preprocessing;

import com.dynatrace.agent.storage.db.EndPointInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DispatchableData.kt */
/* loaded from: classes.dex */
public final class DispatchableData {
    private final List data;
    private final EndPointInfo endPoint;
    private final boolean isPriorityData;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DispatchableData)) {
            return false;
        }
        DispatchableData dispatchableData = (DispatchableData) obj;
        return Intrinsics.areEqual(this.endPoint, dispatchableData.endPoint) && Intrinsics.areEqual(this.data, dispatchableData.data) && this.isPriorityData == dispatchableData.isPriorityData;
    }

    public int hashCode() {
        return (((this.endPoint.hashCode() * 31) + this.data.hashCode()) * 31) + Boolean.hashCode(this.isPriorityData);
    }

    public String toString() {
        return "DispatchableData(endPoint=" + this.endPoint + ", data=" + this.data + ", isPriorityData=" + this.isPriorityData + ')';
    }

    public DispatchableData(EndPointInfo endPoint, List data, boolean z) {
        Intrinsics.checkNotNullParameter(endPoint, "endPoint");
        Intrinsics.checkNotNullParameter(data, "data");
        this.endPoint = endPoint;
        this.data = data;
        this.isPriorityData = z;
    }

    public final EndPointInfo getEndPoint() {
        return this.endPoint;
    }

    public final List getData() {
        return this.data;
    }

    public final boolean isPriorityData() {
        return this.isPriorityData;
    }
}
