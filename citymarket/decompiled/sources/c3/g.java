package c3;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private f f5758a;

    /* renamed from: b, reason: collision with root package name */
    private int f5759b;

    public g(int i10, e eVar) {
        this(i10, Collections.singletonList(eVar));
    }

    public static g a(String str) {
        return new g(Collections.singletonList(new e(d.ERROR, str)));
    }

    public static g g() {
        return new g(null);
    }

    public String b() {
        return this.f5758a.l();
    }

    public List c() {
        return Collections.unmodifiableList(this.f5758a);
    }

    public int d() {
        return this.f5759b;
    }

    public String e() {
        return this.f5758a.o();
    }

    public boolean f() {
        return !this.f5758a.q();
    }

    public g(int i10, List list) {
        this.f5759b = i10;
        f fVar = new f();
        this.f5758a = fVar;
        if (list != null) {
            fVar.addAll(list);
        }
    }

    public g(List list) {
        this(0, list);
    }
}
