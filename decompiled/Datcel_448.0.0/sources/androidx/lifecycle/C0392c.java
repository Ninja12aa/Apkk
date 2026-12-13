package androidx.lifecycle;

import java.lang.reflect.Method;

/* renamed from: androidx.lifecycle.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0392c {

    /* renamed from: a, reason: collision with root package name */
    public final int f9094a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f9095b;

    public C0392c(int i9, Method method) {
        this.f9094a = i9;
        this.f9095b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0392c)) {
            return false;
        }
        C0392c c0392c = (C0392c) obj;
        return this.f9094a == c0392c.f9094a && this.f9095b.getName().equals(c0392c.f9095b.getName());
    }

    public final int hashCode() {
        return this.f9095b.getName().hashCode() + (this.f9094a * 31);
    }
}
