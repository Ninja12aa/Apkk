package S5;

import android.util.Log;
import com.google.android.gms.internal.measurement.B7;
import com.google.android.gms.internal.measurement.C1980z7;
import com.google.android.gms.internal.measurement.E7;
import com.google.android.gms.internal.measurement.F8;
import com.google.android.gms.internal.measurement.J7;
import com.google.android.gms.internal.measurement.J8;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: renamed from: S5.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1046b extends AbstractC1054c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1980z7 f7222g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C1070e f7223h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1046b(C1070e c1070e, String str, int i10, C1980z7 c1980z7) {
        super(str, i10);
        Objects.requireNonNull(c1070e);
        this.f7223h = c1070e;
        this.f7222g = c1980z7;
    }

    @Override // S5.AbstractC1054c
    public final int a() {
        return this.f7222g.z();
    }

    @Override // S5.AbstractC1054c
    public final boolean b() {
        return false;
    }

    @Override // S5.AbstractC1054c
    public final boolean c() {
        return this.f7222g.E();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x027d  */
    /* JADX WARN: Code duplicated, block: B:105:0x028f  */
    /* JADX WARN: Code duplicated, block: B:109:0x029b  */
    /* JADX WARN: Code duplicated, block: B:111:0x029f  */
    /* JADX WARN: Code duplicated, block: B:114:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:120:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:123:0x02de  */
    /* JADX WARN: Code duplicated, block: B:125:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:127:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:128:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:130:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:132:0x0304  */
    /* JADX WARN: Code duplicated, block: B:134:0x030e  */
    /* JADX WARN: Code duplicated, block: B:138:0x031f  */
    /* JADX WARN: Code duplicated, block: B:144:0x034e A[EDGE_INSN: B:144:0x034e->B:147:0x0375 BREAK  A[LOOP:1: B:56:0x0170->B:61:0x0193]] */
    /* JADX WARN: Code duplicated, block: B:145:0x0361  */
    /* JADX WARN: Code duplicated, block: B:186:0x0310 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x019b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x0186 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x01be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x01dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x01c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x01fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x01e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x020c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x01a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x033a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x0328 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x0325 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x0373 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x024f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x026b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x0295 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x02a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x02da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x034c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x0299 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x0299 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x0299 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0163  */
    /* JADX WARN: Code duplicated, block: B:58:0x0176  */
    /* JADX WARN: Code duplicated, block: B:61:0x0193 A[LOOP:1: B:56:0x0170->B:61:0x0193, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:83:0x0200  */
    /* JADX WARN: Code duplicated, block: B:88:0x0230  */
    /* JADX WARN: Code duplicated, block: B:93:0x0244  */
    /* JADX WARN: Code duplicated, block: B:97:0x025d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0265  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean h(Long l9, Long l10, F8 f10, long j10, C1209x c1209x, boolean z10) {
        HashSet hashSet;
        Iterator<E> it;
        p080f0.a aVar;
        Iterator it2;
        Iterator<E> it3;
        Boolean bool;
        B7 b10;
        boolean z11;
        String strF;
        V v10;
        String str;
        E7 e7B;
        Boolean boolG;
        Boolean boolG2;
        Boolean boolF;
        J8 j11;
        Long lValueOf;
        Double dValueOf;
        B7 b11;
        com.google.android.gms.internal.measurement.B3.a();
        C1070e c1070e = this.f7223h;
        C1178s3 c1178s3 = c1070e.f7124a;
        C1133m c1133m = c1178s3.f7578d;
        C1191u2 c1191u2 = C1198v2.f7667C0;
        String str2 = this.f7234a;
        boolean zQ = c1133m.q(str2, c1191u2);
        C1980z7 c1980z7 = this.f7222g;
        long j12 = c1980z7.J() ? c1209x.f7814e : j10;
        N2 n10 = c1178s3.f7580f;
        C1178s3.m(n10);
        boolean zIsLoggable = Log.isLoggable(n10.r(), 2);
        L2 l11 = n10.f7003n;
        int i10 = this.f7235b;
        boolean z12 = false;
        F2 f11 = c1178s3.f7584j;
        if (zIsLoggable) {
            C1178s3.m(n10);
            l11.d("Evaluating filter. audience, filter, event", Integer.valueOf(i10), c1980z7.y() ? Integer.valueOf(c1980z7.z()) : null, f11.a(c1980z7.A()));
            C1178s3.m(n10);
            t6 t6Var = c1070e.f7088b.f7511g;
            p6.V(t6Var);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("\nevent_filter {\n");
            if (c1980z7.y()) {
                t6.D(sb2, 0, "filter_id", Integer.valueOf(c1980z7.z()));
            }
            t6.D(sb2, 0, "event_name", t6Var.f7124a.f7584j.a(c1980z7.A()));
            String strA = t6.A(c1980z7.G(), c1980z7.H(), c1980z7.J());
            if (!strA.isEmpty()) {
                t6.D(sb2, 0, "filter_type", strA);
            }
            if (c1980z7.E()) {
                t6.E(sb2, 1, "event_count_filter", c1980z7.F());
            }
            if (c1980z7.C() > 0) {
                sb2.append("  filters {\n");
                Iterator<E> it4 = c1980z7.B().iterator();
                while (it4.hasNext()) {
                    t6Var.y(sb2, 2, (B7) it4.next());
                }
            }
            t6.z(1, sb2);
            sb2.append("}\n}\n");
            l11.b(sb2.toString(), "Filter definition");
        }
        boolean zY = c1980z7.y();
        L2 l12 = n10.f6998i;
        if (!zY || c1980z7.z() > 256) {
            C1178s3.m(n10);
            l12.c(N2.p(str2), String.valueOf(c1980z7.y() ? Integer.valueOf(c1980z7.z()) : null), "Invalid event filter ID. appId, id");
            return false;
        }
        boolean z13 = c1980z7.G() || c1980z7.H() || c1980z7.J();
        if (z10 && !z13) {
            C1178s3.m(n10);
            l11.c(Integer.valueOf(i10), c1980z7.y() ? Integer.valueOf(c1980z7.z()) : null, "Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID");
            return true;
        }
        String strE = f10.E();
        if (!c1980z7.E()) {
            hashSet = new HashSet();
            it = c1980z7.B().iterator();
            while (true) {
                if (it.hasNext()) {
                    aVar = new p080f0.a();
                    it2 = f10.B().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            it3 = c1980z7.B().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    bool = Boolean.TRUE;
                                    break;
                                }
                                b10 = (B7) it3.next();
                                if (b10.C() || !b10.D()) {
                                    z11 = z12;
                                } else {
                                    z11 = true;
                                }
                                strF = b10.F();
                                if (strF.isEmpty()) {
                                    C1178s3.m(n10);
                                    l12.b(f11.a(strE), "Event has empty param name. event");
                                } else {
                                    v10 = aVar.get(strF);
                                    if (v10 instanceof Long) {
                                        if (b10.A()) {
                                            boolF = AbstractC1054c.f(((Long) v10).longValue(), b10.B());
                                            if (boolF == null) {
                                                if (boolF.booleanValue() == z11) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                                z12 = false;
                                            }
                                        } else {
                                            C1178s3.m(n10);
                                            l12.c(f11.a(strE), f11.b(strF), "No number filter for long param. event, param");
                                        }
                                    } else if (v10 instanceof Double) {
                                        if (b10.A()) {
                                            double dDoubleValue = ((Double) v10).doubleValue();
                                            try {
                                                boolG2 = AbstractC1054c.g(new BigDecimal(dDoubleValue), b10.B(), Math.ulp(dDoubleValue));
                                            } catch (NumberFormatException unused) {
                                                boolG2 = null;
                                            }
                                            if (boolG2 == null) {
                                                if (boolG2.booleanValue() == z11) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                                z12 = false;
                                            }
                                        } else {
                                            C1178s3.m(n10);
                                            l12.c(f11.a(strE), f11.b(strF), "No number filter for double param. event, param");
                                        }
                                    } else if (v10 instanceof String) {
                                        if (b10.y()) {
                                            J7 j7Z = b10.z();
                                            C1178s3.m(n10);
                                            boolG = AbstractC1054c.e((String) v10, j7Z, n10);
                                        } else if (b10.A()) {
                                            str = (String) v10;
                                            if (t6.M(str)) {
                                                e7B = b10.B();
                                                if (t6.M(str)) {
                                                    try {
                                                        boolG = AbstractC1054c.g(new BigDecimal(str), e7B, 0.0d);
                                                    } catch (NumberFormatException unused2) {
                                                        boolG = null;
                                                    }
                                                } else {
                                                    boolG = null;
                                                }
                                            } else {
                                                C1178s3.m(n10);
                                                l12.c(f11.a(strE), f11.b(strF), "Invalid param value for number filter. event, param");
                                            }
                                        } else {
                                            C1178s3.m(n10);
                                            l12.c(f11.a(strE), f11.b(strF), "No filter for String param. event, param");
                                        }
                                        if (boolG == null) {
                                            if (boolG.booleanValue() == z11) {
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                            z12 = false;
                                        }
                                    } else {
                                        if (v10 == 0) {
                                            C1178s3.m(n10);
                                            l11.c(f11.a(strE), f11.b(strF), "Missing param for filter. event, param");
                                            bool = Boolean.FALSE;
                                            break;
                                        }
                                        C1178s3.m(n10);
                                        l12.c(f11.a(strE), f11.b(strF), "Unknown param type. event, param");
                                    }
                                }
                            }
                        } else {
                            j11 = (J8) it2.next();
                            if (!hashSet.contains(j11.z())) {
                                if (j11.C()) {
                                    String strZ = j11.z();
                                    if (j11.C()) {
                                        lValueOf = Long.valueOf(j11.D());
                                    } else {
                                        lValueOf = null;
                                    }
                                    aVar.put(strZ, lValueOf);
                                } else if (j11.G()) {
                                    String strZ2 = j11.z();
                                    if (j11.G()) {
                                        dValueOf = Double.valueOf(j11.H());
                                    } else {
                                        dValueOf = null;
                                    }
                                    aVar.put(strZ2, dValueOf);
                                } else if (j11.A()) {
                                    aVar.put(j11.z(), j11.B());
                                } else {
                                    C1178s3.m(n10);
                                    l12.c(f11.a(strE), f11.b(j11.z()), "Unknown value for param. event, param");
                                }
                            }
                        }
                    }
                } else {
                    b11 = (B7) it.next();
                    if (b11.F().isEmpty()) {
                        C1178s3.m(n10);
                        l12.b(f11.a(strE), "null or empty param name in filter. event");
                    } else {
                        hashSet.add(b11.F());
                    }
                }
                bool = null;
                break;
            }
        }
        Boolean boolF2 = AbstractC1054c.f(j12, c1980z7.F());
        if (boolF2 == null) {
            bool = null;
            break;
        }
        if (boolF2.booleanValue()) {
            hashSet = new HashSet();
            it = c1980z7.B().iterator();
            while (true) {
                if (it.hasNext()) {
                    aVar = new p080f0.a();
                    it2 = f10.B().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            it3 = c1980z7.B().iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    bool = Boolean.TRUE;
                                    break;
                                }
                                b10 = (B7) it3.next();
                                if (b10.C()) {
                                    z11 = z12;
                                } else {
                                    z11 = z12;
                                }
                                strF = b10.F();
                                if (strF.isEmpty()) {
                                    C1178s3.m(n10);
                                    l12.b(f11.a(strE), "Event has empty param name. event");
                                } else {
                                    v10 = aVar.get(strF);
                                    if (v10 instanceof Long) {
                                        if (b10.A()) {
                                            C1178s3.m(n10);
                                            l12.c(f11.a(strE), f11.b(strF), "No number filter for long param. event, param");
                                        } else {
                                            boolF = AbstractC1054c.f(((Long) v10).longValue(), b10.B());
                                            if (boolF == null) {
                                                if (boolF.booleanValue() == z11) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                                z12 = false;
                                            }
                                        }
                                    } else if (v10 instanceof Double) {
                                        if (b10.A()) {
                                            C1178s3.m(n10);
                                            l12.c(f11.a(strE), f11.b(strF), "No number filter for double param. event, param");
                                        } else {
                                            double dDoubleValue2 = ((Double) v10).doubleValue();
                                            boolG2 = AbstractC1054c.g(new BigDecimal(dDoubleValue2), b10.B(), Math.ulp(dDoubleValue2));
                                            if (boolG2 == null) {
                                                if (boolG2.booleanValue() == z11) {
                                                    bool = Boolean.FALSE;
                                                    break;
                                                }
                                                z12 = false;
                                            }
                                        }
                                    } else if (v10 instanceof String) {
                                        if (b10.y()) {
                                            J7 j7Z2 = b10.z();
                                            C1178s3.m(n10);
                                            boolG = AbstractC1054c.e((String) v10, j7Z2, n10);
                                        } else if (b10.A()) {
                                            str = (String) v10;
                                            if (t6.M(str)) {
                                                e7B = b10.B();
                                                if (t6.M(str)) {
                                                    boolG = null;
                                                } else {
                                                    boolG = AbstractC1054c.g(new BigDecimal(str), e7B, 0.0d);
                                                }
                                            } else {
                                                C1178s3.m(n10);
                                                l12.c(f11.a(strE), f11.b(strF), "Invalid param value for number filter. event, param");
                                            }
                                        } else {
                                            C1178s3.m(n10);
                                            l12.c(f11.a(strE), f11.b(strF), "No filter for String param. event, param");
                                        }
                                        if (boolG == null) {
                                            if (boolG.booleanValue() == z11) {
                                                bool = Boolean.FALSE;
                                                break;
                                            }
                                            z12 = false;
                                        }
                                    } else {
                                        if (v10 == 0) {
                                            C1178s3.m(n10);
                                            l11.c(f11.a(strE), f11.b(strF), "Missing param for filter. event, param");
                                            bool = Boolean.FALSE;
                                            break;
                                        }
                                        C1178s3.m(n10);
                                        l12.c(f11.a(strE), f11.b(strF), "Unknown param type. event, param");
                                    }
                                }
                            }
                        } else {
                            j11 = (J8) it2.next();
                            if (!hashSet.contains(j11.z())) {
                                if (j11.C()) {
                                    String strZ3 = j11.z();
                                    if (j11.C()) {
                                        lValueOf = Long.valueOf(j11.D());
                                    } else {
                                        lValueOf = null;
                                    }
                                    aVar.put(strZ3, lValueOf);
                                } else if (j11.G()) {
                                    String strZ4 = j11.z();
                                    if (j11.G()) {
                                        dValueOf = Double.valueOf(j11.H());
                                    } else {
                                        dValueOf = null;
                                    }
                                    aVar.put(strZ4, dValueOf);
                                } else if (j11.A()) {
                                    aVar.put(j11.z(), j11.B());
                                } else {
                                    C1178s3.m(n10);
                                    l12.c(f11.a(strE), f11.b(j11.z()), "Unknown value for param. event, param");
                                }
                            }
                        }
                    }
                } else {
                    b11 = (B7) it.next();
                    if (b11.F().isEmpty()) {
                        C1178s3.m(n10);
                        l12.b(f11.a(strE), "null or empty param name in filter. event");
                    } else {
                        hashSet.add(b11.F());
                    }
                }
                bool = null;
                break;
            }
        }
        bool = Boolean.FALSE;
        C1178s3.m(n10);
        l11.b(bool == null ? "null" : bool, "Event filter result");
        if (bool == null) {
            return false;
        }
        Boolean bool2 = Boolean.TRUE;
        this.f7236c = bool2;
        if (!bool.booleanValue()) {
            return true;
        }
        this.f7237d = bool2;
        if (!z13 || !f10.F()) {
            return true;
        }
        Long lValueOf2 = Long.valueOf(f10.G());
        if (c1980z7.H()) {
            if (zQ && c1980z7.E()) {
                lValueOf2 = l9;
            }
            this.f7239f = lValueOf2;
            return true;
        }
        if (zQ && c1980z7.E()) {
            lValueOf2 = l10;
        }
        this.f7238e = lValueOf2;
        return true;
    }
}
