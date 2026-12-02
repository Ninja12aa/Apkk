package O2;

import f1.C0934b;
import f1.C0938f;
import f1.C0939g;
import java.util.ArrayList;
import java.util.HashMap;
import m4.C1402a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class K6 {
    public static C0934b a(K4.b bVar) {
        long j = 0;
        long j6 = 0;
        String str = "";
        String str2 = str;
        String str3 = str2;
        while (true) {
            int i6 = bVar.i();
            if (i6 != 0) {
                int i7 = i6 >>> 3;
                int i8 = i6 & 7;
                switch (i7) {
                    case 1:
                        K4.b.b(i7, 0, i8);
                        j = bVar.j();
                        break;
                    case 2:
                        K4.b.b(i7, 0, i8);
                        j6 = bVar.j();
                        break;
                    case 3:
                        K4.b.b(i7, 0, i8);
                        bVar.j();
                        break;
                    case 4:
                        K4.b.b(i7, 2, i8);
                        str = bVar.h();
                        break;
                    case 5:
                        K4.b.b(i7, 0, i8);
                        bVar.j();
                        break;
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        K4.b.b(i7, 2, i8);
                        str2 = bVar.h();
                        break;
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        K4.b.b(i7, 0, i8);
                        bVar.j();
                        break;
                    case 8:
                        K4.b.b(i7, 2, i8);
                        str3 = bVar.h();
                        break;
                    default:
                        bVar.m(i8);
                        break;
                }
            } else {
                return new C0934b(j, j6, str, str2, str3);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [m4.a, java.lang.Object] */
    public static C1402a b(K4.b bVar) {
        while (true) {
            int i6 = bVar.i();
            if (i6 != 0) {
                int i7 = i6 >>> 3;
                int i8 = i6 & 7;
                if (i7 != 1) {
                    if (i7 != 2) {
                        if (i7 != 3) {
                            if (i7 != 4) {
                                if (i7 != 6) {
                                    bVar.m(i8);
                                } else {
                                    K4.b.b(i7, 2, i8);
                                    K4.b g6 = bVar.g();
                                    while (true) {
                                        int i9 = g6.i();
                                        if (i9 != 0) {
                                            int i10 = i9 >>> 3;
                                            int i11 = i9 & 7;
                                            if (i10 != 1) {
                                                g6.m(i11);
                                            } else {
                                                K4.b.b(i10, 2, i11);
                                                g6.f();
                                            }
                                        }
                                    }
                                }
                            } else {
                                K4.b.b(i7, 2, i8);
                                bVar.f();
                            }
                        } else {
                            K4.b.b(i7, 0, i8);
                            bVar.j();
                        }
                    } else {
                        K4.b.b(i7, 2, i8);
                        bVar.h();
                    }
                } else {
                    K4.b.b(i7, 2, i8);
                    bVar.h();
                }
            } else {
                return new Object();
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x004b. Please report as an issue. */
    public static void c(K4.b bVar, HashMap hashMap) {
        int i6;
        int i7;
        K4.b bVar2;
        int i8 = 0;
        C0939g c0939g = null;
        int i9 = 0;
        while (true) {
            int i10 = bVar.i();
            if (i10 != 0) {
                int i11 = i10 >>> 3;
                int i12 = i10 & 7;
                int i13 = 1;
                if (i11 != 1) {
                    if (i11 != 2) {
                        bVar.m(i12);
                        i6 = i8;
                    } else {
                        K4.b.b(i11, 2, i12);
                        K4.b g6 = bVar.g();
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        int i14 = i8;
                        String str = "";
                        while (true) {
                            int i15 = g6.i();
                            if (i15 != 0) {
                                int i16 = i15 >>> 3;
                                int i17 = i15 & 7;
                                switch (i16) {
                                    case 1:
                                        i7 = i8;
                                        bVar2 = g6;
                                        K4.b.b(i16, i7, i17);
                                        i14 = (int) bVar2.j();
                                        break;
                                    case 2:
                                        bVar2 = g6;
                                        K4.b.b(i16, 2, i17);
                                        str = bVar2.h();
                                        i7 = 0;
                                        break;
                                    case 3:
                                        K4.b.b(i16, 2, i17);
                                        K4.b g7 = g6.g();
                                        String str2 = "";
                                        long j = 0;
                                        while (true) {
                                            int i18 = g7.i();
                                            if (i18 != 0) {
                                                int i19 = i18 >>> 3;
                                                K4.b bVar3 = g6;
                                                int i20 = i18 & 7;
                                                if (i19 != i13) {
                                                    if (i19 != 2) {
                                                        g7.m(i20);
                                                    } else {
                                                        K4.b.b(i19, 0, i20);
                                                        j = g7.j();
                                                    }
                                                } else {
                                                    K4.b.b(i19, 2, i20);
                                                    str2 = g7.h();
                                                }
                                                g6 = bVar3;
                                                i13 = 1;
                                            } else {
                                                bVar2 = g6;
                                                arrayList.add(new C0938f(str2, j));
                                                i7 = 0;
                                                break;
                                            }
                                        }
                                    case 4:
                                        K4.b.b(i16, 2, i17);
                                        arrayList4.add(a(g6.g()));
                                        bVar2 = g6;
                                        i7 = 0;
                                        break;
                                    case 5:
                                        K4.b.b(i16, 2, i17);
                                        arrayList5.add(b(g6.g()));
                                        bVar2 = g6;
                                        i7 = 0;
                                        break;
                                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                        K4.b.b(i16, i8, i17);
                                        g6.j();
                                        i7 = i8;
                                        bVar2 = g6;
                                        break;
                                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                        K4.b.b(i16, 2, i17);
                                        arrayList2.add(g6.h());
                                        bVar2 = g6;
                                        i7 = 0;
                                        break;
                                    case 8:
                                        K4.b.b(i16, i8, i17);
                                        g6.j();
                                        i7 = i8;
                                        bVar2 = g6;
                                        break;
                                    case 9:
                                        K4.b.b(i16, 2, i17);
                                        arrayList3.add(g6.h());
                                        bVar2 = g6;
                                        i7 = 0;
                                        break;
                                    default:
                                        g6.m(i17);
                                        bVar2 = g6;
                                        i7 = 0;
                                        break;
                                }
                                i8 = i7;
                                g6 = bVar2;
                                i13 = 1;
                            } else {
                                i6 = i8;
                                c0939g = new C0939g(i14, str, arrayList, arrayList2, arrayList3, arrayList4, arrayList5);
                            }
                        }
                    }
                } else {
                    i6 = i8;
                    K4.b.b(i11, i6, i12);
                    i9 = (int) bVar.j();
                }
                i8 = i6;
            } else {
                if (c0939g != null) {
                    hashMap.put(Integer.valueOf(i9), c0939g);
                    return;
                }
                return;
            }
        }
    }
}
