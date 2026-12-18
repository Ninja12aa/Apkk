package com.dynatrace.agent.storage.preference;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ServerConfigurationV4.kt */
/* loaded from: classes.dex */
public final class ServerConfigurationV4 {
    public static final Companion Companion = new Companion(null);
    private static final ServerConfigurationV4 DEFAULT_CONFIG = new ServerConfigurationV4(0, 1024, 256, true, CollectionsKt.emptyList(), "");
    private final boolean capture;
    private final int maxBeaconSizeKib;
    private final int maxEventSizeKib;
    private final long revision;
    private final String tracestateKeyPrefix;
    private final List userInteractionsCapture;

    public final long component1() {
        return this.revision;
    }

    public final int component2() {
        return this.maxBeaconSizeKib;
    }

    public final int component3() {
        return this.maxEventSizeKib;
    }

    public final boolean component4() {
        return this.capture;
    }

    public final List<String> component5() {
        return this.userInteractionsCapture;
    }

    public final String component6() {
        return this.tracestateKeyPrefix;
    }

    public final ServerConfigurationV4 copy(long j, int i, int i2, boolean z, List<String> userInteractionsCapture, String tracestateKeyPrefix) {
        Intrinsics.checkNotNullParameter(userInteractionsCapture, "userInteractionsCapture");
        Intrinsics.checkNotNullParameter(tracestateKeyPrefix, "tracestateKeyPrefix");
        return new ServerConfigurationV4(j, i, i2, z, userInteractionsCapture, tracestateKeyPrefix);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServerConfigurationV4)) {
            return false;
        }
        ServerConfigurationV4 serverConfigurationV4 = (ServerConfigurationV4) obj;
        return this.revision == serverConfigurationV4.revision && this.maxBeaconSizeKib == serverConfigurationV4.maxBeaconSizeKib && this.maxEventSizeKib == serverConfigurationV4.maxEventSizeKib && this.capture == serverConfigurationV4.capture && Intrinsics.areEqual(this.userInteractionsCapture, serverConfigurationV4.userInteractionsCapture) && Intrinsics.areEqual(this.tracestateKeyPrefix, serverConfigurationV4.tracestateKeyPrefix);
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.revision) * 31) + Integer.hashCode(this.maxBeaconSizeKib)) * 31) + Integer.hashCode(this.maxEventSizeKib)) * 31) + Boolean.hashCode(this.capture)) * 31) + this.userInteractionsCapture.hashCode()) * 31) + this.tracestateKeyPrefix.hashCode();
    }

    public String toString() {
        return "ServerConfigurationV4(revision=" + this.revision + ", maxBeaconSizeKib=" + this.maxBeaconSizeKib + ", maxEventSizeKib=" + this.maxEventSizeKib + ", capture=" + this.capture + ", userInteractionsCapture=" + this.userInteractionsCapture + ", tracestateKeyPrefix=" + this.tracestateKeyPrefix + ')';
    }

    public ServerConfigurationV4(long j, int i, int i2, boolean z, List<String> userInteractionsCapture, String tracestateKeyPrefix) {
        Intrinsics.checkNotNullParameter(userInteractionsCapture, "userInteractionsCapture");
        Intrinsics.checkNotNullParameter(tracestateKeyPrefix, "tracestateKeyPrefix");
        this.revision = j;
        this.maxBeaconSizeKib = i;
        this.maxEventSizeKib = i2;
        this.capture = z;
        this.userInteractionsCapture = userInteractionsCapture;
        this.tracestateKeyPrefix = tracestateKeyPrefix;
    }

    public final long getRevision() {
        return this.revision;
    }

    public final int getMaxBeaconSizeKib() {
        return this.maxBeaconSizeKib;
    }

    public final int getMaxEventSizeKib() {
        return this.maxEventSizeKib;
    }

    public final boolean getCapture() {
        return this.capture;
    }

    public final List<String> getUserInteractionsCapture() {
        return this.userInteractionsCapture;
    }

    public /* synthetic */ ServerConfigurationV4(long j, int i, int i2, boolean z, List list, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, i, i2, z, list, (i3 & 32) != 0 ? "" : str);
    }

    public final String getTracestateKeyPrefix() {
        return this.tracestateKeyPrefix;
    }

    public final boolean isTouchUserInteractionEnabled() {
        return this.userInteractionsCapture.contains("all");
    }

    /* compiled from: ServerConfigurationV4.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ServerConfigurationV4 getDEFAULT_CONFIG() {
            return ServerConfigurationV4.DEFAULT_CONFIG;
        }
    }
}
