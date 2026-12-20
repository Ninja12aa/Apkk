package g4;

import android.R;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import k3.w;

/* loaded from: classes.dex */
public class l extends ArrayAdapter {

    /* renamed from: a, reason: collision with root package name */
    private p3.j f28133a;

    /* renamed from: b, reason: collision with root package name */
    private w f28134b;

    /* renamed from: c, reason: collision with root package name */
    private p3.j f28135c;

    public l(Context context, s sVar, p3.j jVar, w wVar) {
        super(context, R.layout.simple_spinner_item, sVar.e());
        setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        this.f28134b = wVar;
        c(jVar);
    }

    private void b(View view, p3.j jVar, boolean z10) {
        if (view instanceof TextView) {
            int Q0 = this.f28134b.Q0();
            if ((Q0 & 112) == 0) {
                Q0 |= 16;
            }
            ((TextView) view).setGravity(Q0);
        }
        a.a(view, jVar, z10);
    }

    private void c(p3.j jVar) {
        this.f28133a = jVar;
        p3.j d22 = jVar != null ? jVar.d2() : null;
        this.f28135c = d22;
        if (d22 == null) {
            this.f28135c = jVar;
        }
    }

    private void d(View view, int i10) {
        TextView textView = (TextView) n5.d.a(TextView.class, view);
        if (textView != null) {
            r rVar = (r) getItem(i10);
            if (rVar == null) {
                throw new IllegalStateException(String.format("Null item in SpinnerItemsAdapter (position = %s)", Integer.valueOf(i10)));
            }
            q.b(textView, rVar.f28147b, this.f28134b);
        }
    }

    public void a(p3.j jVar) {
        c(jVar);
        notifyDataSetChanged();
    }

    @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        View dropDownView = super.getDropDownView(i10, view, viewGroup);
        b(dropDownView, this.f28135c, true);
        d(dropDownView, i10);
        return dropDownView;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i10, view, viewGroup);
        b(view2, this.f28133a, false);
        d(view2, i10);
        return view2;
    }
}
