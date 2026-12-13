package W5;

import N1.g0;
import R2.C;
import V5.c;
import V5.e;
import V5.i;
import V5.k;
import V5.m;
import V5.n;
import V5.o;
import Z5.b;
import androidx.lifecycle.G;
import com.google.android.gms.common.api.f;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import l5.g;
import l6.AbstractC0981a;
import l6.C0982b;
import m6.C0994a;
import m6.d;
import o6.AbstractC1044a;

/* loaded from: classes.dex */
public final class a implements k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7295a;

    public /* synthetic */ a(int i9) {
        this.f7295a = i9;
    }

    public static int c(o oVar, o oVar2) {
        if (oVar == null || oVar2 == null) {
            return 0;
        }
        return (int) Math.abs(oVar.f7104a - oVar2.f7104a);
    }

    public static int d(o oVar, o oVar2) {
        return (oVar == null || oVar2 == null) ? f.API_PRIORITY_OTHER : (int) Math.abs(oVar.f7104a - oVar2.f7104a);
    }

    @Override // V5.k
    public final void a() {
        int i9 = this.f7295a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:263:0x06f7, code lost:
    
        r16 = r10;
        r10 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x0179, code lost:
    
        if (r10.f4580f != r12.f4580f) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x075a  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x077d  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x07a7  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x07b2  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x0779  */
    /* JADX WARN: Type inference failed for: r0v52 */
    /* JADX WARN: Type inference failed for: r0v53, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v54 */
    /* JADX WARN: Type inference failed for: r10v15, types: [l5.g] */
    /* JADX WARN: Type inference failed for: r10v32, types: [l5.g] */
    /* JADX WARN: Type inference failed for: r10v37, types: [l5.g] */
    /* JADX WARN: Type inference failed for: r10v56, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r10v63, types: [l5.g] */
    /* JADX WARN: Type inference failed for: r12v2, types: [l5.g] */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r13v3, types: [t3.o] */
    /* JADX WARN: Type inference failed for: r13v31, types: [l5.g] */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v36, types: [t3.o] */
    /* JADX WARN: Type inference failed for: r13v37 */
    /* JADX WARN: Type inference failed for: r13v47 */
    /* JADX WARN: Type inference failed for: r13v48 */
    /* JADX WARN: Type inference failed for: r15v17, types: [l5.g] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v10, types: [m6.d] */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v9, types: [m6.d] */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r20v12 */
    /* JADX WARN: Type inference failed for: r20v13 */
    /* JADX WARN: Type inference failed for: r20v14, types: [m6.d] */
    /* JADX WARN: Type inference failed for: r20v15 */
    /* JADX WARN: Type inference failed for: r3v48, types: [l5.g] */
    /* JADX WARN: Type inference failed for: r4v35, types: [l5.g] */
    /* JADX WARN: Type inference failed for: r4v54, types: [l5.g] */
    /* JADX WARN: Type inference failed for: r5v10, types: [l5.g[]] */
    /* JADX WARN: Type inference failed for: r6v20, types: [l5.g] */
    /* JADX WARN: Type inference failed for: r6v26, types: [l5.g] */
    /* JADX WARN: Type inference failed for: r6v57, types: [l5.g] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v58, types: [l5.g] */
    /* JADX WARN: Type inference failed for: r7v9, types: [l5.g] */
    @Override // V5.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final m b(C c3, EnumMap enumMap) {
        o[] oVarArr;
        i iVar;
        o[] oVarArr2;
        e eVar;
        o[] oVarArr3;
        ArrayList arrayList;
        String str;
        g0 g0Var;
        b bVar;
        m mVar;
        int i9;
        int i10;
        int i11;
        int i12;
        Iterator it;
        int i13;
        ?? r13;
        int i14;
        g gVar;
        int i15;
        g gVar2;
        int i16;
        int i17;
        int i18;
        g0[] g0VarArr;
        g0[] g0VarArr2;
        int i19;
        g[] gVarArr;
        int i20;
        ?? r132;
        g0 g0Var2;
        int i21;
        g dVar;
        int i22;
        g0 g0Var3;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        ?? r20;
        g0 A8;
        ?? oVar;
        g0 A9;
        m6.b bVar2;
        n nVar = n.f7095c;
        int i28 = 0;
        int i29 = 2;
        int i30 = 1;
        switch (this.f7295a) {
            case 0:
                D6.i iVar2 = null;
                Y5.a aVar = new Y5.a(c3.j());
                try {
                    A0.n a2 = aVar.a(false);
                    oVarArr = (o[]) a2.f67e;
                    try {
                        eVar = null;
                        iVar2 = new X5.a().a(a2);
                        oVarArr2 = oVarArr;
                        iVar = null;
                    } catch (e e9) {
                        e = e9;
                        eVar = e;
                        oVarArr2 = oVarArr;
                        iVar = null;
                        if (iVar2 == null) {
                        }
                        D6.i iVar3 = iVar2;
                        if (enumMap == null) {
                        }
                        V5.a aVar2 = V5.a.f7043a;
                        System.currentTimeMillis();
                        m mVar2 = new m((String) iVar3.f1555c, (byte[]) iVar3.f1556d, oVarArr3, aVar2, 0);
                        arrayList = (ArrayList) iVar3.f1557e;
                        if (arrayList != null) {
                        }
                        str = (String) iVar3.f1558f;
                        if (str != null) {
                        }
                        return mVar2;
                    } catch (i e10) {
                        e = e10;
                        o[] oVarArr4 = oVarArr;
                        iVar = e;
                        oVarArr2 = oVarArr4;
                        eVar = null;
                        if (iVar2 == null) {
                        }
                        D6.i iVar32 = iVar2;
                        if (enumMap == null) {
                        }
                        V5.a aVar22 = V5.a.f7043a;
                        System.currentTimeMillis();
                        m mVar22 = new m((String) iVar32.f1555c, (byte[]) iVar32.f1556d, oVarArr3, aVar22, 0);
                        arrayList = (ArrayList) iVar32.f1557e;
                        if (arrayList != null) {
                        }
                        str = (String) iVar32.f1558f;
                        if (str != null) {
                        }
                        return mVar22;
                    }
                } catch (e e11) {
                    e = e11;
                    oVarArr = null;
                } catch (i e12) {
                    e = e12;
                    oVarArr = null;
                }
                if (iVar2 == null) {
                    try {
                        A0.n a4 = aVar.a(true);
                        o[] oVarArr5 = (o[]) a4.f67e;
                        iVar2 = new X5.a().a(a4);
                        oVarArr3 = oVarArr5;
                    } catch (e | i e13) {
                        if (iVar != null) {
                            throw iVar;
                        }
                        if (eVar != null) {
                            throw eVar;
                        }
                        throw e13;
                    }
                } else {
                    oVarArr3 = oVarArr2;
                }
                D6.i iVar322 = iVar2;
                if (enumMap == null && enumMap.get(c.f7065v) != null) {
                    throw new ClassCastException();
                }
                V5.a aVar222 = V5.a.f7043a;
                System.currentTimeMillis();
                m mVar222 = new m((String) iVar322.f1555c, (byte[]) iVar322.f1556d, oVarArr3, aVar222, 0);
                arrayList = (ArrayList) iVar322.f1557e;
                if (arrayList != null) {
                    mVar222.b(n.f7094b, arrayList);
                }
                str = (String) iVar322.f1558f;
                if (str != null) {
                    mVar222.b(nVar, str);
                }
                return mVar222;
            default:
                ArrayList arrayList2 = new ArrayList();
                b j9 = c3.j();
                ArrayList a6 = AbstractC1044a.a(j9);
                if (a6.isEmpty()) {
                    int[] iArr = (int[]) j9.f8180d.clone();
                    int i31 = j9.f8177a;
                    b bVar3 = new b(i31, j9.f8178b, j9.f8179c, iArr);
                    Z5.a aVar3 = new Z5.a(i31);
                    Z5.a aVar4 = new Z5.a(i31);
                    int i32 = 0;
                    while (true) {
                        int i33 = bVar3.f8178b;
                        if (i32 < (i33 + 1) / 2) {
                            aVar3 = bVar3.d(aVar3, i32);
                            int i34 = (i33 - 1) - i32;
                            aVar4 = bVar3.d(aVar4, i34);
                            aVar3.i();
                            aVar4.i();
                            int[] iArr2 = aVar4.f8175a;
                            int i35 = bVar3.f8179c;
                            int[] iArr3 = bVar3.f8180d;
                            System.arraycopy(iArr2, 0, iArr3, i32 * i35, i35);
                            System.arraycopy(aVar3.f8175a, 0, iArr3, i34 * i35, i35);
                            i32++;
                        } else {
                            g0Var = null;
                            bVar = bVar3;
                            a6 = AbstractC1044a.a(bVar3);
                        }
                    }
                } else {
                    g0Var = null;
                    bVar = j9;
                }
                Iterator it2 = a6.iterator();
                while (it2.hasNext()) {
                    o[] oVarArr6 = (o[]) it2.next();
                    o oVar2 = oVarArr6[4];
                    o oVar3 = oVarArr6[5];
                    o oVar4 = oVarArr6[6];
                    o oVar5 = oVarArr6[7];
                    int i36 = i28;
                    int i37 = i30;
                    int min = Math.min(Math.min(d(oVarArr6[i28], oVar2), (d(oVarArr6[6], oVarArr6[i29]) * 17) / 18), Math.min(d(oVarArr6[i30], oVarArr6[5]), (d(oVarArr6[7], oVarArr6[3]) * 17) / 18));
                    int max = Math.max(Math.max(c(oVarArr6[i36], oVarArr6[4]), (c(oVarArr6[6], oVarArr6[i29]) * 17) / 18), Math.max(c(oVarArr6[i37], oVarArr6[5]), (c(oVarArr6[7], oVarArr6[3]) * 17) / 18));
                    G g2 = m6.f.f14270a;
                    b bVar4 = bVar;
                    m6.b bVar5 = new m6.b(bVar4, oVar2, oVar3, oVar4, oVar5);
                    g0 g0Var4 = g0Var;
                    g0 g0Var5 = g0Var4;
                    ?? r18 = g0Var5;
                    int i38 = i36;
                    g0 g0Var6 = g0Var5;
                    while (true) {
                        int i39 = bVar5.f14264i;
                        int i40 = bVar5.f14263h;
                        if (i38 < i29) {
                            if (oVar2 != null) {
                                i9 = min;
                                i10 = i40;
                                i11 = max;
                                i12 = i39;
                                r20 = m6.f.d(bVar4, bVar5, oVar2, true, i9, i11);
                            } else {
                                i9 = min;
                                i10 = i40;
                                i11 = max;
                                i12 = i39;
                                r20 = g0Var4;
                            }
                            o oVar6 = oVar2;
                            if (oVar4 != null) {
                                r18 = m6.f.d(bVar4, bVar5, oVar4, false, i9, i11);
                            }
                            if (r20 == 0 && r18 == null) {
                                it = it2;
                                i13 = i29;
                            } else if (r20 == 0 || (A8 = r20.A()) == null) {
                                i13 = i29;
                                if (r18 != null) {
                                    A8 = r18.A();
                                    if (A8 == null) {
                                        it = it2;
                                    } else {
                                        m6.b a9 = m6.f.a(r20);
                                        m6.b a10 = m6.f.a(r18);
                                        if (a9 == null) {
                                            it = it2;
                                            a9 = a10;
                                        } else if (a10 == null) {
                                            it = it2;
                                        } else {
                                            it = it2;
                                            a9 = new m6.b(a9.f14256a, a9.f14257b, a9.f14258c, a10.f14259d, a10.f14260e);
                                        }
                                        oVar = new t3.o(A8, a9);
                                        if (oVar != 0) {
                                            throw i.f7080c;
                                        }
                                        if (i38 == 0 && (bVar2 = (m6.b) oVar.f16301e) != null && (bVar2.f14263h < i10 || bVar2.f14264i > i12)) {
                                            i38++;
                                            bVar5 = bVar2;
                                            min = i9;
                                            max = i11;
                                            oVar2 = oVar6;
                                            g0Var4 = r20;
                                            i29 = i13;
                                            it2 = it;
                                            g0Var6 = oVar;
                                        }
                                    }
                                }
                                A8 = g0Var;
                                if (A8 == null) {
                                }
                            } else {
                                if (r18 != null && (A9 = r18.A()) != null) {
                                    i13 = i29;
                                    if (A8.f4576b != A9.f4576b) {
                                        if (A8.f4577c != A9.f4577c) {
                                            break;
                                        }
                                    }
                                } else {
                                    i13 = i29;
                                }
                                if (A8 == null) {
                                }
                            }
                            oVar = g0Var;
                            if (oVar != 0) {
                            }
                        } else {
                            i9 = min;
                            i10 = i40;
                            i11 = max;
                            i12 = i39;
                            it = it2;
                            i13 = i29;
                            r13 = g0Var6;
                        }
                    }
                    oVar.f16301e = bVar5;
                    g0Var4 = r20;
                    r13 = oVar;
                    int i41 = r13.f16298b + 1;
                    ?? r52 = (g[]) r13.f16300d;
                    r52[i36] = g0Var4;
                    r52[i41] = r18;
                    ?? r202 = g0Var4 != null ? i37 : i36;
                    int i42 = i37;
                    while (true) {
                        int i43 = r13.f16298b;
                        if (i42 <= i41) {
                            int i44 = r202 != 0 ? i42 : i41 - i42;
                            if (r52[i44] == 0) {
                                if (i44 == 0 || i44 == i41) {
                                    i21 = i10;
                                    dVar = new d(bVar5, i44 == 0 ? i37 : i36);
                                } else {
                                    dVar = new g(bVar5);
                                    i21 = i10;
                                }
                                r52[i44] = dVar;
                                int i45 = i9;
                                int i46 = i11;
                                int i47 = i21;
                                int i48 = -1;
                                while (i47 <= i12) {
                                    int i49 = r202 != 0 ? i37 : -1;
                                    int i50 = i41;
                                    int i51 = i44 - i49;
                                    int i52 = i12;
                                    if (i51 < 0 || i51 > i43 + 1) {
                                        i22 = i42;
                                        g0Var3 = g0Var;
                                    } else {
                                        ?? r42 = r52[i51];
                                        i22 = i42;
                                        g0Var3 = ((g0[]) r42.f14179c)[r42.n(i47)];
                                    }
                                    if (g0Var3 != null) {
                                        i23 = r202 != 0 ? g0Var3.f4577c : g0Var3.f4576b;
                                    } else {
                                        g0 h9 = r52[i44].h(i47);
                                        if (h9 != null) {
                                            i23 = r202 != 0 ? h9.f4576b : h9.f4577c;
                                        } else {
                                            if (i51 >= 0 && i51 <= i43 + 1) {
                                                h9 = r52[i51].h(i47);
                                            }
                                            if (h9 != null) {
                                                i23 = r202 != 0 ? h9.f4577c : h9.f4576b;
                                            } else {
                                                int i53 = i44;
                                                int i54 = i36;
                                                while (true) {
                                                    int i55 = i53 - i49;
                                                    if (i55 >= 0 && i55 <= i43 + 1) {
                                                        g0[] g0VarArr3 = (g0[]) r52[i55].f14179c;
                                                        int length = g0VarArr3.length;
                                                        int i56 = i54;
                                                        int i57 = i36;
                                                        while (i57 < length) {
                                                            int i58 = length;
                                                            g0 g0Var7 = g0VarArr3[i57];
                                                            if (g0Var7 != null) {
                                                                int i59 = g0Var7.f4576b;
                                                                int i60 = g0Var7.f4577c;
                                                                i23 = ((i60 - i59) * i49 * i56) + (r202 != 0 ? i60 : i59);
                                                            } else {
                                                                i57++;
                                                                length = i58;
                                                            }
                                                        }
                                                        i54 = i56 + 1;
                                                        i53 = i55;
                                                    }
                                                }
                                                i23 = r202 != 0 ? ((m6.b) r13.f16301e).f14261f : ((m6.b) r13.f16301e).f14262g;
                                            }
                                        }
                                    }
                                    if (i23 >= 0 && i23 <= bVar5.f14262g) {
                                        i27 = i23;
                                    } else if (i48 != -1) {
                                        i27 = i48;
                                    } else {
                                        i24 = i47;
                                        i25 = i45;
                                        i26 = i46;
                                        i45 = i25;
                                        i46 = i26;
                                        i47 = i24 + 1;
                                        i41 = i50;
                                        i12 = i52;
                                        i42 = i22;
                                    }
                                    int i61 = i47;
                                    g0 c9 = m6.f.c(bVar4, bVar5.f14261f, bVar5.f14262g, r202, i27, i61, i45, i46);
                                    i24 = i61;
                                    i25 = i45;
                                    i26 = i46;
                                    if (c9 != null) {
                                        ((g0[]) dVar.f14179c)[dVar.n(i24)] = c9;
                                        int i62 = c9.f4577c;
                                        int i63 = c9.f4576b;
                                        int min2 = Math.min(i25, i62 - i63);
                                        i46 = Math.max(i26, i62 - i63);
                                        i45 = min2;
                                        i48 = i27;
                                        i47 = i24 + 1;
                                        i41 = i50;
                                        i12 = i52;
                                        i42 = i22;
                                    }
                                    i45 = i25;
                                    i46 = i26;
                                    i47 = i24 + 1;
                                    i41 = i50;
                                    i12 = i52;
                                    i42 = i22;
                                }
                                i9 = i45;
                                i11 = i46;
                            } else {
                                i21 = i10;
                            }
                            i42++;
                            i10 = i21;
                            i41 = i41;
                            i12 = i12;
                        } else {
                            g0 g0Var8 = (g0) r13.f16299c;
                            int[] iArr4 = new int[i13];
                            iArr4[i37] = i43 + 2;
                            int i64 = g0Var8.f4580f;
                            iArr4[i36] = i64;
                            C0994a[][] c0994aArr = (C0994a[][]) Array.newInstance((Class<?>) C0994a.class, iArr4);
                            for (int i65 = i36; i65 < c0994aArr.length; i65++) {
                                int i66 = i36;
                                while (true) {
                                    C0994a[] c0994aArr2 = c0994aArr[i65];
                                    if (i66 < c0994aArr2.length) {
                                        c0994aArr2[i66] = new C0994a();
                                        i66++;
                                    }
                                }
                            }
                            r13.a(r52[i36]);
                            int i67 = i43 + 1;
                            r13.a(r52[i67]);
                            int i68 = 928;
                            while (true) {
                                ?? r12 = r52[i36];
                                if (r12 != 0 && (r132 = r52[i67]) != 0) {
                                    int i69 = i36;
                                    while (true) {
                                        g0[] g0VarArr4 = (g0[]) r12.f14179c;
                                        if (i69 < g0VarArr4.length) {
                                            g0 g0Var9 = g0VarArr4[i69];
                                            if (g0Var9 != null && (g0Var2 = ((g0[]) r132.f14179c)[i69]) != null && g0Var9.f4580f == g0Var2.f4580f) {
                                                int i70 = i37;
                                                while (i70 <= i43) {
                                                    g0 g0Var10 = ((g0[]) r52[i70].f14179c)[i69];
                                                    int i71 = i70;
                                                    if (g0Var10 != null) {
                                                        int i72 = g0VarArr4[i69].f4580f;
                                                        g0Var10.f4580f = i72;
                                                        if (!g0Var10.b(i72)) {
                                                            ((g0[]) r52[i71].f14179c)[i69] = g0Var;
                                                        }
                                                    }
                                                    i70 = i71 + 1;
                                                }
                                            }
                                            i69++;
                                        }
                                    }
                                }
                                ?? r72 = r52[i36];
                                if (r72 == 0) {
                                    i14 = i36;
                                } else {
                                    int i73 = i36;
                                    i14 = i73;
                                    g gVar3 = r72;
                                    while (true) {
                                        g0[] g0VarArr5 = (g0[]) gVar3.f14179c;
                                        if (i73 < g0VarArr5.length) {
                                            g0 g0Var11 = g0VarArr5[i73];
                                            if (g0Var11 != null) {
                                                int i74 = g0Var11.f4580f;
                                                int i75 = i36;
                                                int i76 = i37;
                                                gVar3 = gVar3;
                                                while (i76 < i67) {
                                                    gVar = gVar3;
                                                    if (i75 < 2) {
                                                        g0 g0Var12 = ((g0[]) r52[i76].f14179c)[i73];
                                                        int i77 = i73;
                                                        if (g0Var12 != null) {
                                                            if (!g0Var12.b(g0Var12.f4580f)) {
                                                                if (g0Var12.b(i74)) {
                                                                    g0Var12.f4580f = i74;
                                                                    i75 = i36;
                                                                } else {
                                                                    i75++;
                                                                }
                                                            }
                                                            if (!g0Var12.b(g0Var12.f4580f)) {
                                                                i14++;
                                                            }
                                                        }
                                                        i76++;
                                                        gVar3 = gVar;
                                                        i73 = i77;
                                                    }
                                                }
                                            }
                                            gVar = gVar3;
                                            i73++;
                                            gVar3 = gVar;
                                        }
                                    }
                                }
                                ?? r73 = r52[i67];
                                if (r73 == 0) {
                                    i15 = i36;
                                } else {
                                    int i78 = i36;
                                    i15 = i78;
                                    g gVar4 = r73;
                                    while (true) {
                                        g0[] g0VarArr6 = (g0[]) gVar4.f14179c;
                                        if (i78 < g0VarArr6.length) {
                                            g0 g0Var13 = g0VarArr6[i78];
                                            if (g0Var13 != null) {
                                                int i79 = g0Var13.f4580f;
                                                int i80 = i67;
                                                gVar2 = gVar4;
                                                int i81 = i36;
                                                while (true) {
                                                    i16 = i78;
                                                    if (i80 > 0 && i81 < 2) {
                                                        g0 g0Var14 = ((g0[]) r52[i80].f14179c)[i16];
                                                        int i82 = i81;
                                                        if (g0Var14 != null) {
                                                            if (!g0Var14.b(g0Var14.f4580f)) {
                                                                if (g0Var14.b(i79)) {
                                                                    g0Var14.f4580f = i79;
                                                                    i82 = i36;
                                                                } else {
                                                                    i82++;
                                                                }
                                                            }
                                                            if (!g0Var14.b(g0Var14.f4580f)) {
                                                                i15++;
                                                            }
                                                            i81 = i82;
                                                        }
                                                        i80--;
                                                        i78 = i16;
                                                    }
                                                }
                                            } else {
                                                gVar2 = gVar4;
                                                i16 = i78;
                                            }
                                            i78 = i16 + 1;
                                            gVar4 = gVar2;
                                        }
                                    }
                                }
                                int i83 = i14 + i15;
                                if (i83 == 0) {
                                    i83 = i36;
                                } else {
                                    int i84 = i37;
                                    while (i84 < i67) {
                                        g0[] g0VarArr7 = (g0[]) r52[i84].f14179c;
                                        int i85 = i36;
                                        while (i85 < g0VarArr7.length) {
                                            g0 g0Var15 = g0VarArr7[i85];
                                            if (g0Var15 == null || g0Var15.b(g0Var15.f4580f)) {
                                                i17 = i67;
                                                i18 = i84;
                                                g0VarArr = g0VarArr7;
                                            } else {
                                                g0 g0Var16 = g0VarArr7[i85];
                                                g0[] g0VarArr8 = (g0[]) r52[i84 - 1].f14179c;
                                                i17 = i67;
                                                ?? r62 = r52[i84 + 1];
                                                g0[] g0VarArr9 = r62 != 0 ? (g0[]) r62.f14179c : g0VarArr8;
                                                i18 = i84;
                                                g0[] g0VarArr10 = new g0[14];
                                                g0VarArr10[2] = g0VarArr8[i85];
                                                g0VarArr10[3] = g0VarArr9[i85];
                                                if (i85 > 0) {
                                                    int i86 = i85 - 1;
                                                    g0VarArr10[i36] = g0VarArr7[i86];
                                                    g0VarArr10[4] = g0VarArr8[i86];
                                                    g0VarArr10[5] = g0VarArr9[i86];
                                                }
                                                if (i85 > i37) {
                                                    int i87 = i85 - 2;
                                                    g0VarArr10[8] = g0VarArr7[i87];
                                                    g0VarArr10[10] = g0VarArr8[i87];
                                                    g0VarArr10[11] = g0VarArr9[i87];
                                                }
                                                if (i85 < g0VarArr7.length - 1) {
                                                    int i88 = i85 + 1;
                                                    g0VarArr10[1] = g0VarArr7[i88];
                                                    g0VarArr10[6] = g0VarArr8[i88];
                                                    g0VarArr10[7] = g0VarArr9[i88];
                                                }
                                                if (i85 < g0VarArr7.length - 2) {
                                                    int i89 = i85 + 2;
                                                    g0VarArr10[9] = g0VarArr7[i89];
                                                    g0VarArr10[12] = g0VarArr8[i89];
                                                    g0VarArr10[13] = g0VarArr9[i89];
                                                }
                                                int i90 = i36;
                                                while (true) {
                                                    if (i90 < 14) {
                                                        g0 g0Var17 = g0VarArr10[i90];
                                                        if (g0Var17 == null) {
                                                            g0VarArr2 = g0VarArr10;
                                                        } else {
                                                            g0VarArr2 = g0VarArr10;
                                                            if (g0Var17.b(g0Var17.f4580f)) {
                                                                g0VarArr = g0VarArr7;
                                                                if (g0Var17.f4578d == g0Var16.f4578d) {
                                                                    g0Var16.f4580f = g0Var17.f4580f;
                                                                }
                                                                i90++;
                                                                g0VarArr10 = g0VarArr2;
                                                                g0VarArr7 = g0VarArr;
                                                            }
                                                        }
                                                        g0VarArr = g0VarArr7;
                                                        i90++;
                                                        g0VarArr10 = g0VarArr2;
                                                        g0VarArr7 = g0VarArr;
                                                    } else {
                                                        g0VarArr = g0VarArr7;
                                                    }
                                                }
                                                i37 = 1;
                                            }
                                            i85++;
                                            i67 = i17;
                                            i84 = i18;
                                            g0VarArr7 = g0VarArr;
                                        }
                                        i84++;
                                        i37 = 1;
                                    }
                                }
                                int i91 = i67;
                                if (i83 > 0 && i83 < i68) {
                                    i68 = i83;
                                    i67 = i91;
                                    i37 = 1;
                                }
                            }
                            int length2 = r52.length;
                            int i92 = i36;
                            int i93 = i92;
                            g[] gVarArr2 = r52;
                            while (i92 < length2) {
                                g gVar5 = gVarArr2[i92];
                                if (gVar5 != null) {
                                    g0[] g0VarArr11 = (g0[]) gVar5.f14179c;
                                    int length3 = g0VarArr11.length;
                                    int i94 = i36;
                                    gVarArr2 = gVarArr2;
                                    while (i94 < length3) {
                                        g0 g0Var18 = g0VarArr11[i94];
                                        if (g0Var18 == null || (i20 = g0Var18.f4580f) < 0) {
                                            gVarArr = gVarArr2;
                                        } else {
                                            gVarArr = gVarArr2;
                                            if (i20 < c0994aArr.length) {
                                                c0994aArr[i20][i93].b(g0Var18.f4579e);
                                            }
                                        }
                                        i94++;
                                        gVarArr2 = gVarArr;
                                    }
                                }
                                i93++;
                                i92++;
                                gVarArr2 = gVarArr2;
                            }
                            C0994a c0994a = c0994aArr[i36][1];
                            int[] a11 = c0994a.a();
                            int i95 = i43 * i64;
                            int i96 = g0Var8.f4577c;
                            int i97 = i95 - (2 << i96);
                            if (a11.length == 0) {
                                if (i97 <= 0 || i97 > 928) {
                                    throw i.f7080c;
                                }
                                c0994a.b(i97);
                            } else if (a11[i36] != i97) {
                                c0994a.b(i97);
                            }
                            ArrayList arrayList3 = new ArrayList();
                            int[] iArr5 = new int[i95];
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = new ArrayList();
                            int i98 = i36;
                            while (i98 < i64) {
                                int i99 = i36;
                                while (i99 < i43) {
                                    int i100 = i99 + 1;
                                    int[] a12 = c0994aArr[i98][i100].a();
                                    int i101 = (i98 * i43) + i99;
                                    if (a12.length == 0) {
                                        arrayList3.add(Integer.valueOf(i101));
                                        i19 = i64;
                                    } else {
                                        i19 = i64;
                                        if (a12.length == 1) {
                                            iArr5[i101] = a12[i36];
                                        } else {
                                            arrayList5.add(Integer.valueOf(i101));
                                            arrayList4.add(a12);
                                        }
                                    }
                                    i99 = i100;
                                    i64 = i19;
                                }
                                i98++;
                                i64 = i64;
                            }
                            int size = arrayList4.size();
                            int[][] iArr6 = new int[size][];
                            for (int i102 = i36; i102 < size; i102++) {
                                iArr6[i102] = (int[]) arrayList4.get(i102);
                            }
                            int[] a13 = AbstractC0981a.a(arrayList3);
                            int[] a14 = AbstractC0981a.a(arrayList5);
                            int length4 = a14.length;
                            int[] iArr7 = new int[length4];
                            int i103 = 100;
                            while (true) {
                                int i104 = i103 - 1;
                                if (i103 <= 0) {
                                    throw V5.b.a();
                                }
                                for (int i105 = i36; i105 < length4; i105++) {
                                    iArr5[a14[i105]] = iArr6[i105][iArr7[i105]];
                                }
                                try {
                                    D6.i b9 = m6.f.b(iArr5, i96, a13);
                                    ?? r10 = g0Var;
                                    m mVar3 = new m((String) b9.f1555c, r10, oVarArr6, V5.a.f7053x);
                                    mVar3.b(nVar, (String) b9.f1558f);
                                    C0982b c0982b = (C0982b) b9.f1559t;
                                    if (c0982b != null) {
                                        mVar3.b(n.f7100u, c0982b);
                                    }
                                    arrayList2.add(mVar3);
                                    it2 = it;
                                    g0Var = r10;
                                    bVar = bVar4;
                                    i28 = i36;
                                    i29 = 2;
                                    i30 = 1;
                                } catch (V5.b unused) {
                                    g0 g0Var19 = g0Var;
                                    if (length4 == 0) {
                                        throw V5.b.a();
                                    }
                                    int i106 = i36;
                                    while (true) {
                                        if (i106 >= length4) {
                                            break;
                                        }
                                        int i107 = iArr7[i106];
                                        if (i107 < iArr6[i106].length - 1) {
                                            iArr7[i106] = i107 + 1;
                                            break;
                                        } else {
                                            iArr7[i106] = i36;
                                            if (i106 == length4 - 1) {
                                                throw V5.b.a();
                                            }
                                            i106++;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                int i108 = i28;
                m[] mVarArr = (m[]) arrayList2.toArray(new m[arrayList2.size()]);
                if (mVarArr == null || mVarArr.length == 0 || (mVar = mVarArr[i108]) == null) {
                    throw i.f7080c;
                }
                return mVar;
        }
    }

    private final void e() {
    }

    private final void f() {
    }
}
