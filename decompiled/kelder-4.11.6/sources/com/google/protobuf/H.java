package com.google.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class H {

    /* renamed from: S, reason: collision with root package name */
    public static final H f8268S;

    /* renamed from: T, reason: collision with root package name */
    public static final H f8269T;

    /* renamed from: U, reason: collision with root package name */
    public static final H f8270U;

    /* renamed from: V, reason: collision with root package name */
    public static final H f8271V;

    /* renamed from: W, reason: collision with root package name */
    public static final H f8272W;

    /* renamed from: X, reason: collision with root package name */
    public static final H f8273X;

    /* renamed from: Y, reason: collision with root package name */
    public static final H f8274Y;

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ H[] f8275Z;

    static {
        H h6 = new H("GET_MEMOIZED_IS_INITIALIZED", 0);
        f8268S = h6;
        H h7 = new H("SET_MEMOIZED_IS_INITIALIZED", 1);
        f8269T = h7;
        H h8 = new H("BUILD_MESSAGE_INFO", 2);
        f8270U = h8;
        H h9 = new H("NEW_MUTABLE_INSTANCE", 3);
        f8271V = h9;
        H h10 = new H("NEW_BUILDER", 4);
        f8272W = h10;
        H h11 = new H("GET_DEFAULT_INSTANCE", 5);
        f8273X = h11;
        H h12 = new H("GET_PARSER", 6);
        f8274Y = h12;
        f8275Z = new H[]{h6, h7, h8, h9, h10, h11, h12};
    }

    public static H valueOf(String str) {
        return (H) Enum.valueOf(H.class, str);
    }

    public static H[] values() {
        return (H[]) f8275Z.clone();
    }
}
