package H1;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: e, reason: collision with root package name */
    public static final byte[] f2625e = {0, 0, 1};

    /* renamed from: a, reason: collision with root package name */
    public boolean f2626a;

    /* renamed from: b, reason: collision with root package name */
    public int f2627b;

    /* renamed from: c, reason: collision with root package name */
    public int f2628c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f2629d;

    public final void a(byte[] bArr, int i9, int i10) {
        if (this.f2626a) {
            int i11 = i10 - i9;
            byte[] bArr2 = this.f2629d;
            int length = bArr2.length;
            int i12 = this.f2627b + i11;
            if (length < i12) {
                this.f2629d = Arrays.copyOf(bArr2, i12 * 2);
            }
            System.arraycopy(bArr, i9, this.f2629d, this.f2627b, i11);
            this.f2627b += i11;
        }
    }
}
