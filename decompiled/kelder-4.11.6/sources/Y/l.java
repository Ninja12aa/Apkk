package Y;

import X2.AbstractC0339v3;
import java.nio.ByteBuffer;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final int f4099a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4100b;

    /* renamed from: c, reason: collision with root package name */
    public final ByteBuffer f4101c;

    /* renamed from: d, reason: collision with root package name */
    public long f4102d;

    public l(ByteBuffer byteBuffer, j jVar, int i5, int i6) {
        byteBuffer.rewind();
        int limit = byteBuffer.limit() - byteBuffer.position();
        if (limit != jVar.f4095a) {
            StringBuilder g2 = AbstractC1781v.g(limit, "Byte buffer size is not match with packet info: ", " != ");
            g2.append(jVar.f4095a);
            throw new IllegalStateException(g2.toString());
        }
        this.f4099a = i5;
        this.f4100b = i6;
        this.f4101c = byteBuffer;
        this.f4102d = jVar.f4096b;
    }

    public final j a(ByteBuffer byteBuffer) {
        int remaining;
        long j = this.f4102d;
        ByteBuffer byteBuffer2 = this.f4101c;
        int position = byteBuffer2.position();
        int position2 = byteBuffer.position();
        if (byteBuffer2.remaining() > byteBuffer.remaining()) {
            remaining = byteBuffer.remaining();
            this.f4102d += AbstractC0339v3.a(this.f4100b, AbstractC0339v3.b(this.f4099a, remaining));
            ByteBuffer duplicate = byteBuffer2.duplicate();
            duplicate.position(position).limit(position + remaining);
            byteBuffer.put(duplicate).limit(position2 + remaining).position(position2);
        } else {
            remaining = byteBuffer2.remaining();
            byteBuffer.put(byteBuffer2).limit(position2 + remaining).position(position2);
        }
        byteBuffer2.position(position + remaining);
        return new j(remaining, j);
    }
}
