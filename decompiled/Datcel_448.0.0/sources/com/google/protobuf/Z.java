package com.google.protobuf;

/* loaded from: classes.dex */
public abstract class Z {

    /* renamed from: a, reason: collision with root package name */
    public static final Y f11333a;

    /* renamed from: b, reason: collision with root package name */
    public static final Y f11334b;

    static {
        Y y8;
        try {
            y8 = (Y) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            y8 = null;
        }
        f11333a = y8;
        f11334b = new Y();
    }
}
