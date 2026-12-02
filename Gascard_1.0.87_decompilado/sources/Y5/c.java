package Y5;

import B.AbstractC0025m0;
import G5.i;
import O2.I7;
import O2.S5;
import O2.U7;
import O3.y;
import X2.AbstractC0648a;
import android.app.Activity;
import g5.InterfaceC1008b;
import g5.InterfaceC1012f;
import java.util.List;
import s5.C1682j;
import t2.AbstractC1711g;
import t2.C1710f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ c f5297a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final C1682j f5298b = I7.b(new Q4.b(1));

    public static void a(c cVar, InterfaceC1012f interfaceC1012f, final a aVar) {
        cVar.getClass();
        i.f("binaryMessenger", interfaceC1012f);
        String str = "";
        if ("".length() > 0) {
            str = ".".concat("");
        }
        String C6 = AbstractC0025m0.C("dev.flutter.pigeon.flutter_google_wallet.GoogleWalletApi.initWalletClient", str);
        C1682j c1682j = f5298b;
        Object obj = null;
        y yVar = new y((Object) interfaceC1012f, C6, c1682j.getValue(), obj);
        if (aVar != null) {
            final int i6 = 0;
            yVar.J(new InterfaceC1008b() { // from class: Y5.b
                /* JADX WARN: Type inference failed for: r0v2, types: [t2.g, Q2.g] */
                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar2) {
                    List a6;
                    List a7;
                    List a8;
                    List a9;
                    switch (i6) {
                        case 0:
                            try {
                                a aVar3 = (a) aVar;
                                Activity activity = aVar3.f5293H;
                                if (activity != null) {
                                    aVar3.f5294L = new AbstractC1711g(activity, activity, AbstractC0648a.f5067a, null, C1710f.f13021c);
                                }
                                a6 = U7.a(null);
                            } catch (Throwable th) {
                                a6 = S5.a(th);
                            }
                            aVar2.K(a6);
                            return;
                        case 1:
                            try {
                                a7 = U7.a(Boolean.valueOf(((a) aVar).a()));
                            } catch (Throwable th2) {
                                a7 = S5.a(th2);
                            }
                            aVar2.K(a7);
                            return;
                        case 2:
                            d dVar = aVar;
                            i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj2);
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            i.d("null cannot be cast to non-null type kotlin.String", obj3);
                            String str2 = (String) obj3;
                            Object obj4 = list.get(1);
                            i.d("null cannot be cast to non-null type kotlin.Long", obj4);
                            try {
                                ((a) dVar).b(str2, ((Long) obj4).longValue());
                                a8 = U7.a(null);
                            } catch (Throwable th3) {
                                a8 = S5.a(th3);
                            }
                            aVar2.K(a8);
                            return;
                        default:
                            d dVar2 = aVar;
                            i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj2);
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            i.d("null cannot be cast to non-null type kotlin.String", obj5);
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            i.d("null cannot be cast to non-null type kotlin.Long", obj6);
                            try {
                                ((a) dVar2).c(str3, ((Long) obj6).longValue());
                                a9 = U7.a(null);
                            } catch (Throwable th4) {
                                a9 = S5.a(th4);
                            }
                            aVar2.K(a9);
                            return;
                    }
                }
            });
        } else {
            yVar.J(null);
        }
        y yVar2 = new y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.flutter_google_wallet.GoogleWalletApi.getWalletApiAvailabilityStatus", str), c1682j.getValue(), (Object) interfaceC1012f.e());
        if (aVar != null) {
            final int i7 = 1;
            yVar2.J(new InterfaceC1008b() { // from class: Y5.b
                /* JADX WARN: Type inference failed for: r0v2, types: [t2.g, Q2.g] */
                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar2) {
                    List a6;
                    List a7;
                    List a8;
                    List a9;
                    switch (i7) {
                        case 0:
                            try {
                                a aVar3 = (a) aVar;
                                Activity activity = aVar3.f5293H;
                                if (activity != null) {
                                    aVar3.f5294L = new AbstractC1711g(activity, activity, AbstractC0648a.f5067a, null, C1710f.f13021c);
                                }
                                a6 = U7.a(null);
                            } catch (Throwable th) {
                                a6 = S5.a(th);
                            }
                            aVar2.K(a6);
                            return;
                        case 1:
                            try {
                                a7 = U7.a(Boolean.valueOf(((a) aVar).a()));
                            } catch (Throwable th2) {
                                a7 = S5.a(th2);
                            }
                            aVar2.K(a7);
                            return;
                        case 2:
                            d dVar = aVar;
                            i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj2);
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            i.d("null cannot be cast to non-null type kotlin.String", obj3);
                            String str2 = (String) obj3;
                            Object obj4 = list.get(1);
                            i.d("null cannot be cast to non-null type kotlin.Long", obj4);
                            try {
                                ((a) dVar).b(str2, ((Long) obj4).longValue());
                                a8 = U7.a(null);
                            } catch (Throwable th3) {
                                a8 = S5.a(th3);
                            }
                            aVar2.K(a8);
                            return;
                        default:
                            d dVar2 = aVar;
                            i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj2);
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            i.d("null cannot be cast to non-null type kotlin.String", obj5);
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            i.d("null cannot be cast to non-null type kotlin.Long", obj6);
                            try {
                                ((a) dVar2).c(str3, ((Long) obj6).longValue());
                                a9 = U7.a(null);
                            } catch (Throwable th4) {
                                a9 = S5.a(th4);
                            }
                            aVar2.K(a9);
                            return;
                    }
                }
            });
        } else {
            yVar2.J(null);
        }
        y yVar3 = new y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.flutter_google_wallet.GoogleWalletApi.savePasses", str), c1682j.getValue(), obj);
        if (aVar != null) {
            final int i8 = 2;
            yVar3.J(new InterfaceC1008b() { // from class: Y5.b
                /* JADX WARN: Type inference failed for: r0v2, types: [t2.g, Q2.g] */
                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar2) {
                    List a6;
                    List a7;
                    List a8;
                    List a9;
                    switch (i8) {
                        case 0:
                            try {
                                a aVar3 = (a) aVar;
                                Activity activity = aVar3.f5293H;
                                if (activity != null) {
                                    aVar3.f5294L = new AbstractC1711g(activity, activity, AbstractC0648a.f5067a, null, C1710f.f13021c);
                                }
                                a6 = U7.a(null);
                            } catch (Throwable th) {
                                a6 = S5.a(th);
                            }
                            aVar2.K(a6);
                            return;
                        case 1:
                            try {
                                a7 = U7.a(Boolean.valueOf(((a) aVar).a()));
                            } catch (Throwable th2) {
                                a7 = S5.a(th2);
                            }
                            aVar2.K(a7);
                            return;
                        case 2:
                            d dVar = aVar;
                            i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj2);
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            i.d("null cannot be cast to non-null type kotlin.String", obj3);
                            String str2 = (String) obj3;
                            Object obj4 = list.get(1);
                            i.d("null cannot be cast to non-null type kotlin.Long", obj4);
                            try {
                                ((a) dVar).b(str2, ((Long) obj4).longValue());
                                a8 = U7.a(null);
                            } catch (Throwable th3) {
                                a8 = S5.a(th3);
                            }
                            aVar2.K(a8);
                            return;
                        default:
                            d dVar2 = aVar;
                            i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj2);
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            i.d("null cannot be cast to non-null type kotlin.String", obj5);
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            i.d("null cannot be cast to non-null type kotlin.Long", obj6);
                            try {
                                ((a) dVar2).c(str3, ((Long) obj6).longValue());
                                a9 = U7.a(null);
                            } catch (Throwable th4) {
                                a9 = S5.a(th4);
                            }
                            aVar2.K(a9);
                            return;
                    }
                }
            });
        } else {
            yVar3.J(null);
        }
        y yVar4 = new y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.flutter_google_wallet.GoogleWalletApi.savePassesJwt", str), c1682j.getValue(), obj);
        if (aVar != null) {
            final int i9 = 3;
            yVar4.J(new InterfaceC1008b() { // from class: Y5.b
                /* JADX WARN: Type inference failed for: r0v2, types: [t2.g, Q2.g] */
                @Override // g5.InterfaceC1008b
                public final void K(Object obj2, V0.a aVar2) {
                    List a6;
                    List a7;
                    List a8;
                    List a9;
                    switch (i9) {
                        case 0:
                            try {
                                a aVar3 = (a) aVar;
                                Activity activity = aVar3.f5293H;
                                if (activity != null) {
                                    aVar3.f5294L = new AbstractC1711g(activity, activity, AbstractC0648a.f5067a, null, C1710f.f13021c);
                                }
                                a6 = U7.a(null);
                            } catch (Throwable th) {
                                a6 = S5.a(th);
                            }
                            aVar2.K(a6);
                            return;
                        case 1:
                            try {
                                a7 = U7.a(Boolean.valueOf(((a) aVar).a()));
                            } catch (Throwable th2) {
                                a7 = S5.a(th2);
                            }
                            aVar2.K(a7);
                            return;
                        case 2:
                            d dVar = aVar;
                            i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj2);
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            i.d("null cannot be cast to non-null type kotlin.String", obj3);
                            String str2 = (String) obj3;
                            Object obj4 = list.get(1);
                            i.d("null cannot be cast to non-null type kotlin.Long", obj4);
                            try {
                                ((a) dVar).b(str2, ((Long) obj4).longValue());
                                a8 = U7.a(null);
                            } catch (Throwable th3) {
                                a8 = S5.a(th3);
                            }
                            aVar2.K(a8);
                            return;
                        default:
                            d dVar2 = aVar;
                            i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj2);
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            i.d("null cannot be cast to non-null type kotlin.String", obj5);
                            String str3 = (String) obj5;
                            Object obj6 = list2.get(1);
                            i.d("null cannot be cast to non-null type kotlin.Long", obj6);
                            try {
                                ((a) dVar2).c(str3, ((Long) obj6).longValue());
                                a9 = U7.a(null);
                            } catch (Throwable th4) {
                                a9 = S5.a(th4);
                            }
                            aVar2.K(a9);
                            return;
                    }
                }
            });
        } else {
            yVar4.J(null);
        }
    }
}
