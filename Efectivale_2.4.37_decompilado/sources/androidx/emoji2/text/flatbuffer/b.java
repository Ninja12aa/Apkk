package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b extends c {
    public static b h(ByteBuffer byteBuffer) {
        return i(byteBuffer, new b());
    }

    public static b i(ByteBuffer byteBuffer, b bVar) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return bVar.f(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public b f(int i6, ByteBuffer byteBuffer) {
        g(i6, byteBuffer);
        return this;
    }

    public void g(int i6, ByteBuffer byteBuffer) {
        c(i6, byteBuffer);
    }

    public a j(a aVar, int i6) {
        int b7 = b(6);
        if (b7 != 0) {
            return aVar.f(a(d(b7) + (i6 * 4)), this.f3263b);
        }
        return null;
    }

    public int k() {
        int b7 = b(6);
        if (b7 != 0) {
            return e(b7);
        }
        return 0;
    }

    public int l() {
        int b7 = b(4);
        if (b7 != 0) {
            return this.f3263b.getInt(b7 + this.f3262a);
        }
        return 0;
    }
}
