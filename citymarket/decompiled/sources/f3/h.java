package f3;

import x3.v;

/* loaded from: classes.dex */
public enum h {
    UNDEFINED,
    PORTRAIT,
    LANDSCAPE;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f27793a;

        static {
            int[] iArr = new int[h.values().length];
            f27793a = iArr;
            try {
                iArr[h.PORTRAIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27793a[h.LANDSCAPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static h b(h hVar) {
        h hVar2 = PORTRAIT;
        return hVar == hVar2 ? LANDSCAPE : hVar == LANDSCAPE ? hVar2 : UNDEFINED;
    }

    public static h c(String str) {
        if (v.d(str)) {
            if (str.equalsIgnoreCase("Portrait")) {
                return PORTRAIT;
            }
            if (str.equalsIgnoreCase("Landscape")) {
                return LANDSCAPE;
            }
        }
        return UNDEFINED;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i10 = a.f27793a[ordinal()];
        return i10 != 1 ? i10 != 2 ? "Undefined" : "Landscape" : "Portrait";
    }
}
