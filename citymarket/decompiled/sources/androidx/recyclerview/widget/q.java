package androidx.recyclerview.widget;

import androidx.recyclerview.widget.a;
import java.util.List;

/* loaded from: classes.dex */
class q {

    /* renamed from: a, reason: collision with root package name */
    final a f4422a;

    interface a {
        void a(a.b bVar);

        a.b b(int i10, int i11, int i12, Object obj);
    }

    q(a aVar) {
        this.f4422a = aVar;
    }

    private int a(List list) {
        boolean z10 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((a.b) list.get(size)).f4261a != 8) {
                z10 = true;
            } else if (z10) {
                return size;
            }
        }
        return -1;
    }

    private void c(List list, int i10, a.b bVar, int i11, a.b bVar2) {
        int i12 = bVar.f4264d;
        int i13 = bVar2.f4262b;
        int i14 = i12 < i13 ? -1 : 0;
        int i15 = bVar.f4262b;
        if (i15 < i13) {
            i14++;
        }
        if (i13 <= i15) {
            bVar.f4262b = i15 + bVar2.f4264d;
        }
        int i16 = bVar2.f4262b;
        if (i16 <= i12) {
            bVar.f4264d = i12 + bVar2.f4264d;
        }
        bVar2.f4262b = i16 + i14;
        list.set(i10, bVar2);
        list.set(i11, bVar);
    }

    private void d(List list, int i10, int i11) {
        a.b bVar = (a.b) list.get(i10);
        a.b bVar2 = (a.b) list.get(i11);
        int i12 = bVar2.f4261a;
        if (i12 == 1) {
            c(list, i10, bVar, i11, bVar2);
        } else if (i12 == 2) {
            e(list, i10, bVar, i11, bVar2);
        } else {
            if (i12 != 4) {
                return;
            }
            f(list, i10, bVar, i11, bVar2);
        }
    }

    void b(List list) {
        while (true) {
            int a10 = a(list);
            if (a10 == -1) {
                return;
            } else {
                d(list, a10, a10 + 1);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x009d, code lost:
    
        if (r0 > r14.f4262b) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009f, code lost:
    
        r12.f4264d = r0 - r14.f4264d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00cf, code lost:
    
        r10.set(r11, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d6, code lost:
    
        if (r12.f4262b == r12.f4264d) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d8, code lost:
    
        r10.set(r13, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00df, code lost:
    
        if (r6 == null) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e1, code lost:
    
        r10.add(r11, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e4, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00dc, code lost:
    
        r10.remove(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00cc, code lost:
    
        if (r0 >= r14.f4262b) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void e(List list, int i10, a.b bVar, int i11, a.b bVar2) {
        boolean z10;
        int i12;
        int i13 = bVar.f4262b;
        int i14 = bVar.f4264d;
        boolean z11 = false;
        int i15 = bVar2.f4262b;
        if (i13 < i14) {
            if (i15 == i13 && bVar2.f4264d == i14 - i13) {
                z10 = false;
                z11 = true;
            } else {
                z10 = false;
            }
        } else if (i15 == i14 + 1 && bVar2.f4264d == i13 - i14) {
            z10 = true;
            z11 = true;
        } else {
            z10 = true;
        }
        int i16 = bVar2.f4262b;
        if (i14 < i16) {
            bVar2.f4262b = i16 - 1;
        } else {
            int i17 = bVar2.f4264d;
            if (i14 < i16 + i17) {
                bVar2.f4264d = i17 - 1;
                bVar.f4261a = 2;
                bVar.f4264d = 1;
                if (bVar2.f4264d == 0) {
                    list.remove(i11);
                    this.f4422a.a(bVar2);
                    return;
                }
                return;
            }
        }
        int i18 = bVar.f4262b;
        int i19 = bVar2.f4262b;
        a.b bVar3 = null;
        if (i18 <= i19) {
            bVar2.f4262b = i19 + 1;
        } else {
            int i20 = bVar2.f4264d;
            if (i18 < i19 + i20) {
                bVar3 = this.f4422a.b(2, i18 + 1, (i19 + i20) - i18, null);
                bVar2.f4264d = bVar.f4262b - bVar2.f4262b;
            }
        }
        if (z11) {
            list.set(i10, bVar2);
            list.remove(i11);
            this.f4422a.a(bVar);
            return;
        }
        if (z10) {
            if (bVar3 != null) {
                int i21 = bVar.f4262b;
                if (i21 > bVar3.f4262b) {
                    bVar.f4262b = i21 - bVar3.f4264d;
                }
                int i22 = bVar.f4264d;
                if (i22 > bVar3.f4262b) {
                    bVar.f4264d = i22 - bVar3.f4264d;
                }
            }
            int i23 = bVar.f4262b;
            if (i23 > bVar2.f4262b) {
                bVar.f4262b = i23 - bVar2.f4264d;
            }
            i12 = bVar.f4264d;
        } else {
            if (bVar3 != null) {
                int i24 = bVar.f4262b;
                if (i24 >= bVar3.f4262b) {
                    bVar.f4262b = i24 - bVar3.f4264d;
                }
                int i25 = bVar.f4264d;
                if (i25 >= bVar3.f4262b) {
                    bVar.f4264d = i25 - bVar3.f4264d;
                }
            }
            int i26 = bVar.f4262b;
            if (i26 >= bVar2.f4262b) {
                bVar.f4262b = i26 - bVar2.f4264d;
            }
            i12 = bVar.f4264d;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void f(List list, int i10, a.b bVar, int i11, a.b bVar2) {
        a.b b10;
        int i12;
        int i13;
        int i14 = bVar.f4264d;
        int i15 = bVar2.f4262b;
        a.b bVar3 = null;
        if (i14 < i15) {
            bVar2.f4262b = i15 - 1;
        } else {
            int i16 = bVar2.f4264d;
            if (i14 < i15 + i16) {
                bVar2.f4264d = i16 - 1;
                b10 = this.f4422a.b(4, bVar.f4262b, 1, bVar2.f4263c);
                i12 = bVar.f4262b;
                i13 = bVar2.f4262b;
                if (i12 > i13) {
                    bVar2.f4262b = i13 + 1;
                } else {
                    int i17 = bVar2.f4264d;
                    if (i12 < i13 + i17) {
                        int i18 = (i13 + i17) - i12;
                        bVar3 = this.f4422a.b(4, i12 + 1, i18, bVar2.f4263c);
                        bVar2.f4264d -= i18;
                    }
                }
                list.set(i11, bVar);
                if (bVar2.f4264d <= 0) {
                    list.set(i10, bVar2);
                } else {
                    list.remove(i10);
                    this.f4422a.a(bVar2);
                }
                if (b10 != null) {
                    list.add(i10, b10);
                }
                if (bVar3 == null) {
                    list.add(i10, bVar3);
                    return;
                }
                return;
            }
        }
        b10 = null;
        i12 = bVar.f4262b;
        i13 = bVar2.f4262b;
        if (i12 > i13) {
        }
        list.set(i11, bVar);
        if (bVar2.f4264d <= 0) {
        }
        if (b10 != null) {
        }
        if (bVar3 == null) {
        }
    }
}
