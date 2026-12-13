package M5;

import android.util.Log;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: f, reason: collision with root package name */
    public static final Runtime f4388f = Runtime.getRuntime();

    /* renamed from: a, reason: collision with root package name */
    public final InputStream f4389a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f4390b = new byte[262144];

    /* renamed from: c, reason: collision with root package name */
    public int f4391c = 0;

    /* renamed from: e, reason: collision with root package name */
    public boolean f4393e = true;

    /* renamed from: d, reason: collision with root package name */
    public boolean f4392d = false;

    public d(InputStream inputStream) {
        this.f4389a = inputStream;
    }

    public final int a(int i9) {
        int i10 = this.f4391c;
        int i11 = 0;
        if (i9 <= i10) {
            int i12 = i10 - i9;
            this.f4391c = i12;
            byte[] bArr = this.f4390b;
            System.arraycopy(bArr, i9, bArr, 0, i12);
            return i9;
        }
        this.f4391c = 0;
        while (i11 < i9) {
            InputStream inputStream = this.f4389a;
            int skip = (int) inputStream.skip(i9 - i11);
            if (skip > 0) {
                i11 += skip;
            } else if (skip != 0) {
                continue;
            } else {
                if (inputStream.read() == -1) {
                    break;
                }
                i11++;
            }
        }
        return i11;
    }

    public final void b(int i9) {
        byte[] bArr = this.f4390b;
        if (i9 > bArr.length) {
            int max = Math.max(bArr.length * 2, i9);
            Runtime runtime = f4388f;
            long maxMemory = runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory());
            if (!this.f4393e || max >= maxMemory) {
                Log.w("AdaptiveStreamBuffer", "Turning off adaptive buffer resizing to conserve memory.");
            } else {
                try {
                    byte[] bArr2 = new byte[max];
                    System.arraycopy(this.f4390b, 0, bArr2, 0, this.f4391c);
                    this.f4390b = bArr2;
                } catch (OutOfMemoryError unused) {
                    Log.w("AdaptiveStreamBuffer", "Turning off adaptive buffer resizing due to low memory.");
                    this.f4393e = false;
                }
            }
            i9 = Math.min(i9, this.f4390b.length);
        }
        while (true) {
            int i10 = this.f4391c;
            if (i10 >= i9) {
                return;
            }
            int read = this.f4389a.read(this.f4390b, i10, i9 - i10);
            if (read == -1) {
                this.f4392d = true;
                return;
            }
            this.f4391c += read;
        }
    }
}
