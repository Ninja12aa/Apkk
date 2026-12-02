package io.sentry.android.replay.util;

import P2.AbstractC0522q;
import y5.InterfaceC1928a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j {
    private static final /* synthetic */ InterfaceC1928a $ENTRIES;
    private static final /* synthetic */ j[] $VALUES;
    public static final j SOC_MODEL = new j("SOC_MODEL", 0);
    public static final j SOC_MANUFACTURER = new j("SOC_MANUFACTURER", 1);

    private static final /* synthetic */ j[] $values() {
        return new j[]{SOC_MODEL, SOC_MANUFACTURER};
    }

    static {
        j[] $values = $values();
        $VALUES = $values;
        $ENTRIES = AbstractC0522q.a($values);
    }

    private j(String str, int i6) {
    }

    public static InterfaceC1928a getEntries() {
        return $ENTRIES;
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) $VALUES.clone();
    }
}
