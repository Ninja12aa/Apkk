package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class w1 extends AbstractC0829d0 implements InterfaceC0870y0 {

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ int f6914M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w1(int i6, AbstractC0837h0 abstractC0837h0) {
        super(abstractC0837h0);
        this.f6914M = i6;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0829d0
    public /* bridge */ /* synthetic */ AbstractC0837h0 c() {
        switch (this.f6914M) {
            case 0:
                return g();
            default:
                return super.c();
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0829d0
    public /* bridge */ /* synthetic */ J d() {
        switch (this.f6914M) {
            case 0:
                return g();
            default:
                return super.d();
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0829d0
    public void f() {
        switch (this.f6914M) {
            case 0:
                super.f();
                AbstractC0837h0 abstractC0837h0 = this.f6821L;
                if (((AbstractC0831e0) abstractC0837h0).zzb != Z.f6789c) {
                    AbstractC0831e0 abstractC0831e0 = (AbstractC0831e0) abstractC0837h0;
                    abstractC0831e0.zzb = abstractC0831e0.zzb.clone();
                    return;
                }
                return;
            default:
                super.f();
                return;
        }
    }

    public AbstractC0831e0 g() {
        if (!((AbstractC0831e0) this.f6821L).k()) {
            return (AbstractC0831e0) this.f6821L;
        }
        ((AbstractC0831e0) this.f6821L).zzb.d();
        return (AbstractC0831e0) super.c();
    }
}
