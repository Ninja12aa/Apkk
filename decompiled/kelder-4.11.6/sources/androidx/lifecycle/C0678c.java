package androidx.lifecycle;

import java.lang.reflect.Method;

/* renamed from: androidx.lifecycle.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0678c {

    /* renamed from: a, reason: collision with root package name */
    public final int f6170a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f6171b;

    public C0678c(int i5, Method method) {
        this.f6170a = i5;
        this.f6171b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0678c)) {
            return false;
        }
        C0678c c0678c = (C0678c) obj;
        return this.f6170a == c0678c.f6170a && this.f6171b.getName().equals(c0678c.f6171b.getName());
    }

    public final int hashCode() {
        return this.f6171b.getName().hashCode() + (this.f6170a * 31);
    }
}
