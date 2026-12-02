package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0829d0 implements Cloneable, InterfaceC0870y0 {

    /* renamed from: H, reason: collision with root package name */
    public final AbstractC0837h0 f6820H;

    /* renamed from: L, reason: collision with root package name */
    public AbstractC0837h0 f6821L;

    public AbstractC0829d0(AbstractC0837h0 abstractC0837h0) {
        this.f6820H = abstractC0837h0;
        if (!abstractC0837h0.k()) {
            this.f6821L = (AbstractC0837h0) abstractC0837h0.m(4, null);
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0870y0
    public final boolean a() {
        return AbstractC0837h0.j(this.f6821L, false);
    }

    public final AbstractC0837h0 b() {
        AbstractC0837h0 c6 = c();
        if (AbstractC0837h0.j(c6, true)) {
            return c6;
        }
        throw new N0();
    }

    public AbstractC0837h0 c() {
        if (!this.f6821L.k()) {
            return this.f6821L;
        }
        AbstractC0837h0 abstractC0837h0 = this.f6821L;
        abstractC0837h0.getClass();
        D0.f6711c.a(abstractC0837h0.getClass()).b(abstractC0837h0);
        abstractC0837h0.g();
        return this.f6821L;
    }

    public final Object clone() {
        AbstractC0829d0 abstractC0829d0 = (AbstractC0829d0) this.f6820H.m(5, null);
        abstractC0829d0.f6821L = c();
        return abstractC0829d0;
    }

    public /* bridge */ J d() {
        return c();
    }

    public final void e() {
        if (!this.f6821L.k()) {
            f();
        }
    }

    public void f() {
        AbstractC0837h0 abstractC0837h0 = (AbstractC0837h0) this.f6820H.m(4, null);
        D0.f6711c.a(abstractC0837h0.getClass()).e(abstractC0837h0, this.f6821L);
        this.f6821L = abstractC0837h0;
    }
}
