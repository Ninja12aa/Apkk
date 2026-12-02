package com.google.android.gms.internal.auth;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.auth.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0799h0 {

    /* renamed from: c, reason: collision with root package name */
    public static final C0799h0 f6619c = new C0799h0();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f6621b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final X f6620a = new X();

    public final k0 a(Class cls) {
        k0 o6;
        Class cls2;
        Charset charset = O.f6573a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.f6621b;
            k0 k0Var = (k0) concurrentHashMap.get(cls);
            if (k0Var == null) {
                X x6 = this.f6620a;
                x6.getClass();
                Class cls3 = l0.f6642a;
                if (!L.class.isAssignableFrom(cls) && (cls2 = l0.f6642a) != null && !cls2.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                }
                C0803j0 a6 = ((W) x6.f6582L).a(cls);
                int i6 = a6.f6637c;
                A a7 = a6.f6635a;
                int i7 = 2;
                if ((i6 & 2) == 2) {
                    if (L.class.isAssignableFrom(cls)) {
                        o6 = new C0793e0(l0.f6644c, J.f6568a, a7);
                    } else {
                        o0 o0Var = l0.f6643b;
                        I i8 = J.f6569b;
                        if (i8 != null) {
                            o6 = new C0793e0(o0Var, i8, a7);
                        } else {
                            throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                        }
                    }
                } else if (L.class.isAssignableFrom(cls)) {
                    if ((a6.f6637c & 1) != 0) {
                        i7 = 1;
                    }
                    if (i7 - 1 != 1) {
                        int i9 = AbstractC0797g0.f6616a;
                        U u6 = V.f6578b;
                        o0 o0Var2 = l0.f6644c;
                        I i10 = J.f6568a;
                        int i11 = AbstractC0785a0.f6587a;
                        o6 = C0791d0.o(a6, u6, o0Var2);
                    } else {
                        int i12 = AbstractC0797g0.f6616a;
                        U u7 = V.f6578b;
                        o0 o0Var3 = l0.f6644c;
                        int i13 = AbstractC0785a0.f6587a;
                        o6 = C0791d0.o(a6, u7, o0Var3);
                    }
                } else {
                    if ((a6.f6637c & 1) != 0) {
                        i7 = 1;
                    }
                    if (i7 - 1 != 1) {
                        int i14 = AbstractC0797g0.f6616a;
                        T t6 = V.f6577a;
                        o0 o0Var4 = l0.f6643b;
                        if (J.f6569b != null) {
                            int i15 = AbstractC0785a0.f6587a;
                            o6 = C0791d0.o(a6, t6, o0Var4);
                        } else {
                            throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                        }
                    } else {
                        int i16 = AbstractC0797g0.f6616a;
                        T t7 = V.f6577a;
                        o0 o0Var5 = l0.f6643b;
                        int i17 = AbstractC0785a0.f6587a;
                        o6 = C0791d0.o(a6, t7, o0Var5);
                    }
                }
                k0 k0Var2 = (k0) concurrentHashMap.putIfAbsent(cls, o6);
                if (k0Var2 == null) {
                    return o6;
                }
                return k0Var2;
            }
            return k0Var;
        }
        throw new NullPointerException("messageType");
    }
}
