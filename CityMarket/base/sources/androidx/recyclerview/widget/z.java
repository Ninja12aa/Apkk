package androidx.recyclerview.widget;

/* JADX INFO: compiled from: ViewInfoStore.java */
/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p080f0.h<RecyclerView.A, a> f15910a = new p080f0.h<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p080f0.e<RecyclerView.A> f15911b = new p080f0.e<>();

    /* JADX INFO: compiled from: ViewInfoStore.java */
    public static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final D0.d f15912d = new D0.d(20);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.j.b f15914b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public RecyclerView.j.b f15915c;

        private a() {
        }

        public static a a() {
            a aVar = (a) f15912d.a();
            return aVar == null ? new a() : aVar;
        }
    }

    public final void a(RecyclerView.A a10, RecyclerView.j.b bVar) {
        p080f0.h<RecyclerView.A, a> hVar = this.f15910a;
        a aVarA = hVar.get(a10);
        if (aVarA == null) {
            aVarA = a.a();
            hVar.put(a10, aVarA);
        }
        aVarA.f15915c = bVar;
        aVarA.f15913a |= 8;
    }

    public final RecyclerView.j.b b(RecyclerView.A a10, int i10) {
        a aVarJ;
        RecyclerView.j.b bVar;
        p080f0.h<RecyclerView.A, a> hVar = this.f15910a;
        int iD = hVar.d(a10);
        if (iD >= 0 && (aVarJ = hVar.j(iD)) != null) {
            int i11 = aVarJ.f15913a;
            if ((i11 & i10) != 0) {
                int i12 = i11 & (~i10);
                aVarJ.f15913a = i12;
                if (i10 == 4) {
                    bVar = aVarJ.f15914b;
                } else {
                    if (i10 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    bVar = aVarJ.f15915c;
                }
                if ((i12 & 12) == 0) {
                    hVar.h(iD);
                    aVarJ.f15913a = 0;
                    aVarJ.f15914b = null;
                    aVarJ.f15915c = null;
                    a.f15912d.b(aVarJ);
                }
                return bVar;
            }
        }
        return null;
    }

    public final void c(RecyclerView.A a10) {
        a aVar = this.f15910a.get(a10);
        if (aVar == null) {
            return;
        }
        aVar.f15913a &= -2;
    }

    public final void d(RecyclerView.A a10) {
        p080f0.e<RecyclerView.A> eVar = this.f15911b;
        for (int iG = eVar.g() - 1; iG >= 0; iG--) {
            if (a10 == eVar.h(iG)) {
                Object[] objArr = eVar.f27203c;
                Object obj = objArr[iG];
                Object obj2 = p080f0.f.f27205a;
                if (obj == obj2) {
                    break;
                }
                objArr[iG] = obj2;
                eVar.f27201a = true;
                break;
            }
        }
        a aVarRemove = this.f15910a.remove(a10);
        if (aVarRemove != null) {
            aVarRemove.f15913a = 0;
            aVarRemove.f15914b = null;
            aVarRemove.f15915c = null;
            a.f15912d.b(aVarRemove);
        }
    }
}
