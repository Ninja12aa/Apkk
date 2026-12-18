package okio;

import java.io.RandomAccessFile;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class u extends h {

    /* renamed from: h, reason: collision with root package name */
    private final RandomAccessFile f14250h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(boolean z6, RandomAccessFile randomAccessFile) {
        super(z6);
        s5.h.f(randomAccessFile, "randomAccessFile");
        this.f14250h = randomAccessFile;
    }

    @Override // okio.h
    protected synchronized void B() {
        this.f14250h.close();
    }

    @Override // okio.h
    protected synchronized int R(long j6, byte[] bArr, int i6, int i7) {
        s5.h.f(bArr, "array");
        this.f14250h.seek(j6);
        int i8 = 0;
        while (true) {
            if (i8 >= i7) {
                break;
            }
            int read = this.f14250h.read(bArr, i6, i7 - i8);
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
        return this.f14250h.length();
    }
}
