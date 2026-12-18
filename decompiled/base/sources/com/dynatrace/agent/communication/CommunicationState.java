package com.dynatrace.agent.communication;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CommunicationState.kt */
/* loaded from: classes.dex */
public abstract class CommunicationState {
    public /* synthetic */ CommunicationState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private CommunicationState() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CommunicationState.kt */
    /* loaded from: classes.dex */
    public static final class ConnectionStatus {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ConnectionStatus[] $VALUES;
        public static final ConnectionStatus READY = new ConnectionStatus("READY", 0);
        public static final ConnectionStatus RETRYING = new ConnectionStatus("RETRYING", 1);
        public static final ConnectionStatus PAUSE_AFTER_TOO_MANY_REQUESTS = new ConnectionStatus("PAUSE_AFTER_TOO_MANY_REQUESTS", 2);

        private static final /* synthetic */ ConnectionStatus[] $values() {
            return new ConnectionStatus[]{READY, RETRYING, PAUSE_AFTER_TOO_MANY_REQUESTS};
        }

        private ConnectionStatus(String str, int i) {
        }

        static {
            ConnectionStatus[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        public static ConnectionStatus valueOf(String str) {
            return (ConnectionStatus) Enum.valueOf(ConnectionStatus.class, str);
        }

        public static ConnectionStatus[] values() {
            return (ConnectionStatus[]) $VALUES.clone();
        }
    }

    /* compiled from: CommunicationState.kt */
    /* loaded from: classes.dex */
    public static final class ConfigAwaiting extends CommunicationState {
        private final ConnectionStatus connectionStatus;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ConfigAwaiting) && this.connectionStatus == ((ConfigAwaiting) obj).connectionStatus;
        }

        public int hashCode() {
            return this.connectionStatus.hashCode();
        }

        public String toString() {
            return "ConfigAwaiting(connectionStatus=" + this.connectionStatus + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConfigAwaiting(ConnectionStatus connectionStatus) {
            super(null);
            Intrinsics.checkNotNullParameter(connectionStatus, "connectionStatus");
            this.connectionStatus = connectionStatus;
        }

        public /* synthetic */ ConfigAwaiting(ConnectionStatus connectionStatus, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? ConnectionStatus.READY : connectionStatus);
        }
    }

    /* compiled from: CommunicationState.kt */
    /* loaded from: classes.dex */
    public static final class Waiting extends CommunicationState {
        private final ConnectionStatus connectionStatus;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Waiting) && this.connectionStatus == ((Waiting) obj).connectionStatus;
        }

        public int hashCode() {
            return this.connectionStatus.hashCode();
        }

        public String toString() {
            return "Waiting(connectionStatus=" + this.connectionStatus + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Waiting(ConnectionStatus connectionStatus) {
            super(null);
            Intrinsics.checkNotNullParameter(connectionStatus, "connectionStatus");
            this.connectionStatus = connectionStatus;
        }

        public /* synthetic */ Waiting(ConnectionStatus connectionStatus, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? ConnectionStatus.READY : connectionStatus);
        }

        public final ConnectionStatus getConnectionStatus() {
            return this.connectionStatus;
        }
    }

    /* compiled from: CommunicationState.kt */
    /* loaded from: classes.dex */
    public static final class PendingData extends CommunicationState {
        public static final PendingData INSTANCE = new PendingData();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof PendingData);
        }

        public int hashCode() {
            return 1397763533;
        }

        public String toString() {
            return "PendingData";
        }

        private PendingData() {
            super(null);
        }
    }

    /* compiled from: CommunicationState.kt */
    /* loaded from: classes.dex */
    public static final class Inactive extends CommunicationState {
        public static final Inactive INSTANCE = new Inactive();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Inactive);
        }

        public int hashCode() {
            return 466411519;
        }

        public String toString() {
            return "Inactive";
        }

        private Inactive() {
            super(null);
        }
    }

    /* compiled from: CommunicationState.kt */
    /* loaded from: classes.dex */
    public static final class Offline extends CommunicationState {
        public static final Offline INSTANCE = new Offline();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Offline);
        }

        public int hashCode() {
            return 1236584399;
        }

        public String toString() {
            return "Offline";
        }

        private Offline() {
            super(null);
        }
    }

    /* compiled from: CommunicationState.kt */
    /* loaded from: classes.dex */
    public static final class Off extends CommunicationState {
        public static final Off INSTANCE = new Off();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Off);
        }

        public int hashCode() {
            return 1273380187;
        }

        public String toString() {
            return "Off";
        }

        private Off() {
            super(null);
        }
    }
}
