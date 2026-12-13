package com.google.protobuf;

/* loaded from: classes.dex */
public final class S {
    public static Q a(Object obj, Object obj2) {
        Q q4 = (Q) obj;
        Q q5 = (Q) obj2;
        if (!q5.isEmpty()) {
            if (!q4.f11314a) {
                q4 = q4.c();
            }
            q4.b();
            if (!q5.isEmpty()) {
                q4.putAll(q5);
            }
        }
        return q4;
    }
}
