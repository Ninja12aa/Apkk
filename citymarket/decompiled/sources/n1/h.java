package n1;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private final List f31487a;

    /* renamed from: b, reason: collision with root package name */
    private final List f31488b;

    /* renamed from: c, reason: collision with root package name */
    private final List f31489c;

    public h(List list) {
        this.f31489c = list;
        this.f31487a = new ArrayList(list.size());
        this.f31488b = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f31487a.add(((r1.h) list.get(i10)).b().a());
            this.f31488b.add(((r1.h) list.get(i10)).c().a());
        }
    }

    public List a() {
        return this.f31487a;
    }

    public List b() {
        return this.f31489c;
    }

    public List c() {
        return this.f31488b;
    }
}
