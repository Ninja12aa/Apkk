package androidx.recyclerview.widget;

import java.util.ArrayList;

/* JADX INFO: compiled from: AdapterHelper.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements m.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D0.d f15751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<b> f15752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<b> f15753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC0197a f15754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f15755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f15756f;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdapterHelper.java */
    public interface InterfaceC0197a {
    }

    /* JADX INFO: compiled from: AdapterHelper.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15758b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f15759c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f15760d;

        public b(int i10, int i11, int i12, Object obj) {
            this.f15757a = i10;
            this.f15758b = i11;
            this.f15760d = i12;
            this.f15759c = obj;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i10 = this.f15757a;
            if (i10 != bVar.f15757a) {
                return false;
            }
            if (i10 == 8 && Math.abs(this.f15760d - this.f15758b) == 1 && this.f15760d == bVar.f15758b && this.f15758b == bVar.f15760d) {
                return true;
            }
            if (this.f15760d != bVar.f15760d || this.f15758b != bVar.f15758b) {
                return false;
            }
            Object obj2 = this.f15759c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f15759c)) {
                    return false;
                }
            } else if (bVar.f15759c != null) {
                return false;
            }
            return true;
        }

        public final int hashCode() {
            return (((this.f15757a * 31) + this.f15758b) * 31) + this.f15760d;
        }

        public final String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append("[");
            int i10 = this.f15757a;
            if (i10 == 1) {
                str = "add";
            } else if (i10 == 2) {
                str = "rm";
            } else if (i10 != 4) {
                str = i10 != 8 ? "??" : "mv";
            } else {
                str = "up";
            }
            sb2.append(str);
            sb2.append(",s:");
            sb2.append(this.f15758b);
            sb2.append("c:");
            sb2.append(this.f15760d);
            sb2.append(",p:");
            sb2.append(this.f15759c);
            sb2.append("]");
            return sb2.toString();
        }
    }

    public a(InterfaceC0197a interfaceC0197a) {
        this(interfaceC0197a, false);
    }

    public a(InterfaceC0197a interfaceC0197a, boolean z10) {
        this.f15751a = new D0.d(30);
        this.f15752b = new ArrayList<>();
        this.f15753c = new ArrayList<>();
        this.f15754d = interfaceC0197a;
        this.f15755e = z10;
        this.f15756f = new m(this);
    }

    public final boolean a(int i10) {
        ArrayList<b> arrayList = this.f15753c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = arrayList.get(i11);
            int i12 = bVar.f15757a;
            if (i12 == 8) {
                if (e(bVar.f15760d, i11 + 1) == i10) {
                    return true;
                }
            } else if (i12 == 1) {
                int i13 = bVar.f15758b;
                int i14 = bVar.f15760d + i13;
                while (i13 < i14) {
                    if (e(i13, i11 + 1) == i10) {
                        return true;
                    }
                    i13++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public final void b() {
        ArrayList<b> arrayList = this.f15753c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((s) this.f15754d).a(arrayList.get(i10));
        }
        j(arrayList);
        ArrayList<b> arrayList2 = this.f15752b;
        int size2 = arrayList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            b bVar = arrayList2.get(i11);
            int i12 = bVar.f15757a;
            InterfaceC0197a interfaceC0197a = this.f15754d;
            if (i12 == 1) {
                s sVar = (s) interfaceC0197a;
                sVar.a(bVar);
                sVar.d(bVar.f15758b, bVar.f15760d);
            } else if (i12 == 2) {
                s sVar2 = (s) interfaceC0197a;
                sVar2.a(bVar);
                int i13 = bVar.f15758b;
                int i14 = bVar.f15760d;
                RecyclerView recyclerView = sVar2.f15892a;
                recyclerView.O(i13, i14, true);
                recyclerView.f15550h0 = true;
                recyclerView.f15544e0.f15679c += i14;
            } else if (i12 == 4) {
                s sVar3 = (s) interfaceC0197a;
                sVar3.a(bVar);
                sVar3.c(bVar.f15759c, bVar.f15758b, bVar.f15760d);
            } else if (i12 == 8) {
                s sVar4 = (s) interfaceC0197a;
                sVar4.a(bVar);
                sVar4.e(bVar.f15758b, bVar.f15760d);
            }
        }
        j(arrayList2);
    }

    public final void c(b bVar) {
        int i10;
        int i11 = bVar.f15757a;
        if (i11 == 1 || i11 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iK = k(bVar.f15758b, i11);
        int i12 = bVar.f15758b;
        int i13 = bVar.f15757a;
        if (i13 == 2) {
            i10 = 0;
        } else {
            if (i13 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i10 = 1;
        }
        int i14 = 1;
        for (int i15 = 1; i15 < bVar.f15760d; i15++) {
            int iK2 = k((i10 * i15) + bVar.f15758b, bVar.f15757a);
            int i16 = bVar.f15757a;
            if (i16 == 2 ? iK2 != iK : !(i16 == 4 && iK2 == iK + 1)) {
                b bVarG = g(i16, iK, i14, bVar.f15759c);
                d(bVarG, i12);
                i(bVarG);
                if (bVar.f15757a == 4) {
                    i12 += i14;
                }
                i14 = 1;
                iK = iK2;
            } else {
                i14++;
            }
        }
        Object obj = bVar.f15759c;
        i(bVar);
        if (i14 > 0) {
            b bVarG2 = g(bVar.f15757a, iK, i14, obj);
            d(bVarG2, i12);
            i(bVarG2);
        }
    }

    public final void d(b bVar, int i10) {
        s sVar = (s) this.f15754d;
        sVar.a(bVar);
        int i11 = bVar.f15757a;
        if (i11 != 2) {
            if (i11 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            sVar.c(bVar.f15759c, i10, bVar.f15760d);
            return;
        }
        int i12 = bVar.f15760d;
        RecyclerView recyclerView = sVar.f15892a;
        recyclerView.O(i10, i12, true);
        recyclerView.f15550h0 = true;
        recyclerView.f15544e0.f15679c += i12;
    }

    public final int e(int i10, int i11) {
        ArrayList<b> arrayList = this.f15753c;
        int size = arrayList.size();
        while (i11 < size) {
            b bVar = arrayList.get(i11);
            int i12 = bVar.f15757a;
            if (i12 == 8) {
                int i13 = bVar.f15758b;
                if (i13 == i10) {
                    i10 = bVar.f15760d;
                } else {
                    if (i13 < i10) {
                        i10--;
                    }
                    if (bVar.f15760d <= i10) {
                        i10++;
                    }
                }
            } else {
                int i14 = bVar.f15758b;
                if (i14 > i10) {
                    continue;
                } else if (i12 == 2) {
                    int i15 = bVar.f15760d;
                    if (i10 < i14 + i15) {
                        return -1;
                    }
                    i10 -= i15;
                } else if (i12 == 1) {
                    i10 += bVar.f15760d;
                }
            }
            i11++;
        }
        return i10;
    }

    public final boolean f() {
        return this.f15752b.size() > 0;
    }

    public final b g(int i10, int i11, int i12, Object obj) {
        b bVar = (b) this.f15751a.a();
        if (bVar == null) {
            return new b(i10, i11, i12, obj);
        }
        bVar.f15757a = i10;
        bVar.f15758b = i11;
        bVar.f15760d = i12;
        bVar.f15759c = obj;
        return bVar;
    }

    public final void h(b bVar) {
        this.f15753c.add(bVar);
        int i10 = bVar.f15757a;
        InterfaceC0197a interfaceC0197a = this.f15754d;
        if (i10 == 1) {
            ((s) interfaceC0197a).d(bVar.f15758b, bVar.f15760d);
            return;
        }
        if (i10 == 2) {
            int i11 = bVar.f15758b;
            int i12 = bVar.f15760d;
            RecyclerView recyclerView = ((s) interfaceC0197a).f15892a;
            recyclerView.O(i11, i12, false);
            recyclerView.f15550h0 = true;
            return;
        }
        if (i10 == 4) {
            ((s) interfaceC0197a).c(bVar.f15759c, bVar.f15758b, bVar.f15760d);
            return;
        }
        if (i10 == 8) {
            ((s) interfaceC0197a).e(bVar.f15758b, bVar.f15760d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    public final void i(b bVar) {
        if (this.f15755e) {
            return;
        }
        bVar.f15759c = null;
        this.f15751a.b(bVar);
    }

    public final void j(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            i((b) arrayList.get(i10));
        }
        arrayList.clear();
    }

    public final int k(int i10, int i11) {
        int i12;
        int i13;
        ArrayList<b> arrayList = this.f15753c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            b bVar = arrayList.get(size);
            int i14 = bVar.f15757a;
            if (i14 == 8) {
                int i15 = bVar.f15758b;
                int i16 = bVar.f15760d;
                if (i15 < i16) {
                    i13 = i15;
                    i12 = i16;
                } else {
                    i12 = i15;
                    i13 = i16;
                }
                if (i10 < i13 || i10 > i12) {
                    if (i10 < i15) {
                        if (i11 == 1) {
                            bVar.f15758b = i15 + 1;
                            bVar.f15760d = i16 + 1;
                        } else if (i11 == 2) {
                            bVar.f15758b = i15 - 1;
                            bVar.f15760d = i16 - 1;
                        }
                    }
                } else if (i13 == i15) {
                    if (i11 == 1) {
                        bVar.f15760d = i16 + 1;
                    } else if (i11 == 2) {
                        bVar.f15760d = i16 - 1;
                    }
                    i10++;
                } else {
                    if (i11 == 1) {
                        bVar.f15758b = i15 + 1;
                    } else if (i11 == 2) {
                        bVar.f15758b = i15 - 1;
                    }
                    i10--;
                }
            } else {
                int i17 = bVar.f15758b;
                if (i17 <= i10) {
                    if (i14 == 1) {
                        i10 -= bVar.f15760d;
                    } else if (i14 == 2) {
                        i10 += bVar.f15760d;
                    }
                } else if (i11 == 1) {
                    bVar.f15758b = i17 + 1;
                } else if (i11 == 2) {
                    bVar.f15758b = i17 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            b bVar2 = arrayList.get(size2);
            if (bVar2.f15757a == 8) {
                int i18 = bVar2.f15760d;
                if (i18 == bVar2.f15758b || i18 < 0) {
                    arrayList.remove(size2);
                    i(bVar2);
                }
            } else if (bVar2.f15760d <= 0) {
                arrayList.remove(size2);
                i(bVar2);
            }
        }
        return i10;
    }
}
