package androidx.datastore.preferences.protobuf;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.datastore.preferences.protobuf.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0701y implements Cloneable {

    /* renamed from: H, reason: collision with root package name */
    public final B f5973H;

    /* renamed from: L, reason: collision with root package name */
    public B f5974L;

    public AbstractC0701y(B b6) {
        this.f5973H = b6;
        if (!b6.g()) {
            this.f5974L = b6.i();
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    public final B a() {
        B b6 = b();
        b6.getClass();
        if (B.f(b6, true)) {
            return b6;
        }
        throw new h0();
    }

    public final B b() {
        if (!this.f5974L.g()) {
            return this.f5974L;
        }
        B b6 = this.f5974L;
        b6.getClass();
        Z z3 = Z.f5873c;
        z3.getClass();
        z3.a(b6.getClass()).b(b6);
        b6.h();
        return this.f5974L;
    }

    public final void c() {
        if (!this.f5974L.g()) {
            B i6 = this.f5973H.i();
            B b6 = this.f5974L;
            Z z3 = Z.f5873c;
            z3.getClass();
            z3.a(i6.getClass()).a(i6, b6);
            this.f5974L = i6;
        }
    }

    public final Object clone() {
        AbstractC0701y abstractC0701y = (AbstractC0701y) this.f5973H.c(A.NEW_BUILDER);
        abstractC0701y.f5974L = b();
        return abstractC0701y;
    }
}
