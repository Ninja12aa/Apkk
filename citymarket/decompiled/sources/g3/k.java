package g3;

import g3.q;

/* loaded from: classes.dex */
class k extends h {
    public k(t3.b bVar) {
        super(bVar);
    }

    @Override // g3.q
    public q.b J(c0 c0Var) {
        String b10 = u3.g0.f34463h.b(a());
        String[] strArr = {"\"", "'"};
        int i10 = 0;
        while (true) {
            if (i10 >= 2) {
                break;
            }
            String str = strArr[i10];
            if (b10.startsWith(str) && b10.endsWith(str)) {
                b10 = b10.substring(1, b10.length() - 1);
                break;
            }
            i10++;
        }
        return q.b.G(b10);
    }
}
