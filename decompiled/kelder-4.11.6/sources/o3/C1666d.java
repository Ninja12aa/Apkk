package o3;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: o3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1666d {

    /* renamed from: d, reason: collision with root package name */
    public long f11427d;

    /* renamed from: e, reason: collision with root package name */
    public long f11428e;

    /* renamed from: a, reason: collision with root package name */
    public final ByteBuffer f11424a = ByteBuffer.allocate(23).order(ByteOrder.LITTLE_ENDIAN);

    /* renamed from: b, reason: collision with root package name */
    public final int f11425b = 16;

    /* renamed from: c, reason: collision with root package name */
    public final int f11426c = 16;

    /* renamed from: f, reason: collision with root package name */
    public int f11429f = 0;

    public C1666d() {
        long j = 0;
        this.f11427d = j;
        this.f11428e = j;
    }

    public final void a() {
        ByteBuffer byteBuffer = this.f11424a;
        byteBuffer.flip();
        while (byteBuffer.remaining() >= this.f11426c) {
            b(byteBuffer);
        }
        byteBuffer.compact();
    }

    public final void b(ByteBuffer byteBuffer) {
        long j = byteBuffer.getLong();
        long j6 = byteBuffer.getLong();
        long rotateLeft = (Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f11427d;
        this.f11427d = rotateLeft;
        long rotateLeft2 = Long.rotateLeft(rotateLeft, 27);
        long j7 = this.f11428e;
        this.f11427d = ((rotateLeft2 + j7) * 5) + 1390208809;
        long rotateLeft3 = (Long.rotateLeft(j6 * 5545529020109919103L, 33) * (-8663945395140668459L)) ^ j7;
        this.f11428e = rotateLeft3;
        this.f11428e = ((Long.rotateLeft(rotateLeft3, 31) + this.f11427d) * 5) + 944331445;
        this.f11429f += 16;
    }

    public final C1666d c(byte[] bArr) {
        ByteBuffer order = ByteBuffer.wrap(bArr, 0, bArr.length).order(ByteOrder.LITTLE_ENDIAN);
        int remaining = order.remaining();
        ByteBuffer byteBuffer = this.f11424a;
        if (remaining <= byteBuffer.remaining()) {
            byteBuffer.put(order);
            if (byteBuffer.remaining() < 8) {
                a();
            }
            return this;
        }
        int position = this.f11425b - byteBuffer.position();
        for (int i5 = 0; i5 < position; i5++) {
            byteBuffer.put(order.get());
        }
        a();
        while (order.remaining() >= this.f11426c) {
            b(order);
        }
        byteBuffer.put(order);
        return this;
    }
}
