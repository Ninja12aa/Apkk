package com.google.crypto.tink.shaded.protobuf;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.crypto.tink.shaded.protobuf.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0888p {

    /* renamed from: a, reason: collision with root package name */
    public static volatile C0888p f7057a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0888p f7058b;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.crypto.tink.shaded.protobuf.p, java.lang.Object] */
    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        f7058b = obj;
    }

    public static C0888p a() {
        C0888p c0888p;
        C0888p c0888p2 = f7057a;
        if (c0888p2 == null) {
            synchronized (C0888p.class) {
                try {
                    c0888p = f7057a;
                    if (c0888p == null) {
                        Class cls = AbstractC0887o.f7055a;
                        C0888p c0888p3 = null;
                        if (cls != null) {
                            try {
                                c0888p3 = (C0888p) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                            } catch (Exception unused) {
                            }
                        }
                        if (c0888p3 != null) {
                            c0888p = c0888p3;
                        } else {
                            c0888p = f7058b;
                        }
                        f7057a = c0888p;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c0888p;
        }
        return c0888p2;
    }
}
