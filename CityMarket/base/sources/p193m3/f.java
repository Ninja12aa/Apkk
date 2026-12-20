package p193m3;

import C2.c;
import Y2.a;
import android.app.Application;
import com.emarsys.core.storage.i;
import com.emarsys.core.util.batch.BatchingShardTrigger;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p192m2.k;
import p352w2.b;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f33234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f33235c;

    public /* synthetic */ f(k kVar, j jVar, int i10) {
        this.f33233a = i10;
        this.f33234b = kVar;
        this.f33235c = jVar;
    }

    public /* synthetic */ f(j jVar, k kVar, int i10) {
        this.f33233a = i10;
        this.f33235c = jVar;
        this.f33234b = kVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        k kVar = this.f33234b;
        j jVar = this.f33235c;
        switch (this.f33233a) {
            case 0:
                int i10 = j.f33243x1;
                return new b(kVar.f33201a, jVar.f33307f);
            case 1:
                int i11 = j.f33243x1;
                a aVar = new a();
                Application application = kVar.f33201a;
                Intrinsics.d(application, "null cannot be cast to non-null type android.content.Context");
                return new p306t4.b(aVar, application, jVar.O());
            case 2:
                int i12 = j.f33243x1;
                return new BatchingShardTrigger((c) jVar.f33300c0.getValue(), new p114h3.a(10), new p035c3.b("log_%"), new p067e3.a(10), new p083f3.a(jVar.M(), jVar.O(), jVar.i(), kVar.f33202b, kVar.f33203c), jVar.H(), BatchingShardTrigger.RequestStrategy.TRANSIENT, (b) jVar.f33311g0.getValue());
            default:
                int i13 = j.f33243x1;
                F2.b bVar = new F2.b(jVar.f(), jVar.f33307f);
                p399z2.a aVar2 = new p399z2.a(kVar.f33207g, (p399z2.b) jVar.f33282T.getValue());
                return new O2.a(jVar.O(), bVar, (i) jVar.f33278R.getValue(), new p383y2.a(new p367x2.a(kVar.f33201a), aVar2, kVar.f33206f), aVar2);
        }
    }
}
