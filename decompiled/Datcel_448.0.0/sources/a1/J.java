package a1;

import org.apache.tika.fork.ForkServer;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f8271a = new byte[10];

    /* renamed from: b, reason: collision with root package name */
    public boolean f8272b;

    /* renamed from: c, reason: collision with root package name */
    public int f8273c;

    /* renamed from: d, reason: collision with root package name */
    public long f8274d;

    /* renamed from: e, reason: collision with root package name */
    public int f8275e;

    /* renamed from: f, reason: collision with root package name */
    public int f8276f;

    /* renamed from: g, reason: collision with root package name */
    public int f8277g;

    public final void a(I i9, H h9) {
        if (this.f8273c > 0) {
            i9.b(this.f8274d, this.f8275e, this.f8276f, this.f8277g, h9);
            this.f8273c = 0;
        }
    }

    public final void b(I i9, long j9, int i10, int i11, int i12, H h9) {
        AbstractC1506a.h("TrueHD chunk samples must be contiguous in the sample queue.", this.f8277g <= i11 + i12);
        if (this.f8272b) {
            int i13 = this.f8273c;
            int i14 = i13 + 1;
            this.f8273c = i14;
            if (i13 == 0) {
                this.f8274d = j9;
                this.f8275e = i10;
                this.f8276f = 0;
            }
            this.f8276f += i11;
            this.f8277g = i12;
            if (i14 >= 16) {
                a(i9, h9);
            }
        }
    }

    public final void c(r rVar) {
        if (this.f8272b) {
            return;
        }
        byte[] bArr = this.f8271a;
        int i9 = 0;
        rVar.y(bArr, 0, 10);
        rVar.o();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b9 = bArr[7];
            if ((b9 & 254) == 186) {
                i9 = 40 << ((bArr[(b9 & ForkServer.ERROR) == 187 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (i9 == 0) {
            return;
        }
        this.f8272b = true;
    }
}
