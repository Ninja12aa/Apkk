package p307t5;

import F5.c;
import F5.d;
import W5.C1246k;
import W5.K;
import android.content.Context;
import android.os.Parcel;
import p227o5.C3127d;
import p243p5.a;
import p243p5.g;
import p259q5.AbstractC3218t;
import p259q5.InterfaceC3213q;
import p275r5.C3250t;
import p275r5.C3252v;
import p275r5.InterfaceC3251u;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends g implements InterfaceC3251u {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f36054k = new a("ClientTelemetry.API", new g(), new a.g());

    public i(Context context, C3252v c3252v) {
        super(context, (a<C3252v>) f36054k, c3252v, g.a.f34431c);
    }

    public final K i(final C3250t c3250t) {
        AbstractC3218t.a aVarA = AbstractC3218t.a();
        aVarA.f35177c = new C3127d[]{d.f1998a};
        aVarA.f35176b = false;
        aVarA.f35175a = new InterfaceC3213q() { // from class: t5.h
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p259q5.InterfaceC3213q
            public final void b(a.b bVar, C1246k c1246k) {
                a aVar = i.f36054k;
                c cVar = (c) ((j) bVar).y();
                Parcel parcelL = cVar.l();
                c.b(parcelL, c3250t);
                try {
                    cVar.f1996e.transact(1, parcelL, null, 1);
                    parcelL.recycle();
                    c1246k.b(null);
                } catch (Throwable th) {
                    parcelL.recycle();
                    throw th;
                }
            }
        };
        return h(2, aVarA.a());
    }
}
