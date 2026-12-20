package x2;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import com.genexus.android.core.activities.GenexusActivity;
import com.genexus.android.core.controls.n1;
import com.genexus.android.core.controls.o1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class h1 extends ContextWrapper {

    /* renamed from: a, reason: collision with root package name */
    private final Activity f35938a;

    /* renamed from: b, reason: collision with root package name */
    private WeakReference f35939b;

    /* renamed from: c, reason: collision with root package name */
    private WeakReference f35940c;

    /* renamed from: d, reason: collision with root package name */
    private h1 f35941d;

    /* renamed from: e, reason: collision with root package name */
    private f3.b f35942e;

    /* renamed from: f, reason: collision with root package name */
    private d5.b f35943f;

    /* renamed from: g, reason: collision with root package name */
    private x3.l f35944g;

    public h1(Activity activity, s4.j jVar, View view, f3.b bVar) {
        super(activity);
        this.f35938a = activity;
        this.f35939b = new WeakReference(jVar);
        q(view);
        this.f35942e = bVar;
        this.f35944g = new x3.l();
    }

    public static h1 a(Activity activity, f3.b bVar) {
        return new h1(activity, null, null, bVar);
    }

    private View k() {
        WeakReference weakReference = this.f35940c;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    private x3.l m() {
        return this.f35944g;
    }

    public List b() {
        View k10 = k();
        return k10 != null ? i2.y.d(d4.j.class, k10) : new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public com.genexus.android.core.controls.b1 c(String str) {
        e5.i s10;
        e3.f m10;
        com.genexus.android.core.controls.b1 m11;
        if ("Form".equalsIgnoreCase(str)) {
            return new com.genexus.android.core.controls.i(e(), i());
        }
        if ("ApplicationBar".equalsIgnoreCase(str)) {
            return new com.genexus.android.core.controls.a(e());
        }
        if ("Menu".equalsIgnoreCase(str) && (e() instanceof e5.g) && (((e5.g) e()).s() instanceof i5.d)) {
            return new n1(e());
        }
        if ((e() instanceof com.genexus.android.core.activities.z) && (m11 = ((com.genexus.android.core.activities.z) e()).n().m(i(), str)) != null) {
            return m11;
        }
        View k10 = k();
        if (k10 != null) {
            View a10 = i2.y.a(k10, str);
            if (a10 instanceof com.genexus.android.core.controls.b1) {
                return (com.genexus.android.core.controls.b1) a10;
            }
            if (a10 != 0) {
                return new com.genexus.android.core.controls.m(a10);
            }
        }
        if (!(e() instanceof GenexusActivity) || (s10 = ((GenexusActivity) e()).s()) == null || (m10 = s10.m(str)) == null) {
            return null;
        }
        return new o1(e(), s10, m10);
    }

    public List d(String str) {
        ArrayList arrayList = new ArrayList();
        View k10 = k();
        if (u3.g0.f34473r.i(str) && k10 != null) {
            String c10 = e3.i.c(str);
            for (com.genexus.android.core.controls.c1 c1Var : i2.y.d(com.genexus.android.core.controls.d.class, k10)) {
                String gxTag = c1Var.getGxTag();
                if (u3.g0.f34473r.i(gxTag) && (gxTag.equalsIgnoreCase(c10) || (gxTag.startsWith(c10) && gxTag.substring(c10.length()).startsWith(".")))) {
                    arrayList.add(c1Var);
                }
            }
        }
        return arrayList;
    }

    public Activity e() {
        return this.f35938a;
    }

    public com.genexus.android.core.activities.b f() {
        if (i() == null || i().n() == null) {
            return null;
        }
        return i().n().getParent();
    }

    public d5.b g() {
        return this.f35943f;
    }

    public f3.b h() {
        return this.f35942e;
    }

    public s4.j i() {
        WeakReference weakReference = this.f35939b;
        if (weakReference != null) {
            return (s4.j) weakReference.get();
        }
        return null;
    }

    public h1 j() {
        return this.f35941d;
    }

    public Object l(String str) {
        return this.f35944g.get(str);
    }

    public List n(Class cls) {
        View k10 = k();
        return k10 != null ? i2.y.d(cls, k10) : new ArrayList();
    }

    public void o(d5.b bVar) {
        this.f35943f = bVar;
    }

    protected void p(h1 h1Var) {
        this.f35941d = h1Var;
        if (i() == null) {
            this.f35939b = new WeakReference(h1Var.i());
        }
    }

    protected void q(View view) {
        this.f35940c = new WeakReference(view);
    }

    public void r(String str, Object obj) {
        this.f35944g.put(str, obj);
    }

    public h1(Context context, f3.b bVar) {
        super(context);
        this.f35938a = null;
        this.f35939b = null;
        this.f35942e = bVar;
        this.f35944g = new x3.l();
    }

    public h1(h1 h1Var, f3.b bVar) {
        super(h1Var.e());
        this.f35938a = h1Var.e();
        this.f35939b = new WeakReference(h1Var.i());
        this.f35940c = new WeakReference(h1Var.k());
        this.f35941d = h1Var.j();
        this.f35942e = bVar;
        this.f35943f = h1Var.g();
        this.f35944g = h1Var.m();
    }
}
