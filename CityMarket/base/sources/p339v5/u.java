package p339v5;

import F5.c;
import F5.i;
import W5.C1246k;
import W5.K;
import W5.m;
import android.app.Activity;
import android.content.Context;
import android.os.Parcel;
import java.util.Arrays;
import p227o5.C3127d;
import p243p5.a;
import p243p5.g;
import p243p5.j;
import p259q5.AbstractC3218t;
import p259q5.InterfaceC3213q;
import p275r5.C3247p;
import p323u5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class u extends g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f36656k = new a("ModuleInstall.API", new k(), new a.g());

    public u(Activity activity) {
        super(activity, (a<a.d.c>) f36656k, a.d.f34407a, g.a.f34431c);
    }

    public u(Context context) {
        super(context, (a<a.d.c>) f36656k, a.d.f34407a, g.a.f34431c);
    }

    public final K i(j... jVarArr) {
        C3247p.a("Please provide at least one OptionalModuleApi.", jVarArr.length > 0);
        for (j jVar : jVarArr) {
            C3247p.i(jVar, "Requested API must not be null.");
        }
        final a aVarT = a.t(Arrays.asList(jVarArr), false);
        if (aVarT.f36631a.isEmpty()) {
            return m.e(new b(true, 0));
        }
        AbstractC3218t.a aVarA = AbstractC3218t.a();
        aVarA.f35177c = new C3127d[]{i.f2003a};
        aVarA.f35178d = 27301;
        aVarA.f35176b = false;
        aVarA.f35175a = new InterfaceC3213q() { // from class: v5.t
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p259q5.InterfaceC3213q
            public final void b(a.b bVar, C1246k c1246k) {
                l lVar = new l(this.f36654a, c1246k);
                i iVar = (i) ((v) bVar).y();
                Parcel parcelL = iVar.l();
                c.c(parcelL, lVar);
                c.b(parcelL, aVarT);
                iVar.M3(1, parcelL);
            }
        };
        return h(0, aVarA.a());
    }
}
