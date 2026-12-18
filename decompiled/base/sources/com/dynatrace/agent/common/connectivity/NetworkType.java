package com.dynatrace.agent.common.connectivity;

import com.dynatrace.android.agent.util.Utility;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: NetworkType.kt */
/* loaded from: classes.dex */
public final class NetworkType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NetworkType[] $VALUES;
    public static final Companion Companion;
    public static final NetworkType WIFI = new NetworkType("WIFI", 0);
    public static final NetworkType CELLULAR = new NetworkType("CELLULAR", 1);
    public static final NetworkType ETHERNET = new NetworkType("ETHERNET", 2);
    public static final NetworkType OTHER = new NetworkType("OTHER", 3);
    public static final NetworkType NONE = new NetworkType("NONE", 4);

    /* compiled from: NetworkType.kt */
    /* loaded from: classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NetworkType.values().length];
            try {
                iArr[NetworkType.WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetworkType.CELLULAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NetworkType.ETHERNET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NetworkType.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NetworkType.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ NetworkType[] $values() {
        return new NetworkType[]{WIFI, CELLULAR, ETHERNET, OTHER, NONE};
    }

    private NetworkType(String str, int i) {
    }

    static {
        NetworkType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    public final String toStringRepresentation() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return "wifi";
        }
        if (i == 2) {
            return "cell";
        }
        if (i == 3) {
            return "wired";
        }
        if (i == 4) {
            return "unknown";
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return "unavailable";
    }

    /* compiled from: NetworkType.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NetworkType fromString(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -665462704:
                    if (value.equals("unavailable")) {
                        return NetworkType.NONE;
                    }
                    break;
                case -284840886:
                    if (value.equals("unknown")) {
                        return NetworkType.OTHER;
                    }
                    break;
                case 3049826:
                    if (value.equals("cell")) {
                        return NetworkType.CELLULAR;
                    }
                    break;
                case 3649301:
                    if (value.equals("wifi")) {
                        return NetworkType.WIFI;
                    }
                    break;
                case 113139839:
                    if (value.equals("wired")) {
                        return NetworkType.ETHERNET;
                    }
                    break;
            }
            Utility.devLog("dtxEnrichment", "failed to resolve network type '" + value + '\'');
            return NetworkType.NONE;
        }
    }

    public static NetworkType valueOf(String str) {
        return (NetworkType) Enum.valueOf(NetworkType.class, str);
    }

    public static NetworkType[] values() {
        return (NetworkType[]) $VALUES.clone();
    }
}
