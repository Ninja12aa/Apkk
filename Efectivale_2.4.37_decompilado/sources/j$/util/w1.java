package j$.util;

/* loaded from: classes2.dex */
public abstract class w1 {

    /* renamed from: a, reason: collision with root package name */
    public static final s1 f12951a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final q1 f12952b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final r1 f12953c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static final p1 f12954d = new Object();

    public static void a(int i6, int i7, int i8) {
        if (i7 <= i8) {
            if (i7 < 0) {
                throw new ArrayIndexOutOfBoundsException(i7);
            }
            if (i8 > i6) {
                throw new ArrayIndexOutOfBoundsException(i8);
            }
            return;
        }
        throw new ArrayIndexOutOfBoundsException("origin(" + i7 + ") > fence(" + i8 + ")");
    }
}
