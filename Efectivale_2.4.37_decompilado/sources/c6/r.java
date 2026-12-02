package c6;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.collections.c0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okhttp3.internal.ws.WebSocketProtocol;
import okio.BufferedSource;
import okio.j0;
import okio.o0;
import okio.y0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class r {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return j5.a.a(((n) obj).b(), ((n) obj2).b());
        }
    }

    private static final Map d(List list) {
        o0 e6 = o0.a.e(o0.f14208e, "/", false, 1, null);
        Map e7 = c0.e(g5.o.a(e6, new n(e6, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null)));
        for (n nVar : kotlin.collections.m.Q(list, new a())) {
            if (((n) e7.put(nVar.b(), nVar)) == null) {
                while (true) {
                    o0 g6 = nVar.b().g();
                    if (g6 != null) {
                        n nVar2 = (n) e7.get(g6);
                        if (nVar2 != null) {
                            nVar2.c().add(nVar.b());
                            break;
                        }
                        n nVar3 = new n(g6, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, null, null, null, 65532, null);
                        e7.put(g6, nVar3);
                        nVar3.c().add(nVar.b());
                        nVar = nVar3;
                    }
                }
            }
        }
        return e7;
    }

    public static final Long e(int i6, int i7) {
        if (i7 == -1) {
            return null;
        }
        return Long.valueOf(u.a(((i6 >> 9) & 127) + 1980, (i6 >> 5) & 15, i6 & 31, (i7 >> 11) & 31, (i7 >> 5) & 63, (i7 & 31) << 1));
    }

    public static final long f(long j6) {
        return (j6 / 10000) - 11644473600000L;
    }

    private static final String g(int i6) {
        StringBuilder sb = new StringBuilder();
        sb.append("0x");
        String num = Integer.toString(i6, kotlin.text.a.a(16));
        s5.h.e(num, "toString(...)");
        sb.append(num);
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010b A[Catch: all -> 0x0103, TryCatch #1 {all -> 0x0103, blocks: (B:3:0x0019, B:5:0x0027, B:6:0x0030, B:19:0x004e, B:21:0x005a, B:60:0x010b, B:65:0x00ff, B:77:0x010c, B:97:0x016e, B:104:0x017f, B:118:0x0168, B:10:0x0182, B:14:0x018e, B:15:0x0195, B:122:0x0196, B:123:0x0199, B:124:0x019a, B:125:0x01b4, B:8:0x0038, B:18:0x0041, B:79:0x011d, B:82:0x0125, B:84:0x0135, B:86:0x0141, B:88:0x0148, B:91:0x014c, B:92:0x0153, B:94:0x0154, B:115:0x0161, B:62:0x00f8), top: B:2:0x0019, inners: #0, #2, #3, #12 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final y0 h(o0 o0Var, okio.j jVar, Function1 function1) {
        Throwable th;
        Throwable th2;
        Throwable th3;
        int Y;
        s5.h.f(o0Var, "zipPath");
        s5.h.f(jVar, "fileSystem");
        s5.h.f(function1, "predicate");
        okio.h openReadOnly = jVar.openReadOnly(o0Var);
        try {
            long size = openReadOnly.size() - 22;
            if (size >= 0) {
                long max = Math.max(size - 65536, 0L);
                do {
                    BufferedSource c7 = j0.c(openReadOnly.W(size));
                    try {
                        if (c7.Y() == 101010256) {
                            h l6 = l(c7);
                            String f6 = c7.f(l6.b());
                            c7.close();
                            long j6 = size - 20;
                            Throwable th4 = null;
                            if (j6 > 0) {
                                BufferedSource c8 = j0.c(openReadOnly.W(j6));
                                try {
                                    if (c8.Y() == 117853008) {
                                        int Y2 = c8.Y();
                                        long i02 = c8.i0();
                                        if (c8.Y() == 1 && Y2 == 0) {
                                            BufferedSource c9 = j0.c(openReadOnly.W(i02));
                                            try {
                                                Y = c9.Y();
                                            } catch (Throwable th5) {
                                                if (c9 != null) {
                                                    try {
                                                        c9.close();
                                                        g5.r rVar = g5.r.f11914a;
                                                    } catch (Throwable th6) {
                                                        try {
                                                            g5.b.a(th5, th6);
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            l6 = l6;
                                                            if (c8 != null) {
                                                                try {
                                                                    c8.close();
                                                                    g5.r rVar2 = g5.r.f11914a;
                                                                } catch (Throwable th8) {
                                                                    g5.b.a(th, th8);
                                                                }
                                                            }
                                                            th2 = th;
                                                            if (th2 == null) {
                                                            }
                                                        }
                                                    }
                                                }
                                                th3 = th5;
                                                l6 = l6;
                                            }
                                            if (Y == 101075792) {
                                                l6 = q(c9, l6);
                                                g5.r rVar3 = g5.r.f11914a;
                                                if (c9 != null) {
                                                    try {
                                                        c9.close();
                                                    } catch (Throwable th9) {
                                                        th3 = th9;
                                                    }
                                                }
                                                th3 = null;
                                                if (th3 != null) {
                                                    throw th3;
                                                }
                                            } else {
                                                throw new IOException("bad zip: expected " + g(101075792) + " but was " + g(Y));
                                            }
                                        } else {
                                            throw new IOException("unsupported zip: spanned");
                                        }
                                    }
                                    g5.r rVar4 = g5.r.f11914a;
                                    if (c8 != null) {
                                        try {
                                            c8.close();
                                        } catch (Throwable th10) {
                                            th2 = th10;
                                        }
                                    }
                                    th2 = null;
                                } catch (Throwable th11) {
                                    th = th11;
                                }
                                if (th2 == null) {
                                    throw th2;
                                }
                            }
                            ArrayList arrayList = new ArrayList();
                            BufferedSource c10 = j0.c(openReadOnly.W(l6.a()));
                            try {
                                long c11 = l6.c();
                                for (long j7 = 0; j7 < c11; j7++) {
                                    n i6 = i(c10);
                                    if (i6.i() < l6.a()) {
                                        if (((Boolean) function1.invoke(i6)).booleanValue()) {
                                            arrayList.add(i6);
                                        }
                                    } else {
                                        throw new IOException("bad zip: local file header offset >= central directory offset");
                                    }
                                }
                                g5.r rVar5 = g5.r.f11914a;
                                if (c10 != null) {
                                    try {
                                        c10.close();
                                    } catch (Throwable th12) {
                                        th4 = th12;
                                    }
                                }
                            } catch (Throwable th13) {
                                if (c10 != null) {
                                    try {
                                        c10.close();
                                        g5.r rVar6 = g5.r.f11914a;
                                    } catch (Throwable th14) {
                                        g5.b.a(th13, th14);
                                    }
                                }
                                th4 = th13;
                            }
                            if (th4 == null) {
                                y0 y0Var = new y0(o0Var, jVar, d(arrayList), f6);
                                if (openReadOnly != null) {
                                    try {
                                        openReadOnly.close();
                                        g5.r rVar7 = g5.r.f11914a;
                                    } catch (Throwable unused) {
                                    }
                                }
                                return y0Var;
                            }
                            throw th4;
                        }
                        c7.close();
                        size--;
                    } finally {
                        c7.close();
                    }
                } while (size >= max);
                throw new IOException("not a zip: end of central directory signature not found");
            }
            throw new IOException("not a zip: size=" + openReadOnly.size());
        } finally {
        }
    }

    public static final n i(final BufferedSource bufferedSource) {
        long j6;
        s5.h.f(bufferedSource, "<this>");
        int Y = bufferedSource.Y();
        if (Y == 33639248) {
            bufferedSource.skip(4L);
            short g02 = bufferedSource.g0();
            int i6 = g02 & 65535;
            if ((g02 & 1) == 0) {
                int g03 = bufferedSource.g0() & 65535;
                int g04 = bufferedSource.g0() & 65535;
                int g05 = bufferedSource.g0() & 65535;
                long Y2 = bufferedSource.Y() & 4294967295L;
                final s5.o oVar = new s5.o();
                oVar.f14609b = bufferedSource.Y() & 4294967295L;
                final s5.o oVar2 = new s5.o();
                oVar2.f14609b = bufferedSource.Y() & 4294967295L;
                int g06 = bufferedSource.g0() & 65535;
                int g07 = bufferedSource.g0() & 65535;
                int g08 = bufferedSource.g0() & 65535;
                bufferedSource.skip(8L);
                final s5.o oVar3 = new s5.o();
                oVar3.f14609b = bufferedSource.Y() & 4294967295L;
                String f6 = bufferedSource.f(g06);
                if (!kotlin.text.l.G(f6, (char) 0, false, 2, null)) {
                    if (oVar2.f14609b == 4294967295L) {
                        j6 = 8;
                    } else {
                        j6 = 0;
                    }
                    if (oVar.f14609b == 4294967295L) {
                        j6 += 8;
                    }
                    if (oVar3.f14609b == 4294967295L) {
                        j6 += 8;
                    }
                    final long j7 = j6;
                    final s5.p pVar = new s5.p();
                    final s5.p pVar2 = new s5.p();
                    final s5.p pVar3 = new s5.p();
                    final s5.n nVar = new s5.n();
                    m(bufferedSource, g07, new Function2() { // from class: c6.p
                        @Override // kotlin.jvm.functions.Function2
                        public final Object b(Object obj, Object obj2) {
                            g5.r j8;
                            j8 = r.j(s5.n.this, j7, oVar2, bufferedSource, oVar, oVar3, pVar, pVar2, pVar3, ((Integer) obj).intValue(), ((Long) obj2).longValue());
                            return j8;
                        }
                    });
                    if (j7 > 0 && !nVar.f14608b) {
                        throw new IOException("bad zip: zip64 extra required but absent");
                    }
                    return new n(o0.a.e(o0.f14208e, "/", false, 1, null).i(f6), kotlin.text.l.q(f6, "/", false, 2, null), bufferedSource.f(g08), Y2, oVar.f14609b, oVar2.f14609b, g03, oVar3.f14609b, g05, g04, (Long) pVar.f14610b, (Long) pVar2.f14610b, (Long) pVar3.f14610b, null, null, null, 57344, null);
                }
                throw new IOException("bad zip: filename contains 0x00");
            }
            throw new IOException("unsupported zip: general purpose bit flag=" + g(i6));
        }
        throw new IOException("bad zip: expected " + g(33639248) + " but was " + g(Y));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g5.r j(s5.n nVar, long j6, s5.o oVar, final BufferedSource bufferedSource, s5.o oVar2, s5.o oVar3, final s5.p pVar, final s5.p pVar2, final s5.p pVar3, int i6, long j7) {
        long j8;
        if (i6 != 1) {
            if (i6 == 10) {
                if (j7 >= 4) {
                    bufferedSource.skip(4L);
                    m(bufferedSource, (int) (j7 - 4), new Function2() { // from class: c6.q
                        @Override // kotlin.jvm.functions.Function2
                        public final Object b(Object obj, Object obj2) {
                            g5.r k6;
                            k6 = r.k(s5.p.this, bufferedSource, pVar2, pVar3, ((Integer) obj).intValue(), ((Long) obj2).longValue());
                            return k6;
                        }
                    });
                } else {
                    throw new IOException("bad zip: NTFS extra too short");
                }
            }
        } else if (!nVar.f14608b) {
            nVar.f14608b = true;
            if (j7 >= j6) {
                long j9 = oVar.f14609b;
                if (j9 == 4294967295L) {
                    j9 = bufferedSource.i0();
                }
                oVar.f14609b = j9;
                long j10 = 0;
                if (oVar2.f14609b == 4294967295L) {
                    j8 = bufferedSource.i0();
                } else {
                    j8 = 0;
                }
                oVar2.f14609b = j8;
                if (oVar3.f14609b == 4294967295L) {
                    j10 = bufferedSource.i0();
                }
                oVar3.f14609b = j10;
            } else {
                throw new IOException("bad zip: zip64 extra too short");
            }
        } else {
            throw new IOException("bad zip: zip64 extra repeated");
        }
        return g5.r.f11914a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g5.r k(s5.p pVar, BufferedSource bufferedSource, s5.p pVar2, s5.p pVar3, int i6, long j6) {
        if (i6 == 1) {
            if (pVar.f14610b == null) {
                if (j6 == 24) {
                    pVar.f14610b = Long.valueOf(bufferedSource.i0());
                    pVar2.f14610b = Long.valueOf(bufferedSource.i0());
                    pVar3.f14610b = Long.valueOf(bufferedSource.i0());
                } else {
                    throw new IOException("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                }
            } else {
                throw new IOException("bad zip: NTFS extra attribute tag 0x0001 repeated");
            }
        }
        return g5.r.f11914a;
    }

    private static final h l(BufferedSource bufferedSource) {
        int g02 = bufferedSource.g0() & 65535;
        int g03 = bufferedSource.g0() & 65535;
        long g04 = bufferedSource.g0() & 65535;
        if (g04 == (bufferedSource.g0() & 65535) && g02 == 0 && g03 == 0) {
            bufferedSource.skip(4L);
            return new h(g04, 4294967295L & bufferedSource.Y(), bufferedSource.g0() & 65535);
        }
        throw new IOException("unsupported zip: spanned");
    }

    private static final void m(BufferedSource bufferedSource, int i6, Function2 function2) {
        long j6 = i6;
        while (j6 != 0) {
            if (j6 >= 4) {
                int g02 = bufferedSource.g0() & 65535;
                long g03 = bufferedSource.g0() & WebSocketProtocol.PAYLOAD_SHORT_MAX;
                long j7 = j6 - 4;
                if (j7 >= g03) {
                    bufferedSource.n0(g03);
                    long size = bufferedSource.a().size();
                    function2.b(Integer.valueOf(g02), Long.valueOf(g03));
                    long size2 = (bufferedSource.a().size() + g03) - size;
                    if (size2 >= 0) {
                        if (size2 > 0) {
                            bufferedSource.a().skip(size2);
                        }
                        j6 = j7 - g03;
                    } else {
                        throw new IOException("unsupported zip: too many bytes processed for " + g02);
                    }
                } else {
                    throw new IOException("bad zip: truncated value in extra field");
                }
            } else {
                throw new IOException("bad zip: truncated header in extra field");
            }
        }
    }

    public static final n n(BufferedSource bufferedSource, n nVar) {
        s5.h.f(bufferedSource, "<this>");
        s5.h.f(nVar, "centralDirectoryZipEntry");
        n o6 = o(bufferedSource, nVar);
        s5.h.c(o6);
        return o6;
    }

    private static final n o(final BufferedSource bufferedSource, n nVar) {
        int Y = bufferedSource.Y();
        if (Y == 67324752) {
            bufferedSource.skip(2L);
            short g02 = bufferedSource.g0();
            int i6 = g02 & 65535;
            if ((g02 & 1) == 0) {
                bufferedSource.skip(18L);
                long g03 = bufferedSource.g0() & WebSocketProtocol.PAYLOAD_SHORT_MAX;
                int g04 = bufferedSource.g0() & 65535;
                bufferedSource.skip(g03);
                if (nVar == null) {
                    bufferedSource.skip(g04);
                    return null;
                }
                final s5.p pVar = new s5.p();
                final s5.p pVar2 = new s5.p();
                final s5.p pVar3 = new s5.p();
                m(bufferedSource, g04, new Function2() { // from class: c6.o
                    @Override // kotlin.jvm.functions.Function2
                    public final Object b(Object obj, Object obj2) {
                        g5.r p6;
                        p6 = r.p(BufferedSource.this, pVar, pVar2, pVar3, ((Integer) obj).intValue(), ((Long) obj2).longValue());
                        return p6;
                    }
                });
                return nVar.a((Integer) pVar.f14610b, (Integer) pVar2.f14610b, (Integer) pVar3.f14610b);
            }
            throw new IOException("unsupported zip: general purpose bit flag=" + g(i6));
        }
        throw new IOException("bad zip: expected " + g(67324752) + " but was " + g(Y));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g5.r p(BufferedSource bufferedSource, s5.p pVar, s5.p pVar2, s5.p pVar3, int i6, long j6) {
        boolean z6;
        boolean z7;
        if (i6 == 21589) {
            long j7 = 1;
            if (j6 >= 1) {
                byte readByte = bufferedSource.readByte();
                boolean z8 = false;
                if ((readByte & 1) == 1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if ((readByte & 2) == 2) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if ((readByte & 4) == 4) {
                    z8 = true;
                }
                if (z6) {
                    j7 = 5;
                }
                if (z7) {
                    j7 += 4;
                }
                if (z8) {
                    j7 += 4;
                }
                if (j6 >= j7) {
                    if (z6) {
                        pVar.f14610b = Integer.valueOf(bufferedSource.Y());
                    }
                    if (z7) {
                        pVar2.f14610b = Integer.valueOf(bufferedSource.Y());
                    }
                    if (z8) {
                        pVar3.f14610b = Integer.valueOf(bufferedSource.Y());
                    }
                } else {
                    throw new IOException("bad zip: extended timestamp extra too short");
                }
            } else {
                throw new IOException("bad zip: extended timestamp extra too short");
            }
        }
        return g5.r.f11914a;
    }

    private static final h q(BufferedSource bufferedSource, h hVar) {
        bufferedSource.skip(12L);
        int Y = bufferedSource.Y();
        int Y2 = bufferedSource.Y();
        long i02 = bufferedSource.i0();
        if (i02 == bufferedSource.i0() && Y == 0 && Y2 == 0) {
            bufferedSource.skip(8L);
            return new h(i02, bufferedSource.i0(), hVar.b());
        }
        throw new IOException("unsupported zip: spanned");
    }

    public static final void r(BufferedSource bufferedSource) {
        s5.h.f(bufferedSource, "<this>");
        o(bufferedSource, null);
    }
}
