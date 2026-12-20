package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2247d1;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.d1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public class C2247d1<MessageType extends AbstractC2272i1<MessageType, BuilderType>, BuilderType extends C2247d1<MessageType, BuilderType>> extends AbstractC2315r0<MessageType, BuilderType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2272i1 f19227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractC2272i1 f19228b;

    public C2247d1(MessageType messagetype) {
        this.f19227a = messagetype;
        if (messagetype.n()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f19228b = (AbstractC2272i1) messagetype.q(4, null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2315r0
    public final Object clone() {
        C2247d1 c2247d1 = (C2247d1) this.f19227a.q(5, null);
        c2247d1.f19228b = e();
        return c2247d1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2315r0
    /* JADX INFO: renamed from: d */
    public final C2247d1 clone() {
        C2247d1 c2247d1 = (C2247d1) this.f19227a.q(5, null);
        c2247d1.f19228b = e();
        return c2247d1;
    }

    public final void f(AbstractC2272i1 abstractC2272i1) {
        if (this.f19227a.equals(abstractC2272i1)) {
            return;
        }
        if (!this.f19228b.n()) {
            j();
        }
        AbstractC2272i1 abstractC2272i2 = this.f19228b;
        V1.f19195c.a(abstractC2272i2.getClass()).f(abstractC2272i2, abstractC2272i1);
    }

    public final MessageType g() {
        MessageType messagetype = (MessageType) e();
        if (AbstractC2272i1.l(messagetype, true)) {
            return messagetype;
        }
        throw new C2317r2(messagetype);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.M1
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public MessageType e() {
        if (!this.f19228b.n()) {
            return (MessageType) this.f19228b;
        }
        this.f19228b.h();
        return (MessageType) this.f19228b;
    }

    public final void i() {
        if (this.f19228b.n()) {
            return;
        }
        j();
    }

    public void j() {
        AbstractC2272i1 abstractC2272i1 = (AbstractC2272i1) this.f19227a.q(4, null);
        V1.f19195c.a(abstractC2272i1.getClass()).f(abstractC2272i1, this.f19228b);
        this.f19228b = abstractC2272i1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.O1
    public final boolean o() {
        return AbstractC2272i1.l(this.f19228b, false);
    }
}
