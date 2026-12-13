package H1;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f2646f = {0, 0, 1};

    /* renamed from: a, reason: collision with root package name */
    public boolean f2647a;

    /* renamed from: b, reason: collision with root package name */
    public int f2648b;

    /* renamed from: c, reason: collision with root package name */
    public int f2649c;

    /* renamed from: d, reason: collision with root package name */
    public int f2650d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f2651e;

    public final void a(byte[] bArr, int i9, int i10) {
        if (this.f2647a) {
            int i11 = i10 - i9;
            byte[] bArr2 = this.f2651e;
            int length = bArr2.length;
            int i12 = this.f2649c + i11;
            if (length < i12) {
                this.f2651e = Arrays.copyOf(bArr2, i12 * 2);
            }
            System.arraycopy(bArr, i9, this.f2651e, this.f2649c, i11);
            this.f2649c += i11;
        }
    }
}
