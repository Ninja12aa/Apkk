package be;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
class f3 {

    /* renamed from: a, reason: collision with root package name */
    private final b f5435a = new b();

    /* renamed from: b, reason: collision with root package name */
    private final Constructor f5436b;

    private static class a extends ArrayList {
        public a() {
        }

        public a(a aVar) {
            super(aVar);
        }
    }

    private static class b extends ArrayList {
        /* JADX INFO: Access modifiers changed from: private */
        public int s() {
            if (x() > 0) {
                return get(0).size();
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int x() {
            return size();
        }

        public f2 o(int i10, int i11) {
            return (f2) get(i10).get(i11);
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public a get(int i10) {
            for (int size = size(); size <= i10; size++) {
                add(new a());
            }
            return (a) super.get(i10);
        }

        public void t(f2 f2Var, int i10) {
            a aVar = get(i10);
            if (aVar != null) {
                aVar.add(f2Var);
            }
        }
    }

    public f3(Constructor constructor) {
        this.f5436b = constructor;
    }

    private List b(b bVar) {
        if (this.f5435a.isEmpty()) {
            return e();
        }
        c(bVar, 0);
        return f(bVar);
    }

    private void c(b bVar, int i10) {
        d(bVar, new a(), i10);
    }

    private void d(b bVar, a aVar, int i10) {
        a aVar2 = this.f5435a.get(i10);
        int size = aVar2.size();
        if (this.f5435a.x() - 1 <= i10) {
            i(bVar, aVar, i10);
            return;
        }
        for (int i11 = 0; i11 < size; i11++) {
            a aVar3 = new a(aVar);
            if (aVar != null) {
                aVar3.add((f2) aVar2.get(i11));
                d(bVar, aVar3, i10 + 1);
            }
        }
    }

    private List e() {
        ArrayList arrayList = new ArrayList();
        e3 e3Var = new e3(this.f5436b);
        if (h()) {
            arrayList.add(e3Var);
        }
        return arrayList;
    }

    private List f(b bVar) {
        ArrayList arrayList = new ArrayList();
        int s10 = bVar.s();
        int x10 = bVar.x();
        for (int i10 = 0; i10 < s10; i10++) {
            e3 e3Var = new e3(this.f5436b);
            for (int i11 = 0; i11 < x10; i11++) {
                f2 o10 = bVar.o(i11, i10);
                String path = o10.getPath();
                if (e3Var.contains(o10.getKey())) {
                    throw new r("Parameter '%s' is a duplicate in %s", path, this.f5436b);
                }
                e3Var.l(o10);
            }
            arrayList.add(e3Var);
        }
        return arrayList;
    }

    private void i(b bVar, a aVar, int i10) {
        a aVar2 = this.f5435a.get(i10);
        int size = aVar.size();
        int size2 = aVar2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            for (int i12 = 0; i12 < size; i12++) {
                bVar.get(i12).add((f2) aVar.get(i12));
            }
            bVar.get(i10).add((f2) aVar2.get(i11));
        }
    }

    public List a() {
        return b(new b());
    }

    public void g(f2 f2Var, int i10) {
        this.f5435a.t(f2Var, i10);
    }

    public boolean h() {
        return this.f5436b.getParameterTypes().length == this.f5435a.x();
    }
}
