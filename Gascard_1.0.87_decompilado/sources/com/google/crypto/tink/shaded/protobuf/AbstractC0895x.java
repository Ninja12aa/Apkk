package com.google.crypto.tink.shaded.protobuf;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.crypto.tink.shaded.protobuf.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0895x implements V, Cloneable {

    /* renamed from: H, reason: collision with root package name */
    public final A f7076H;

    /* renamed from: L, reason: collision with root package name */
    public A f7077L;

    public AbstractC0895x(A a6) {
        this.f7076H = a6;
        if (!a6.n()) {
            this.f7077L = a6.q();
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    public static void f(Object obj, Object obj2) {
        e0 e0Var = e0.f7004c;
        e0Var.getClass();
        e0Var.a(obj.getClass()).a(obj, obj2);
    }

    public final A b() {
        A c6 = c();
        c6.getClass();
        if (A.m(c6, true)) {
            return c6;
        }
        throw new j0();
    }

    public final A c() {
        if (!this.f7077L.n()) {
            return this.f7077L;
        }
        A a6 = this.f7077L;
        a6.getClass();
        e0 e0Var = e0.f7004c;
        e0Var.getClass();
        e0Var.a(a6.getClass()).b(a6);
        a6.o();
        return this.f7077L;
    }

    public final AbstractC0895x d() {
        AbstractC0895x d6 = this.f7076H.d();
        d6.f7077L = c();
        return d6;
    }

    public final void e() {
        if (!this.f7077L.n()) {
            A q6 = this.f7076H.q();
            f(q6, this.f7077L);
            this.f7077L = q6;
        }
    }
}
