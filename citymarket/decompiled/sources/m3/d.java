package m3;

import android.content.Context;
import e3.f0;
import e3.t0;
import java.util.ArrayList;
import java.util.Iterator;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public class d implements l3.h {

    /* renamed from: a, reason: collision with root package name */
    private final Context f30986a;

    /* renamed from: b, reason: collision with root package name */
    private final l3.g f30987b;

    public d(Context context, l3.g gVar) {
        this.f30986a = context;
        this.f30987b = gVar;
    }

    @Override // l3.h
    public void a() {
        ArrayList arrayList = new ArrayList();
        t3.a b10 = this.f30987b.b();
        if (b10 != null) {
            Iterator it = b10.iterator();
            while (it.hasNext()) {
                String l10 = ((t3.b) it.next()).l("n");
                if (v.d(l10)) {
                    arrayList.add(l10);
                }
            }
        } else {
            t3.b c10 = l3.i.c(this.f30986a, "gx_entity_list");
            if (c10 != null) {
                for (t3.b bVar : c10.c("Metadata").e("ObjectList")) {
                    if (bVar.getString("ObjectType").equals("BC")) {
                        String string = bVar.getString("ObjectName");
                        if (v.d(string)) {
                            arrayList.add(string);
                        }
                    }
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            f0 k10 = new l3.c().k(this.f30986a, (String) it2.next());
            if (k10 != null) {
                g0.f34456a.getDefinition().D((t0) k10);
            }
        }
    }
}
