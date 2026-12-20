package com.google.firebase.crashlytics.internal.common;

import W5.C1246k;
import android.app.Activity;
import android.graphics.Typeface;
import android.location.Location;
import androidx.camera.core.C1418e;
import com.emarsys.core.activity.ActivityLifecycleAction;
import com.emarsys.core.activity.ActivityLifecycleActionRegistry;
import com.google.firebase.messaging.FirebaseMessaging;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.core.FlutterFirebaseCorePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import kotlin.SynchronizedLazyImpl;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;
import p234oc.C3135b;
import p316te.C3289l;

/* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2457z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21641c;

    public /* synthetic */ RunnableC2457z(int i10, Object obj, Object obj2) {
        this.f21639a = i10;
        this.f21640b = obj;
        this.f21641c = obj2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        N7.a.InterfaceC0071a<T> interfaceC0071a;
        switch (this.f21639a) {
            case 0:
                B b10 = (B) this.f21640b;
                HashMap map = (HashMap) this.f21641c;
                w7.o.a aVar = b10.f21483h.f21601d.f36861d;
                synchronized (aVar) {
                    aVar.f36865a.getReference().c(map);
                    AtomicMarkableReference<p357w7.e> atomicMarkableReference = aVar.f36865a;
                    atomicMarkableReference.set(atomicMarkableReference.getReference(), true);
                    break;
                }
                aVar.a();
                return;
            case 1:
                C1246k c1246k = (C1246k) this.f21641c;
                com.google.firebase.messaging.E e10 = FirebaseMessaging.f22232n;
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f21640b;
                firebaseMessaging.getClass();
                try {
                    firebaseMessaging.a(true);
                    c1246k.b(null);
                    return;
                } catch (IOException e11) {
                    c1246k.a(e11);
                    return;
                }
            case 2:
                ((p097g2.a) this.f21640b).f27437b.success(this.f21641c);
                return;
            case 3:
                FlutterFirebaseCorePlugin.delete$lambda$0((String) this.f21640b, (C1246k) this.f21641c);
                return;
            case 4:
                FlutterFirebasePluginRegistry.lambda$getPluginConstantsForFirebaseApp$0((p183l7.f) this.f21640b, (C1246k) this.f21641c);
                return;
            case 5:
                Z2.c cVar = (Z2.c) this.f21641c;
                int i10 = cVar.f10163a;
                p162k3.a aVar2 = (p162k3.a) this.f21640b;
                aVar2.getClass();
                p162k3.e eVar = aVar2.f31029a;
                if (i10 == 408 || i10 == 429 || 400 > i10 || i10 >= 500) {
                    if (eVar != null) {
                        eVar.unlock();
                        return;
                    }
                    return;
                }
                aVar2.c(cVar);
                ArrayList arrayList = new ArrayList();
                W2.b bVar = cVar.f10169g;
                if (bVar instanceof W2.a) {
                    arrayList.addAll(Arrays.asList(((W2.a) bVar).f8810h));
                } else {
                    arrayList.add(bVar.f8817f);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    aVar2.f31031c.b(new Cc.g(8, aVar2, (String) it.next(), cVar));
                }
                if (eVar != null) {
                    eVar.unlock();
                }
                if (eVar != null) {
                    eVar.run();
                    return;
                }
                return;
            case 6:
                p224o2.a aVar3 = ((p162k3.b) this.f21640b).f31036d;
                W2.b bVar2 = (W2.b) this.f21641c;
                aVar3.a(bVar2.f8817f, new U2.a("Request expired", bVar2.f8818g.getPath()));
                return;
            case 7:
                ((p171kc.b) this.f21640b).f31093b.success((ArrayList) this.f21641c);
                return;
            case 8:
                p193m3.j jVar = ((p193m3.k) this.f21640b).f33366a;
                jVar.getClass();
                p192m2.k config = (p192m2.k) this.f21641c;
                Intrinsics.checkNotNullParameter(config, "config");
                ArrayList arrayList2 = new ArrayList();
                SynchronizedLazyImpl synchronizedLazyImpl = jVar.f33321j1;
                com.emarsys.core.storage.f fVar = (com.emarsys.core.storage.f) synchronizedLazyImpl.getValue();
                SynchronizedLazyImpl synchronizedLazyImpl2 = jVar.f33353u1;
                arrayList2.add(new D4.a(fVar, (H2.b) synchronizedLazyImpl2.getValue()));
                arrayList2.add(new D4.b((com.emarsys.core.storage.f) synchronizedLazyImpl.getValue(), (H2.b) synchronizedLazyImpl2.getValue()));
                arrayList2.add(new p274r4.g("refreshToken", (com.emarsys.core.storage.i) jVar.f33290X.getValue(), jVar.I()));
                arrayList2.add((p274r4.g) jVar.f33309f1.getValue());
                arrayList2.add(new p274r4.f(jVar.c(), jVar.I()));
                arrayList2.add(new p274r4.a(jVar.i(), jVar.j()));
                arrayList2.add(new p274r4.e(jVar.B()));
                SynchronizedLazyImpl synchronizedLazyImpl3 = jVar.f33305e0;
                C2.c cVar2 = (C2.c) synchronizedLazyImpl3.getValue();
                SynchronizedLazyImpl synchronizedLazyImpl4 = jVar.f33302d0;
                arrayList2.add(new p274r4.c(cVar2, (C2.c) synchronizedLazyImpl4.getValue(), jVar.I()));
                arrayList2.add(new p274r4.d((C2.c) synchronizedLazyImpl3.getValue(), (C2.c) synchronizedLazyImpl4.getValue(), jVar.I()));
                arrayList2.add(new p274r4.h(new p194m4.a(config.f33201a, jVar.k(), (Y3.a) jVar.f33293Y0.getValue(), jVar.f33307f), (C2.c) synchronizedLazyImpl3.getValue(), jVar.k(), jVar.M(), jVar.f33307f));
                arrayList2.add(new p274r4.b((com.emarsys.core.storage.i) jVar.f33329m0.getValue(), jVar.I()));
                Z2.b bVar3 = (Z2.b) jVar.f33248C.getValue();
                bVar3.getClass();
                bVar3.f10162a.addAll(arrayList2);
                return;
            case 9:
                p207n1.n this$0 = (p207n1.n) this.f21640b;
                String[] tables = (String[]) this.f21641c;
                int i11 = n1.n.b.f33517f;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(tables, "$tables");
                p207n1.l lVar = this$0.f33507b;
                String[] tables2 = (String[]) Arrays.copyOf(tables, tables.length);
                lVar.getClass();
                Intrinsics.checkNotNullParameter(tables2, "tables");
                synchronized (lVar.f33490k) {
                    try {
                        Iterator<Map.Entry<n1.l.c, n1.l.d>> it2 = lVar.f33490k.iterator();
                        while (true) {
                            s.b.e eVar2 = (s.b.e) it2;
                            if (eVar2.hasNext()) {
                                Map.Entry entry = (Map.Entry) eVar2.next();
                                Intrinsics.checkNotNullExpressionValue(entry, "(observer, wrapper)");
                                n1.l.c cVar3 = (n1.l.c) entry.getKey();
                                n1.l.d dVar = (n1.l.d) entry.getValue();
                                cVar3.getClass();
                                if (!(cVar3 instanceof n1.n.a)) {
                                    dVar.b(tables2);
                                }
                            } else {
                                Unit unit = Unit.f31176a;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 10:
                Exception exc = (Exception) this.f21640b;
                boolean z10 = exc instanceof C3135b;
                MethodChannel.Result result = (MethodChannel.Result) this.f21641c;
                if (z10) {
                    result.error("MOBILE_SCANNER_ALREADY_STARTED_ERROR", "The scanner was already started.", null);
                    return;
                }
                if (exc instanceof p234oc.g) {
                    result.error("MOBILE_SCANNER_CAMERA_ERROR", "An error occurred when opening the camera.", null);
                    return;
                } else if (exc instanceof p234oc.z) {
                    result.error("MOBILE_SCANNER_NO_CAMERA_ERROR", "No cameras available.", null);
                    return;
                } else {
                    result.error("MOBILE_SCANNER_GENERIC_ERROR", "An unknown error occurred.", null);
                    return;
                }
            case 11:
                ActivityLifecycleActionRegistry activityLifecycleActionRegistry = (ActivityLifecycleActionRegistry) this.f21640b;
                ArrayList arrayList3 = activityLifecycleActionRegistry.f16964d;
                arrayList3.add((p020b4.j) this.f21641c);
                Activity activityA = activityLifecycleActionRegistry.f16962b.a();
                if (activityA == null || arrayList3.isEmpty()) {
                    return;
                }
                Iterator it3 = CollectionsKt.i0(arrayList3).iterator();
                while (it3.hasNext()) {
                    ((ActivityLifecycleAction) it3.next()).b(activityA);
                }
                arrayList3.clear();
                return;
            case 12:
                p261q7.q qVar = (p261q7.q) this.f21640b;
                N7.b<T> bVar4 = (N7.b) this.f21641c;
                if (qVar.f35256b != p261q7.q.f35254d) {
                    throw new IllegalStateException("provide() can be called only once.");
                }
                synchronized (qVar) {
                    interfaceC0071a = qVar.f35255a;
                    qVar.f35255a = null;
                    qVar.f35256b = bVar4;
                    break;
                }
                interfaceC0071a.a(bVar4);
                return;
            case 13:
                ((t0.g.e) this.f21640b).c((Typeface) this.f21641c);
                return;
            case 14:
                int i12 = p332ue.d.f36577g;
                ((C3289l) this.f21640b).h((p332ue.d) this.f21641c, Unit.f31176a);
                return;
            case 15:
                x.l.b bVar5 = p364x.l.f37240i;
                ((D0.a) this.f21640b).accept((C1418e) this.f21641c);
                return;
            case 16:
                t2.c.a aVar4 = p304t2.c.f36034c;
                ArrayList arrayList4 = (ArrayList) this.f21641c;
                aVar4.getClass();
                ((p304t2.b) this.f21640b).a(new p304t2.c(arrayList4, null));
                return;
            case 17:
                y0.c.d dVar2 = (y0.c.d) this.f21640b;
                Location location = (Location) this.f21641c;
                p381y0.c.C0499c c0499c = dVar2.f37641a;
                if (c0499c == null) {
                    return;
                }
                c0499c.f37640b.onLocationChanged(location);
                return;
            default:
                Long l9 = (Long) this.f21640b;
                if (l9 != null) {
                    ((p384y3.a) this.f21641c).f37797a.edit().putLong("callback_handle", l9.longValue()).commit();
                    return;
                }
                return;
        }
    }
}
