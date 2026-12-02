package com.google.crypto.tink.shaded.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d0 {
    private static final /* synthetic */ d0[] $VALUES;
    public static final d0 PROTO2;
    public static final d0 PROTO3;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, com.google.crypto.tink.shaded.protobuf.d0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, com.google.crypto.tink.shaded.protobuf.d0] */
    static {
        ?? r02 = new Enum("PROTO2", 0);
        PROTO2 = r02;
        ?? r12 = new Enum("PROTO3", 1);
        PROTO3 = r12;
        $VALUES = new d0[]{r02, r12};
    }

    public static d0 valueOf(String str) {
        return (d0) Enum.valueOf(d0.class, str);
    }

    public static d0[] values() {
        return (d0[]) $VALUES.clone();
    }
}
