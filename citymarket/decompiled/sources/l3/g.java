package l3;

import android.content.Context;
import u3.g0;
import x3.v;

/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private final Context f30476a;

    /* renamed from: b, reason: collision with root package name */
    private final t3.b f30477b;

    public g(Context context, String str) {
        this.f30476a = context;
        this.f30477b = i.c(context, v.i(str) + ".gxapp");
    }

    private t3.a c(String str, String str2, boolean z10) {
        t3.b bVar = this.f30477b;
        if (bVar != null) {
            for (t3.b bVar2 : bVar.d("app")) {
                if (bVar2.j(str)) {
                    return bVar2.d(str);
                }
            }
            g0.f34465j.c(String.format("Could not read '%s' node from project file.", str));
        }
        t3.b c10 = i.c(this.f30476a, str2);
        if (c10 != null) {
            return c10.d(str);
        }
        g0.f34465j.d(String.format("Could not read '%s' from metadata, in either new or old format!", str));
        if (z10) {
            return null;
        }
        return new p5.a();
    }

    public t3.a a() {
        return c("atts", "atts", false);
    }

    public t3.a b() {
        return c("BusinessComponentList", "bc_list", true);
    }

    public t3.a d() {
        return c("Patterns", "patterns", false);
    }

    public t3.a e() {
        return c("procs", "procs", false);
    }

    public t3.a f() {
        return c("SDTs", "sdts", false);
    }
}
