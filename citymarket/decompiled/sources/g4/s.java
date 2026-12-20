package g4;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f28148a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private r f28149b;

    protected void a(r rVar) {
        this.f28148a.add(rVar);
    }

    public r b(int i10) {
        if (i10 < 0 || i10 >= this.f28148a.size()) {
            return null;
        }
        return (r) this.f28148a.get(i10);
    }

    public String c(String str) {
        int f10 = f(str);
        if (f10 != -1) {
            return b(f10).f28147b;
        }
        r rVar = this.f28149b;
        return rVar != null ? rVar.f28147b : "";
    }

    public r d() {
        return this.f28149b;
    }

    public List e() {
        return new ArrayList(this.f28148a);
    }

    public int f(String str) {
        for (int i10 = 0; i10 < this.f28148a.size(); i10++) {
            if (((r) this.f28148a.get(i10)).f28146a.equalsIgnoreCase(str)) {
                return i10;
            }
        }
        return -1;
    }

    protected void g(r rVar) {
        this.f28149b = rVar;
        this.f28148a.add(0, rVar);
    }

    public int h() {
        return this.f28148a.size();
    }
}
