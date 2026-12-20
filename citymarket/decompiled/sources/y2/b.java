package y2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import com.genexus.android.core.activities.k;
import com.genexus.android.core.controls.GxImageViewStatic;
import com.genexus.android.core.controls.GxLinearLayout;
import com.genexus.android.core.controls.GxTextView;
import com.genexus.android.layout.m;
import e3.f;
import e3.g;
import i2.s;
import i2.t;
import i2.u;
import p3.j;
import u3.g0;
import x2.h1;

/* loaded from: classes.dex */
public class b extends BaseAdapter implements AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    private g f36221a;

    /* renamed from: b, reason: collision with root package name */
    private final h1 f36222b;

    /* renamed from: c, reason: collision with root package name */
    private final LayoutInflater f36223c;

    /* renamed from: d, reason: collision with root package name */
    private final r3.b f36224d;

    /* renamed from: y2.b$b, reason: collision with other inner class name */
    private static class C0323b {

        /* renamed from: a, reason: collision with root package name */
        GxTextView f36225a;

        /* renamed from: b, reason: collision with root package name */
        GxImageViewStatic f36226b;

        private C0323b() {
        }
    }

    public b(h1 h1Var, r3.b bVar) {
        this.f36222b = h1Var;
        this.f36224d = bVar;
        this.f36223c = LayoutInflater.from(h1Var);
    }

    public static void a(h1 h1Var, f fVar, r3.b bVar) {
        if (fVar != null) {
            e3.a O0 = fVar.O0();
            x2.g gVar = new x2.g(bVar);
            if (!x2.d.N(O0, h1Var, gVar)) {
                g0.f34479x.j(h1Var, O0);
                new x2.d(x2.e.a(h1Var, O0, gVar, O0.W0())).C();
                return;
            }
            g0.f34465j.d("runDashboardItem Action Not execute event " + O0.getName() + " because it is already running.");
        }
    }

    public void b(g gVar) {
        this.f36221a = gVar;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        g gVar = this.f36221a;
        if (gVar == null) {
            return 0;
        }
        return gVar.A().size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        return this.f36221a.y(i10);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        C0323b c0323b;
        LayoutInflater layoutInflater;
        int i11;
        if (view == null) {
            if (this.f36221a.k().equalsIgnoreCase("List")) {
                layoutInflater = this.f36223c;
                i11 = u.f29133c;
            } else {
                layoutInflater = this.f36223c;
                i11 = u.f29132b;
            }
            view = layoutInflater.inflate(i11, viewGroup, false);
            c0323b = new C0323b();
            c0323b.f36225a = (GxTextView) view.findViewById(t.f29094g);
            c0323b.f36226b = (GxImageViewStatic) view.findViewById(t.f29088d);
            view.setTag(c0323b);
        } else {
            c0323b = (C0323b) view.getTag();
        }
        f fVar = (f) this.f36221a.A().get(i10);
        c0323b.f36225a.setText(fVar.T0());
        GxLinearLayout gxLinearLayout = (GxLinearLayout) view;
        gxLinearLayout.setId(t.f29126w);
        String S0 = fVar.S0();
        if (g0.f34473r.i(S0)) {
            m.a(gxLinearLayout, fVar.S0());
            n5.t.N(c0323b.f36225a, g0.f34475t.i(fVar.S0()));
            j i12 = g0.f34475t.i(S0);
            if (i12 != null) {
                String k22 = i12.k2();
                if (g0.f34473r.i(k22)) {
                    m.a(c0323b.f36226b, k22);
                }
            }
        }
        if (fVar.W0()) {
            g0.f34462g.j(this.f36222b.e(), c0323b.f36226b, fVar.P0());
        } else {
            y4.c.f(c0323b.f36226b, androidx.core.content.a.getDrawable(this.f36222b, s.U), true);
        }
        return view;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        f fVar = (f) this.f36221a.A().get(i10);
        if (fVar.R0() != 100) {
            a(this.f36222b, fVar, this.f36224d);
        } else {
            k.A(this.f36222b, fVar.Y());
        }
    }
}
