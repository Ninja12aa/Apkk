package p193m3;

import O.C0952c;
import O.RunnableC0950a;
import androidx.camera.core.InterfaceC1427n;
import com.google.common.util.concurrent.ListenableFuture;
import org.json.JSONObject;
import p032c0.b;
import p079f.l;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p234oc.m;
import p270r0.a;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f33240b;

    public /* synthetic */ h(Object obj, int i10) {
        this.f33239a = i10;
        this.f33240b = obj;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC1427n interfaceC1427nF;
        Object obj3 = this.f33240b;
        switch (this.f33239a) {
            case 0:
                JSONObject json = (JSONObject) obj2;
                int i10 = j.f33243x1;
                Intrinsics.checkNotNullParameter(json, "json");
                j jVar = (j) obj3;
                jVar.f33307f.b(new RunnableC0950a(15, json, jVar, (String) obj));
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Function0 onFailure = (Function0) obj2;
                m.c cVar = m.f34041z;
                Intrinsics.checkNotNullParameter(onFailure, "onFailure");
                m mVar = (m) obj3;
                b bVar = mVar.f34050i;
                ListenableFuture<Void> listenableFutureH = (bVar == null || (interfaceC1427nF = bVar.f()) == null) ? null : ((C0952c) interfaceC1427nF).h(zBooleanValue);
                if (listenableFutureH == null) {
                    onFailure.invoke();
                } else {
                    listenableFutureH.c(new l(8, listenableFutureH, onFailure), a.c(mVar.f34042a));
                }
                break;
        }
        return Unit.f31176a;
    }
}
