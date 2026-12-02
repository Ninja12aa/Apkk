package com.google.crypto.tink.shaded.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class y0 {
    private static final /* synthetic */ y0[] $VALUES;
    public static final y0 ASCENDING;
    public static final y0 DESCENDING;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, com.google.crypto.tink.shaded.protobuf.y0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, com.google.crypto.tink.shaded.protobuf.y0] */
    static {
        ?? r02 = new Enum("ASCENDING", 0);
        ASCENDING = r02;
        ?? r12 = new Enum("DESCENDING", 1);
        DESCENDING = r12;
        $VALUES = new y0[]{r02, r12};
    }

    public static y0 valueOf(String str) {
        return (y0) Enum.valueOf(y0.class, str);
    }

    public static y0[] values() {
        return (y0[]) $VALUES.clone();
    }
}
