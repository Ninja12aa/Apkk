package l4;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.f0;
import com.genexus.android.core.controls.b1;
import com.genexus.android.core.controls.g1;
import com.genexus.android.layout.r;
import g3.q;
import java.util.List;
import l4.a;
import p3.j;
import u3.g0;
import y3.a0;

/* loaded from: classes.dex */
class b extends LinearLayout implements b1, g1 {

    /* renamed from: a, reason: collision with root package name */
    private final a f30510a;

    /* renamed from: b, reason: collision with root package name */
    private final a.d f30511b;

    /* renamed from: c, reason: collision with root package name */
    private j f30512c;

    /* renamed from: d, reason: collision with root package name */
    private j f30513d;

    /* renamed from: e, reason: collision with root package name */
    private j f30514e;

    /* renamed from: f, reason: collision with root package name */
    private final f0 f30515f;

    public b(Context context, a aVar, a.d dVar) {
        super(context);
        this.f30510a = aVar;
        this.f30511b = dVar;
        r.k(this, dVar.f30500a, true);
        this.f30513d = dVar.f30500a.P1();
        this.f30512c = dVar.f30500a.R1();
        f0 f0Var = new f0(context);
        this.f30515f = f0Var;
        addView(f0Var);
    }

    @Override // com.genexus.android.core.controls.g1
    public void A(j jVar) {
    }

    @Override // d3.d
    public void B(String str, q.b bVar) {
        if ("SelectedClass".equalsIgnoreCase(str)) {
            this.f30513d = g0.f34475t.i(bVar.l());
            b();
        }
    }

    public void a(j jVar) {
        if (jVar == null) {
            return;
        }
        if (this.f30511b.f30500a.R1() == null) {
            this.f30512c = p3.h.g(jVar);
        }
        if (this.f30511b.f30500a.P1() == null) {
            this.f30513d = p3.h.b(jVar);
        }
        b();
    }

    public void b() {
        this.f30514e = h.f(this, this.f30512c, this.f30513d, this.f30514e);
    }

    public f0 c() {
        return this.f30515f;
    }

    @Override // com.genexus.android.core.controls.b1
    public String getCaption() {
        return this.f30515f.getText().toString();
    }

    @Override // com.genexus.android.core.controls.b1
    public String getName() {
        return this.f30511b.f30500a.getName();
    }

    @Override // com.genexus.android.core.controls.b1
    public j getThemeClass() {
        return this.f30512c;
    }

    @Override // com.genexus.android.core.controls.b1
    public View getView() {
        return this;
    }

    @Override // com.genexus.android.core.controls.b1
    public boolean isVisible() {
        return this.f30511b.f30507h;
    }

    @Override // d3.d
    public q.b r(String str) {
        if (!"SelectedClass".equalsIgnoreCase(str)) {
            return null;
        }
        j jVar = this.f30513d;
        return q.b.G(jVar != null ? jVar.getName() : "");
    }

    @Override // com.genexus.android.core.controls.b1
    public void setCaption(String str) {
        this.f30515f.setText(g0.f34473r.r(str));
    }

    @Override // d3.e
    public void setExecutionContext(a0 a0Var) {
    }

    @Override // com.genexus.android.core.controls.b1
    public void setFocus(boolean z10) {
    }

    @Override // android.view.View
    public void setSelected(boolean z10) {
        super.setSelected(z10);
        this.f30515f.setSelected(z10);
        b();
    }

    @Override // com.genexus.android.core.controls.b1
    public void setThemeClass(j jVar) {
        this.f30512c = jVar;
        b();
    }

    @Override // com.genexus.android.core.controls.b1
    public void setVisible(boolean z10) {
        a.d dVar = this.f30511b;
        if (dVar.f30507h != z10) {
            dVar.f30507h = z10;
            com.genexus.android.layout.j jVar = dVar.f30503d;
            if (jVar != null) {
                jVar.setIsVisibleTab(z10);
            }
            this.f30510a.F();
        }
    }

    @Override // com.genexus.android.core.controls.b1
    public Object y(Class cls) {
        return n5.d.a(cls, this);
    }

    @Override // d3.d
    public /* synthetic */ q.b z(String str, List list) {
        return d3.c.a(this, str, list);
    }
}
