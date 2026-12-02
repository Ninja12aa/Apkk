package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.datastore.preferences.protobuf.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0693p {

    /* renamed from: a, reason: collision with root package name */
    public static volatile C0693p f5951a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0693p f5952b;

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.datastore.preferences.protobuf.p, java.lang.Object] */
    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        f5952b = obj;
    }

    public static C0693p a() {
        C0693p c0693p;
        Z z3 = Z.f5873c;
        C0693p c0693p2 = f5951a;
        if (c0693p2 == null) {
            synchronized (C0693p.class) {
                try {
                    c0693p = f5951a;
                    if (c0693p == null) {
                        Class cls = AbstractC0692o.f5949a;
                        C0693p c0693p3 = null;
                        if (cls != null) {
                            try {
                                c0693p3 = (C0693p) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                            } catch (Exception unused) {
                            }
                        }
                        if (c0693p3 != null) {
                            c0693p = c0693p3;
                        } else {
                            c0693p = f5952b;
                        }
                        f5951a = c0693p;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c0693p;
        }
        return c0693p2;
    }
}
