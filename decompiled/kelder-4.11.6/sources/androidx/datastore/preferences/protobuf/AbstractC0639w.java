package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0639w implements Cloneable {

    /* renamed from: S, reason: collision with root package name */
    public final AbstractC0641y f5810S;

    /* renamed from: T, reason: collision with root package name */
    public AbstractC0641y f5811T;

    public AbstractC0639w(AbstractC0641y abstractC0641y) {
        this.f5810S = abstractC0641y;
        if (abstractC0641y.g()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f5811T = abstractC0641y.i();
    }

    public final AbstractC0641y b() {
        AbstractC0641y e6 = e();
        e6.getClass();
        if (AbstractC0641y.f(e6, true)) {
            return e6;
        }
        throw new e0();
    }

    public final Object clone() {
        AbstractC0639w abstractC0639w = (AbstractC0639w) this.f5810S.c(5);
        abstractC0639w.f5811T = e();
        return abstractC0639w;
    }

    public final AbstractC0641y e() {
        if (!this.f5811T.g()) {
            return this.f5811T;
        }
        AbstractC0641y abstractC0641y = this.f5811T;
        abstractC0641y.getClass();
        V v3 = V.f5691c;
        v3.getClass();
        v3.a(abstractC0641y.getClass()).b(abstractC0641y);
        abstractC0641y.h();
        return this.f5811T;
    }

    public final void f() {
        if (this.f5811T.g()) {
            return;
        }
        AbstractC0641y i5 = this.f5810S.i();
        AbstractC0641y abstractC0641y = this.f5811T;
        V v3 = V.f5691c;
        v3.getClass();
        v3.a(i5.getClass()).a(i5, abstractC0641y);
        this.f5811T = i5;
    }
}
