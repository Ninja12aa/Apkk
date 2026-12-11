package com.onesignal.features;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeatureManager.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/onesignal/features/DeferredFeatureActivation;", "", SDKConstants.PARAM_KEY, "", "desiredEnabled", "", "latchedEnabled", "(Ljava/lang/String;ZZ)V", "getDesiredEnabled", "()Z", "getKey", "()Ljava/lang/String;", "getLatchedEnabled", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class DeferredFeatureActivation {
    private final boolean desiredEnabled;
    private final String key;
    private final boolean latchedEnabled;

    public static /* synthetic */ DeferredFeatureActivation copy$default(DeferredFeatureActivation deferredFeatureActivation, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = deferredFeatureActivation.key;
        }
        if ((i & 2) != 0) {
            z = deferredFeatureActivation.desiredEnabled;
        }
        if ((i & 4) != 0) {
            z2 = deferredFeatureActivation.latchedEnabled;
        }
        return deferredFeatureActivation.copy(str, z, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getDesiredEnabled() {
        return this.desiredEnabled;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getLatchedEnabled() {
        return this.latchedEnabled;
    }

    public final DeferredFeatureActivation copy(String key, boolean desiredEnabled, boolean latchedEnabled) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new DeferredFeatureActivation(key, desiredEnabled, latchedEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeferredFeatureActivation)) {
            return false;
        }
        DeferredFeatureActivation deferredFeatureActivation = (DeferredFeatureActivation) other;
        return Intrinsics.areEqual(this.key, deferredFeatureActivation.key) && this.desiredEnabled == deferredFeatureActivation.desiredEnabled && this.latchedEnabled == deferredFeatureActivation.latchedEnabled;
    }

    public int hashCode() {
        return (((this.key.hashCode() * 31) + Boolean.hashCode(this.desiredEnabled)) * 31) + Boolean.hashCode(this.latchedEnabled);
    }

    public String toString() {
        return "DeferredFeatureActivation(key=" + this.key + ", desiredEnabled=" + this.desiredEnabled + ", latchedEnabled=" + this.latchedEnabled + ')';
    }

    public DeferredFeatureActivation(String key, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.key = key;
        this.desiredEnabled = z;
        this.latchedEnabled = z2;
    }

    public final String getKey() {
        return this.key;
    }

    public final boolean getDesiredEnabled() {
        return this.desiredEnabled;
    }

    public final boolean getLatchedEnabled() {
        return this.latchedEnabled;
    }
}
