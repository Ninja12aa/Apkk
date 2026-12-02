package io.sentry.android.replay.capture;

import kotlin.jvm.functions.Function1;
import s5.C1686n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f extends G5.j implements Function1 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9557H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ g f9558L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(g gVar, int i6) {
        super(1);
        this.f9557H = i6;
        this.f9558L = gVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f9557H) {
            case 0:
                l lVar = (l) obj;
                G5.i.f("segment", lVar);
                if (lVar instanceof j) {
                    g gVar = this.f9558L;
                    gVar.f9562z.add(lVar);
                    gVar.a(gVar.d() + 1);
                }
                return C1686n.f12852a;
            default:
                l lVar2 = (l) obj;
                G5.i.f("segment", lVar2);
                if (lVar2 instanceof j) {
                    g gVar2 = this.f9558L;
                    gVar2.f9562z.add(lVar2);
                    gVar2.a(gVar2.d() + 1);
                }
                return C1686n.f12852a;
        }
    }
}
