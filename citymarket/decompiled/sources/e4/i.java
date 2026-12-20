package e4;

import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.c;
import com.genexus.android.core.controls.b1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k3.p;

/* loaded from: classes.dex */
class i extends d {

    /* renamed from: h, reason: collision with root package name */
    private final ArrayList f27299h;

    private static class a extends e {
        public a(k3.f fVar, Context context) {
            super(fVar, context);
        }
    }

    private class b implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        private final List f27300a;

        public b(List list) {
            this.f27300a = list;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (i10 < this.f27300a.size()) {
                a aVar = (a) this.f27300a.get(i10);
                if (aVar.a() != null) {
                    i.this.g(aVar.a().G());
                }
            }
        }
    }

    public i(s4.j jVar, k3.d dVar) {
        super(jVar, dVar);
        this.f27299h = new ArrayList();
        Iterator it = dVar.b().iterator();
        while (it.hasNext()) {
            this.f27299h.add(new a((k3.f) ((p) it.next()), jVar.p()));
        }
    }

    @Override // e4.d
    public b1 c(String str) {
        Iterator it = this.f27299h.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.getName().equalsIgnoreCase(str)) {
                return aVar;
            }
        }
        return null;
    }

    @Override // e4.d
    protected void e() {
    }

    @Override // e4.d
    protected void h() {
        c.a aVar = new c.a(a());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = this.f27299h.iterator();
        while (it.hasNext()) {
            a aVar2 = (a) it.next();
            if (aVar2.isVisible()) {
                arrayList2.add(aVar2);
                arrayList.add(aVar2.getCaption());
            }
        }
        aVar.setTitle(getCaption());
        aVar.setItems((CharSequence[]) arrayList.toArray(new CharSequence[arrayList.size()]), new b(arrayList2));
        aVar.show();
    }
}
