package L0;

import java.nio.ByteBuffer;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class h extends B0.g {

    /* renamed from: w, reason: collision with root package name */
    public long f4179w;

    /* renamed from: x, reason: collision with root package name */
    public int f4180x;

    /* renamed from: y, reason: collision with root package name */
    public int f4181y;

    @Override // B0.g
    public final void A() {
        super.A();
        this.f4180x = 0;
    }

    public final boolean E(B0.g gVar) {
        ByteBuffer byteBuffer;
        AbstractC1506a.c(!gVar.p(1073741824));
        AbstractC1506a.c(!gVar.p(268435456));
        AbstractC1506a.c(!gVar.p(4));
        if (F()) {
            if (this.f4180x >= this.f4181y) {
                return false;
            }
            ByteBuffer byteBuffer2 = gVar.f253e;
            if (byteBuffer2 != null && (byteBuffer = this.f253e) != null) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i9 = this.f4180x;
        this.f4180x = i9 + 1;
        if (i9 == 0) {
            this.f255t = gVar.f255t;
            if (gVar.p(1)) {
                this.f240b = 1;
            }
        }
        ByteBuffer byteBuffer3 = gVar.f253e;
        if (byteBuffer3 != null) {
            C(byteBuffer3.remaining());
            this.f253e.put(byteBuffer3);
        }
        this.f4179w = gVar.f255t;
        return true;
    }

    public final boolean F() {
        return this.f4180x > 0;
    }
}
