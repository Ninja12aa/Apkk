package j5;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.SpinnerAdapter;
import com.genexus.android.core.controls.GxTextView;
import com.genexus.android.core.controls.c1;
import com.genexus.android.core.controls.u1;
import u3.d0;
import u3.g0;

/* loaded from: classes.dex */
public class s extends u1 implements c1 {

    /* renamed from: n, reason: collision with root package name */
    private String f29692n;

    private class b implements d0 {
        private b() {
        }

        @Override // u3.d0
        public CharSequence a(String str) {
            int j10 = s.this.j(str);
            return g4.q.c(j10 == -1 ? s.this.f29692n : ((g4.r) ((u1) s.this).f7031m.getItem(j10)).f28147b, ((u1) s.this).f7029k);
        }

        @Override // u3.d0
        public boolean b() {
            return false;
        }
    }

    private static class c implements AdapterView.OnItemSelectedListener, View.OnTouchListener {

        /* renamed from: a, reason: collision with root package name */
        private final d5.c f29694a;

        /* renamed from: b, reason: collision with root package name */
        private final c1 f29695b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f29696c = false;

        public c(d5.c cVar, c1 c1Var) {
            this.f29694a = cVar;
            this.f29695b = c1Var;
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i10, long j10) {
            g0.f34465j.b(" onItemSelected");
            if (this.f29696c || n5.u.f31618a.b()) {
                this.f29694a.x(this.f29695b, true);
                this.f29696c = false;
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            this.f29696c = true;
            g0.f34465j.b(" StaticSpinnerControl onTouch");
            com.genexus.android.core.controls.g.q(this.f29694a);
            return false;
        }
    }

    public s(Context context, d5.c cVar, k3.w wVar) {
        super(context, cVar, wVar);
        t();
    }

    private void t() {
        g4.m mVar = new g4.m(this.f7029k.b1(), this.f7029k.W0());
        this.f29692n = mVar.d() == null ? "" : mVar.d().f28147b;
        g4.l lVar = new g4.l(getContext(), mVar, this.f7030l, this.f7029k);
        this.f7031m = lVar;
        setAdapter((SpinnerAdapter) lVar);
        c cVar = new c(this.f7028j, this);
        setOnTouchListener(cVar);
        setOnItemSelectedListener(cVar);
    }

    @Override // com.genexus.android.core.controls.u1, com.genexus.android.core.controls.c1
    public c1 getEditControl() {
        return this;
    }

    @Override // com.genexus.android.core.controls.u1, com.genexus.android.core.controls.c1
    public String getGxValue() {
        g4.r rVar;
        int selectedItemPosition = getSelectedItemPosition();
        if (selectedItemPosition == -1 || this.f7031m.getCount() <= selectedItemPosition || (rVar = (g4.r) this.f7031m.getItem(selectedItemPosition)) == null) {
            return null;
        }
        return rVar.f28146a;
    }

    @Override // com.genexus.android.core.controls.u1, com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        return new GxTextView(getContext(), this.f7028j, this.f7029k, new b());
    }

    @Override // com.genexus.android.core.controls.u1, com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        if (getCount() > 0) {
            int selectedItemPosition = getSelectedItemPosition();
            int j10 = j(str);
            if (j10 == -1) {
                j10 = 0;
            }
            if (j10 == selectedItemPosition) {
                return;
            }
            setSelection(j10, false);
        }
    }
}
