package l5;

import O2.AbstractC0291n6;
import O3.y;
import g5.InterfaceC1008b;
import g5.InterfaceC1012f;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import io.flutter.plugins.googlemaps.A;
import io.sentry.android.core.Z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface k {
    static void a(InterfaceC1012f interfaceC1012f, final C1386d c1386d) {
        l lVar = l.f11576d;
        Object obj = null;
        y yVar = new y((Object) interfaceC1012f, "dev.flutter.pigeon.firebase_core_platform_interface.FirebaseCoreHostApi.initializeApp", (Object) lVar, obj);
        if (c1386d != null) {
            final int i6 = 0;
            yVar.J(new InterfaceC1008b(c1386d) { // from class: l5.j

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ k f11575L;

                {
                    this.f11575L = c1386d;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar) {
                    switch (i6) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            String str = (String) arrayList2.get(0);
                            C1388f c1388f = (C1388f) arrayList2.get(1);
                            A a6 = new A(arrayList, aVar, 12);
                            C1386d c1386d2 = (C1386d) this.f11575L;
                            c1386d2.getClass();
                            b3.j jVar = new b3.j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new E1.i(c1386d2, c1388f, str, jVar, 9));
                            jVar.f6233a.h(new Z(17, a6));
                            return;
                        case 1:
                            A a7 = new A(new ArrayList(), aVar, 13);
                            final C1386d c1386d3 = (C1386d) this.f11575L;
                            c1386d3.getClass();
                            final b3.j jVar2 = new b3.j();
                            final int i7 = 1;
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: l5.b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ArrayList arrayList3;
                                    switch (i7) {
                                        case 0:
                                            C1386d c1386d4 = c1386d3;
                                            b3.j jVar3 = jVar2;
                                            HashMap hashMap = C1386d.f11550M;
                                            c1386d4.getClass();
                                            try {
                                                t3.h a8 = t3.h.a(c1386d4.f11551H);
                                                if (a8 == null) {
                                                    jVar3.a(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
                                                } else {
                                                    jVar3.b(C1386d.c(a8));
                                                }
                                                return;
                                            } catch (Exception e5) {
                                                jVar3.a(e5);
                                                return;
                                            }
                                        default:
                                            C1386d c1386d5 = c1386d3;
                                            b3.j jVar4 = jVar2;
                                            HashMap hashMap2 = C1386d.f11550M;
                                            c1386d5.getClass();
                                            try {
                                                if (!c1386d5.f11552L) {
                                                    c1386d5.f11552L = true;
                                                } else {
                                                    AbstractC0291n6.a(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
                                                }
                                                synchronized (t3.f.f13049k) {
                                                    arrayList3 = new ArrayList(t3.f.f13050l.values());
                                                }
                                                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                                                Iterator it = arrayList3.iterator();
                                                while (it.hasNext()) {
                                                    t3.f fVar = (t3.f) it.next();
                                                    b3.j jVar5 = new b3.j();
                                                    FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1385c(c1386d5, fVar, jVar5));
                                                    arrayList4.add((C1389g) AbstractC0291n6.a(jVar5.f6233a));
                                                }
                                                jVar4.b(arrayList4);
                                                return;
                                            } catch (Exception e6) {
                                                jVar4.a(e6);
                                                return;
                                            }
                                    }
                                }
                            });
                            jVar2.f6233a.h(new Z(17, a7));
                            return;
                        default:
                            A a8 = new A(new ArrayList(), aVar, 14);
                            final C1386d c1386d4 = (C1386d) this.f11575L;
                            c1386d4.getClass();
                            final b3.j jVar3 = new b3.j();
                            final int i8 = 0;
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: l5.b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ArrayList arrayList3;
                                    switch (i8) {
                                        case 0:
                                            C1386d c1386d42 = c1386d4;
                                            b3.j jVar32 = jVar3;
                                            HashMap hashMap = C1386d.f11550M;
                                            c1386d42.getClass();
                                            try {
                                                t3.h a82 = t3.h.a(c1386d42.f11551H);
                                                if (a82 == null) {
                                                    jVar32.a(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
                                                } else {
                                                    jVar32.b(C1386d.c(a82));
                                                }
                                                return;
                                            } catch (Exception e5) {
                                                jVar32.a(e5);
                                                return;
                                            }
                                        default:
                                            C1386d c1386d5 = c1386d4;
                                            b3.j jVar4 = jVar3;
                                            HashMap hashMap2 = C1386d.f11550M;
                                            c1386d5.getClass();
                                            try {
                                                if (!c1386d5.f11552L) {
                                                    c1386d5.f11552L = true;
                                                } else {
                                                    AbstractC0291n6.a(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
                                                }
                                                synchronized (t3.f.f13049k) {
                                                    arrayList3 = new ArrayList(t3.f.f13050l.values());
                                                }
                                                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                                                Iterator it = arrayList3.iterator();
                                                while (it.hasNext()) {
                                                    t3.f fVar = (t3.f) it.next();
                                                    b3.j jVar5 = new b3.j();
                                                    FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1385c(c1386d5, fVar, jVar5));
                                                    arrayList4.add((C1389g) AbstractC0291n6.a(jVar5.f6233a));
                                                }
                                                jVar4.b(arrayList4);
                                                return;
                                            } catch (Exception e6) {
                                                jVar4.a(e6);
                                                return;
                                            }
                                    }
                                }
                            });
                            jVar3.f6233a.h(new Z(17, a8));
                            return;
                    }
                }
            });
        } else {
            yVar.J(null);
        }
        y yVar2 = new y((Object) interfaceC1012f, "dev.flutter.pigeon.firebase_core_platform_interface.FirebaseCoreHostApi.initializeCore", (Object) lVar, obj);
        if (c1386d != null) {
            final int i7 = 1;
            yVar2.J(new InterfaceC1008b(c1386d) { // from class: l5.j

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ k f11575L;

                {
                    this.f11575L = c1386d;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar) {
                    switch (i7) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            String str = (String) arrayList2.get(0);
                            C1388f c1388f = (C1388f) arrayList2.get(1);
                            A a6 = new A(arrayList, aVar, 12);
                            C1386d c1386d2 = (C1386d) this.f11575L;
                            c1386d2.getClass();
                            b3.j jVar = new b3.j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new E1.i(c1386d2, c1388f, str, jVar, 9));
                            jVar.f6233a.h(new Z(17, a6));
                            return;
                        case 1:
                            A a7 = new A(new ArrayList(), aVar, 13);
                            final C1386d c1386d3 = (C1386d) this.f11575L;
                            c1386d3.getClass();
                            final b3.j jVar2 = new b3.j();
                            final int i72 = 1;
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: l5.b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ArrayList arrayList3;
                                    switch (i72) {
                                        case 0:
                                            C1386d c1386d42 = c1386d3;
                                            b3.j jVar32 = jVar2;
                                            HashMap hashMap = C1386d.f11550M;
                                            c1386d42.getClass();
                                            try {
                                                t3.h a82 = t3.h.a(c1386d42.f11551H);
                                                if (a82 == null) {
                                                    jVar32.a(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
                                                } else {
                                                    jVar32.b(C1386d.c(a82));
                                                }
                                                return;
                                            } catch (Exception e5) {
                                                jVar32.a(e5);
                                                return;
                                            }
                                        default:
                                            C1386d c1386d5 = c1386d3;
                                            b3.j jVar4 = jVar2;
                                            HashMap hashMap2 = C1386d.f11550M;
                                            c1386d5.getClass();
                                            try {
                                                if (!c1386d5.f11552L) {
                                                    c1386d5.f11552L = true;
                                                } else {
                                                    AbstractC0291n6.a(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
                                                }
                                                synchronized (t3.f.f13049k) {
                                                    arrayList3 = new ArrayList(t3.f.f13050l.values());
                                                }
                                                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                                                Iterator it = arrayList3.iterator();
                                                while (it.hasNext()) {
                                                    t3.f fVar = (t3.f) it.next();
                                                    b3.j jVar5 = new b3.j();
                                                    FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1385c(c1386d5, fVar, jVar5));
                                                    arrayList4.add((C1389g) AbstractC0291n6.a(jVar5.f6233a));
                                                }
                                                jVar4.b(arrayList4);
                                                return;
                                            } catch (Exception e6) {
                                                jVar4.a(e6);
                                                return;
                                            }
                                    }
                                }
                            });
                            jVar2.f6233a.h(new Z(17, a7));
                            return;
                        default:
                            A a8 = new A(new ArrayList(), aVar, 14);
                            final C1386d c1386d4 = (C1386d) this.f11575L;
                            c1386d4.getClass();
                            final b3.j jVar3 = new b3.j();
                            final int i8 = 0;
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: l5.b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ArrayList arrayList3;
                                    switch (i8) {
                                        case 0:
                                            C1386d c1386d42 = c1386d4;
                                            b3.j jVar32 = jVar3;
                                            HashMap hashMap = C1386d.f11550M;
                                            c1386d42.getClass();
                                            try {
                                                t3.h a82 = t3.h.a(c1386d42.f11551H);
                                                if (a82 == null) {
                                                    jVar32.a(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
                                                } else {
                                                    jVar32.b(C1386d.c(a82));
                                                }
                                                return;
                                            } catch (Exception e5) {
                                                jVar32.a(e5);
                                                return;
                                            }
                                        default:
                                            C1386d c1386d5 = c1386d4;
                                            b3.j jVar4 = jVar3;
                                            HashMap hashMap2 = C1386d.f11550M;
                                            c1386d5.getClass();
                                            try {
                                                if (!c1386d5.f11552L) {
                                                    c1386d5.f11552L = true;
                                                } else {
                                                    AbstractC0291n6.a(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
                                                }
                                                synchronized (t3.f.f13049k) {
                                                    arrayList3 = new ArrayList(t3.f.f13050l.values());
                                                }
                                                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                                                Iterator it = arrayList3.iterator();
                                                while (it.hasNext()) {
                                                    t3.f fVar = (t3.f) it.next();
                                                    b3.j jVar5 = new b3.j();
                                                    FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1385c(c1386d5, fVar, jVar5));
                                                    arrayList4.add((C1389g) AbstractC0291n6.a(jVar5.f6233a));
                                                }
                                                jVar4.b(arrayList4);
                                                return;
                                            } catch (Exception e6) {
                                                jVar4.a(e6);
                                                return;
                                            }
                                    }
                                }
                            });
                            jVar3.f6233a.h(new Z(17, a8));
                            return;
                    }
                }
            });
        } else {
            yVar2.J(null);
        }
        y yVar3 = new y((Object) interfaceC1012f, "dev.flutter.pigeon.firebase_core_platform_interface.FirebaseCoreHostApi.optionsFromResource", (Object) lVar, obj);
        if (c1386d != null) {
            final int i8 = 2;
            yVar3.J(new InterfaceC1008b(c1386d) { // from class: l5.j

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ k f11575L;

                {
                    this.f11575L = c1386d;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar) {
                    switch (i8) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            String str = (String) arrayList2.get(0);
                            C1388f c1388f = (C1388f) arrayList2.get(1);
                            A a6 = new A(arrayList, aVar, 12);
                            C1386d c1386d2 = (C1386d) this.f11575L;
                            c1386d2.getClass();
                            b3.j jVar = new b3.j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new E1.i(c1386d2, c1388f, str, jVar, 9));
                            jVar.f6233a.h(new Z(17, a6));
                            return;
                        case 1:
                            A a7 = new A(new ArrayList(), aVar, 13);
                            final C1386d c1386d3 = (C1386d) this.f11575L;
                            c1386d3.getClass();
                            final b3.j jVar2 = new b3.j();
                            final int i72 = 1;
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: l5.b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ArrayList arrayList3;
                                    switch (i72) {
                                        case 0:
                                            C1386d c1386d42 = c1386d3;
                                            b3.j jVar32 = jVar2;
                                            HashMap hashMap = C1386d.f11550M;
                                            c1386d42.getClass();
                                            try {
                                                t3.h a82 = t3.h.a(c1386d42.f11551H);
                                                if (a82 == null) {
                                                    jVar32.a(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
                                                } else {
                                                    jVar32.b(C1386d.c(a82));
                                                }
                                                return;
                                            } catch (Exception e5) {
                                                jVar32.a(e5);
                                                return;
                                            }
                                        default:
                                            C1386d c1386d5 = c1386d3;
                                            b3.j jVar4 = jVar2;
                                            HashMap hashMap2 = C1386d.f11550M;
                                            c1386d5.getClass();
                                            try {
                                                if (!c1386d5.f11552L) {
                                                    c1386d5.f11552L = true;
                                                } else {
                                                    AbstractC0291n6.a(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
                                                }
                                                synchronized (t3.f.f13049k) {
                                                    arrayList3 = new ArrayList(t3.f.f13050l.values());
                                                }
                                                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                                                Iterator it = arrayList3.iterator();
                                                while (it.hasNext()) {
                                                    t3.f fVar = (t3.f) it.next();
                                                    b3.j jVar5 = new b3.j();
                                                    FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1385c(c1386d5, fVar, jVar5));
                                                    arrayList4.add((C1389g) AbstractC0291n6.a(jVar5.f6233a));
                                                }
                                                jVar4.b(arrayList4);
                                                return;
                                            } catch (Exception e6) {
                                                jVar4.a(e6);
                                                return;
                                            }
                                    }
                                }
                            });
                            jVar2.f6233a.h(new Z(17, a7));
                            return;
                        default:
                            A a8 = new A(new ArrayList(), aVar, 14);
                            final C1386d c1386d4 = (C1386d) this.f11575L;
                            c1386d4.getClass();
                            final b3.j jVar3 = new b3.j();
                            final int i82 = 0;
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: l5.b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ArrayList arrayList3;
                                    switch (i82) {
                                        case 0:
                                            C1386d c1386d42 = c1386d4;
                                            b3.j jVar32 = jVar3;
                                            HashMap hashMap = C1386d.f11550M;
                                            c1386d42.getClass();
                                            try {
                                                t3.h a82 = t3.h.a(c1386d42.f11551H);
                                                if (a82 == null) {
                                                    jVar32.a(new Exception("Failed to load FirebaseOptions from resource. Check that you have defined values.xml correctly."));
                                                } else {
                                                    jVar32.b(C1386d.c(a82));
                                                }
                                                return;
                                            } catch (Exception e5) {
                                                jVar32.a(e5);
                                                return;
                                            }
                                        default:
                                            C1386d c1386d5 = c1386d4;
                                            b3.j jVar4 = jVar3;
                                            HashMap hashMap2 = C1386d.f11550M;
                                            c1386d5.getClass();
                                            try {
                                                if (!c1386d5.f11552L) {
                                                    c1386d5.f11552L = true;
                                                } else {
                                                    AbstractC0291n6.a(FlutterFirebasePluginRegistry.didReinitializeFirebaseCore());
                                                }
                                                synchronized (t3.f.f13049k) {
                                                    arrayList3 = new ArrayList(t3.f.f13050l.values());
                                                }
                                                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                                                Iterator it = arrayList3.iterator();
                                                while (it.hasNext()) {
                                                    t3.f fVar = (t3.f) it.next();
                                                    b3.j jVar5 = new b3.j();
                                                    FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1385c(c1386d5, fVar, jVar5));
                                                    arrayList4.add((C1389g) AbstractC0291n6.a(jVar5.f6233a));
                                                }
                                                jVar4.b(arrayList4);
                                                return;
                                            } catch (Exception e6) {
                                                jVar4.a(e6);
                                                return;
                                            }
                                    }
                                }
                            });
                            jVar3.f6233a.h(new Z(17, a8));
                            return;
                    }
                }
            });
        } else {
            yVar3.J(null);
        }
    }
}
