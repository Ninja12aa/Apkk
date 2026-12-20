package p107gc;

import p183l7.i;

/* JADX INFO: renamed from: gc.s4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2812s4 extends V3 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2812s4(int i10) {
        super(i10);
        if (i10 != 224 && i10 != 256 && i10 != 384 && i10 != 512) {
            throw new IllegalArgumentException(i.h("'bitLength' ", i10, " not supported for SHA-3"));
        }
    }

    @Override // p107gc.V3, p107gc.InterfaceC2821u1
    public final int a(int i10, byte[] bArr) {
        f(2, 2);
        return super.a(i10, bArr);
    }

    @Override // p107gc.InterfaceC2821u1
    public final String a() {
        return "SHA3-" + this.f28056e;
    }
}
