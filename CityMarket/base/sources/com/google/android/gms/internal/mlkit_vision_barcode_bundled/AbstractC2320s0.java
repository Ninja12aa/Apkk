package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2315r0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2320s0;
import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2320s0<MessageType extends AbstractC2320s0<MessageType, BuilderType>, BuilderType extends AbstractC2315r0<MessageType, BuilderType>> implements N1 {
    protected int zza = 0;

    public int b(InterfaceC2263g2 interfaceC2263g2) {
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.N1
    public final H0 p() {
        try {
            AbstractC2272i1 abstractC2272i1 = (AbstractC2272i1) this;
            int iC = abstractC2272i1.c();
            G0 g10 = H0.f19146b;
            byte[] bArr = new byte[iC];
            M0 m1 = new M0(bArr, 0, iC);
            abstractC2272i1.a(m1);
            if (m1.f19156e - m1.f19157f == 0) {
                return new G0(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException(android.support.v4.media.session.c.k("Serializing ", getClass().getName(), " to a ByteString threw an IOException (should never happen)."), e10);
        }
    }
}
