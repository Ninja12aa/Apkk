package com.dynatrace.agent.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: InstrumentationFlavor.kt */
/* loaded from: classes.dex */
public final class InstrumentationFlavor {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InstrumentationFlavor[] $VALUES;
    private final String protocolValue;
    public static final InstrumentationFlavor PLAIN = new InstrumentationFlavor("PLAIN", 0, "pl");
    public static final InstrumentationFlavor XAMARIN = new InstrumentationFlavor("XAMARIN", 1, "xm");
    public static final InstrumentationFlavor CORDOVA = new InstrumentationFlavor("CORDOVA", 2, "cd");
    public static final InstrumentationFlavor FLUTTER = new InstrumentationFlavor("FLUTTER", 3, "fl");
    public static final InstrumentationFlavor REACT_NATIVE = new InstrumentationFlavor("REACT_NATIVE", 4, "rn");
    public static final InstrumentationFlavor JETPACK_COMPOSE = new InstrumentationFlavor("JETPACK_COMPOSE", 5, "jc");
    public static final InstrumentationFlavor MAUI = new InstrumentationFlavor("MAUI", 6, "ma");

    private static final /* synthetic */ InstrumentationFlavor[] $values() {
        return new InstrumentationFlavor[]{PLAIN, XAMARIN, CORDOVA, FLUTTER, REACT_NATIVE, JETPACK_COMPOSE, MAUI};
    }

    public static EnumEntries<InstrumentationFlavor> getEntries() {
        return $ENTRIES;
    }

    private InstrumentationFlavor(String str, int i, String str2) {
        this.protocolValue = str2;
    }

    public final String getProtocolValue() {
        return this.protocolValue;
    }

    static {
        InstrumentationFlavor[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public static InstrumentationFlavor valueOf(String str) {
        return (InstrumentationFlavor) Enum.valueOf(InstrumentationFlavor.class, str);
    }

    public static InstrumentationFlavor[] values() {
        return (InstrumentationFlavor[]) $VALUES.clone();
    }
}
