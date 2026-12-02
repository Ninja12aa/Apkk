package W4;

import V4.AbstractActivityC0630d;
import android.content.Context;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.u;
import java.util.ArrayList;
import java.util.List;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f4981a = new ArrayList();

    public i(AbstractActivityC0630d abstractActivityC0630d, String[] strArr) {
        a5.d dVar = (a5.d) C1567k.B().f12438L;
        if (!dVar.f5512b) {
            dVar.e(abstractActivityC0630d.getApplicationContext());
            dVar.a(abstractActivityC0630d.getApplicationContext(), strArr);
        }
    }

    public final c a(h hVar) {
        c cVar;
        Context context = hVar.f4975a;
        X4.a aVar = hVar.f4976b;
        String str = hVar.f4977c;
        List<String> list = hVar.f4978d;
        u uVar = new u();
        boolean z3 = hVar.f4979e;
        boolean z4 = hVar.f4980f;
        if (aVar == null) {
            a5.d dVar = (a5.d) C1567k.B().f12438L;
            if (dVar.f5512b) {
                aVar = new X4.a((String) dVar.f5515e.f3251c, "main");
            } else {
                throw new AssertionError("DartEntrypoints can only be created once a FlutterEngine is created.");
            }
        }
        X4.a aVar2 = aVar;
        ArrayList arrayList = this.f4981a;
        if (arrayList.size() == 0) {
            cVar = new c(context, null, uVar, null, z3, z4);
            if (str != null) {
                ((MethodChannel) cVar.f4935i.f24L).a("setInitialRoute", str, null);
            }
            cVar.f4929c.c(aVar2, list);
        } else {
            c cVar2 = (c) arrayList.get(0);
            if (cVar2.f4927a.isAttached()) {
                cVar = new c(context, cVar2.f4927a.spawn(aVar2.f5178c, aVar2.f5177b, str, list, c.f4925y), uVar, null, z3, z4);
            } else {
                throw new IllegalStateException("Spawn can only be called on a fully constructed FlutterEngine");
            }
        }
        arrayList.add(cVar);
        cVar.f4947v.add(new g(this, cVar));
        return cVar;
    }
}
