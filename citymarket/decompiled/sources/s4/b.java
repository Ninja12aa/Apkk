package s4;

import android.content.Context;
import android.view.ViewParent;
import android.widget.LinearLayout;
import com.genexus.android.core.externalobjects.PropertiesTypeAPI;
import com.google.common.net.HttpHeaders;
import d4.n;
import g3.q;
import java.util.List;
import k3.d0;
import u3.g0;
import x2.h1;
import x2.j0;

/* loaded from: classes.dex */
public class b extends LinearLayout implements d3.d {

    /* renamed from: h, reason: collision with root package name */
    private static int f33699h = 95;

    /* renamed from: a, reason: collision with root package name */
    private final k3.k f33700a;

    /* renamed from: b, reason: collision with root package name */
    private int f33701b;

    /* renamed from: c, reason: collision with root package name */
    private n f33702c;

    /* renamed from: d, reason: collision with root package name */
    private a f33703d;

    /* renamed from: e, reason: collision with root package name */
    private d0 f33704e;

    /* renamed from: f, reason: collision with root package name */
    private int f33705f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f33706g;

    public b(Context context, k3.k kVar) {
        super(context);
        this.f33705f = 0;
        this.f33706g = false;
        setWillNotDraw(true);
        this.f33700a = kVar;
    }

    private com.genexus.android.layout.j a(ViewParent viewParent) {
        if (viewParent == null) {
            return null;
        }
        if (viewParent instanceof com.genexus.android.layout.j) {
            return (com.genexus.android.layout.j) viewParent;
        }
        if (viewParent instanceof b) {
            return null;
        }
        return a(viewParent.getParent());
    }

    @Override // d3.d
    public void B(String str, q.b bVar) {
        if (str.equalsIgnoreCase("Object")) {
            n nVar = this.f33702c;
            if (nVar != null) {
                nVar.l0(this, bVar.l());
                return;
            }
            g0.f34465j.b("Object in client start " + str + "  " + bVar);
            e3.a O = j0.O(new h1(getContext(), f3.b.Inherit), bVar.l());
            this.f33700a.N1(O.S0());
            this.f33700a.O1(O.c());
        }
    }

    public boolean b() {
        return a(getParent()) != null;
    }

    public boolean c() {
        if (getParent() == null) {
            return false;
        }
        com.genexus.android.layout.j a10 = a(getParent());
        if (a10 == null || a10.getParent() != null) {
            return (a10 == null || a10.getParent() == null || a10.getParent().getParent() != null) ? false : true;
        }
        return true;
    }

    public boolean e() {
        com.genexus.android.layout.j a10 = a(getParent());
        return a10 != null && a10.getHasScroll();
    }

    public d0 getComponentSize() {
        return this.f33704e;
    }

    public int getContentControlId() {
        if (this.f33701b == 0) {
            int i10 = f33699h;
            this.f33701b = i10;
            f33699h = i10 + 1;
        }
        return this.f33701b;
    }

    public k3.k getDefinition() {
        return this.f33700a;
    }

    public a getFragment() {
        return this.f33703d;
    }

    public boolean getHasTabParentVisible() {
        com.genexus.android.layout.j a10;
        if (getParent() == null || (a10 = a(getParent())) == null) {
            return false;
        }
        return a10.G();
    }

    public n getParentFragment() {
        return this.f33702c;
    }

    public boolean getPendingAttach() {
        return this.f33706g;
    }

    public int getStatus() {
        return this.f33705f;
    }

    @Override // d3.d
    public /* synthetic */ q.b r(String str) {
        return d3.c.b(this, str);
    }

    public void setActive(boolean z10) {
        a aVar = this.f33703d;
        if (aVar != null) {
            aVar.L(z10);
        }
        setStatus(z10 ? 2 : 0);
    }

    public void setComponentSize(d0 d0Var) {
        this.f33704e = d0Var;
    }

    public void setFragment(a aVar) {
        this.f33703d = aVar;
    }

    public void setParentFragment(n nVar) {
        this.f33702c = nVar;
    }

    public void setPendingAttach(boolean z10) {
        this.f33706g = z10;
    }

    public void setStatus(int i10) {
        this.f33705f = i10;
    }

    @Override // d3.d
    public q.b z(String str, List list) {
        n nVar;
        if (HttpHeaders.REFRESH.equalsIgnoreCase(str)) {
            androidx.lifecycle.h hVar = this.f33703d;
            if (!(hVar instanceof j)) {
                return null;
            }
            ((j) hVar).o(new d4.n(n.a.MANUAL, false));
            return null;
        }
        if (!PropertiesTypeAPI.METHOD_CLEAR.equalsIgnoreCase(str) || (nVar = this.f33702c) == null || this.f33703d == null) {
            return null;
        }
        nVar.k0(this);
        return null;
    }
}
