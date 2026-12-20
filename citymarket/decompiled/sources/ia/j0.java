package ia;

/* loaded from: classes3.dex */
public enum j0 {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;

    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29403a;

        static {
            int[] iArr = new int[j0.values().length];
            iArr[j0.DEFAULT.ordinal()] = 1;
            iArr[j0.ATOMIC.ordinal()] = 2;
            iArr[j0.UNDISPATCHED.ordinal()] = 3;
            iArr[j0.LAZY.ordinal()] = 4;
            f29403a = iArr;
        }
    }

    public final void b(z9.p pVar, Object obj, r9.d dVar) {
        int i10 = a.f29403a[ordinal()];
        if (i10 == 1) {
            la.a.d(pVar, obj, dVar, null, 4, null);
            return;
        }
        if (i10 == 2) {
            r9.f.a(pVar, obj, dVar);
        } else if (i10 == 3) {
            la.b.a(pVar, obj, dVar);
        } else if (i10 != 4) {
            throw new n9.l();
        }
    }

    public final boolean c() {
        return this == LAZY;
    }
}
