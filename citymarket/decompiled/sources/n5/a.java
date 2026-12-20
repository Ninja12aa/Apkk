package n5;

import com.genexus.android.core.controls.u0;
import k3.g0;
import k3.w;

/* loaded from: classes.dex */
public class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f31544d = new a();

    /* renamed from: a, reason: collision with root package name */
    private boolean f31545a = false;

    /* renamed from: b, reason: collision with root package name */
    private boolean f31546b = false;

    /* renamed from: c, reason: collision with root package name */
    private w f31547c;

    public static a a(a aVar) {
        a aVar2 = new a();
        aVar2.f31545a = aVar.f31545a;
        aVar2.f31546b = aVar.f31546b;
        aVar2.f31547c = aVar.f31547c;
        return aVar2;
    }

    public static a b(w wVar) {
        a aVar = new a();
        aVar.f31547c = wVar;
        return aVar;
    }

    public boolean c() {
        return this.f31545a;
    }

    public boolean d() {
        return this.f31546b;
    }

    public boolean e() {
        w wVar = this.f31547c;
        if (wVar == null) {
            return false;
        }
        if (wVar.getType().equalsIgnoreCase("Action")) {
            return true;
        }
        w wVar2 = this.f31547c;
        return (wVar2 instanceof g0) && (wVar2.s1() instanceof k3.n) && ((k3.n) this.f31547c.s1()).Q1() != null;
    }

    public boolean f() {
        if (this.f31547c != null) {
            if (e()) {
                return true;
            }
            for (String str : u0.b()) {
                if (this.f31547c.i1(str) != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public a g(boolean z10) {
        this.f31545a = z10;
        return this;
    }

    public a h(boolean z10) {
        this.f31546b = z10;
        return this;
    }
}
