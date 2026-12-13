package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0605v implements S, Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0607x f10918a;

    /* renamed from: b, reason: collision with root package name */
    public AbstractC0607x f10919b;

    public AbstractC0605v(AbstractC0607x abstractC0607x) {
        this.f10918a = abstractC0607x;
        if (abstractC0607x.n()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f10919b = abstractC0607x.q();
    }

    public static void f(Object obj, Object obj2) {
        a0 a0Var = a0.f10838c;
        a0Var.getClass();
        a0Var.a(obj.getClass()).a(obj, obj2);
    }

    public final AbstractC0607x b() {
        AbstractC0607x c3 = c();
        c3.getClass();
        if (AbstractC0607x.m(c3, true)) {
            return c3;
        }
        throw new f0();
    }

    public final AbstractC0607x c() {
        if (!this.f10919b.n()) {
            return this.f10919b;
        }
        AbstractC0607x abstractC0607x = this.f10919b;
        abstractC0607x.getClass();
        a0 a0Var = a0.f10838c;
        a0Var.getClass();
        a0Var.a(abstractC0607x.getClass()).b(abstractC0607x);
        abstractC0607x.o();
        return this.f10919b;
    }

    public final AbstractC0605v d() {
        AbstractC0605v d4 = this.f10918a.d();
        d4.f10919b = c();
        return d4;
    }

    public final void e() {
        if (this.f10919b.n()) {
            return;
        }
        AbstractC0607x q4 = this.f10918a.q();
        f(q4, this.f10919b);
        this.f10919b = q4;
    }
}
