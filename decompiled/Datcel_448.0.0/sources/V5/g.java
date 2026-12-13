package V5;

import org.apache.tika.fork.ForkServer;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public final int f7076a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7077b;

    public g(int i9, int i10) {
        this.f7076a = i9;
        this.f7077b = i10;
    }

    public abstract byte[] a();

    public abstract byte[] b(byte[] bArr, int i9);

    public boolean c() {
        return false;
    }

    public g d() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public final String toString() {
        int i9 = this.f7076a;
        byte[] bArr = new byte[i9];
        int i10 = this.f7077b;
        StringBuilder sb = new StringBuilder((i9 + 1) * i10);
        for (int i11 = 0; i11 < i10; i11++) {
            bArr = b(bArr, i11);
            for (int i12 = 0; i12 < i9; i12++) {
                int i13 = bArr[i12] & ForkServer.ERROR;
                sb.append(i13 < 64 ? '#' : i13 < 128 ? '+' : i13 < 192 ? '.' : ' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
