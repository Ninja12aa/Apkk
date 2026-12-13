package com.google.protobuf;

/* loaded from: classes.dex */
public abstract class T {

    /* renamed from: a, reason: collision with root package name */
    public static final S f11315a;

    /* renamed from: b, reason: collision with root package name */
    public static final S f11316b;

    static {
        S s5;
        try {
            s5 = (S) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            s5 = null;
        }
        f11315a = s5;
        f11316b = new S();
    }
}
