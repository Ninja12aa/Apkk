package okio;

import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class w extends h {

    /* renamed from: h, reason: collision with root package name */
    private final FileChannel f14261h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(boolean z6, FileChannel fileChannel) {
        super(z6);
        s5.h.f(fileChannel, "fileChannel");
        this.f14261h = fileChannel;
    }

    @Override // okio.h
    protected synchronized void B() {
        this.f14261h.close();
    }

    @Override // okio.h
    protected synchronized int R(long j6, byte[] bArr, int i6, int i7) {
        s5.h.f(bArr, "array");
        this.f14261h.position(j6);
        ByteBuffer wrap = ByteBuffer.wrap(bArr, i6, i7);
        int i8 = 0;
        while (true) {
            if (i8 >= i7) {
                break;
            }
            int read = this.f14261h.read(wrap);
            if (read == -1) {
                if (i8 == 0) {
                    return -1;
                }
            } else {
                i8 += read;
            }
        }
        return i8;
    }

    @Override // okio.h
    protected synchronized long S() {
        return this.f14261h.size();
    }
}
