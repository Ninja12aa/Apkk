package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.u5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1180u5 extends AbstractC1173t5 {
    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1173t5
    public final void h() {
        super.h();
        AbstractC1208y5 abstractC1208y5 = this.f7964T;
        if (((AbstractC1187v5) abstractC1208y5).zbb != C1136o5.f7935c) {
            AbstractC1187v5 abstractC1187v5 = (AbstractC1187v5) abstractC1208y5;
            abstractC1187v5.zbb = abstractC1187v5.zbb.clone();
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1173t5
    /* renamed from: i, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final AbstractC1187v5 f() {
        if (!((AbstractC1187v5) this.f7964T).g()) {
            return (AbstractC1187v5) this.f7964T;
        }
        ((AbstractC1187v5) this.f7964T).zbb.d();
        return (AbstractC1187v5) super.f();
    }
}
