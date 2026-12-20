package q1;

import java.util.List;

/* loaded from: classes.dex */
public class e implements m {

    /* renamed from: a, reason: collision with root package name */
    private final List f32846a;

    public e(List list) {
        this.f32846a = list;
    }

    @Override // q1.m
    public n1.a a() {
        return ((x1.a) this.f32846a.get(0)).i() ? new n1.k(this.f32846a) : new n1.j(this.f32846a);
    }

    @Override // q1.m
    public List b() {
        return this.f32846a;
    }

    @Override // q1.m
    public boolean c() {
        return this.f32846a.size() == 1 && ((x1.a) this.f32846a.get(0)).i();
    }
}
