package q1;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
abstract class n implements m {

    /* renamed from: a, reason: collision with root package name */
    final List f32862a;

    n(List list) {
        this.f32862a = list;
    }

    @Override // q1.m
    public List b() {
        return this.f32862a;
    }

    @Override // q1.m
    public boolean c() {
        if (this.f32862a.isEmpty()) {
            return true;
        }
        return this.f32862a.size() == 1 && ((x1.a) this.f32862a.get(0)).i();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!this.f32862a.isEmpty()) {
            sb2.append("values=");
            sb2.append(Arrays.toString(this.f32862a.toArray()));
        }
        return sb2.toString();
    }
}
