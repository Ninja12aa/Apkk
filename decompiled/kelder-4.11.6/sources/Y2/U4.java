package Y2;

/* loaded from: classes.dex */
public abstract class U4 {
    public static final boolean a(int i5, int i6, int i7, byte[] a3, byte[] b2) {
        kotlin.jvm.internal.l.f(a3, "a");
        kotlin.jvm.internal.l.f(b2, "b");
        for (int i8 = 0; i8 < i7; i8++) {
            if (a3[i8 + i5] != b2[i8 + i6]) {
                return false;
            }
        }
        return true;
    }

    public static final void b(long j, long j6, long j7) {
        if ((j6 | j7) < 0 || j6 > j || j - j6 < j7) {
            throw new ArrayIndexOutOfBoundsException("size=" + j + " offset=" + j6 + " byteCount=" + j7);
        }
    }
}
