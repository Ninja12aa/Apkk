package p5;

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedBlockingQueue f14967a;

    /* renamed from: b, reason: collision with root package name */
    public final Random f14968b = new Random();

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f14969c = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f14970d = false;

    /* renamed from: e, reason: collision with root package name */
    public final c f14971e;

    /* renamed from: f, reason: collision with root package name */
    public WritableByteChannel f14972f;

    /* renamed from: g, reason: collision with root package name */
    public final Thread f14973g;

    public g(c cVar, int i9) {
        Thread newThread = c.f14947n.newThread(new C6.c(this, 25));
        this.f14973g = newThread;
        c.f14948o.getClass();
        newThread.setName("TubeSockWriter-" + i9);
        this.f14971e = cVar;
        this.f14967a = new LinkedBlockingQueue();
    }

    public final ByteBuffer a(byte b9, byte[] bArr) {
        int length = bArr.length;
        ByteBuffer allocate = ByteBuffer.allocate(bArr.length + (length < 126 ? 6 : length <= 65535 ? 8 : 14));
        allocate.put((byte) (b9 | Byte.MIN_VALUE));
        if (length < 126) {
            allocate.put((byte) (length | 128));
        } else if (length <= 65535) {
            allocate.put((byte) 254);
            allocate.putShort((short) length);
        } else {
            allocate.put((byte) 255);
            allocate.putInt(0);
            allocate.putInt(length);
        }
        byte[] bArr2 = new byte[4];
        this.f14968b.nextBytes(bArr2);
        allocate.put(bArr2);
        for (int i9 = 0; i9 < bArr.length; i9++) {
            allocate.put((byte) (bArr[i9] ^ bArr2[i9 % 4]));
        }
        allocate.flip();
        return allocate;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001e, code lost:
    
        r2.f14970d = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void b(byte b9, byte[] bArr) {
        try {
            ByteBuffer a2 = a(b9, bArr);
            if (this.f14969c && (this.f14970d || b9 != 8)) {
                throw new d("Shouldn't be sending");
            }
            this.f14967a.add(a2);
        } catch (Throwable th) {
            throw th;
        }
    }
}
