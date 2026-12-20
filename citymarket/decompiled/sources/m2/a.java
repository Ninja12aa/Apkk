package m2;

import android.view.View;
import com.genexus.android.layout.f;
import e3.u;
import k3.g0;
import k3.j;
import k3.w;
import p3.v;
import x3.h;

/* loaded from: classes.dex */
abstract class a {

    /* renamed from: m2.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0257a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f30970a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f30971b;

        static {
            int[] iArr = new int[b.values().length];
            f30971b = iArr;
            try {
                iArr[b.X.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30971b[b.Y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[v.a.values().length];
            f30970a = iArr2;
            try {
                iArr2[v.a.CONTROL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30970a[v.a.PARENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f30970a[v.a.FORM.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private enum b {
        X,
        Y
    }

    private static int a(View view, b bVar) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i10 = C0257a.f30971b[bVar.ordinal()];
        if (i10 == 1) {
            return iArr[0];
        }
        if (i10 == 2) {
            return iArr[1];
        }
        throw new IllegalArgumentException(String.format("Invalid axis value (%s).", bVar));
    }

    private static Float b(View view, b bVar, u uVar) {
        if (uVar == null) {
            return null;
        }
        return Float.valueOf(uVar.f27218a == u.a.PIXELS ? uVar.f27219b : h.b(j(view, bVar), uVar.f27219b));
    }

    public static Float c(View view, v vVar) {
        return b(view, b.X, vVar.a());
    }

    public static Float d(View view, v vVar) {
        return b(view, b.Y, vVar.b());
    }

    private static int e(View view, b bVar) {
        w a10 = f.a(view);
        if (a10 != null) {
            if (a10 instanceof g0) {
                int i10 = C0257a.f30971b[bVar.ordinal()];
                if (i10 == 1) {
                    return ((g0) a10).S1();
                }
                if (i10 == 2) {
                    return ((g0) a10).R1();
                }
                throw new IllegalArgumentException(String.format("Invalid axis value (%s).", bVar));
            }
            j jVar = (j) a10.O0(j.class);
            if (jVar != null) {
                int i11 = C0257a.f30971b[bVar.ordinal()];
                if (i11 == 1) {
                    return jVar.O1();
                }
                if (i11 == 2) {
                    return jVar.M1();
                }
                throw new IllegalArgumentException(String.format("Invalid axis value (%s).", bVar));
            }
        }
        return 0;
    }

    private static View f(View view, v.a aVar) {
        int i10 = C0257a.f30970a[aVar.ordinal()];
        if (i10 == 1) {
            return view;
        }
        if (i10 == 2) {
            return f.b(view);
        }
        if (i10 == 3) {
            return f.c(view);
        }
        throw new IllegalArgumentException(String.format("Invalid RelativeTo value (%s).", aVar));
    }

    private static Float g(View view, b bVar, v.a aVar, u uVar) {
        float f10;
        float f11;
        if (uVar == null) {
            f11 = 1.0f;
        } else {
            float j10 = j(view, bVar);
            if (uVar.f27218a != u.a.PERCENT) {
                f10 = uVar.f27219b;
            } else if (aVar == v.a.CONTROL) {
                f11 = uVar.f27219b / 100.0f;
            } else {
                if (f(view, aVar) == null) {
                    return null;
                }
                f10 = h.b(j(r3, bVar), uVar.f27219b);
            }
            f11 = f10 / j10;
        }
        return Float.valueOf(f11);
    }

    public static Float h(View view, v vVar) {
        return g(view, b.X, vVar.d(), vVar.e());
    }

    public static Float i(View view, v vVar) {
        return g(view, b.Y, vVar.d(), vVar.f());
    }

    private static int j(View view, b bVar) {
        int n10 = n(view, bVar);
        return n10 == 0 ? e(view, bVar) : n10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0035, code lost:
    
        if (r6.f27218a == e3.u.a.PIXELS) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Float k(View view, v.b bVar, b bVar2, v.a aVar, u uVar) {
        float a10;
        if (uVar == null) {
            a10 = 0.0f;
        } else if (bVar == v.b.BY) {
            if (uVar.f27218a != u.a.PIXELS) {
                view = f(view, aVar);
                if (view == null) {
                    return null;
                }
                a10 = h.b(j(view, bVar2), uVar.f27219b);
            }
            a10 = uVar.f27219b;
        } else {
            if (bVar != v.b.TO) {
                throw new IllegalArgumentException(String.format("Invalid TranslationType value (%s).", bVar));
            }
            if (aVar != v.a.CONTROL) {
                View f10 = f(view, aVar);
                if (f10 == null) {
                    return null;
                }
                a10 = a(f10, bVar2) - a(view, bVar2);
            }
        }
        return Float.valueOf(a10);
    }

    public static Float l(View view, v vVar) {
        return k(view, vVar.i(), b.X, vVar.h(), vVar.j());
    }

    public static Float m(View view, v vVar) {
        return k(view, vVar.i(), b.Y, vVar.h(), vVar.k());
    }

    private static int n(View view, b bVar) {
        int i10 = C0257a.f30971b[bVar.ordinal()];
        if (i10 == 1) {
            return view.getWidth();
        }
        if (i10 == 2) {
            return view.getHeight();
        }
        throw new IllegalArgumentException(String.format("Invalid axis value (%s).", bVar));
    }
}
