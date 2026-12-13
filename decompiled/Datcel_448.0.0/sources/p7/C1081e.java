package p7;

import android.util.Log;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.util.List;
import o4.AbstractC1032b;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.utils.StringUtils;
import r2.AbstractC1198l;
import x7.C1499h;
import z5.C1563d;

/* renamed from: p7.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1081e {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ C1081e f15028a = new C1081e();

    /* renamed from: b, reason: collision with root package name */
    public static final C1499h f15029b = AbstractC1032b.D(new L6.a(3));

    public static Z6.n a() {
        return (Z6.n) f15029b.getValue();
    }

    public static void b(Z6.f binaryMessenger, final InterfaceC1082f interfaceC1082f, String str) {
        kotlin.jvm.internal.k.f(binaryMessenger, "binaryMessenger");
        String concat = str.length() > 0 ? ".".concat(str) : StringUtils.EMPTY;
        C1563d h9 = binaryMessenger.h();
        J5.B b9 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setBool", concat), (Object) a(), (Object) h9, 16);
        if (interfaceC1082f != null) {
            final int i9 = 6;
            b9.F(new Z6.b() { // from class: p7.d
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    switch (i9) {
                        case 0:
                            InterfaceC1082f interfaceC1082f2 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f2.j(str2, str3, (C1083g) obj4);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            InterfaceC1082f interfaceC1082f3 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f3.a(str4, list3, (C1083g) obj7);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            InterfaceC1082f interfaceC1082f4 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K10 = AbstractC1198l.m(interfaceC1082f4.g(str5, (C1083g) obj9));
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            InterfaceC1082f interfaceC1082f5 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K11 = AbstractC1198l.m(interfaceC1082f5.f(str6, (C1083g) obj11));
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            InterfaceC1082f interfaceC1082f6 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K12 = AbstractC1198l.m(interfaceC1082f6.k(str7, (C1083g) obj13));
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            InterfaceC1082f interfaceC1082f7 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K13 = AbstractC1198l.m(interfaceC1082f7.n(str8, (C1083g) obj15));
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            InterfaceC1082f interfaceC1082f8 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f8.e(str9, booleanValue, (C1083g) obj18);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            InterfaceC1082f interfaceC1082f9 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K15 = AbstractC1198l.m(interfaceC1082f9.h(str10, (C1083g) obj20));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            InterfaceC1082f interfaceC1082f10 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K16 = AbstractC1198l.m(interfaceC1082f10.l(str11, (C1083g) obj22));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            InterfaceC1082f interfaceC1082f11 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f11.o(list12, (C1083g) obj23);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            InterfaceC1082f interfaceC1082f12 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K18 = AbstractC1198l.m(interfaceC1082f12.c(list14, (C1083g) obj24));
                            } catch (Throwable th11) {
                                K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            InterfaceC1082f interfaceC1082f13 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K19 = AbstractC1198l.m(interfaceC1082f13.b(list16, (C1083g) obj25));
                            } catch (Throwable th12) {
                                K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            InterfaceC1082f interfaceC1082f14 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f14.d(str12, str13, (C1083g) obj28);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            InterfaceC1082f interfaceC1082f15 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f15.i(str14, longValue, (C1083g) obj31);
                                K21 = AbstractC1198l.m(null);
                            } catch (Throwable th14) {
                                K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                            }
                            c3.h(K21);
                            break;
                        default:
                            InterfaceC1082f interfaceC1082f16 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f16.m(str15, doubleValue, (C1083g) obj34);
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                            }
                            c3.h(K22);
                            break;
                    }
                }
            });
        } else {
            b9.F(null);
        }
        J5.B b10 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setString", concat), (Object) a(), (Object) h9, 16);
        if (interfaceC1082f != null) {
            final int i10 = 12;
            b10.F(new Z6.b() { // from class: p7.d
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    switch (i10) {
                        case 0:
                            InterfaceC1082f interfaceC1082f2 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f2.j(str2, str3, (C1083g) obj4);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            InterfaceC1082f interfaceC1082f3 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f3.a(str4, list3, (C1083g) obj7);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            InterfaceC1082f interfaceC1082f4 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K10 = AbstractC1198l.m(interfaceC1082f4.g(str5, (C1083g) obj9));
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            InterfaceC1082f interfaceC1082f5 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K11 = AbstractC1198l.m(interfaceC1082f5.f(str6, (C1083g) obj11));
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            InterfaceC1082f interfaceC1082f6 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K12 = AbstractC1198l.m(interfaceC1082f6.k(str7, (C1083g) obj13));
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            InterfaceC1082f interfaceC1082f7 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K13 = AbstractC1198l.m(interfaceC1082f7.n(str8, (C1083g) obj15));
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            InterfaceC1082f interfaceC1082f8 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f8.e(str9, booleanValue, (C1083g) obj18);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            InterfaceC1082f interfaceC1082f9 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K15 = AbstractC1198l.m(interfaceC1082f9.h(str10, (C1083g) obj20));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            InterfaceC1082f interfaceC1082f10 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K16 = AbstractC1198l.m(interfaceC1082f10.l(str11, (C1083g) obj22));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            InterfaceC1082f interfaceC1082f11 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f11.o(list12, (C1083g) obj23);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            InterfaceC1082f interfaceC1082f12 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K18 = AbstractC1198l.m(interfaceC1082f12.c(list14, (C1083g) obj24));
                            } catch (Throwable th11) {
                                K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            InterfaceC1082f interfaceC1082f13 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K19 = AbstractC1198l.m(interfaceC1082f13.b(list16, (C1083g) obj25));
                            } catch (Throwable th12) {
                                K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            InterfaceC1082f interfaceC1082f14 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f14.d(str12, str13, (C1083g) obj28);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            InterfaceC1082f interfaceC1082f15 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f15.i(str14, longValue, (C1083g) obj31);
                                K21 = AbstractC1198l.m(null);
                            } catch (Throwable th14) {
                                K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                            }
                            c3.h(K21);
                            break;
                        default:
                            InterfaceC1082f interfaceC1082f16 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f16.m(str15, doubleValue, (C1083g) obj34);
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                            }
                            c3.h(K22);
                            break;
                    }
                }
            });
        } else {
            b10.F(null);
        }
        J5.B b11 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setInt", concat), (Object) a(), (Object) h9, 16);
        if (interfaceC1082f != null) {
            final int i11 = 13;
            b11.F(new Z6.b() { // from class: p7.d
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    switch (i11) {
                        case 0:
                            InterfaceC1082f interfaceC1082f2 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f2.j(str2, str3, (C1083g) obj4);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            InterfaceC1082f interfaceC1082f3 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f3.a(str4, list3, (C1083g) obj7);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            InterfaceC1082f interfaceC1082f4 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K10 = AbstractC1198l.m(interfaceC1082f4.g(str5, (C1083g) obj9));
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            InterfaceC1082f interfaceC1082f5 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K11 = AbstractC1198l.m(interfaceC1082f5.f(str6, (C1083g) obj11));
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            InterfaceC1082f interfaceC1082f6 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K12 = AbstractC1198l.m(interfaceC1082f6.k(str7, (C1083g) obj13));
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            InterfaceC1082f interfaceC1082f7 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K13 = AbstractC1198l.m(interfaceC1082f7.n(str8, (C1083g) obj15));
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            InterfaceC1082f interfaceC1082f8 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f8.e(str9, booleanValue, (C1083g) obj18);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            InterfaceC1082f interfaceC1082f9 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K15 = AbstractC1198l.m(interfaceC1082f9.h(str10, (C1083g) obj20));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            InterfaceC1082f interfaceC1082f10 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K16 = AbstractC1198l.m(interfaceC1082f10.l(str11, (C1083g) obj22));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            InterfaceC1082f interfaceC1082f11 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f11.o(list12, (C1083g) obj23);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            InterfaceC1082f interfaceC1082f12 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K18 = AbstractC1198l.m(interfaceC1082f12.c(list14, (C1083g) obj24));
                            } catch (Throwable th11) {
                                K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            InterfaceC1082f interfaceC1082f13 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K19 = AbstractC1198l.m(interfaceC1082f13.b(list16, (C1083g) obj25));
                            } catch (Throwable th12) {
                                K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            InterfaceC1082f interfaceC1082f14 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f14.d(str12, str13, (C1083g) obj28);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            InterfaceC1082f interfaceC1082f15 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f15.i(str14, longValue, (C1083g) obj31);
                                K21 = AbstractC1198l.m(null);
                            } catch (Throwable th14) {
                                K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                            }
                            c3.h(K21);
                            break;
                        default:
                            InterfaceC1082f interfaceC1082f16 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f16.m(str15, doubleValue, (C1083g) obj34);
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                            }
                            c3.h(K22);
                            break;
                    }
                }
            });
        } else {
            b11.F(null);
        }
        J5.B b12 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setDouble", concat), (Object) a(), (Object) h9, 16);
        if (interfaceC1082f != null) {
            final int i12 = 14;
            b12.F(new Z6.b() { // from class: p7.d
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    switch (i12) {
                        case 0:
                            InterfaceC1082f interfaceC1082f2 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f2.j(str2, str3, (C1083g) obj4);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            InterfaceC1082f interfaceC1082f3 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f3.a(str4, list3, (C1083g) obj7);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            InterfaceC1082f interfaceC1082f4 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K10 = AbstractC1198l.m(interfaceC1082f4.g(str5, (C1083g) obj9));
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            InterfaceC1082f interfaceC1082f5 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K11 = AbstractC1198l.m(interfaceC1082f5.f(str6, (C1083g) obj11));
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            InterfaceC1082f interfaceC1082f6 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K12 = AbstractC1198l.m(interfaceC1082f6.k(str7, (C1083g) obj13));
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            InterfaceC1082f interfaceC1082f7 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K13 = AbstractC1198l.m(interfaceC1082f7.n(str8, (C1083g) obj15));
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            InterfaceC1082f interfaceC1082f8 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f8.e(str9, booleanValue, (C1083g) obj18);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            InterfaceC1082f interfaceC1082f9 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K15 = AbstractC1198l.m(interfaceC1082f9.h(str10, (C1083g) obj20));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            InterfaceC1082f interfaceC1082f10 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K16 = AbstractC1198l.m(interfaceC1082f10.l(str11, (C1083g) obj22));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            InterfaceC1082f interfaceC1082f11 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f11.o(list12, (C1083g) obj23);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            InterfaceC1082f interfaceC1082f12 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K18 = AbstractC1198l.m(interfaceC1082f12.c(list14, (C1083g) obj24));
                            } catch (Throwable th11) {
                                K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            InterfaceC1082f interfaceC1082f13 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K19 = AbstractC1198l.m(interfaceC1082f13.b(list16, (C1083g) obj25));
                            } catch (Throwable th12) {
                                K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            InterfaceC1082f interfaceC1082f14 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f14.d(str12, str13, (C1083g) obj28);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            InterfaceC1082f interfaceC1082f15 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f15.i(str14, longValue, (C1083g) obj31);
                                K21 = AbstractC1198l.m(null);
                            } catch (Throwable th14) {
                                K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                            }
                            c3.h(K21);
                            break;
                        default:
                            InterfaceC1082f interfaceC1082f16 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f16.m(str15, doubleValue, (C1083g) obj34);
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                            }
                            c3.h(K22);
                            break;
                    }
                }
            });
        } else {
            b12.F(null);
        }
        J5.B b13 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setEncodedStringList", concat), (Object) a(), (Object) h9, 16);
        if (interfaceC1082f != null) {
            final int i13 = 0;
            b13.F(new Z6.b() { // from class: p7.d
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    switch (i13) {
                        case 0:
                            InterfaceC1082f interfaceC1082f2 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f2.j(str2, str3, (C1083g) obj4);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            InterfaceC1082f interfaceC1082f3 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f3.a(str4, list3, (C1083g) obj7);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            InterfaceC1082f interfaceC1082f4 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K10 = AbstractC1198l.m(interfaceC1082f4.g(str5, (C1083g) obj9));
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            InterfaceC1082f interfaceC1082f5 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K11 = AbstractC1198l.m(interfaceC1082f5.f(str6, (C1083g) obj11));
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            InterfaceC1082f interfaceC1082f6 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K12 = AbstractC1198l.m(interfaceC1082f6.k(str7, (C1083g) obj13));
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            InterfaceC1082f interfaceC1082f7 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K13 = AbstractC1198l.m(interfaceC1082f7.n(str8, (C1083g) obj15));
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            InterfaceC1082f interfaceC1082f8 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f8.e(str9, booleanValue, (C1083g) obj18);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            InterfaceC1082f interfaceC1082f9 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K15 = AbstractC1198l.m(interfaceC1082f9.h(str10, (C1083g) obj20));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            InterfaceC1082f interfaceC1082f10 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K16 = AbstractC1198l.m(interfaceC1082f10.l(str11, (C1083g) obj22));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            InterfaceC1082f interfaceC1082f11 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f11.o(list12, (C1083g) obj23);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            InterfaceC1082f interfaceC1082f12 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K18 = AbstractC1198l.m(interfaceC1082f12.c(list14, (C1083g) obj24));
                            } catch (Throwable th11) {
                                K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            InterfaceC1082f interfaceC1082f13 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K19 = AbstractC1198l.m(interfaceC1082f13.b(list16, (C1083g) obj25));
                            } catch (Throwable th12) {
                                K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            InterfaceC1082f interfaceC1082f14 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f14.d(str12, str13, (C1083g) obj28);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            InterfaceC1082f interfaceC1082f15 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f15.i(str14, longValue, (C1083g) obj31);
                                K21 = AbstractC1198l.m(null);
                            } catch (Throwable th14) {
                                K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                            }
                            c3.h(K21);
                            break;
                        default:
                            InterfaceC1082f interfaceC1082f16 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f16.m(str15, doubleValue, (C1083g) obj34);
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                            }
                            c3.h(K22);
                            break;
                    }
                }
            });
        } else {
            b13.F(null);
        }
        J5.B b14 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setDeprecatedStringList", concat), (Object) a(), (Object) h9, 16);
        if (interfaceC1082f != null) {
            final int i14 = 1;
            b14.F(new Z6.b() { // from class: p7.d
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    switch (i14) {
                        case 0:
                            InterfaceC1082f interfaceC1082f2 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f2.j(str2, str3, (C1083g) obj4);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            InterfaceC1082f interfaceC1082f3 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f3.a(str4, list3, (C1083g) obj7);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            InterfaceC1082f interfaceC1082f4 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K10 = AbstractC1198l.m(interfaceC1082f4.g(str5, (C1083g) obj9));
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            InterfaceC1082f interfaceC1082f5 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K11 = AbstractC1198l.m(interfaceC1082f5.f(str6, (C1083g) obj11));
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            InterfaceC1082f interfaceC1082f6 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K12 = AbstractC1198l.m(interfaceC1082f6.k(str7, (C1083g) obj13));
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            InterfaceC1082f interfaceC1082f7 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K13 = AbstractC1198l.m(interfaceC1082f7.n(str8, (C1083g) obj15));
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            InterfaceC1082f interfaceC1082f8 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f8.e(str9, booleanValue, (C1083g) obj18);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            InterfaceC1082f interfaceC1082f9 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K15 = AbstractC1198l.m(interfaceC1082f9.h(str10, (C1083g) obj20));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            InterfaceC1082f interfaceC1082f10 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K16 = AbstractC1198l.m(interfaceC1082f10.l(str11, (C1083g) obj22));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            InterfaceC1082f interfaceC1082f11 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f11.o(list12, (C1083g) obj23);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            InterfaceC1082f interfaceC1082f12 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K18 = AbstractC1198l.m(interfaceC1082f12.c(list14, (C1083g) obj24));
                            } catch (Throwable th11) {
                                K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            InterfaceC1082f interfaceC1082f13 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K19 = AbstractC1198l.m(interfaceC1082f13.b(list16, (C1083g) obj25));
                            } catch (Throwable th12) {
                                K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            InterfaceC1082f interfaceC1082f14 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f14.d(str12, str13, (C1083g) obj28);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            InterfaceC1082f interfaceC1082f15 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f15.i(str14, longValue, (C1083g) obj31);
                                K21 = AbstractC1198l.m(null);
                            } catch (Throwable th14) {
                                K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                            }
                            c3.h(K21);
                            break;
                        default:
                            InterfaceC1082f interfaceC1082f16 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f16.m(str15, doubleValue, (C1083g) obj34);
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                            }
                            c3.h(K22);
                            break;
                    }
                }
            });
        } else {
            b14.F(null);
        }
        J5.B b15 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getString", concat), (Object) a(), (Object) h9, 16);
        if (interfaceC1082f != null) {
            final int i15 = 2;
            b15.F(new Z6.b() { // from class: p7.d
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    switch (i15) {
                        case 0:
                            InterfaceC1082f interfaceC1082f2 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f2.j(str2, str3, (C1083g) obj4);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            InterfaceC1082f interfaceC1082f3 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f3.a(str4, list3, (C1083g) obj7);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            InterfaceC1082f interfaceC1082f4 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K10 = AbstractC1198l.m(interfaceC1082f4.g(str5, (C1083g) obj9));
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            InterfaceC1082f interfaceC1082f5 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K11 = AbstractC1198l.m(interfaceC1082f5.f(str6, (C1083g) obj11));
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            InterfaceC1082f interfaceC1082f6 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K12 = AbstractC1198l.m(interfaceC1082f6.k(str7, (C1083g) obj13));
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            InterfaceC1082f interfaceC1082f7 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K13 = AbstractC1198l.m(interfaceC1082f7.n(str8, (C1083g) obj15));
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            InterfaceC1082f interfaceC1082f8 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f8.e(str9, booleanValue, (C1083g) obj18);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            InterfaceC1082f interfaceC1082f9 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K15 = AbstractC1198l.m(interfaceC1082f9.h(str10, (C1083g) obj20));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            InterfaceC1082f interfaceC1082f10 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K16 = AbstractC1198l.m(interfaceC1082f10.l(str11, (C1083g) obj22));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            InterfaceC1082f interfaceC1082f11 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f11.o(list12, (C1083g) obj23);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            InterfaceC1082f interfaceC1082f12 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K18 = AbstractC1198l.m(interfaceC1082f12.c(list14, (C1083g) obj24));
                            } catch (Throwable th11) {
                                K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            InterfaceC1082f interfaceC1082f13 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K19 = AbstractC1198l.m(interfaceC1082f13.b(list16, (C1083g) obj25));
                            } catch (Throwable th12) {
                                K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            InterfaceC1082f interfaceC1082f14 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f14.d(str12, str13, (C1083g) obj28);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            InterfaceC1082f interfaceC1082f15 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f15.i(str14, longValue, (C1083g) obj31);
                                K21 = AbstractC1198l.m(null);
                            } catch (Throwable th14) {
                                K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                            }
                            c3.h(K21);
                            break;
                        default:
                            InterfaceC1082f interfaceC1082f16 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f16.m(str15, doubleValue, (C1083g) obj34);
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                            }
                            c3.h(K22);
                            break;
                    }
                }
            });
        } else {
            b15.F(null);
        }
        J5.B b16 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getBool", concat), (Object) a(), (Object) h9, 16);
        if (interfaceC1082f != null) {
            final int i16 = 3;
            b16.F(new Z6.b() { // from class: p7.d
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    switch (i16) {
                        case 0:
                            InterfaceC1082f interfaceC1082f2 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f2.j(str2, str3, (C1083g) obj4);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            InterfaceC1082f interfaceC1082f3 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f3.a(str4, list3, (C1083g) obj7);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            InterfaceC1082f interfaceC1082f4 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K10 = AbstractC1198l.m(interfaceC1082f4.g(str5, (C1083g) obj9));
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            InterfaceC1082f interfaceC1082f5 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K11 = AbstractC1198l.m(interfaceC1082f5.f(str6, (C1083g) obj11));
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            InterfaceC1082f interfaceC1082f6 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K12 = AbstractC1198l.m(interfaceC1082f6.k(str7, (C1083g) obj13));
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            InterfaceC1082f interfaceC1082f7 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K13 = AbstractC1198l.m(interfaceC1082f7.n(str8, (C1083g) obj15));
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            InterfaceC1082f interfaceC1082f8 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f8.e(str9, booleanValue, (C1083g) obj18);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            InterfaceC1082f interfaceC1082f9 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K15 = AbstractC1198l.m(interfaceC1082f9.h(str10, (C1083g) obj20));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            InterfaceC1082f interfaceC1082f10 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K16 = AbstractC1198l.m(interfaceC1082f10.l(str11, (C1083g) obj22));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            InterfaceC1082f interfaceC1082f11 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f11.o(list12, (C1083g) obj23);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            InterfaceC1082f interfaceC1082f12 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K18 = AbstractC1198l.m(interfaceC1082f12.c(list14, (C1083g) obj24));
                            } catch (Throwable th11) {
                                K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            InterfaceC1082f interfaceC1082f13 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K19 = AbstractC1198l.m(interfaceC1082f13.b(list16, (C1083g) obj25));
                            } catch (Throwable th12) {
                                K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            InterfaceC1082f interfaceC1082f14 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f14.d(str12, str13, (C1083g) obj28);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            InterfaceC1082f interfaceC1082f15 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f15.i(str14, longValue, (C1083g) obj31);
                                K21 = AbstractC1198l.m(null);
                            } catch (Throwable th14) {
                                K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                            }
                            c3.h(K21);
                            break;
                        default:
                            InterfaceC1082f interfaceC1082f16 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f16.m(str15, doubleValue, (C1083g) obj34);
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                            }
                            c3.h(K22);
                            break;
                    }
                }
            });
        } else {
            b16.F(null);
        }
        J5.B b17 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getDouble", concat), (Object) a(), (Object) h9, 16);
        if (interfaceC1082f != null) {
            final int i17 = 4;
            b17.F(new Z6.b() { // from class: p7.d
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    switch (i17) {
                        case 0:
                            InterfaceC1082f interfaceC1082f2 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f2.j(str2, str3, (C1083g) obj4);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            InterfaceC1082f interfaceC1082f3 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f3.a(str4, list3, (C1083g) obj7);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            InterfaceC1082f interfaceC1082f4 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K10 = AbstractC1198l.m(interfaceC1082f4.g(str5, (C1083g) obj9));
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            InterfaceC1082f interfaceC1082f5 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K11 = AbstractC1198l.m(interfaceC1082f5.f(str6, (C1083g) obj11));
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            InterfaceC1082f interfaceC1082f6 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K12 = AbstractC1198l.m(interfaceC1082f6.k(str7, (C1083g) obj13));
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            InterfaceC1082f interfaceC1082f7 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K13 = AbstractC1198l.m(interfaceC1082f7.n(str8, (C1083g) obj15));
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            InterfaceC1082f interfaceC1082f8 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f8.e(str9, booleanValue, (C1083g) obj18);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            InterfaceC1082f interfaceC1082f9 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K15 = AbstractC1198l.m(interfaceC1082f9.h(str10, (C1083g) obj20));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            InterfaceC1082f interfaceC1082f10 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K16 = AbstractC1198l.m(interfaceC1082f10.l(str11, (C1083g) obj22));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            InterfaceC1082f interfaceC1082f11 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f11.o(list12, (C1083g) obj23);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            InterfaceC1082f interfaceC1082f12 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K18 = AbstractC1198l.m(interfaceC1082f12.c(list14, (C1083g) obj24));
                            } catch (Throwable th11) {
                                K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            InterfaceC1082f interfaceC1082f13 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K19 = AbstractC1198l.m(interfaceC1082f13.b(list16, (C1083g) obj25));
                            } catch (Throwable th12) {
                                K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            InterfaceC1082f interfaceC1082f14 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f14.d(str12, str13, (C1083g) obj28);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            InterfaceC1082f interfaceC1082f15 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f15.i(str14, longValue, (C1083g) obj31);
                                K21 = AbstractC1198l.m(null);
                            } catch (Throwable th14) {
                                K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                            }
                            c3.h(K21);
                            break;
                        default:
                            InterfaceC1082f interfaceC1082f16 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f16.m(str15, doubleValue, (C1083g) obj34);
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                            }
                            c3.h(K22);
                            break;
                    }
                }
            });
        } else {
            b17.F(null);
        }
        J5.B b18 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getInt", concat), (Object) a(), (Object) h9, 16);
        if (interfaceC1082f != null) {
            final int i18 = 5;
            b18.F(new Z6.b() { // from class: p7.d
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    switch (i18) {
                        case 0:
                            InterfaceC1082f interfaceC1082f2 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f2.j(str2, str3, (C1083g) obj4);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            InterfaceC1082f interfaceC1082f3 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f3.a(str4, list3, (C1083g) obj7);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            InterfaceC1082f interfaceC1082f4 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K10 = AbstractC1198l.m(interfaceC1082f4.g(str5, (C1083g) obj9));
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            InterfaceC1082f interfaceC1082f5 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K11 = AbstractC1198l.m(interfaceC1082f5.f(str6, (C1083g) obj11));
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            InterfaceC1082f interfaceC1082f6 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K12 = AbstractC1198l.m(interfaceC1082f6.k(str7, (C1083g) obj13));
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            InterfaceC1082f interfaceC1082f7 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K13 = AbstractC1198l.m(interfaceC1082f7.n(str8, (C1083g) obj15));
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            InterfaceC1082f interfaceC1082f8 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f8.e(str9, booleanValue, (C1083g) obj18);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            InterfaceC1082f interfaceC1082f9 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K15 = AbstractC1198l.m(interfaceC1082f9.h(str10, (C1083g) obj20));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            InterfaceC1082f interfaceC1082f10 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K16 = AbstractC1198l.m(interfaceC1082f10.l(str11, (C1083g) obj22));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            InterfaceC1082f interfaceC1082f11 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f11.o(list12, (C1083g) obj23);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            InterfaceC1082f interfaceC1082f12 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K18 = AbstractC1198l.m(interfaceC1082f12.c(list14, (C1083g) obj24));
                            } catch (Throwable th11) {
                                K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            InterfaceC1082f interfaceC1082f13 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K19 = AbstractC1198l.m(interfaceC1082f13.b(list16, (C1083g) obj25));
                            } catch (Throwable th12) {
                                K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            InterfaceC1082f interfaceC1082f14 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f14.d(str12, str13, (C1083g) obj28);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            InterfaceC1082f interfaceC1082f15 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f15.i(str14, longValue, (C1083g) obj31);
                                K21 = AbstractC1198l.m(null);
                            } catch (Throwable th14) {
                                K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                            }
                            c3.h(K21);
                            break;
                        default:
                            InterfaceC1082f interfaceC1082f16 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f16.m(str15, doubleValue, (C1083g) obj34);
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                            }
                            c3.h(K22);
                            break;
                    }
                }
            });
        } else {
            b18.F(null);
        }
        J5.B b19 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getPlatformEncodedStringList", concat), (Object) a(), (Object) h9, 16);
        if (interfaceC1082f != null) {
            final int i19 = 7;
            b19.F(new Z6.b() { // from class: p7.d
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    switch (i19) {
                        case 0:
                            InterfaceC1082f interfaceC1082f2 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f2.j(str2, str3, (C1083g) obj4);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            InterfaceC1082f interfaceC1082f3 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f3.a(str4, list3, (C1083g) obj7);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            InterfaceC1082f interfaceC1082f4 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K10 = AbstractC1198l.m(interfaceC1082f4.g(str5, (C1083g) obj9));
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            InterfaceC1082f interfaceC1082f5 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K11 = AbstractC1198l.m(interfaceC1082f5.f(str6, (C1083g) obj11));
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            InterfaceC1082f interfaceC1082f6 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K12 = AbstractC1198l.m(interfaceC1082f6.k(str7, (C1083g) obj13));
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            InterfaceC1082f interfaceC1082f7 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K13 = AbstractC1198l.m(interfaceC1082f7.n(str8, (C1083g) obj15));
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            InterfaceC1082f interfaceC1082f8 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f8.e(str9, booleanValue, (C1083g) obj18);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            InterfaceC1082f interfaceC1082f9 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K15 = AbstractC1198l.m(interfaceC1082f9.h(str10, (C1083g) obj20));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            InterfaceC1082f interfaceC1082f10 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K16 = AbstractC1198l.m(interfaceC1082f10.l(str11, (C1083g) obj22));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            InterfaceC1082f interfaceC1082f11 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f11.o(list12, (C1083g) obj23);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            InterfaceC1082f interfaceC1082f12 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K18 = AbstractC1198l.m(interfaceC1082f12.c(list14, (C1083g) obj24));
                            } catch (Throwable th11) {
                                K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            InterfaceC1082f interfaceC1082f13 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K19 = AbstractC1198l.m(interfaceC1082f13.b(list16, (C1083g) obj25));
                            } catch (Throwable th12) {
                                K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            InterfaceC1082f interfaceC1082f14 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f14.d(str12, str13, (C1083g) obj28);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            InterfaceC1082f interfaceC1082f15 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f15.i(str14, longValue, (C1083g) obj31);
                                K21 = AbstractC1198l.m(null);
                            } catch (Throwable th14) {
                                K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                            }
                            c3.h(K21);
                            break;
                        default:
                            InterfaceC1082f interfaceC1082f16 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f16.m(str15, doubleValue, (C1083g) obj34);
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                            }
                            c3.h(K22);
                            break;
                    }
                }
            });
        } else {
            b19.F(null);
        }
        J5.B b20 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getStringList", concat), (Object) a(), (Object) h9, 16);
        if (interfaceC1082f != null) {
            final int i20 = 8;
            b20.F(new Z6.b() { // from class: p7.d
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    switch (i20) {
                        case 0:
                            InterfaceC1082f interfaceC1082f2 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f2.j(str2, str3, (C1083g) obj4);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            InterfaceC1082f interfaceC1082f3 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f3.a(str4, list3, (C1083g) obj7);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            InterfaceC1082f interfaceC1082f4 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K10 = AbstractC1198l.m(interfaceC1082f4.g(str5, (C1083g) obj9));
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            InterfaceC1082f interfaceC1082f5 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K11 = AbstractC1198l.m(interfaceC1082f5.f(str6, (C1083g) obj11));
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            InterfaceC1082f interfaceC1082f6 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K12 = AbstractC1198l.m(interfaceC1082f6.k(str7, (C1083g) obj13));
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            InterfaceC1082f interfaceC1082f7 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K13 = AbstractC1198l.m(interfaceC1082f7.n(str8, (C1083g) obj15));
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            InterfaceC1082f interfaceC1082f8 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f8.e(str9, booleanValue, (C1083g) obj18);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            InterfaceC1082f interfaceC1082f9 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K15 = AbstractC1198l.m(interfaceC1082f9.h(str10, (C1083g) obj20));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            InterfaceC1082f interfaceC1082f10 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K16 = AbstractC1198l.m(interfaceC1082f10.l(str11, (C1083g) obj22));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            InterfaceC1082f interfaceC1082f11 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f11.o(list12, (C1083g) obj23);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            InterfaceC1082f interfaceC1082f12 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K18 = AbstractC1198l.m(interfaceC1082f12.c(list14, (C1083g) obj24));
                            } catch (Throwable th11) {
                                K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            InterfaceC1082f interfaceC1082f13 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K19 = AbstractC1198l.m(interfaceC1082f13.b(list16, (C1083g) obj25));
                            } catch (Throwable th12) {
                                K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            InterfaceC1082f interfaceC1082f14 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f14.d(str12, str13, (C1083g) obj28);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            InterfaceC1082f interfaceC1082f15 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f15.i(str14, longValue, (C1083g) obj31);
                                K21 = AbstractC1198l.m(null);
                            } catch (Throwable th14) {
                                K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                            }
                            c3.h(K21);
                            break;
                        default:
                            InterfaceC1082f interfaceC1082f16 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f16.m(str15, doubleValue, (C1083g) obj34);
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                            }
                            c3.h(K22);
                            break;
                    }
                }
            });
        } else {
            b20.F(null);
        }
        J5.B b21 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.clear", concat), (Object) a(), (Object) h9, 16);
        if (interfaceC1082f != null) {
            final int i21 = 9;
            b21.F(new Z6.b() { // from class: p7.d
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    switch (i21) {
                        case 0:
                            InterfaceC1082f interfaceC1082f2 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f2.j(str2, str3, (C1083g) obj4);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            InterfaceC1082f interfaceC1082f3 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f3.a(str4, list3, (C1083g) obj7);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            InterfaceC1082f interfaceC1082f4 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K10 = AbstractC1198l.m(interfaceC1082f4.g(str5, (C1083g) obj9));
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            InterfaceC1082f interfaceC1082f5 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K11 = AbstractC1198l.m(interfaceC1082f5.f(str6, (C1083g) obj11));
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            InterfaceC1082f interfaceC1082f6 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K12 = AbstractC1198l.m(interfaceC1082f6.k(str7, (C1083g) obj13));
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            InterfaceC1082f interfaceC1082f7 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K13 = AbstractC1198l.m(interfaceC1082f7.n(str8, (C1083g) obj15));
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            InterfaceC1082f interfaceC1082f8 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f8.e(str9, booleanValue, (C1083g) obj18);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            InterfaceC1082f interfaceC1082f9 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K15 = AbstractC1198l.m(interfaceC1082f9.h(str10, (C1083g) obj20));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            InterfaceC1082f interfaceC1082f10 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K16 = AbstractC1198l.m(interfaceC1082f10.l(str11, (C1083g) obj22));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            InterfaceC1082f interfaceC1082f11 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f11.o(list12, (C1083g) obj23);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            InterfaceC1082f interfaceC1082f12 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K18 = AbstractC1198l.m(interfaceC1082f12.c(list14, (C1083g) obj24));
                            } catch (Throwable th11) {
                                K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            InterfaceC1082f interfaceC1082f13 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K19 = AbstractC1198l.m(interfaceC1082f13.b(list16, (C1083g) obj25));
                            } catch (Throwable th12) {
                                K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            InterfaceC1082f interfaceC1082f14 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f14.d(str12, str13, (C1083g) obj28);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            InterfaceC1082f interfaceC1082f15 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f15.i(str14, longValue, (C1083g) obj31);
                                K21 = AbstractC1198l.m(null);
                            } catch (Throwable th14) {
                                K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                            }
                            c3.h(K21);
                            break;
                        default:
                            InterfaceC1082f interfaceC1082f16 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f16.m(str15, doubleValue, (C1083g) obj34);
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                            }
                            c3.h(K22);
                            break;
                    }
                }
            });
        } else {
            b21.F(null);
        }
        J5.B b22 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getAll", concat), (Object) a(), (Object) h9, 16);
        if (interfaceC1082f != null) {
            final int i22 = 10;
            b22.F(new Z6.b() { // from class: p7.d
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    switch (i22) {
                        case 0:
                            InterfaceC1082f interfaceC1082f2 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f2.j(str2, str3, (C1083g) obj4);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            InterfaceC1082f interfaceC1082f3 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f3.a(str4, list3, (C1083g) obj7);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            InterfaceC1082f interfaceC1082f4 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K10 = AbstractC1198l.m(interfaceC1082f4.g(str5, (C1083g) obj9));
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            InterfaceC1082f interfaceC1082f5 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K11 = AbstractC1198l.m(interfaceC1082f5.f(str6, (C1083g) obj11));
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            InterfaceC1082f interfaceC1082f6 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K12 = AbstractC1198l.m(interfaceC1082f6.k(str7, (C1083g) obj13));
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            InterfaceC1082f interfaceC1082f7 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K13 = AbstractC1198l.m(interfaceC1082f7.n(str8, (C1083g) obj15));
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            InterfaceC1082f interfaceC1082f8 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f8.e(str9, booleanValue, (C1083g) obj18);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            InterfaceC1082f interfaceC1082f9 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K15 = AbstractC1198l.m(interfaceC1082f9.h(str10, (C1083g) obj20));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            InterfaceC1082f interfaceC1082f10 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K16 = AbstractC1198l.m(interfaceC1082f10.l(str11, (C1083g) obj22));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            InterfaceC1082f interfaceC1082f11 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f11.o(list12, (C1083g) obj23);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            InterfaceC1082f interfaceC1082f12 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K18 = AbstractC1198l.m(interfaceC1082f12.c(list14, (C1083g) obj24));
                            } catch (Throwable th11) {
                                K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            InterfaceC1082f interfaceC1082f13 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K19 = AbstractC1198l.m(interfaceC1082f13.b(list16, (C1083g) obj25));
                            } catch (Throwable th12) {
                                K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            InterfaceC1082f interfaceC1082f14 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f14.d(str12, str13, (C1083g) obj28);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            InterfaceC1082f interfaceC1082f15 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f15.i(str14, longValue, (C1083g) obj31);
                                K21 = AbstractC1198l.m(null);
                            } catch (Throwable th14) {
                                K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                            }
                            c3.h(K21);
                            break;
                        default:
                            InterfaceC1082f interfaceC1082f16 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f16.m(str15, doubleValue, (C1083g) obj34);
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                            }
                            c3.h(K22);
                            break;
                    }
                }
            });
        } else {
            b22.F(null);
        }
        J5.B b23 = new J5.B((Object) binaryMessenger, U4.e.h("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getKeys", concat), (Object) a(), (Object) h9, 16);
        if (interfaceC1082f == null) {
            b23.F(null);
        } else {
            final int i23 = 11;
            b23.F(new Z6.b() { // from class: p7.d
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    List K8;
                    List K9;
                    List K10;
                    List K11;
                    List K12;
                    List K13;
                    List K14;
                    List K15;
                    List K16;
                    List K17;
                    List K18;
                    List K19;
                    List K20;
                    List K21;
                    List K22;
                    switch (i23) {
                        case 0:
                            InterfaceC1082f interfaceC1082f2 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f2.j(str2, str3, (C1083g) obj4);
                                K8 = AbstractC1198l.m(null);
                            } catch (Throwable th) {
                                K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                            }
                            c3.h(K8);
                            break;
                        case 1:
                            InterfaceC1082f interfaceC1082f3 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f3.a(str4, list3, (C1083g) obj7);
                                K9 = AbstractC1198l.m(null);
                            } catch (Throwable th2) {
                                K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                            }
                            c3.h(K9);
                            break;
                        case 2:
                            InterfaceC1082f interfaceC1082f4 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            kotlin.jvm.internal.k.d(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K10 = AbstractC1198l.m(interfaceC1082f4.g(str5, (C1083g) obj9));
                            } catch (Throwable th3) {
                                K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                            }
                            c3.h(K10);
                            break;
                        case 3:
                            InterfaceC1082f interfaceC1082f5 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            kotlin.jvm.internal.k.d(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            kotlin.jvm.internal.k.d(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K11 = AbstractC1198l.m(interfaceC1082f5.f(str6, (C1083g) obj11));
                            } catch (Throwable th4) {
                                K11 = y7.h.K(th4.getClass().getSimpleName(), th4.toString(), U4.e.i("Cause: ", th4.getCause(), ", Stacktrace: ", Log.getStackTraceString(th4)));
                            }
                            c3.h(K11);
                            break;
                        case 4:
                            InterfaceC1082f interfaceC1082f6 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            kotlin.jvm.internal.k.d(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            kotlin.jvm.internal.k.d(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K12 = AbstractC1198l.m(interfaceC1082f6.k(str7, (C1083g) obj13));
                            } catch (Throwable th5) {
                                K12 = y7.h.K(th5.getClass().getSimpleName(), th5.toString(), U4.e.i("Cause: ", th5.getCause(), ", Stacktrace: ", Log.getStackTraceString(th5)));
                            }
                            c3.h(K12);
                            break;
                        case 5:
                            InterfaceC1082f interfaceC1082f7 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            kotlin.jvm.internal.k.d(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            kotlin.jvm.internal.k.d(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K13 = AbstractC1198l.m(interfaceC1082f7.n(str8, (C1083g) obj15));
                            } catch (Throwable th6) {
                                K13 = y7.h.K(th6.getClass().getSimpleName(), th6.toString(), U4.e.i("Cause: ", th6.getCause(), ", Stacktrace: ", Log.getStackTraceString(th6)));
                            }
                            c3.h(K13);
                            break;
                        case 6:
                            InterfaceC1082f interfaceC1082f8 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            kotlin.jvm.internal.k.d(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            kotlin.jvm.internal.k.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            kotlin.jvm.internal.k.d(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f8.e(str9, booleanValue, (C1083g) obj18);
                                K14 = AbstractC1198l.m(null);
                            } catch (Throwable th7) {
                                K14 = y7.h.K(th7.getClass().getSimpleName(), th7.toString(), U4.e.i("Cause: ", th7.getCause(), ", Stacktrace: ", Log.getStackTraceString(th7)));
                            }
                            c3.h(K14);
                            break;
                        case 7:
                            InterfaceC1082f interfaceC1082f9 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            kotlin.jvm.internal.k.d(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            kotlin.jvm.internal.k.d(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K15 = AbstractC1198l.m(interfaceC1082f9.h(str10, (C1083g) obj20));
                            } catch (Throwable th8) {
                                K15 = y7.h.K(th8.getClass().getSimpleName(), th8.toString(), U4.e.i("Cause: ", th8.getCause(), ", Stacktrace: ", Log.getStackTraceString(th8)));
                            }
                            c3.h(K15);
                            break;
                        case 8:
                            InterfaceC1082f interfaceC1082f10 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            kotlin.jvm.internal.k.d(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            kotlin.jvm.internal.k.d(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K16 = AbstractC1198l.m(interfaceC1082f10.l(str11, (C1083g) obj22));
                            } catch (Throwable th9) {
                                K16 = y7.h.K(th9.getClass().getSimpleName(), th9.toString(), U4.e.i("Cause: ", th9.getCause(), ", Stacktrace: ", Log.getStackTraceString(th9)));
                            }
                            c3.h(K16);
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            InterfaceC1082f interfaceC1082f11 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            kotlin.jvm.internal.k.d(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f11.o(list12, (C1083g) obj23);
                                K17 = AbstractC1198l.m(null);
                            } catch (Throwable th10) {
                                K17 = y7.h.K(th10.getClass().getSimpleName(), th10.toString(), U4.e.i("Cause: ", th10.getCause(), ", Stacktrace: ", Log.getStackTraceString(th10)));
                            }
                            c3.h(K17);
                            break;
                        case 10:
                            InterfaceC1082f interfaceC1082f12 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            kotlin.jvm.internal.k.d(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K18 = AbstractC1198l.m(interfaceC1082f12.c(list14, (C1083g) obj24));
                            } catch (Throwable th11) {
                                K18 = y7.h.K(th11.getClass().getSimpleName(), th11.toString(), U4.e.i("Cause: ", th11.getCause(), ", Stacktrace: ", Log.getStackTraceString(th11)));
                            }
                            c3.h(K18);
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            InterfaceC1082f interfaceC1082f13 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            kotlin.jvm.internal.k.d(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                K19 = AbstractC1198l.m(interfaceC1082f13.b(list16, (C1083g) obj25));
                            } catch (Throwable th12) {
                                K19 = y7.h.K(th12.getClass().getSimpleName(), th12.toString(), U4.e.i("Cause: ", th12.getCause(), ", Stacktrace: ", Log.getStackTraceString(th12)));
                            }
                            c3.h(K19);
                            break;
                        case 12:
                            InterfaceC1082f interfaceC1082f14 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            kotlin.jvm.internal.k.d(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            kotlin.jvm.internal.k.d(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            kotlin.jvm.internal.k.d(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f14.d(str12, str13, (C1083g) obj28);
                                K20 = AbstractC1198l.m(null);
                            } catch (Throwable th13) {
                                K20 = y7.h.K(th13.getClass().getSimpleName(), th13.toString(), U4.e.i("Cause: ", th13.getCause(), ", Stacktrace: ", Log.getStackTraceString(th13)));
                            }
                            c3.h(K20);
                            break;
                        case 13:
                            InterfaceC1082f interfaceC1082f15 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            kotlin.jvm.internal.k.d(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            kotlin.jvm.internal.k.d(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            kotlin.jvm.internal.k.d(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f15.i(str14, longValue, (C1083g) obj31);
                                K21 = AbstractC1198l.m(null);
                            } catch (Throwable th14) {
                                K21 = y7.h.K(th14.getClass().getSimpleName(), th14.toString(), U4.e.i("Cause: ", th14.getCause(), ", Stacktrace: ", Log.getStackTraceString(th14)));
                            }
                            c3.h(K21);
                            break;
                        default:
                            InterfaceC1082f interfaceC1082f16 = interfaceC1082f;
                            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            kotlin.jvm.internal.k.d(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            kotlin.jvm.internal.k.d(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            kotlin.jvm.internal.k.d(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC1082f16.m(str15, doubleValue, (C1083g) obj34);
                                K22 = AbstractC1198l.m(null);
                            } catch (Throwable th15) {
                                K22 = y7.h.K(th15.getClass().getSimpleName(), th15.toString(), U4.e.i("Cause: ", th15.getCause(), ", Stacktrace: ", Log.getStackTraceString(th15)));
                            }
                            c3.h(K22);
                            break;
                    }
                }
            });
        }
    }
}
