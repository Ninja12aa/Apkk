package Cc;

import N3.k;
import com.emarsys.common.feature.InnerFeature;
import com.emarsys.core.database.trigger.TriggerEvent;
import com.emarsys.core.database.trigger.TriggerType;
import io.flutter.plugins.firebase.crashlytics.FlutterFirebaseCrashlyticsPlugin;
import java.lang.reflect.Proxy;
import p193m3.m;
import p193m3.n;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1058a;

    public /* synthetic */ d(int i10) {
        this.f1058a = i10;
    }

    private final void a() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1058a) {
            case 0:
                FlutterFirebaseCrashlyticsPlugin.crash$lambda$0();
                return;
            case 1:
                return;
            default:
                p161k2.c.f31020a.getClass();
                A2.a aVarG = ((p193m3.j) m.a()).g();
                TriggerType triggerType = TriggerType.AFTER;
                TriggerEvent triggerEvent = TriggerEvent.INSERT;
                aVarG.a(triggerType, triggerEvent, (Runnable) ((p193m3.j) m.a()).f33350t1.getValue());
                ((p193m3.j) m.a()).g().a(triggerType, triggerEvent, (Runnable) ((p193m3.j) m.a()).f33335o1.getValue());
                InnerFeature innerFeature = InnerFeature.MOBILE_ENGAGE;
                if (I2.a.c(innerFeature)) {
                    String str = ((p193m3.j) m.a()).o().get();
                    if (str != null) {
                        G4.b bVarB = n.b();
                        Object objNewProxyInstance = Proxy.newProxyInstance(bVarB.getClass().getClassLoader(), bVarB.getClass().getInterfaces(), new p256q2.d(bVarB));
                        if (objNewProxyInstance == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.push.PushApi");
                        }
                        ((G4.b) objNewProxyInstance).d(str, null);
                    }
                    String str2 = ((p193m3.j) m.a()).j().get();
                    String str3 = ((p193m3.j) m.a()).e().get();
                    k kVarG = ((p193m3.j) m.a()).G();
                    String str4 = ((p193m3.j) m.a()).c().get();
                    F2.c cVarI = ((p193m3.j) m.a()).i();
                    if (str3 != null || kVarG.a()) {
                        return;
                    }
                    if (str4 == null || (str2 != null && !str2.equals(cVarI.b()))) {
                        n.f33370a.getClass();
                        p178l2.b bVar = I2.a.c(innerFeature) ? ((p193m3.j) m.a()).f33362y : ((p193m3.j) m.a()).f33364z;
                        Object objNewProxyInstance2 = Proxy.newProxyInstance(bVar.getClass().getClassLoader(), bVar.getClass().getInterfaces(), new p256q2.d(bVar));
                        if (objNewProxyInstance2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.clientservice.ClientServiceApi");
                        }
                        ((p178l2.b) objNewProxyInstance2).a();
                    }
                    N3.i iVarA = n.a();
                    Object objNewProxyInstance3 = Proxy.newProxyInstance(iVarA.getClass().getClassLoader(), iVarA.getClass().getInterfaces(), new p256q2.d(iVarA));
                    if (objNewProxyInstance3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type com.emarsys.mobileengage.MobileEngageApi");
                    }
                    ((N3.i) objNewProxyInstance3).b(null);
                    return;
                }
                return;
        }
    }
}
