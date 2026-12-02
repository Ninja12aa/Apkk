package c6;

import java.util.ArrayList;
import okio.f;
import okio.o0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    private static final okio.f f5765a;

    /* renamed from: b, reason: collision with root package name */
    private static final okio.f f5766b;

    /* renamed from: c, reason: collision with root package name */
    private static final okio.f f5767c;

    /* renamed from: d, reason: collision with root package name */
    private static final okio.f f5768d;

    /* renamed from: e, reason: collision with root package name */
    private static final okio.f f5769e;

    static {
        f.a aVar = okio.f.f14177g;
        f5765a = aVar.d("/");
        f5766b = aVar.d("\\");
        f5767c = aVar.d("/\\");
        f5768d = aVar.d(".");
        f5769e = aVar.d("..");
    }

    public static final o0 j(o0 o0Var, o0 o0Var2, boolean z6) {
        s5.h.f(o0Var, "<this>");
        s5.h.f(o0Var2, "child");
        if (!o0Var2.isAbsolute() && o0Var2.n() == null) {
            okio.f m6 = m(o0Var);
            if (m6 == null && (m6 = m(o0Var2)) == null) {
                m6 = s(o0.f14209f);
            }
            okio.e eVar = new okio.e();
            eVar.e0(o0Var.b());
            if (eVar.size() > 0) {
                eVar.e0(m6);
            }
            eVar.e0(o0Var2.b());
            return q(eVar, z6);
        }
        return o0Var2;
    }

    public static final o0 k(String str, boolean z6) {
        s5.h.f(str, "<this>");
        return q(new okio.e().H(str), z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int l(o0 o0Var) {
        int r6 = okio.f.r(o0Var.b(), f5765a, 0, 2, null);
        if (r6 != -1) {
            return r6;
        }
        return okio.f.r(o0Var.b(), f5766b, 0, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final okio.f m(o0 o0Var) {
        okio.f b7 = o0Var.b();
        okio.f fVar = f5765a;
        if (okio.f.m(b7, fVar, 0, 2, null) != -1) {
            return fVar;
        }
        okio.f b8 = o0Var.b();
        okio.f fVar2 = f5766b;
        if (okio.f.m(b8, fVar2, 0, 2, null) == -1) {
            return null;
        }
        return fVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(o0 o0Var) {
        if (!o0Var.b().d(f5769e) || (o0Var.b().z() != 2 && !o0Var.b().t(o0Var.b().z() - 3, f5765a, 0, 1) && !o0Var.b().t(o0Var.b().z() - 3, f5766b, 0, 1))) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(o0 o0Var) {
        if (o0Var.b().z() == 0) {
            return -1;
        }
        if (o0Var.b().e(0) == 47) {
            return 1;
        }
        if (o0Var.b().e(0) == 92) {
            if (o0Var.b().z() <= 2 || o0Var.b().e(1) != 92) {
                return 1;
            }
            int k6 = o0Var.b().k(f5766b, 2);
            if (k6 == -1) {
                return o0Var.b().z();
            }
            return k6;
        }
        if (o0Var.b().z() > 2 && o0Var.b().e(1) == 58 && o0Var.b().e(2) == 92) {
            char e6 = (char) o0Var.b().e(0);
            if ('a' > e6 || e6 >= '{') {
                if ('A' <= e6 && e6 < '[') {
                    return 3;
                }
            } else {
                return 3;
            }
        }
        return -1;
    }

    private static final boolean p(okio.e eVar, okio.f fVar) {
        if (!s5.h.a(fVar, f5766b) || eVar.size() < 2 || eVar.R(1L) != 58) {
            return false;
        }
        char R = (char) eVar.R(0L);
        if ('a' > R || R >= '{') {
            if ('A' > R || R >= '[') {
                return false;
            }
            return true;
        }
        return true;
    }

    public static final o0 q(okio.e eVar, boolean z6) {
        okio.f fVar;
        boolean z7;
        boolean z8;
        okio.f i6;
        s5.h.f(eVar, "<this>");
        okio.e eVar2 = new okio.e();
        okio.f fVar2 = null;
        int i7 = 0;
        while (true) {
            if (!eVar.d0(0L, f5765a)) {
                fVar = f5766b;
                if (!eVar.d0(0L, fVar)) {
                    break;
                }
            }
            byte readByte = eVar.readByte();
            if (fVar2 == null) {
                fVar2 = r(readByte);
            }
            i7++;
        }
        if (i7 >= 2 && s5.h.a(fVar2, fVar)) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z7) {
            s5.h.c(fVar2);
            eVar2.e0(fVar2);
            eVar2.e0(fVar2);
        } else if (i7 > 0) {
            s5.h.c(fVar2);
            eVar2.e0(fVar2);
        } else {
            long T = eVar.T(f5767c);
            if (fVar2 == null) {
                if (T == -1) {
                    fVar2 = s(o0.f14209f);
                } else {
                    fVar2 = r(eVar.R(T));
                }
            }
            if (p(eVar, fVar2)) {
                if (T == 2) {
                    eVar2.write(eVar, 3L);
                } else {
                    eVar2.write(eVar, 2L);
                }
            }
            g5.r rVar = g5.r.f11914a;
        }
        if (eVar2.size() > 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        ArrayList arrayList = new ArrayList();
        while (!eVar.u()) {
            long T2 = eVar.T(f5767c);
            if (T2 == -1) {
                i6 = eVar.Q();
            } else {
                i6 = eVar.i(T2);
                eVar.readByte();
            }
            okio.f fVar3 = f5769e;
            if (s5.h.a(i6, fVar3)) {
                if (!z8 || !arrayList.isEmpty()) {
                    if (z6 && (z8 || (!arrayList.isEmpty() && !s5.h.a(kotlin.collections.m.M(arrayList), fVar3)))) {
                        if (!z7 || arrayList.size() != 1) {
                            kotlin.collections.m.z(arrayList);
                        }
                    } else {
                        arrayList.add(i6);
                    }
                }
            } else if (!s5.h.a(i6, f5768d) && !s5.h.a(i6, okio.f.f14178h)) {
                arrayList.add(i6);
            }
        }
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (i8 > 0) {
                eVar2.e0(fVar2);
            }
            eVar2.e0((okio.f) arrayList.get(i8));
        }
        if (eVar2.size() == 0) {
            eVar2.e0(f5768d);
        }
        return new o0(eVar2.Q());
    }

    private static final okio.f r(byte b7) {
        if (b7 != 47) {
            if (b7 == 92) {
                return f5766b;
            }
            throw new IllegalArgumentException("not a directory separator: " + ((int) b7));
        }
        return f5765a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final okio.f s(String str) {
        if (s5.h.a(str, "/")) {
            return f5765a;
        }
        if (s5.h.a(str, "\\")) {
            return f5766b;
        }
        throw new IllegalArgumentException("not a directory separator: " + str);
    }
}
