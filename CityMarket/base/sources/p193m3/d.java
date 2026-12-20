package p193m3;

import N5.InterfaceC0920a;
import Y3.c;
import Z3.e;
import Z3.g;
import Z3.h;
import android.app.Application;
import android.app.NotificationManager;
import com.emarsys.core.storage.BooleanStorage;
import com.emarsys.core.storage.f;
import com.emarsys.core.storage.i;
import com.emarsys.mobileengage.storage.MobileEngageStorageKey;
import com.google.android.gms.internal.identity.C1546x;
import kotlin.SynchronizedLazyImpl;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p192m2.k;
import p194m4.a;
import p238p0.E;
import p322u4.b;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f33229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f33230c;

    public /* synthetic */ d(k kVar, j jVar) {
        this.f33228a = 4;
        this.f33230c = jVar;
        this.f33229b = kVar;
    }

    public /* synthetic */ d(k kVar, j jVar, int i10) {
        this.f33228a = i10;
        this.f33229b = kVar;
        this.f33230c = jVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j jVar = this.f33230c;
        k kVar = this.f33229b;
        switch (this.f33228a) {
            case 0:
                int i10 = j.f33243x1;
                return new N3.k(kVar.f33202b, null, null, jVar.i(), jVar.M(), jVar.O(), jVar.c(), jVar.e(), (i) jVar.f33290X.getValue(), (i) jVar.f33272O.getValue(), (i) jVar.f33292Y.getValue(), (b) jVar.f33294Z.getValue());
            case 1:
                int i11 = j.f33243x1;
                return new a(kVar.f33201a, jVar.k(), (Y3.a) jVar.f33249C0.getValue(), jVar.f33307f);
            case 2:
                int i12 = j.f33243x1;
                Application application = kVar.f33201a;
                c cVarK = jVar.k();
                SynchronizedLazyImpl synchronizedLazyImpl = jVar.f33299b1;
                a aVar = new a(application, cVarK, (Y3.a) synchronizedLazyImpl.getValue(), jVar.f33307f);
                p242p4.a aVarZ = jVar.z();
                U2.b bVarH = jVar.H();
                h hVar = new h();
                Application application2 = kVar.f33201a;
                L2.a aVar2 = new L2.a(application2);
                InterfaceC0920a interfaceC0920a = (InterfaceC0920a) jVar.f33301c1.getValue();
                e eVar = new e(99);
                p243p5.a<p5.a.d.c> aVar3 = N5.i.f5034a;
                C1546x c1546x = new C1546x(application2);
                Intrinsics.checkNotNullExpressionValue(c1546x, "getGeofencingClient(...)");
                return new Z3.a(aVarZ, bVarH, hVar, aVar2, interfaceC0920a, eVar, c1546x, aVar, (Y3.a) synchronizedLazyImpl.getValue(), new BooleanStorage(MobileEngageStorageKey.GEOFENCE_ENABLED, jVar.J()), new g(application2), jVar.f33307f, (i) jVar.f33331n0.getValue());
            case 3:
                int i13 = j.f33243x1;
                return new C4.c(kVar.f33203c, jVar.i(), jVar.M(), jVar.O(), (f) jVar.f33321j1.getValue());
            case 4:
                int i14 = j.f33243x1;
                return new p083f3.d(jVar.f33307f, (C2.c) jVar.f33300c0.getValue(), jVar.M(), jVar.O(), jVar.p(), kVar.f33208h, kVar.f33201a);
            default:
                int i15 = j.f33243x1;
                E eB = E.b(kVar.f33201a);
                Intrinsics.checkNotNullExpressionValue(eB, "from(...)");
                Object systemService = kVar.f33201a.getSystemService("notification");
                Intrinsics.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                K2.a aVar4 = new K2.a(new K2.b((NotificationManager) systemService, eB));
                return new F2.c(kVar.f33201a, (O2.a) jVar.f33284U.getValue(), new S2.a(), new F2.e(), aVar4, kVar.f33205e, jVar.f33304e);
        }
    }
}
