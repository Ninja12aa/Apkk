package h3;

import com.google.firebase.analytics.FirebaseAnalytics;
import e3.b0;
import e3.o;
import java.util.ArrayList;
import java.util.List;
import u3.g0;

/* loaded from: classes.dex */
public class b extends o {

    /* renamed from: b, reason: collision with root package name */
    private d f28629b;

    /* renamed from: c, reason: collision with root package name */
    private final List f28630c;

    private b(b0 b0Var) {
        super(b0Var);
        this.f28630c = new ArrayList();
    }

    public static b b(b0 b0Var) {
        return new b(b0Var);
    }

    public a c(String str) {
        if (!g0.f34473r.i(str)) {
            return null;
        }
        for (a aVar : this.f28630c) {
            if (aVar.getName().equalsIgnoreCase(str)) {
                return aVar;
            }
        }
        return null;
    }

    public List d() {
        return this.f28630c;
    }

    public d e() {
        return this.f28629b;
    }

    public boolean f() {
        return this.f28630c.size() != 0;
    }

    @Override // e3.o
    public String getName() {
        return "Filter";
    }

    public b(b0 b0Var, t3.b bVar) {
        this(b0Var);
        t3.b c10 = bVar.c(FirebaseAnalytics.Event.SEARCH);
        if (c10 != null) {
            d dVar = new d(b0Var, c10);
            if (dVar.c().size() != 0) {
                this.f28629b = dVar;
            }
        }
        t3.b c11 = bVar.c("advanced");
        if (c11 != null) {
            t3.a e10 = c11.e("filterAttribute");
            for (int i10 = 0; i10 < e10.length(); i10++) {
                this.f28630c.add(new a(b0Var, e10.M(i10)));
            }
        }
    }
}
