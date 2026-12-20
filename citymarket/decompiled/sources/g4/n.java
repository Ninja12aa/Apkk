package g4;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Filter;
import i2.u;
import java.util.LinkedHashMap;
import java.util.List;
import k3.w;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public class n extends ArrayAdapter {

    /* renamed from: a, reason: collision with root package name */
    private final d5.c f28136a;

    /* renamed from: b, reason: collision with root package name */
    private final s3.b f28137b;

    /* renamed from: c, reason: collision with root package name */
    private final b f28138c;

    /* renamed from: d, reason: collision with root package name */
    private final p3.j f28139d;

    /* renamed from: e, reason: collision with root package name */
    private List f28140e;

    class a extends Filter {
        a() {
        }

        @Override // android.widget.Filter
        protected Filter.FilterResults performFiltering(CharSequence charSequence) {
            if (charSequence == null) {
                charSequence = "";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i10 = 0;
            while (i10 < n.this.f28138c.f28111c.size()) {
                String str = (String) n.this.f28138c.f28111c.get(i10);
                linkedHashMap.put(str, i10 == 0 ? charSequence.toString() : n.this.f28136a.r(str));
                i10++;
            }
            List d10 = n.this.f28137b.d(n.this.f28138c.f28110b, linkedHashMap);
            Filter.FilterResults filterResults = new Filter.FilterResults();
            filterResults.values = d10;
            filterResults.count = d10.size();
            return filterResults;
        }

        @Override // android.widget.Filter
        protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            if (filterResults != null) {
                n.this.f28140e = (List) filterResults.values;
            }
            if (filterResults == null || filterResults.count <= 0) {
                n.this.notifyDataSetInvalidated();
            } else {
                n.this.notifyDataSetChanged();
            }
        }
    }

    private static class b extends g4.b {
        protected b(w wVar) {
            super(wVar, "_sg");
            if (this.f28111c.size() != 0) {
                k3.m W0 = wVar.W0();
                String g10 = W0.k("@InputType").equalsIgnoreCase("Values") ? n.g(W0) : n.f(W0);
                if (v.d(g10)) {
                    this.f28111c.set(0, g10);
                }
            }
        }
    }

    public n(d5.c cVar, w wVar) {
        super(cVar.p(), u.f29154x);
        this.f28136a = cVar;
        this.f28138c = new b(wVar);
        this.f28139d = wVar.getThemeClass();
        this.f28137b = g0.f34456a.s(cVar.p().h());
    }

    protected static String f(k3.m mVar) {
        return mVar.k(h(mVar) ? "@DPItemDescriptionFieldSpecifier" : "@ControlItemDescription");
    }

    protected static String g(k3.m mVar) {
        return mVar.k(h(mVar) ? "@DPItemValuesFieldSpecifier" : "@ControlItemValues");
    }

    protected static boolean h(k3.m mVar) {
        return mVar.k("@DataSourceFrom").equalsIgnoreCase("DataProvider");
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public String getItem(int i10) {
        List list = this.f28140e;
        return (list == null || i10 >= list.size()) ? "" : (String) this.f28140e.get(i10);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        List list = this.f28140e;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Filterable
    public Filter getFilter() {
        return new a();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i10, view, viewGroup);
        g4.a.a(view2, this.f28139d, true);
        return view2;
    }
}
