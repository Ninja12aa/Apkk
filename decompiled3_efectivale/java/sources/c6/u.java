package c6;

import java.util.GregorianCalendar;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    private static final int f5828a = -1;

    /* renamed from: b, reason: collision with root package name */
    private static final byte[] f5829b = new byte[0];

    public static final long a(int i6, int i7, int i8, int i9, int i10, int i11) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(14, 0);
        gregorianCalendar.set(i6, i7 - 1, i8, i9, i10, i11);
        return gregorianCalendar.getTime().getTime();
    }

    public static final int b() {
        return f5828a;
    }

    public static final byte[] c() {
        return f5829b;
    }
}
