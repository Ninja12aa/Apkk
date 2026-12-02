package io.sentry.android.replay.capture;

import kotlin.jvm.functions.Function1;
import s5.C1686n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o extends G5.j implements Function1 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9579H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ p f9580L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(p pVar, int i6) {
        super(1);
        this.f9579H = i6;
        this.f9580L = pVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f9579H) {
            case 0:
                l lVar = (l) obj;
                G5.i.f("segment", lVar);
                if (lVar instanceof j) {
                    j jVar = (j) lVar;
                    p pVar = this.f9580L;
                    j.a(jVar, pVar.f9582x);
                    pVar.a(pVar.d() + 1);
                    pVar.k(jVar.f9565a.getTimestamp());
                    pVar.j();
                }
                return C1686n.f12852a;
            case 1:
                l lVar2 = (l) obj;
                G5.i.f("segment", lVar2);
                if (lVar2 instanceof j) {
                    j jVar2 = (j) lVar2;
                    p pVar2 = this.f9580L;
                    j.a(jVar2, pVar2.f9582x);
                    pVar2.a(pVar2.d() + 1);
                    pVar2.k(jVar2.f9565a.getTimestamp());
                }
                return C1686n.f12852a;
            default:
                l lVar3 = (l) obj;
                G5.i.f("segment", lVar3);
                if (lVar3 instanceof j) {
                    p pVar3 = this.f9580L;
                    j.a((j) lVar3, pVar3.f9582x);
                    pVar3.a(pVar3.d() + 1);
                }
                return C1686n.f12852a;
        }
    }
}
