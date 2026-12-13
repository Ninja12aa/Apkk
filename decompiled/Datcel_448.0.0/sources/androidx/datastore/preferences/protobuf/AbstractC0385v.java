package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0385v implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0387x f9028a;

    /* renamed from: b, reason: collision with root package name */
    public AbstractC0387x f9029b;

    public AbstractC0385v(AbstractC0387x abstractC0387x) {
        this.f9028a = abstractC0387x;
        if (abstractC0387x.g()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f9029b = abstractC0387x.i();
    }

    public final AbstractC0387x a() {
        AbstractC0387x b9 = b();
        b9.getClass();
        if (AbstractC0387x.f(b9, true)) {
            return b9;
        }
        throw new d0();
    }

    public final AbstractC0387x b() {
        if (!this.f9029b.g()) {
            return this.f9029b;
        }
        AbstractC0387x abstractC0387x = this.f9029b;
        abstractC0387x.getClass();
        U u6 = U.f8909c;
        u6.getClass();
        u6.a(abstractC0387x.getClass()).b(abstractC0387x);
        abstractC0387x.h();
        return this.f9029b;
    }

    public final void c() {
        if (this.f9029b.g()) {
            return;
        }
        AbstractC0387x i9 = this.f9028a.i();
        AbstractC0387x abstractC0387x = this.f9029b;
        U u6 = U.f8909c;
        u6.getClass();
        u6.a(i9.getClass()).a(i9, abstractC0387x);
        this.f9029b = i9;
    }

    public final Object clone() {
        AbstractC0385v abstractC0385v = (AbstractC0385v) this.f9028a.c(5);
        abstractC0385v.f9029b = b();
        return abstractC0385v;
    }
}
