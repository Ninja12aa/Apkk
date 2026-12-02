package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a extends c {
    public a f(int i6, ByteBuffer byteBuffer) {
        g(i6, byteBuffer);
        return this;
    }

    public void g(int i6, ByteBuffer byteBuffer) {
        c(i6, byteBuffer);
    }

    public int h(int i6) {
        int b7 = b(16);
        if (b7 != 0) {
            return this.f3263b.getInt(d(b7) + (i6 * 4));
        }
        return 0;
    }

    public int i() {
        int b7 = b(16);
        if (b7 != 0) {
            return e(b7);
        }
        return 0;
    }

    public boolean j() {
        int b7 = b(6);
        if (b7 == 0 || this.f3263b.get(b7 + this.f3262a) == 0) {
            return false;
        }
        return true;
    }

    public short k() {
        int b7 = b(14);
        if (b7 != 0) {
            return this.f3263b.getShort(b7 + this.f3262a);
        }
        return (short) 0;
    }

    public int l() {
        int b7 = b(4);
        if (b7 != 0) {
            return this.f3263b.getInt(b7 + this.f3262a);
        }
        return 0;
    }

    public short m() {
        int b7 = b(8);
        if (b7 != 0) {
            return this.f3263b.getShort(b7 + this.f3262a);
        }
        return (short) 0;
    }

    public short n() {
        int b7 = b(12);
        if (b7 != 0) {
            return this.f3263b.getShort(b7 + this.f3262a);
        }
        return (short) 0;
    }
}
