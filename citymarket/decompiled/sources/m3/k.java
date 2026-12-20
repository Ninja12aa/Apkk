package m3;

import android.content.Context;
import p3.l;
import u3.g0;

/* loaded from: classes.dex */
public class k implements l3.h {

    /* renamed from: a, reason: collision with root package name */
    private final Context f30999a;

    public k(Context context) {
        this.f30999a = context;
    }

    @Override // l3.h
    public void a() {
        t3.b c10;
        String f10 = g0.f34475t.f();
        if (g0.f34473r.i(f10) && (c10 = l3.i.c(this.f30999a, "themes")) != null) {
            t3.a e10 = c10.e("Themes");
            for (int i10 = 0; i10 < e10.length(); i10++) {
                t3.b M = e10.M(i10);
                String l10 = M.l("Name");
                String l11 = M.l("Type");
                boolean z10 = l11 != null && l11.equalsIgnoreCase("78b3fa0e-174c-4b2b-8716-718167a428b5");
                l lVar = (l10.length() <= 0 || !l10.equalsIgnoreCase(f10)) ? new l(l10, z10) : l3.j.g(this.f30999a, l10, z10);
                if (lVar != null) {
                    g0.f34456a.getDefinition().L(lVar);
                }
            }
        }
    }
}
