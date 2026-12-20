package l3;

import android.content.Context;
import com.google.common.net.HttpHeaders;
import ha.q;
import i3.c;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f30472a = new d();

    private d() {
    }

    public static final i3.a a(Context context, t3.b bVar) {
        aa.k.f(context, "context");
        aa.k.f(bVar, "jsonResources");
        i3.a aVar = new i3.a();
        aVar.h(bVar.l("DefaultLanguage"));
        for (t3.b bVar2 : bVar.e("Resources")) {
            boolean a10 = bVar2.a("IsDefault");
            String l10 = bVar2.l("ResourceFile");
            if (q.m(l10, ".json", false, 2, null)) {
                l10 = l10.substring(0, l10.length() - 5);
                aa.k.e(l10, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            t3.b c10 = i.c(context, l10);
            if (c10 != null) {
                f30472a.b(aVar, c10, a10);
            }
        }
        return aVar;
    }

    private final void b(i3.a aVar, t3.b bVar, boolean z10) {
        i3.b bVar2 = new i3.b(bVar.l("Language"), bVar.l("Theme"), z10, bVar.l("ResourcesLocation"));
        aVar.a(bVar2);
        for (t3.b bVar3 : bVar.e("Images")) {
            String l10 = bVar3.l("Name");
            c.b bVar4 = aa.k.a(bVar3.l("Type"), "E") ? c.b.External : c.b.Internal;
            String l11 = bVar3.l(HttpHeaders.LOCATION);
            p3.q qVar = new p3.q();
            qVar.g0(bVar3.c("Options"));
            bVar2.a(new i3.c(bVar2, l10, bVar4, l11, qVar, bVar3.g("Density"), bVar3.h("FlipsForRTL", false)));
        }
    }
}
