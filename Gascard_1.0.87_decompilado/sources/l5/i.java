package l5;

import O3.y;
import g5.InterfaceC1008b;
import g5.InterfaceC1012f;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.googlemaps.A;
import io.sentry.android.core.Z;
import java.util.ArrayList;
import java.util.HashMap;
import u2.ComponentCallbacks2C1805d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface i {
    static void b(InterfaceC1012f interfaceC1012f, final C1386d c1386d) {
        l lVar = l.f11576d;
        Object obj = null;
        y yVar = new y((Object) interfaceC1012f, "dev.flutter.pigeon.firebase_core_platform_interface.FirebaseAppHostApi.setAutomaticDataCollectionEnabled", (Object) lVar, obj);
        if (c1386d != null) {
            final int i6 = 0;
            yVar.J(new InterfaceC1008b(c1386d) { // from class: l5.h

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ i f11573L;

                {
                    this.f11573L = c1386d;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar) {
                    switch (i6) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            final String str = (String) arrayList2.get(0);
                            final Boolean bool = (Boolean) arrayList2.get(1);
                            A a6 = new A(arrayList, aVar, 9);
                            ((C1386d) this.f11573L).getClass();
                            final b3.j jVar = new b3.j();
                            final int i7 = 1;
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: l5.a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i8 = i7;
                                    b3.j jVar2 = jVar;
                                    Boolean bool2 = bool;
                                    String str2 = str;
                                    switch (i8) {
                                        case 0:
                                            HashMap hashMap = C1386d.f11550M;
                                            try {
                                                t3.f e5 = t3.f.e(str2);
                                                boolean booleanValue = bool2.booleanValue();
                                                e5.a();
                                                if (e5.f13055e.compareAndSet(!booleanValue, booleanValue)) {
                                                    boolean z3 = ComponentCallbacks2C1805d.f13511X.f13512H.get();
                                                    if (booleanValue && z3) {
                                                        e5.j(true);
                                                    } else if (!booleanValue && z3) {
                                                        e5.j(false);
                                                    }
                                                }
                                                jVar2.b(null);
                                                return;
                                            } catch (Exception e6) {
                                                jVar2.a(e6);
                                                return;
                                            }
                                        default:
                                            HashMap hashMap2 = C1386d.f11550M;
                                            try {
                                                t3.f.e(str2).k(bool2);
                                                jVar2.b(null);
                                                return;
                                            } catch (Exception e7) {
                                                jVar2.a(e7);
                                                return;
                                            }
                                    }
                                }
                            });
                            jVar.f6233a.h(new Z(16, a6));
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            final String str2 = (String) arrayList4.get(0);
                            final Boolean bool2 = (Boolean) arrayList4.get(1);
                            A a7 = new A(arrayList3, aVar, 10);
                            ((C1386d) this.f11573L).getClass();
                            final b3.j jVar2 = new b3.j();
                            final int i8 = 0;
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: l5.a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i82 = i8;
                                    b3.j jVar22 = jVar2;
                                    Boolean bool22 = bool2;
                                    String str22 = str2;
                                    switch (i82) {
                                        case 0:
                                            HashMap hashMap = C1386d.f11550M;
                                            try {
                                                t3.f e5 = t3.f.e(str22);
                                                boolean booleanValue = bool22.booleanValue();
                                                e5.a();
                                                if (e5.f13055e.compareAndSet(!booleanValue, booleanValue)) {
                                                    boolean z3 = ComponentCallbacks2C1805d.f13511X.f13512H.get();
                                                    if (booleanValue && z3) {
                                                        e5.j(true);
                                                    } else if (!booleanValue && z3) {
                                                        e5.j(false);
                                                    }
                                                }
                                                jVar22.b(null);
                                                return;
                                            } catch (Exception e6) {
                                                jVar22.a(e6);
                                                return;
                                            }
                                        default:
                                            HashMap hashMap2 = C1386d.f11550M;
                                            try {
                                                t3.f.e(str22).k(bool22);
                                                jVar22.b(null);
                                                return;
                                            } catch (Exception e7) {
                                                jVar22.a(e7);
                                                return;
                                            }
                                    }
                                }
                            });
                            jVar2.f6233a.h(new Z(16, a7));
                            return;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            String str3 = (String) ((ArrayList) obj2).get(0);
                            A a8 = new A(arrayList5, aVar, 11);
                            ((C1386d) this.f11573L).getClass();
                            b3.j jVar3 = new b3.j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new U1.y(str3, 24, jVar3));
                            jVar3.f6233a.h(new Z(16, a8));
                            return;
                    }
                }
            });
        } else {
            yVar.J(null);
        }
        y yVar2 = new y((Object) interfaceC1012f, "dev.flutter.pigeon.firebase_core_platform_interface.FirebaseAppHostApi.setAutomaticResourceManagementEnabled", (Object) lVar, obj);
        if (c1386d != null) {
            final int i7 = 1;
            yVar2.J(new InterfaceC1008b(c1386d) { // from class: l5.h

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ i f11573L;

                {
                    this.f11573L = c1386d;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar) {
                    switch (i7) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            final String str = (String) arrayList2.get(0);
                            final Boolean bool = (Boolean) arrayList2.get(1);
                            A a6 = new A(arrayList, aVar, 9);
                            ((C1386d) this.f11573L).getClass();
                            final b3.j jVar = new b3.j();
                            final int i72 = 1;
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: l5.a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i82 = i72;
                                    b3.j jVar22 = jVar;
                                    Boolean bool22 = bool;
                                    String str22 = str;
                                    switch (i82) {
                                        case 0:
                                            HashMap hashMap = C1386d.f11550M;
                                            try {
                                                t3.f e5 = t3.f.e(str22);
                                                boolean booleanValue = bool22.booleanValue();
                                                e5.a();
                                                if (e5.f13055e.compareAndSet(!booleanValue, booleanValue)) {
                                                    boolean z3 = ComponentCallbacks2C1805d.f13511X.f13512H.get();
                                                    if (booleanValue && z3) {
                                                        e5.j(true);
                                                    } else if (!booleanValue && z3) {
                                                        e5.j(false);
                                                    }
                                                }
                                                jVar22.b(null);
                                                return;
                                            } catch (Exception e6) {
                                                jVar22.a(e6);
                                                return;
                                            }
                                        default:
                                            HashMap hashMap2 = C1386d.f11550M;
                                            try {
                                                t3.f.e(str22).k(bool22);
                                                jVar22.b(null);
                                                return;
                                            } catch (Exception e7) {
                                                jVar22.a(e7);
                                                return;
                                            }
                                    }
                                }
                            });
                            jVar.f6233a.h(new Z(16, a6));
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            final String str2 = (String) arrayList4.get(0);
                            final Boolean bool2 = (Boolean) arrayList4.get(1);
                            A a7 = new A(arrayList3, aVar, 10);
                            ((C1386d) this.f11573L).getClass();
                            final b3.j jVar2 = new b3.j();
                            final int i8 = 0;
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: l5.a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i82 = i8;
                                    b3.j jVar22 = jVar2;
                                    Boolean bool22 = bool2;
                                    String str22 = str2;
                                    switch (i82) {
                                        case 0:
                                            HashMap hashMap = C1386d.f11550M;
                                            try {
                                                t3.f e5 = t3.f.e(str22);
                                                boolean booleanValue = bool22.booleanValue();
                                                e5.a();
                                                if (e5.f13055e.compareAndSet(!booleanValue, booleanValue)) {
                                                    boolean z3 = ComponentCallbacks2C1805d.f13511X.f13512H.get();
                                                    if (booleanValue && z3) {
                                                        e5.j(true);
                                                    } else if (!booleanValue && z3) {
                                                        e5.j(false);
                                                    }
                                                }
                                                jVar22.b(null);
                                                return;
                                            } catch (Exception e6) {
                                                jVar22.a(e6);
                                                return;
                                            }
                                        default:
                                            HashMap hashMap2 = C1386d.f11550M;
                                            try {
                                                t3.f.e(str22).k(bool22);
                                                jVar22.b(null);
                                                return;
                                            } catch (Exception e7) {
                                                jVar22.a(e7);
                                                return;
                                            }
                                    }
                                }
                            });
                            jVar2.f6233a.h(new Z(16, a7));
                            return;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            String str3 = (String) ((ArrayList) obj2).get(0);
                            A a8 = new A(arrayList5, aVar, 11);
                            ((C1386d) this.f11573L).getClass();
                            b3.j jVar3 = new b3.j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new U1.y(str3, 24, jVar3));
                            jVar3.f6233a.h(new Z(16, a8));
                            return;
                    }
                }
            });
        } else {
            yVar2.J(null);
        }
        y yVar3 = new y((Object) interfaceC1012f, "dev.flutter.pigeon.firebase_core_platform_interface.FirebaseAppHostApi.delete", (Object) lVar, obj);
        if (c1386d != null) {
            final int i8 = 2;
            yVar3.J(new InterfaceC1008b(c1386d) { // from class: l5.h

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ i f11573L;

                {
                    this.f11573L = c1386d;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar) {
                    switch (i8) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            final String str = (String) arrayList2.get(0);
                            final Boolean bool = (Boolean) arrayList2.get(1);
                            A a6 = new A(arrayList, aVar, 9);
                            ((C1386d) this.f11573L).getClass();
                            final b3.j jVar = new b3.j();
                            final int i72 = 1;
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: l5.a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i82 = i72;
                                    b3.j jVar22 = jVar;
                                    Boolean bool22 = bool;
                                    String str22 = str;
                                    switch (i82) {
                                        case 0:
                                            HashMap hashMap = C1386d.f11550M;
                                            try {
                                                t3.f e5 = t3.f.e(str22);
                                                boolean booleanValue = bool22.booleanValue();
                                                e5.a();
                                                if (e5.f13055e.compareAndSet(!booleanValue, booleanValue)) {
                                                    boolean z3 = ComponentCallbacks2C1805d.f13511X.f13512H.get();
                                                    if (booleanValue && z3) {
                                                        e5.j(true);
                                                    } else if (!booleanValue && z3) {
                                                        e5.j(false);
                                                    }
                                                }
                                                jVar22.b(null);
                                                return;
                                            } catch (Exception e6) {
                                                jVar22.a(e6);
                                                return;
                                            }
                                        default:
                                            HashMap hashMap2 = C1386d.f11550M;
                                            try {
                                                t3.f.e(str22).k(bool22);
                                                jVar22.b(null);
                                                return;
                                            } catch (Exception e7) {
                                                jVar22.a(e7);
                                                return;
                                            }
                                    }
                                }
                            });
                            jVar.f6233a.h(new Z(16, a6));
                            return;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            final String str2 = (String) arrayList4.get(0);
                            final Boolean bool2 = (Boolean) arrayList4.get(1);
                            A a7 = new A(arrayList3, aVar, 10);
                            ((C1386d) this.f11573L).getClass();
                            final b3.j jVar2 = new b3.j();
                            final int i82 = 0;
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: l5.a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i822 = i82;
                                    b3.j jVar22 = jVar2;
                                    Boolean bool22 = bool2;
                                    String str22 = str2;
                                    switch (i822) {
                                        case 0:
                                            HashMap hashMap = C1386d.f11550M;
                                            try {
                                                t3.f e5 = t3.f.e(str22);
                                                boolean booleanValue = bool22.booleanValue();
                                                e5.a();
                                                if (e5.f13055e.compareAndSet(!booleanValue, booleanValue)) {
                                                    boolean z3 = ComponentCallbacks2C1805d.f13511X.f13512H.get();
                                                    if (booleanValue && z3) {
                                                        e5.j(true);
                                                    } else if (!booleanValue && z3) {
                                                        e5.j(false);
                                                    }
                                                }
                                                jVar22.b(null);
                                                return;
                                            } catch (Exception e6) {
                                                jVar22.a(e6);
                                                return;
                                            }
                                        default:
                                            HashMap hashMap2 = C1386d.f11550M;
                                            try {
                                                t3.f.e(str22).k(bool22);
                                                jVar22.b(null);
                                                return;
                                            } catch (Exception e7) {
                                                jVar22.a(e7);
                                                return;
                                            }
                                    }
                                }
                            });
                            jVar2.f6233a.h(new Z(16, a7));
                            return;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            String str3 = (String) ((ArrayList) obj2).get(0);
                            A a8 = new A(arrayList5, aVar, 11);
                            ((C1386d) this.f11573L).getClass();
                            b3.j jVar3 = new b3.j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new U1.y(str3, 24, jVar3));
                            jVar3.f6233a.h(new Z(16, a8));
                            return;
                    }
                }
            });
        } else {
            yVar3.J(null);
        }
    }
}
