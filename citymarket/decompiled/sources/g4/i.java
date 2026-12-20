package g4;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import i2.u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k3.w;
import u3.g0;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private final String f28130a;

    /* renamed from: b, reason: collision with root package name */
    private List f28131b;

    public static class a extends ArrayAdapter {

        /* renamed from: a, reason: collision with root package name */
        private final p3.j f28132a;

        public a(Context context, p3.j jVar, List list) {
            super(context, u.f29154x, list);
            this.f28132a = jVar;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i10, view, viewGroup);
            g4.a.a(view2, this.f28132a, true);
            return view2;
        }
    }

    public i(w wVar) {
        this.f28130a = wVar.p1().o().getName() + "::" + wVar.getName();
    }

    private List b() {
        c();
        ArrayList arrayList = new ArrayList(this.f28131b);
        Collections.sort(arrayList, String.CASE_INSENSITIVE_ORDER);
        return arrayList;
    }

    private void c() {
        if (this.f28131b == null) {
            String string = g0.f34470o.c("InputHistory").getString(this.f28130a);
            this.f28131b = g0.f34473r.i(string) ? g0.f34473r.s(string, ',') : new ArrayList();
        }
    }

    public a a(Context context, p3.j jVar) {
        return new a(context, jVar, b());
    }

    public void d(String str) {
        if (g0.f34473r.i(str)) {
            c();
            int b10 = x3.f.b(this.f28131b, str, String.CASE_INSENSITIVE_ORDER);
            if (b10 != -1) {
                this.f28131b.remove(b10);
            }
            this.f28131b.add(str);
            g0.f34470o.c("InputHistory").setString(this.f28130a, g0.f34473r.f(this.f28131b, ','));
        }
    }
}
