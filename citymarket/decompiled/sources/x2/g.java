package x2;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class g {

    /* renamed from: b, reason: collision with root package name */
    public static final g f35929b = new g();

    /* renamed from: a, reason: collision with root package name */
    private final List f35930a;

    private g() {
        this.f35930a = new ArrayList();
    }

    public List a() {
        return this.f35930a;
    }

    public r3.b b() {
        if (this.f35930a.isEmpty()) {
            return null;
        }
        return (r3.b) this.f35930a.get(0);
    }

    public g(List list) {
        this();
        this.f35930a.addAll(list);
    }

    public g(r3.b bVar) {
        this();
        this.f35930a.add(bVar);
    }
}
