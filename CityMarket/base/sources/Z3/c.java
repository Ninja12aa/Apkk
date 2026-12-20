package Z3;

import E.L;
import N5.C0923d;
import N5.InterfaceC0921b;
import androidx.camera.camera2.pipe.t;
import com.emarsys.mobileengage.api.geofence.TriggerType;
import com.emarsys.mobileengage.geofence.GeofenceBroadcastReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p051d3.l;
import p098g3.k;
import p174kotlin.Pair;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.I;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p193m3.j;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f10203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f10205d;

    public /* synthetic */ c(Object obj, Object obj2, long j10, int i10) {
        this.f10202a = i10;
        this.f10204c = obj;
        this.f10205d = obj2;
        this.f10203b = j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [Z3.f] */
    /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.collections.z] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.ArrayList] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? arrayList;
        TriggerType triggerType;
        Object obj = this.f10204c;
        long j10 = this.f10203b;
        Object obj2 = this.f10205d;
        switch (this.f10202a) {
            case 0:
                int i10 = GeofenceBroadcastReceiver.f17005c;
                ?? M10 = ((j) W3.b.a()).m();
                ((GeofenceBroadcastReceiver) obj).getClass();
                C0923d c0923d = (C0923d) obj2;
                List list = c0923d.f5020b;
                if (list != null) {
                    List list2 = list;
                    arrayList = new ArrayList(q.m(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        String strF = ((InterfaceC0921b) it.next()).f();
                        Intrinsics.checkNotNullExpressionValue(strF, "getRequestId(...)");
                        int i11 = c0923d.f5019a;
                        if (i11 == 1) {
                            triggerType = TriggerType.ENTER;
                        } else if (i11 != 2) {
                            triggerType = i11 != 4 ? TriggerType.ENTER : TriggerType.DWELLING;
                        } else {
                            triggerType = TriggerType.EXIT;
                        }
                        arrayList.add(new p004a4.c(strF, triggerType, j10));
                    }
                } else {
                    arrayList = EmptyList.f31207a;
                }
                M10.e(arrayList);
                for (p004a4.c cVar : (Iterable) arrayList) {
                    Map mapH = I.h(new Pair("triggerType", cVar.f10508b), new Pair("geofenceId", cVar.f10507a));
                    f3.d.a aVar = p083f3.d.f27256h;
                    String strA = l.a();
                    Intrinsics.checkNotNullExpressionValue(strA, "getCallerMethodName(...)");
                    k kVar = new k(GeofenceBroadcastReceiver.class, strA, I.f(), mapH);
                    aVar.getClass();
                    f3.d.a.a(kVar, false);
                }
                break;
            default:
                ((t.a) obj).o((L) obj2, j10);
                break;
        }
    }
}
