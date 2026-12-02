package com.easytrip.user.core.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConsumptionData.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/easytrip/user/core/models/ConsumptionData;", "", "consumption", "", "formatted", "Lcom/easytrip/user/core/models/ConsumptionFormatted;", "(JLcom/easytrip/user/core/models/ConsumptionFormatted;)V", "getConsumption", "()J", "getFormatted", "()Lcom/easytrip/user/core/models/ConsumptionFormatted;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ConsumptionData {

    @SerializedName("Consumption")
    private final long consumption;
    private final ConsumptionFormatted formatted;

    public static /* synthetic */ ConsumptionData copy$default(ConsumptionData consumptionData, long j, ConsumptionFormatted consumptionFormatted, int i, Object obj) {
        if ((i & 1) != 0) {
            j = consumptionData.consumption;
        }
        if ((i & 2) != 0) {
            consumptionFormatted = consumptionData.formatted;
        }
        return consumptionData.copy(j, consumptionFormatted);
    }

    /* renamed from: component1, reason: from getter */
    public final long getConsumption() {
        return this.consumption;
    }

    /* renamed from: component2, reason: from getter */
    public final ConsumptionFormatted getFormatted() {
        return this.formatted;
    }

    public final ConsumptionData copy(long consumption, ConsumptionFormatted formatted) {
        Intrinsics.checkNotNullParameter(formatted, "formatted");
        return new ConsumptionData(consumption, formatted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConsumptionData)) {
            return false;
        }
        ConsumptionData consumptionData = (ConsumptionData) other;
        return this.consumption == consumptionData.consumption && Intrinsics.areEqual(this.formatted, consumptionData.formatted);
    }

    public int hashCode() {
        return (Balance$$ExternalSyntheticBackport0.m(this.consumption) * 31) + this.formatted.hashCode();
    }

    public String toString() {
        return "ConsumptionData(consumption=" + this.consumption + ", formatted=" + this.formatted + ")";
    }

    public ConsumptionData(long j, ConsumptionFormatted formatted) {
        Intrinsics.checkNotNullParameter(formatted, "formatted");
        this.consumption = j;
        this.formatted = formatted;
    }

    public final long getConsumption() {
        return this.consumption;
    }

    public final ConsumptionFormatted getFormatted() {
        return this.formatted;
    }
}
