package androidx.lifecycle;

import java.lang.reflect.Method;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.lifecycle.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0705c {

    /* renamed from: a, reason: collision with root package name */
    public final int f6040a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f6041b;

    public C0705c(int i6, Method method) {
        this.f6040a = i6;
        this.f6041b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0705c)) {
            return false;
        }
        C0705c c0705c = (C0705c) obj;
        if (this.f6040a == c0705c.f6040a && this.f6041b.getName().equals(c0705c.f6041b.getName())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6041b.getName().hashCode() + (this.f6040a * 31);
    }
}
