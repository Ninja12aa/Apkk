package U1;

import M1.EnumC0136h;
import g.C0997a;
import io.sentry.IScopes;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import kotlin.jvm.functions.Function1;
import s5.C1686n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class w extends G5.j implements Function1 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f4410H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f4411L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f4412M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(Object obj, int i6, Object obj2) {
        super(1);
        this.f4410H = i6;
        this.f4411L = obj;
        this.f4412M = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object remove;
        Object remove2;
        switch (this.f4410H) {
            case 0:
                C0997a c0997a = (C0997a) obj;
                G5.i.f("result", c0997a);
                int i6 = c0997a.f7579H;
                if (i6 == -1) {
                    ((x) this.f4411L).R().i(EnumC0136h.Login.a(), i6, c0997a.f7580L);
                } else {
                    ((B0.H) this.f4412M).finish();
                }
                return C1686n.f12852a;
            case 1:
                io.sentry.android.replay.capture.l lVar = (io.sentry.android.replay.capture.l) obj;
                G5.i.f("segment", lVar);
                io.sentry.android.replay.capture.g gVar = (io.sentry.android.replay.capture.g) this.f4411L;
                ArrayList arrayList = gVar.f9562z;
                IScopes iScopes = gVar.f9560x;
                G5.i.f("<this>", arrayList);
                if (arrayList.isEmpty()) {
                    remove = null;
                } else {
                    remove = arrayList.remove(0);
                }
                io.sentry.android.replay.capture.j jVar = (io.sentry.android.replay.capture.j) remove;
                while (jVar != null) {
                    io.sentry.android.replay.capture.j.a(jVar, iScopes);
                    G5.i.f("<this>", arrayList);
                    if (arrayList.isEmpty()) {
                        remove2 = null;
                    } else {
                        remove2 = arrayList.remove(0);
                    }
                    jVar = (io.sentry.android.replay.capture.j) remove2;
                    Thread.sleep(100L);
                }
                if (lVar instanceof io.sentry.android.replay.capture.j) {
                    io.sentry.android.replay.capture.j jVar2 = (io.sentry.android.replay.capture.j) lVar;
                    io.sentry.android.replay.capture.j.a(jVar2, iScopes);
                    Function1 function1 = (Function1) this.f4412M;
                    Date timestamp = jVar2.f9565a.getTimestamp();
                    G5.i.e("getTimestamp(...)", timestamp);
                    function1.invoke(timestamp);
                }
                return C1686n.f12852a;
            default:
                io.sentry.android.replay.capture.l lVar2 = (io.sentry.android.replay.capture.l) obj;
                io.sentry.android.replay.capture.p pVar = (io.sentry.android.replay.capture.p) this.f4411L;
                G5.i.f("segment", lVar2);
                if (lVar2 instanceof io.sentry.android.replay.capture.j) {
                    io.sentry.android.replay.capture.j.a((io.sentry.android.replay.capture.j) lVar2, pVar.f9582x);
                }
                pVar.a(-1);
                io.sentry.util.a.g((File) this.f4412M);
                return C1686n.f12852a;
        }
    }
}
