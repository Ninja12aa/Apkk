package io.github.lukmccall.pika;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PVisibility.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lio/github/lukmccall/pika/PVisibility;", "", "<init>", "(Ljava/lang/String;I)V", "PUBLIC", "PRIVATE", "PROTECTED", "INTERNAL", "pika-api"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class PVisibility {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PVisibility[] $VALUES;
    public static final PVisibility PUBLIC = new PVisibility("PUBLIC", 0);
    public static final PVisibility PRIVATE = new PVisibility("PRIVATE", 1);
    public static final PVisibility PROTECTED = new PVisibility("PROTECTED", 2);
    public static final PVisibility INTERNAL = new PVisibility("INTERNAL", 3);

    private static final /* synthetic */ PVisibility[] $values() {
        return new PVisibility[]{PUBLIC, PRIVATE, PROTECTED, INTERNAL};
    }

    public static EnumEntries<PVisibility> getEntries() {
        return $ENTRIES;
    }

    static {
        PVisibility[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private PVisibility(String str, int i) {
    }

    public static PVisibility valueOf(String str) {
        return (PVisibility) Enum.valueOf(PVisibility.class, str);
    }

    public static PVisibility[] values() {
        return (PVisibility[]) $VALUES.clone();
    }
}
