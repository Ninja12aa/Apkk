package com.google.protobuf;

/* renamed from: com.google.protobuf.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0637u implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0639w f11398a;

    /* renamed from: b, reason: collision with root package name */
    public AbstractC0639w f11399b;

    public AbstractC0637u(AbstractC0639w abstractC0639w) {
        this.f11398a = abstractC0639w;
        if (abstractC0639w.h()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f11399b = abstractC0639w.j();
    }

    public final AbstractC0639w a() {
        AbstractC0639w b9 = b();
        b9.getClass();
        if (AbstractC0639w.g(b9, true)) {
            return b9;
        }
        throw new l0();
    }

    public final AbstractC0639w b() {
        if (!this.f11399b.h()) {
            return this.f11399b;
        }
        AbstractC0639w abstractC0639w = this.f11399b;
        abstractC0639w.getClass();
        C0618c0 c0618c0 = C0618c0.f11338c;
        c0618c0.getClass();
        c0618c0.a(abstractC0639w.getClass()).b(abstractC0639w);
        abstractC0639w.i();
        return this.f11399b;
    }

    public final void c() {
        if (this.f11399b.h()) {
            return;
        }
        AbstractC0639w j9 = this.f11398a.j();
        AbstractC0639w abstractC0639w = this.f11399b;
        C0618c0 c0618c0 = C0618c0.f11338c;
        c0618c0.getClass();
        c0618c0.a(j9.getClass()).a(j9, abstractC0639w);
        this.f11399b = j9;
    }

    public final Object clone() {
        AbstractC0637u abstractC0637u = (AbstractC0637u) this.f11398a.d(5);
        abstractC0637u.f11399b = b();
        return abstractC0637u;
    }
}
