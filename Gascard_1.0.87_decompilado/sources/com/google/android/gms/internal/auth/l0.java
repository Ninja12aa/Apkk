package com.google.android.gms.internal.auth;

import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class l0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f6642a;

    /* renamed from: b, reason: collision with root package name */
    public static final o0 f6643b;

    /* renamed from: c, reason: collision with root package name */
    public static final o0 f6644c;

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.google.android.gms.internal.auth.o0] */
    static {
        Class<?> cls;
        Class<?> cls2;
        o0 o0Var = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f6642a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                o0Var = (o0) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        f6643b = o0Var;
        f6644c = new Object();
    }

    public static void a(o0 o0Var, Object obj, Object obj2) {
        o0Var.getClass();
        L l4 = (L) obj;
        n0 n0Var = l4.zzc;
        n0 n0Var2 = ((L) obj2).zzc;
        n0 n0Var3 = n0.f6648e;
        if (!n0Var3.equals(n0Var2)) {
            if (n0Var3.equals(n0Var)) {
                int i6 = n0Var.f6649a + n0Var2.f6649a;
                int[] copyOf = Arrays.copyOf(n0Var.f6650b, i6);
                System.arraycopy(n0Var2.f6650b, 0, copyOf, n0Var.f6649a, n0Var2.f6649a);
                Object[] copyOf2 = Arrays.copyOf(n0Var.f6651c, i6);
                System.arraycopy(n0Var2.f6651c, 0, copyOf2, n0Var.f6649a, n0Var2.f6649a);
                n0Var = new n0(i6, copyOf, copyOf2, true);
            } else {
                n0Var.getClass();
                if (!n0Var2.equals(n0Var3)) {
                    if (n0Var.f6652d) {
                        int i7 = n0Var.f6649a + n0Var2.f6649a;
                        n0Var.c(i7);
                        System.arraycopy(n0Var2.f6650b, 0, n0Var.f6650b, n0Var.f6649a, n0Var2.f6649a);
                        System.arraycopy(n0Var2.f6651c, 0, n0Var.f6651c, n0Var.f6649a, n0Var2.f6649a);
                        n0Var.f6649a = i7;
                    } else {
                        throw new UnsupportedOperationException();
                    }
                }
            }
        }
        l4.zzc = n0Var;
    }

    public static boolean b(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null && obj.equals(obj2)) {
            return true;
        }
        return false;
    }
}
