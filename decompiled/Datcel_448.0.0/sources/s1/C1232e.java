package s1;

import a1.n;
import org.apache.tika.fork.ForkServer;

/* renamed from: s1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1232e {

    /* renamed from: d, reason: collision with root package name */
    public static final long[] f15972d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f15973a = new byte[8];

    /* renamed from: b, reason: collision with root package name */
    public int f15974b;

    /* renamed from: c, reason: collision with root package name */
    public int f15975c;

    public static long a(int i9, boolean z8, byte[] bArr) {
        long j9 = bArr[0] & 255;
        if (z8) {
            j9 &= ~f15972d[i9 - 1];
        }
        for (int i10 = 1; i10 < i9; i10++) {
            j9 = (j9 << 8) | (bArr[i10] & 255);
        }
        return j9;
    }

    public static int b(int i9) {
        for (int i10 = 0; i10 < 8; i10++) {
            if ((f15972d[i10] & i9) != 0) {
                return i10 + 1;
            }
        }
        return -1;
    }

    public final long c(n nVar, boolean z8, boolean z9, int i9) {
        int i10 = this.f15974b;
        byte[] bArr = this.f15973a;
        if (i10 == 0) {
            if (!nVar.d(bArr, 0, 1, z8)) {
                return -1L;
            }
            int b9 = b(bArr[0] & ForkServer.ERROR);
            this.f15975c = b9;
            if (b9 == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f15974b = 1;
        }
        int i11 = this.f15975c;
        if (i11 > i9) {
            this.f15974b = 0;
            return -2L;
        }
        if (i11 != 1) {
            nVar.d(bArr, 1, i11 - 1, false);
        }
        this.f15974b = 0;
        return a(this.f15975c, z9, bArr);
    }
}
