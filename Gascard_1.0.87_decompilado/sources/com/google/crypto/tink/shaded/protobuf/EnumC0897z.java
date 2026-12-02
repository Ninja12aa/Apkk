package com.google.crypto.tink.shaded.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.crypto.tink.shaded.protobuf.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0897z {
    private static final /* synthetic */ EnumC0897z[] $VALUES;
    public static final EnumC0897z BUILD_MESSAGE_INFO;
    public static final EnumC0897z GET_DEFAULT_INSTANCE;
    public static final EnumC0897z GET_MEMOIZED_IS_INITIALIZED;
    public static final EnumC0897z GET_PARSER;
    public static final EnumC0897z NEW_BUILDER;
    public static final EnumC0897z NEW_MUTABLE_INSTANCE;
    public static final EnumC0897z SET_MEMOIZED_IS_INITIALIZED;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, com.google.crypto.tink.shaded.protobuf.z] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, com.google.crypto.tink.shaded.protobuf.z] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, com.google.crypto.tink.shaded.protobuf.z] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, com.google.crypto.tink.shaded.protobuf.z] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, com.google.crypto.tink.shaded.protobuf.z] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, com.google.crypto.tink.shaded.protobuf.z] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, com.google.crypto.tink.shaded.protobuf.z] */
    static {
        ?? r02 = new Enum("GET_MEMOIZED_IS_INITIALIZED", 0);
        GET_MEMOIZED_IS_INITIALIZED = r02;
        ?? r12 = new Enum("SET_MEMOIZED_IS_INITIALIZED", 1);
        SET_MEMOIZED_IS_INITIALIZED = r12;
        ?? r22 = new Enum("BUILD_MESSAGE_INFO", 2);
        BUILD_MESSAGE_INFO = r22;
        ?? r32 = new Enum("NEW_MUTABLE_INSTANCE", 3);
        NEW_MUTABLE_INSTANCE = r32;
        ?? r42 = new Enum("NEW_BUILDER", 4);
        NEW_BUILDER = r42;
        ?? r52 = new Enum("GET_DEFAULT_INSTANCE", 5);
        GET_DEFAULT_INSTANCE = r52;
        ?? r6 = new Enum("GET_PARSER", 6);
        GET_PARSER = r6;
        $VALUES = new EnumC0897z[]{r02, r12, r22, r32, r42, r52, r6};
    }

    public static EnumC0897z valueOf(String str) {
        return (EnumC0897z) Enum.valueOf(EnumC0897z.class, str);
    }

    public static EnumC0897z[] values() {
        return (EnumC0897z[]) $VALUES.clone();
    }
}
