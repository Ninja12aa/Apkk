package P6;

import C0.C0019l;
import Z6.r;
import android.content.Context;
import io.flutter.plugin.platform.p;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f5344a = new ArrayList();

    public e(Context context, String[] strArr) {
        T6.e eVar = (T6.e) p2.b.v().f14912b;
        if (eVar.f6536a) {
            return;
        }
        eVar.d(context.getApplicationContext());
        eVar.a(context.getApplicationContext(), strArr);
    }

    public final b a(C0019l c0019l) {
        b bVar;
        Context context = (Context) c0019l.f938c;
        Q6.a aVar = (Q6.a) c0019l.f939d;
        String str = (String) c0019l.f940e;
        ArrayList arrayList = (ArrayList) c0019l.f941f;
        p pVar = new p();
        boolean z8 = c0019l.f936a;
        boolean z9 = c0019l.f937b;
        if (aVar == null) {
            T6.e eVar = (T6.e) p2.b.v().f14912b;
            if (!eVar.f6536a) {
                throw new AssertionError("DartEntrypoints can only be created once a FlutterEngine is created.");
            }
            aVar = new Q6.a((String) eVar.f6539d.f3946c, "main");
        }
        ArrayList arrayList2 = this.f5344a;
        if (arrayList2.size() == 0) {
            bVar = new b(context, null, pVar, null, z8, z9);
            if (str != null) {
                ((r) bVar.f5327i.f1314b).a("setInitialRoute", str, null);
            }
            bVar.f5321c.d(aVar, arrayList);
        } else {
            b bVar2 = (b) arrayList2.get(0);
            if (!bVar2.f5319a.isAttached()) {
                throw new IllegalStateException("Spawn can only be called on a fully constructed FlutterEngine");
            }
            long j9 = b.f5317x;
            bVar = new b(context, bVar2.f5319a.spawn(aVar.f5467c, aVar.f5466b, str, arrayList, j9), pVar, null, z8, z9);
        }
        arrayList2.add(bVar);
        bVar.f5337u.add(new d(this, bVar));
        return bVar;
    }
}
