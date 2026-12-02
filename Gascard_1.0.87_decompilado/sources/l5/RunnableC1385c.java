package l5;

import O2.AbstractC0291n6;
import com.google.firebase.messaging.FirebaseMessaging;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: l5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1385c implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f11547H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ t3.f f11548L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ b3.j f11549M;

    public /* synthetic */ RunnableC1385c(C1386d c1386d, t3.f fVar, b3.j jVar) {
        this.f11547H = 0;
        this.f11548L = fVar;
        this.f11549M = jVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [l5.g, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        switch (this.f11547H) {
            case 0:
                t3.f fVar = this.f11548L;
                b3.j jVar = this.f11549M;
                HashMap hashMap = C1386d.f11550M;
                try {
                    fVar.a();
                    String str = fVar.f13052b;
                    fVar.a();
                    C1388f c6 = C1386d.c(fVar.f13053c);
                    fVar.a();
                    M3.a aVar = (M3.a) fVar.f13057g.get();
                    synchronized (aVar) {
                        z3 = aVar.f2117d;
                    }
                    Boolean valueOf = Boolean.valueOf(z3);
                    Map map = (Map) AbstractC0291n6.a(FlutterFirebasePluginRegistry.getPluginConstantsForFirebaseApp(fVar));
                    ?? obj = new Object();
                    if (str != null) {
                        obj.f11568a = str;
                        obj.f11569b = c6;
                        obj.f11570c = valueOf;
                        if (map != null) {
                            obj.f11571d = map;
                            jVar.b(obj);
                            return;
                        }
                        throw new IllegalStateException("Nonnull field \"pluginConstants\" is null.");
                    }
                    throw new IllegalStateException("Nonnull field \"name\" is null.");
                } catch (Exception e5) {
                    jVar.a(e5);
                    return;
                }
            case 1:
                FlutterFirebasePluginRegistry.b(this.f11548L, this.f11549M);
                return;
            default:
                t3.f fVar2 = this.f11548L;
                b3.j jVar2 = this.f11549M;
                try {
                    HashMap hashMap2 = new HashMap();
                    fVar2.a();
                    if (fVar2.f13052b.equals("[DEFAULT]")) {
                        hashMap2.put("AUTO_INIT_ENABLED", Boolean.valueOf(FirebaseMessaging.c().f7093e.e()));
                    }
                    jVar2.b(hashMap2);
                    return;
                } catch (Exception e6) {
                    jVar2.a(e6);
                    return;
                }
        }
    }

    public /* synthetic */ RunnableC1385c(t3.f fVar, b3.j jVar, int i6) {
        this.f11547H = i6;
        this.f11548L = fVar;
        this.f11549M = jVar;
    }
}
