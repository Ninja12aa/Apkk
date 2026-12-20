package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public class C2252e1 extends C2247d1 implements O1 {
    public C2252e1(AbstractC2257f1 abstractC2257f1) {
        super(abstractC2257f1);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2247d1
    public final void j() {
        super.j();
        AbstractC2272i1 abstractC2272i1 = this.f19228b;
        if (((AbstractC2257f1) abstractC2272i1).zzb != Z0.f19215d) {
            AbstractC2257f1 abstractC2257f1 = (AbstractC2257f1) abstractC2272i1;
            abstractC2257f1.zzb = abstractC2257f1.zzb.clone();
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2247d1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final AbstractC2257f1 e() {
        if (!((AbstractC2257f1) this.f19228b).n()) {
            return (AbstractC2257f1) this.f19228b;
        }
        ((AbstractC2257f1) this.f19228b).zzb.d();
        return (AbstractC2257f1) super.e();
    }
}
