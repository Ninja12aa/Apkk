package o5;

import B.AbstractC0025m0;
import O2.I7;
import O2.U7;
import android.util.Log;
import g5.InterfaceC1008b;
import g5.InterfaceC1012f;
import g5.InterfaceC1018l;
import java.util.List;
import s5.C1682j;
import t5.AbstractC1728g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o5.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1516e {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ C1516e f12249a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final C1682j f12250b = I7.b(new Q4.b(4));

    public static InterfaceC1018l a() {
        return (InterfaceC1018l) f12250b.getValue();
    }

    public static void b(InterfaceC1012f interfaceC1012f, final InterfaceC1517f interfaceC1517f, String str) {
        String str2;
        G5.i.f("binaryMessenger", interfaceC1012f);
        if (str.length() > 0) {
            str2 = ".".concat(str);
        } else {
            str2 = "";
        }
        F3.f e5 = interfaceC1012f.e();
        O3.y yVar = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setBool", str2), (Object) a(), (Object) e5);
        if (interfaceC1517f != null) {
            final int i6 = 6;
            yVar.J(new InterfaceC1008b() { // from class: o5.d
                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    List a6;
                    List a7;
                    List a8;
                    List a9;
                    List a10;
                    List a11;
                    List a12;
                    List a13;
                    List a14;
                    List a15;
                    List a16;
                    List a17;
                    List a18;
                    List a19;
                    List a20;
                    switch (i6) {
                        case 0:
                            InterfaceC1517f interfaceC1517f2 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj2);
                            String str3 = (String) obj2;
                            Object obj3 = list.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj3);
                            String str4 = (String) obj3;
                            Object obj4 = list.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj4);
                            try {
                                interfaceC1517f2.d(str3, str4, (C1518g) obj4);
                                a6 = U7.a(null);
                            } catch (Throwable th) {
                                a6 = AbstractC1728g.a(new String[]{th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th)});
                            }
                            aVar.K(a6);
                            return;
                        case 1:
                            InterfaceC1517f interfaceC1517f3 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj5);
                            String str5 = (String) obj5;
                            Object obj6 = list2.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", obj6);
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj7);
                            try {
                                interfaceC1517f3.m(str5, list3, (C1518g) obj7);
                                a7 = U7.a(null);
                            } catch (Throwable th2) {
                                a7 = AbstractC1728g.a(new String[]{th2.getClass().getSimpleName(), th2.toString(), "Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2)});
                            }
                            aVar.K(a7);
                            return;
                        case 2:
                            InterfaceC1517f interfaceC1517f4 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj8);
                            String str6 = (String) obj8;
                            Object obj9 = list4.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj9);
                            try {
                                a8 = U7.a(interfaceC1517f4.s(str6, (C1518g) obj9));
                            } catch (Throwable th3) {
                                a8 = AbstractC1728g.a(new String[]{th3.getClass().getSimpleName(), th3.toString(), "Cause: " + th3.getCause() + ", Stacktrace: " + Log.getStackTraceString(th3)});
                            }
                            aVar.K(a8);
                            return;
                        case 3:
                            InterfaceC1517f interfaceC1517f5 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj10);
                            String str7 = (String) obj10;
                            Object obj11 = list5.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj11);
                            try {
                                a9 = U7.a(interfaceC1517f5.r(str7, (C1518g) obj11));
                            } catch (Throwable th4) {
                                a9 = AbstractC1728g.a(new String[]{th4.getClass().getSimpleName(), th4.toString(), "Cause: " + th4.getCause() + ", Stacktrace: " + Log.getStackTraceString(th4)});
                            }
                            aVar.K(a9);
                            return;
                        case 4:
                            InterfaceC1517f interfaceC1517f6 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj12);
                            String str8 = (String) obj12;
                            Object obj13 = list6.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj13);
                            try {
                                a10 = U7.a(interfaceC1517f6.q(str8, (C1518g) obj13));
                            } catch (Throwable th5) {
                                a10 = AbstractC1728g.a(new String[]{th5.getClass().getSimpleName(), th5.toString(), "Cause: " + th5.getCause() + ", Stacktrace: " + Log.getStackTraceString(th5)});
                            }
                            aVar.K(a10);
                            return;
                        case 5:
                            InterfaceC1517f interfaceC1517f7 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj14);
                            String str9 = (String) obj14;
                            Object obj15 = list7.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj15);
                            try {
                                a11 = U7.a(interfaceC1517f7.e(str9, (C1518g) obj15));
                            } catch (Throwable th6) {
                                a11 = AbstractC1728g.a(new String[]{th6.getClass().getSimpleName(), th6.toString(), "Cause: " + th6.getCause() + ", Stacktrace: " + Log.getStackTraceString(th6)});
                            }
                            aVar.K(a11);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1517f interfaceC1517f8 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj16);
                            String str10 = (String) obj16;
                            Object obj17 = list8.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Boolean", obj17);
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj18);
                            try {
                                interfaceC1517f8.o(str10, booleanValue, (C1518g) obj18);
                                a12 = U7.a(null);
                            } catch (Throwable th7) {
                                a12 = AbstractC1728g.a(new String[]{th7.getClass().getSimpleName(), th7.toString(), "Cause: " + th7.getCause() + ", Stacktrace: " + Log.getStackTraceString(th7)});
                            }
                            aVar.K(a12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1517f interfaceC1517f9 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj19);
                            String str11 = (String) obj19;
                            Object obj20 = list9.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj20);
                            try {
                                a13 = U7.a(interfaceC1517f9.p(str11, (C1518g) obj20));
                            } catch (Throwable th8) {
                                a13 = AbstractC1728g.a(new String[]{th8.getClass().getSimpleName(), th8.toString(), "Cause: " + th8.getCause() + ", Stacktrace: " + Log.getStackTraceString(th8)});
                            }
                            aVar.K(a13);
                            return;
                        case 8:
                            InterfaceC1517f interfaceC1517f10 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj21);
                            String str12 = (String) obj21;
                            Object obj22 = list10.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj22);
                            try {
                                a14 = U7.a(interfaceC1517f10.a(str12, (C1518g) obj22));
                            } catch (Throwable th9) {
                                a14 = AbstractC1728g.a(new String[]{th9.getClass().getSimpleName(), th9.toString(), "Cause: " + th9.getCause() + ", Stacktrace: " + Log.getStackTraceString(th9)});
                            }
                            aVar.K(a14);
                            return;
                        case 9:
                            InterfaceC1517f interfaceC1517f11 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj23);
                            try {
                                interfaceC1517f11.b(list12, (C1518g) obj23);
                                a15 = U7.a(null);
                            } catch (Throwable th10) {
                                a15 = AbstractC1728g.a(new String[]{th10.getClass().getSimpleName(), th10.toString(), "Cause: " + th10.getCause() + ", Stacktrace: " + Log.getStackTraceString(th10)});
                            }
                            aVar.K(a15);
                            return;
                        case 10:
                            InterfaceC1517f interfaceC1517f12 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj24);
                            try {
                                a16 = U7.a(interfaceC1517f12.l(list14, (C1518g) obj24));
                            } catch (Throwable th11) {
                                a16 = AbstractC1728g.a(new String[]{th11.getClass().getSimpleName(), th11.toString(), "Cause: " + th11.getCause() + ", Stacktrace: " + Log.getStackTraceString(th11)});
                            }
                            aVar.K(a16);
                            return;
                        case 11:
                            InterfaceC1517f interfaceC1517f13 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj25);
                            try {
                                a17 = U7.a(interfaceC1517f13.i(list16, (C1518g) obj25));
                            } catch (Throwable th12) {
                                a17 = AbstractC1728g.a(new String[]{th12.getClass().getSimpleName(), th12.toString(), "Cause: " + th12.getCause() + ", Stacktrace: " + Log.getStackTraceString(th12)});
                            }
                            aVar.K(a17);
                            return;
                        case 12:
                            InterfaceC1517f interfaceC1517f14 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj26);
                            String str13 = (String) obj26;
                            Object obj27 = list17.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj27);
                            String str14 = (String) obj27;
                            Object obj28 = list17.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj28);
                            try {
                                interfaceC1517f14.j(str13, str14, (C1518g) obj28);
                                a18 = U7.a(null);
                            } catch (Throwable th13) {
                                a18 = AbstractC1728g.a(new String[]{th13.getClass().getSimpleName(), th13.toString(), "Cause: " + th13.getCause() + ", Stacktrace: " + Log.getStackTraceString(th13)});
                            }
                            aVar.K(a18);
                            return;
                        case 13:
                            InterfaceC1517f interfaceC1517f15 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj29);
                            String str15 = (String) obj29;
                            Object obj30 = list18.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Long", obj30);
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj31);
                            try {
                                interfaceC1517f15.f(str15, longValue, (C1518g) obj31);
                                a19 = U7.a(null);
                            } catch (Throwable th14) {
                                a19 = AbstractC1728g.a(new String[]{th14.getClass().getSimpleName(), th14.toString(), "Cause: " + th14.getCause() + ", Stacktrace: " + Log.getStackTraceString(th14)});
                            }
                            aVar.K(a19);
                            return;
                        default:
                            InterfaceC1517f interfaceC1517f16 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj32);
                            String str16 = (String) obj32;
                            Object obj33 = list19.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Double", obj33);
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj34);
                            try {
                                interfaceC1517f16.c(str16, doubleValue, (C1518g) obj34);
                                a20 = U7.a(null);
                            } catch (Throwable th15) {
                                a20 = AbstractC1728g.a(new String[]{th15.getClass().getSimpleName(), th15.toString(), "Cause: " + th15.getCause() + ", Stacktrace: " + Log.getStackTraceString(th15)});
                            }
                            aVar.K(a20);
                            return;
                    }
                }
            });
        } else {
            yVar.J(null);
        }
        O3.y yVar2 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setString", str2), (Object) a(), (Object) e5);
        if (interfaceC1517f != null) {
            final int i7 = 12;
            yVar2.J(new InterfaceC1008b() { // from class: o5.d
                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    List a6;
                    List a7;
                    List a8;
                    List a9;
                    List a10;
                    List a11;
                    List a12;
                    List a13;
                    List a14;
                    List a15;
                    List a16;
                    List a17;
                    List a18;
                    List a19;
                    List a20;
                    switch (i7) {
                        case 0:
                            InterfaceC1517f interfaceC1517f2 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj2);
                            String str3 = (String) obj2;
                            Object obj3 = list.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj3);
                            String str4 = (String) obj3;
                            Object obj4 = list.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj4);
                            try {
                                interfaceC1517f2.d(str3, str4, (C1518g) obj4);
                                a6 = U7.a(null);
                            } catch (Throwable th) {
                                a6 = AbstractC1728g.a(new String[]{th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th)});
                            }
                            aVar.K(a6);
                            return;
                        case 1:
                            InterfaceC1517f interfaceC1517f3 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj5);
                            String str5 = (String) obj5;
                            Object obj6 = list2.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", obj6);
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj7);
                            try {
                                interfaceC1517f3.m(str5, list3, (C1518g) obj7);
                                a7 = U7.a(null);
                            } catch (Throwable th2) {
                                a7 = AbstractC1728g.a(new String[]{th2.getClass().getSimpleName(), th2.toString(), "Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2)});
                            }
                            aVar.K(a7);
                            return;
                        case 2:
                            InterfaceC1517f interfaceC1517f4 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj8);
                            String str6 = (String) obj8;
                            Object obj9 = list4.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj9);
                            try {
                                a8 = U7.a(interfaceC1517f4.s(str6, (C1518g) obj9));
                            } catch (Throwable th3) {
                                a8 = AbstractC1728g.a(new String[]{th3.getClass().getSimpleName(), th3.toString(), "Cause: " + th3.getCause() + ", Stacktrace: " + Log.getStackTraceString(th3)});
                            }
                            aVar.K(a8);
                            return;
                        case 3:
                            InterfaceC1517f interfaceC1517f5 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj10);
                            String str7 = (String) obj10;
                            Object obj11 = list5.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj11);
                            try {
                                a9 = U7.a(interfaceC1517f5.r(str7, (C1518g) obj11));
                            } catch (Throwable th4) {
                                a9 = AbstractC1728g.a(new String[]{th4.getClass().getSimpleName(), th4.toString(), "Cause: " + th4.getCause() + ", Stacktrace: " + Log.getStackTraceString(th4)});
                            }
                            aVar.K(a9);
                            return;
                        case 4:
                            InterfaceC1517f interfaceC1517f6 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj12);
                            String str8 = (String) obj12;
                            Object obj13 = list6.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj13);
                            try {
                                a10 = U7.a(interfaceC1517f6.q(str8, (C1518g) obj13));
                            } catch (Throwable th5) {
                                a10 = AbstractC1728g.a(new String[]{th5.getClass().getSimpleName(), th5.toString(), "Cause: " + th5.getCause() + ", Stacktrace: " + Log.getStackTraceString(th5)});
                            }
                            aVar.K(a10);
                            return;
                        case 5:
                            InterfaceC1517f interfaceC1517f7 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj14);
                            String str9 = (String) obj14;
                            Object obj15 = list7.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj15);
                            try {
                                a11 = U7.a(interfaceC1517f7.e(str9, (C1518g) obj15));
                            } catch (Throwable th6) {
                                a11 = AbstractC1728g.a(new String[]{th6.getClass().getSimpleName(), th6.toString(), "Cause: " + th6.getCause() + ", Stacktrace: " + Log.getStackTraceString(th6)});
                            }
                            aVar.K(a11);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1517f interfaceC1517f8 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj16);
                            String str10 = (String) obj16;
                            Object obj17 = list8.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Boolean", obj17);
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj18);
                            try {
                                interfaceC1517f8.o(str10, booleanValue, (C1518g) obj18);
                                a12 = U7.a(null);
                            } catch (Throwable th7) {
                                a12 = AbstractC1728g.a(new String[]{th7.getClass().getSimpleName(), th7.toString(), "Cause: " + th7.getCause() + ", Stacktrace: " + Log.getStackTraceString(th7)});
                            }
                            aVar.K(a12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1517f interfaceC1517f9 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj19);
                            String str11 = (String) obj19;
                            Object obj20 = list9.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj20);
                            try {
                                a13 = U7.a(interfaceC1517f9.p(str11, (C1518g) obj20));
                            } catch (Throwable th8) {
                                a13 = AbstractC1728g.a(new String[]{th8.getClass().getSimpleName(), th8.toString(), "Cause: " + th8.getCause() + ", Stacktrace: " + Log.getStackTraceString(th8)});
                            }
                            aVar.K(a13);
                            return;
                        case 8:
                            InterfaceC1517f interfaceC1517f10 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj21);
                            String str12 = (String) obj21;
                            Object obj22 = list10.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj22);
                            try {
                                a14 = U7.a(interfaceC1517f10.a(str12, (C1518g) obj22));
                            } catch (Throwable th9) {
                                a14 = AbstractC1728g.a(new String[]{th9.getClass().getSimpleName(), th9.toString(), "Cause: " + th9.getCause() + ", Stacktrace: " + Log.getStackTraceString(th9)});
                            }
                            aVar.K(a14);
                            return;
                        case 9:
                            InterfaceC1517f interfaceC1517f11 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj23);
                            try {
                                interfaceC1517f11.b(list12, (C1518g) obj23);
                                a15 = U7.a(null);
                            } catch (Throwable th10) {
                                a15 = AbstractC1728g.a(new String[]{th10.getClass().getSimpleName(), th10.toString(), "Cause: " + th10.getCause() + ", Stacktrace: " + Log.getStackTraceString(th10)});
                            }
                            aVar.K(a15);
                            return;
                        case 10:
                            InterfaceC1517f interfaceC1517f12 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj24);
                            try {
                                a16 = U7.a(interfaceC1517f12.l(list14, (C1518g) obj24));
                            } catch (Throwable th11) {
                                a16 = AbstractC1728g.a(new String[]{th11.getClass().getSimpleName(), th11.toString(), "Cause: " + th11.getCause() + ", Stacktrace: " + Log.getStackTraceString(th11)});
                            }
                            aVar.K(a16);
                            return;
                        case 11:
                            InterfaceC1517f interfaceC1517f13 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj25);
                            try {
                                a17 = U7.a(interfaceC1517f13.i(list16, (C1518g) obj25));
                            } catch (Throwable th12) {
                                a17 = AbstractC1728g.a(new String[]{th12.getClass().getSimpleName(), th12.toString(), "Cause: " + th12.getCause() + ", Stacktrace: " + Log.getStackTraceString(th12)});
                            }
                            aVar.K(a17);
                            return;
                        case 12:
                            InterfaceC1517f interfaceC1517f14 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj26);
                            String str13 = (String) obj26;
                            Object obj27 = list17.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj27);
                            String str14 = (String) obj27;
                            Object obj28 = list17.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj28);
                            try {
                                interfaceC1517f14.j(str13, str14, (C1518g) obj28);
                                a18 = U7.a(null);
                            } catch (Throwable th13) {
                                a18 = AbstractC1728g.a(new String[]{th13.getClass().getSimpleName(), th13.toString(), "Cause: " + th13.getCause() + ", Stacktrace: " + Log.getStackTraceString(th13)});
                            }
                            aVar.K(a18);
                            return;
                        case 13:
                            InterfaceC1517f interfaceC1517f15 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj29);
                            String str15 = (String) obj29;
                            Object obj30 = list18.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Long", obj30);
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj31);
                            try {
                                interfaceC1517f15.f(str15, longValue, (C1518g) obj31);
                                a19 = U7.a(null);
                            } catch (Throwable th14) {
                                a19 = AbstractC1728g.a(new String[]{th14.getClass().getSimpleName(), th14.toString(), "Cause: " + th14.getCause() + ", Stacktrace: " + Log.getStackTraceString(th14)});
                            }
                            aVar.K(a19);
                            return;
                        default:
                            InterfaceC1517f interfaceC1517f16 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj32);
                            String str16 = (String) obj32;
                            Object obj33 = list19.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Double", obj33);
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj34);
                            try {
                                interfaceC1517f16.c(str16, doubleValue, (C1518g) obj34);
                                a20 = U7.a(null);
                            } catch (Throwable th15) {
                                a20 = AbstractC1728g.a(new String[]{th15.getClass().getSimpleName(), th15.toString(), "Cause: " + th15.getCause() + ", Stacktrace: " + Log.getStackTraceString(th15)});
                            }
                            aVar.K(a20);
                            return;
                    }
                }
            });
        } else {
            yVar2.J(null);
        }
        O3.y yVar3 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setInt", str2), (Object) a(), (Object) e5);
        if (interfaceC1517f != null) {
            final int i8 = 13;
            yVar3.J(new InterfaceC1008b() { // from class: o5.d
                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    List a6;
                    List a7;
                    List a8;
                    List a9;
                    List a10;
                    List a11;
                    List a12;
                    List a13;
                    List a14;
                    List a15;
                    List a16;
                    List a17;
                    List a18;
                    List a19;
                    List a20;
                    switch (i8) {
                        case 0:
                            InterfaceC1517f interfaceC1517f2 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj2);
                            String str3 = (String) obj2;
                            Object obj3 = list.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj3);
                            String str4 = (String) obj3;
                            Object obj4 = list.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj4);
                            try {
                                interfaceC1517f2.d(str3, str4, (C1518g) obj4);
                                a6 = U7.a(null);
                            } catch (Throwable th) {
                                a6 = AbstractC1728g.a(new String[]{th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th)});
                            }
                            aVar.K(a6);
                            return;
                        case 1:
                            InterfaceC1517f interfaceC1517f3 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj5);
                            String str5 = (String) obj5;
                            Object obj6 = list2.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", obj6);
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj7);
                            try {
                                interfaceC1517f3.m(str5, list3, (C1518g) obj7);
                                a7 = U7.a(null);
                            } catch (Throwable th2) {
                                a7 = AbstractC1728g.a(new String[]{th2.getClass().getSimpleName(), th2.toString(), "Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2)});
                            }
                            aVar.K(a7);
                            return;
                        case 2:
                            InterfaceC1517f interfaceC1517f4 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj8);
                            String str6 = (String) obj8;
                            Object obj9 = list4.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj9);
                            try {
                                a8 = U7.a(interfaceC1517f4.s(str6, (C1518g) obj9));
                            } catch (Throwable th3) {
                                a8 = AbstractC1728g.a(new String[]{th3.getClass().getSimpleName(), th3.toString(), "Cause: " + th3.getCause() + ", Stacktrace: " + Log.getStackTraceString(th3)});
                            }
                            aVar.K(a8);
                            return;
                        case 3:
                            InterfaceC1517f interfaceC1517f5 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj10);
                            String str7 = (String) obj10;
                            Object obj11 = list5.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj11);
                            try {
                                a9 = U7.a(interfaceC1517f5.r(str7, (C1518g) obj11));
                            } catch (Throwable th4) {
                                a9 = AbstractC1728g.a(new String[]{th4.getClass().getSimpleName(), th4.toString(), "Cause: " + th4.getCause() + ", Stacktrace: " + Log.getStackTraceString(th4)});
                            }
                            aVar.K(a9);
                            return;
                        case 4:
                            InterfaceC1517f interfaceC1517f6 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj12);
                            String str8 = (String) obj12;
                            Object obj13 = list6.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj13);
                            try {
                                a10 = U7.a(interfaceC1517f6.q(str8, (C1518g) obj13));
                            } catch (Throwable th5) {
                                a10 = AbstractC1728g.a(new String[]{th5.getClass().getSimpleName(), th5.toString(), "Cause: " + th5.getCause() + ", Stacktrace: " + Log.getStackTraceString(th5)});
                            }
                            aVar.K(a10);
                            return;
                        case 5:
                            InterfaceC1517f interfaceC1517f7 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj14);
                            String str9 = (String) obj14;
                            Object obj15 = list7.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj15);
                            try {
                                a11 = U7.a(interfaceC1517f7.e(str9, (C1518g) obj15));
                            } catch (Throwable th6) {
                                a11 = AbstractC1728g.a(new String[]{th6.getClass().getSimpleName(), th6.toString(), "Cause: " + th6.getCause() + ", Stacktrace: " + Log.getStackTraceString(th6)});
                            }
                            aVar.K(a11);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1517f interfaceC1517f8 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj16);
                            String str10 = (String) obj16;
                            Object obj17 = list8.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Boolean", obj17);
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj18);
                            try {
                                interfaceC1517f8.o(str10, booleanValue, (C1518g) obj18);
                                a12 = U7.a(null);
                            } catch (Throwable th7) {
                                a12 = AbstractC1728g.a(new String[]{th7.getClass().getSimpleName(), th7.toString(), "Cause: " + th7.getCause() + ", Stacktrace: " + Log.getStackTraceString(th7)});
                            }
                            aVar.K(a12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1517f interfaceC1517f9 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj19);
                            String str11 = (String) obj19;
                            Object obj20 = list9.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj20);
                            try {
                                a13 = U7.a(interfaceC1517f9.p(str11, (C1518g) obj20));
                            } catch (Throwable th8) {
                                a13 = AbstractC1728g.a(new String[]{th8.getClass().getSimpleName(), th8.toString(), "Cause: " + th8.getCause() + ", Stacktrace: " + Log.getStackTraceString(th8)});
                            }
                            aVar.K(a13);
                            return;
                        case 8:
                            InterfaceC1517f interfaceC1517f10 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj21);
                            String str12 = (String) obj21;
                            Object obj22 = list10.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj22);
                            try {
                                a14 = U7.a(interfaceC1517f10.a(str12, (C1518g) obj22));
                            } catch (Throwable th9) {
                                a14 = AbstractC1728g.a(new String[]{th9.getClass().getSimpleName(), th9.toString(), "Cause: " + th9.getCause() + ", Stacktrace: " + Log.getStackTraceString(th9)});
                            }
                            aVar.K(a14);
                            return;
                        case 9:
                            InterfaceC1517f interfaceC1517f11 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj23);
                            try {
                                interfaceC1517f11.b(list12, (C1518g) obj23);
                                a15 = U7.a(null);
                            } catch (Throwable th10) {
                                a15 = AbstractC1728g.a(new String[]{th10.getClass().getSimpleName(), th10.toString(), "Cause: " + th10.getCause() + ", Stacktrace: " + Log.getStackTraceString(th10)});
                            }
                            aVar.K(a15);
                            return;
                        case 10:
                            InterfaceC1517f interfaceC1517f12 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj24);
                            try {
                                a16 = U7.a(interfaceC1517f12.l(list14, (C1518g) obj24));
                            } catch (Throwable th11) {
                                a16 = AbstractC1728g.a(new String[]{th11.getClass().getSimpleName(), th11.toString(), "Cause: " + th11.getCause() + ", Stacktrace: " + Log.getStackTraceString(th11)});
                            }
                            aVar.K(a16);
                            return;
                        case 11:
                            InterfaceC1517f interfaceC1517f13 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj25);
                            try {
                                a17 = U7.a(interfaceC1517f13.i(list16, (C1518g) obj25));
                            } catch (Throwable th12) {
                                a17 = AbstractC1728g.a(new String[]{th12.getClass().getSimpleName(), th12.toString(), "Cause: " + th12.getCause() + ", Stacktrace: " + Log.getStackTraceString(th12)});
                            }
                            aVar.K(a17);
                            return;
                        case 12:
                            InterfaceC1517f interfaceC1517f14 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj26);
                            String str13 = (String) obj26;
                            Object obj27 = list17.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj27);
                            String str14 = (String) obj27;
                            Object obj28 = list17.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj28);
                            try {
                                interfaceC1517f14.j(str13, str14, (C1518g) obj28);
                                a18 = U7.a(null);
                            } catch (Throwable th13) {
                                a18 = AbstractC1728g.a(new String[]{th13.getClass().getSimpleName(), th13.toString(), "Cause: " + th13.getCause() + ", Stacktrace: " + Log.getStackTraceString(th13)});
                            }
                            aVar.K(a18);
                            return;
                        case 13:
                            InterfaceC1517f interfaceC1517f15 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj29);
                            String str15 = (String) obj29;
                            Object obj30 = list18.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Long", obj30);
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj31);
                            try {
                                interfaceC1517f15.f(str15, longValue, (C1518g) obj31);
                                a19 = U7.a(null);
                            } catch (Throwable th14) {
                                a19 = AbstractC1728g.a(new String[]{th14.getClass().getSimpleName(), th14.toString(), "Cause: " + th14.getCause() + ", Stacktrace: " + Log.getStackTraceString(th14)});
                            }
                            aVar.K(a19);
                            return;
                        default:
                            InterfaceC1517f interfaceC1517f16 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj32);
                            String str16 = (String) obj32;
                            Object obj33 = list19.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Double", obj33);
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj34);
                            try {
                                interfaceC1517f16.c(str16, doubleValue, (C1518g) obj34);
                                a20 = U7.a(null);
                            } catch (Throwable th15) {
                                a20 = AbstractC1728g.a(new String[]{th15.getClass().getSimpleName(), th15.toString(), "Cause: " + th15.getCause() + ", Stacktrace: " + Log.getStackTraceString(th15)});
                            }
                            aVar.K(a20);
                            return;
                    }
                }
            });
        } else {
            yVar3.J(null);
        }
        O3.y yVar4 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setDouble", str2), (Object) a(), (Object) e5);
        if (interfaceC1517f != null) {
            final int i9 = 14;
            yVar4.J(new InterfaceC1008b() { // from class: o5.d
                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    List a6;
                    List a7;
                    List a8;
                    List a9;
                    List a10;
                    List a11;
                    List a12;
                    List a13;
                    List a14;
                    List a15;
                    List a16;
                    List a17;
                    List a18;
                    List a19;
                    List a20;
                    switch (i9) {
                        case 0:
                            InterfaceC1517f interfaceC1517f2 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj2);
                            String str3 = (String) obj2;
                            Object obj3 = list.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj3);
                            String str4 = (String) obj3;
                            Object obj4 = list.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj4);
                            try {
                                interfaceC1517f2.d(str3, str4, (C1518g) obj4);
                                a6 = U7.a(null);
                            } catch (Throwable th) {
                                a6 = AbstractC1728g.a(new String[]{th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th)});
                            }
                            aVar.K(a6);
                            return;
                        case 1:
                            InterfaceC1517f interfaceC1517f3 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj5);
                            String str5 = (String) obj5;
                            Object obj6 = list2.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", obj6);
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj7);
                            try {
                                interfaceC1517f3.m(str5, list3, (C1518g) obj7);
                                a7 = U7.a(null);
                            } catch (Throwable th2) {
                                a7 = AbstractC1728g.a(new String[]{th2.getClass().getSimpleName(), th2.toString(), "Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2)});
                            }
                            aVar.K(a7);
                            return;
                        case 2:
                            InterfaceC1517f interfaceC1517f4 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj8);
                            String str6 = (String) obj8;
                            Object obj9 = list4.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj9);
                            try {
                                a8 = U7.a(interfaceC1517f4.s(str6, (C1518g) obj9));
                            } catch (Throwable th3) {
                                a8 = AbstractC1728g.a(new String[]{th3.getClass().getSimpleName(), th3.toString(), "Cause: " + th3.getCause() + ", Stacktrace: " + Log.getStackTraceString(th3)});
                            }
                            aVar.K(a8);
                            return;
                        case 3:
                            InterfaceC1517f interfaceC1517f5 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj10);
                            String str7 = (String) obj10;
                            Object obj11 = list5.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj11);
                            try {
                                a9 = U7.a(interfaceC1517f5.r(str7, (C1518g) obj11));
                            } catch (Throwable th4) {
                                a9 = AbstractC1728g.a(new String[]{th4.getClass().getSimpleName(), th4.toString(), "Cause: " + th4.getCause() + ", Stacktrace: " + Log.getStackTraceString(th4)});
                            }
                            aVar.K(a9);
                            return;
                        case 4:
                            InterfaceC1517f interfaceC1517f6 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj12);
                            String str8 = (String) obj12;
                            Object obj13 = list6.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj13);
                            try {
                                a10 = U7.a(interfaceC1517f6.q(str8, (C1518g) obj13));
                            } catch (Throwable th5) {
                                a10 = AbstractC1728g.a(new String[]{th5.getClass().getSimpleName(), th5.toString(), "Cause: " + th5.getCause() + ", Stacktrace: " + Log.getStackTraceString(th5)});
                            }
                            aVar.K(a10);
                            return;
                        case 5:
                            InterfaceC1517f interfaceC1517f7 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj14);
                            String str9 = (String) obj14;
                            Object obj15 = list7.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj15);
                            try {
                                a11 = U7.a(interfaceC1517f7.e(str9, (C1518g) obj15));
                            } catch (Throwable th6) {
                                a11 = AbstractC1728g.a(new String[]{th6.getClass().getSimpleName(), th6.toString(), "Cause: " + th6.getCause() + ", Stacktrace: " + Log.getStackTraceString(th6)});
                            }
                            aVar.K(a11);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1517f interfaceC1517f8 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj16);
                            String str10 = (String) obj16;
                            Object obj17 = list8.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Boolean", obj17);
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj18);
                            try {
                                interfaceC1517f8.o(str10, booleanValue, (C1518g) obj18);
                                a12 = U7.a(null);
                            } catch (Throwable th7) {
                                a12 = AbstractC1728g.a(new String[]{th7.getClass().getSimpleName(), th7.toString(), "Cause: " + th7.getCause() + ", Stacktrace: " + Log.getStackTraceString(th7)});
                            }
                            aVar.K(a12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1517f interfaceC1517f9 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj19);
                            String str11 = (String) obj19;
                            Object obj20 = list9.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj20);
                            try {
                                a13 = U7.a(interfaceC1517f9.p(str11, (C1518g) obj20));
                            } catch (Throwable th8) {
                                a13 = AbstractC1728g.a(new String[]{th8.getClass().getSimpleName(), th8.toString(), "Cause: " + th8.getCause() + ", Stacktrace: " + Log.getStackTraceString(th8)});
                            }
                            aVar.K(a13);
                            return;
                        case 8:
                            InterfaceC1517f interfaceC1517f10 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj21);
                            String str12 = (String) obj21;
                            Object obj22 = list10.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj22);
                            try {
                                a14 = U7.a(interfaceC1517f10.a(str12, (C1518g) obj22));
                            } catch (Throwable th9) {
                                a14 = AbstractC1728g.a(new String[]{th9.getClass().getSimpleName(), th9.toString(), "Cause: " + th9.getCause() + ", Stacktrace: " + Log.getStackTraceString(th9)});
                            }
                            aVar.K(a14);
                            return;
                        case 9:
                            InterfaceC1517f interfaceC1517f11 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj23);
                            try {
                                interfaceC1517f11.b(list12, (C1518g) obj23);
                                a15 = U7.a(null);
                            } catch (Throwable th10) {
                                a15 = AbstractC1728g.a(new String[]{th10.getClass().getSimpleName(), th10.toString(), "Cause: " + th10.getCause() + ", Stacktrace: " + Log.getStackTraceString(th10)});
                            }
                            aVar.K(a15);
                            return;
                        case 10:
                            InterfaceC1517f interfaceC1517f12 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj24);
                            try {
                                a16 = U7.a(interfaceC1517f12.l(list14, (C1518g) obj24));
                            } catch (Throwable th11) {
                                a16 = AbstractC1728g.a(new String[]{th11.getClass().getSimpleName(), th11.toString(), "Cause: " + th11.getCause() + ", Stacktrace: " + Log.getStackTraceString(th11)});
                            }
                            aVar.K(a16);
                            return;
                        case 11:
                            InterfaceC1517f interfaceC1517f13 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj25);
                            try {
                                a17 = U7.a(interfaceC1517f13.i(list16, (C1518g) obj25));
                            } catch (Throwable th12) {
                                a17 = AbstractC1728g.a(new String[]{th12.getClass().getSimpleName(), th12.toString(), "Cause: " + th12.getCause() + ", Stacktrace: " + Log.getStackTraceString(th12)});
                            }
                            aVar.K(a17);
                            return;
                        case 12:
                            InterfaceC1517f interfaceC1517f14 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj26);
                            String str13 = (String) obj26;
                            Object obj27 = list17.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj27);
                            String str14 = (String) obj27;
                            Object obj28 = list17.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj28);
                            try {
                                interfaceC1517f14.j(str13, str14, (C1518g) obj28);
                                a18 = U7.a(null);
                            } catch (Throwable th13) {
                                a18 = AbstractC1728g.a(new String[]{th13.getClass().getSimpleName(), th13.toString(), "Cause: " + th13.getCause() + ", Stacktrace: " + Log.getStackTraceString(th13)});
                            }
                            aVar.K(a18);
                            return;
                        case 13:
                            InterfaceC1517f interfaceC1517f15 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj29);
                            String str15 = (String) obj29;
                            Object obj30 = list18.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Long", obj30);
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj31);
                            try {
                                interfaceC1517f15.f(str15, longValue, (C1518g) obj31);
                                a19 = U7.a(null);
                            } catch (Throwable th14) {
                                a19 = AbstractC1728g.a(new String[]{th14.getClass().getSimpleName(), th14.toString(), "Cause: " + th14.getCause() + ", Stacktrace: " + Log.getStackTraceString(th14)});
                            }
                            aVar.K(a19);
                            return;
                        default:
                            InterfaceC1517f interfaceC1517f16 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj32);
                            String str16 = (String) obj32;
                            Object obj33 = list19.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Double", obj33);
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj34);
                            try {
                                interfaceC1517f16.c(str16, doubleValue, (C1518g) obj34);
                                a20 = U7.a(null);
                            } catch (Throwable th15) {
                                a20 = AbstractC1728g.a(new String[]{th15.getClass().getSimpleName(), th15.toString(), "Cause: " + th15.getCause() + ", Stacktrace: " + Log.getStackTraceString(th15)});
                            }
                            aVar.K(a20);
                            return;
                    }
                }
            });
        } else {
            yVar4.J(null);
        }
        O3.y yVar5 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setEncodedStringList", str2), (Object) a(), (Object) e5);
        if (interfaceC1517f != null) {
            final int i10 = 0;
            yVar5.J(new InterfaceC1008b() { // from class: o5.d
                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    List a6;
                    List a7;
                    List a8;
                    List a9;
                    List a10;
                    List a11;
                    List a12;
                    List a13;
                    List a14;
                    List a15;
                    List a16;
                    List a17;
                    List a18;
                    List a19;
                    List a20;
                    switch (i10) {
                        case 0:
                            InterfaceC1517f interfaceC1517f2 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj2);
                            String str3 = (String) obj2;
                            Object obj3 = list.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj3);
                            String str4 = (String) obj3;
                            Object obj4 = list.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj4);
                            try {
                                interfaceC1517f2.d(str3, str4, (C1518g) obj4);
                                a6 = U7.a(null);
                            } catch (Throwable th) {
                                a6 = AbstractC1728g.a(new String[]{th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th)});
                            }
                            aVar.K(a6);
                            return;
                        case 1:
                            InterfaceC1517f interfaceC1517f3 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj5);
                            String str5 = (String) obj5;
                            Object obj6 = list2.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", obj6);
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj7);
                            try {
                                interfaceC1517f3.m(str5, list3, (C1518g) obj7);
                                a7 = U7.a(null);
                            } catch (Throwable th2) {
                                a7 = AbstractC1728g.a(new String[]{th2.getClass().getSimpleName(), th2.toString(), "Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2)});
                            }
                            aVar.K(a7);
                            return;
                        case 2:
                            InterfaceC1517f interfaceC1517f4 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj8);
                            String str6 = (String) obj8;
                            Object obj9 = list4.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj9);
                            try {
                                a8 = U7.a(interfaceC1517f4.s(str6, (C1518g) obj9));
                            } catch (Throwable th3) {
                                a8 = AbstractC1728g.a(new String[]{th3.getClass().getSimpleName(), th3.toString(), "Cause: " + th3.getCause() + ", Stacktrace: " + Log.getStackTraceString(th3)});
                            }
                            aVar.K(a8);
                            return;
                        case 3:
                            InterfaceC1517f interfaceC1517f5 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj10);
                            String str7 = (String) obj10;
                            Object obj11 = list5.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj11);
                            try {
                                a9 = U7.a(interfaceC1517f5.r(str7, (C1518g) obj11));
                            } catch (Throwable th4) {
                                a9 = AbstractC1728g.a(new String[]{th4.getClass().getSimpleName(), th4.toString(), "Cause: " + th4.getCause() + ", Stacktrace: " + Log.getStackTraceString(th4)});
                            }
                            aVar.K(a9);
                            return;
                        case 4:
                            InterfaceC1517f interfaceC1517f6 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj12);
                            String str8 = (String) obj12;
                            Object obj13 = list6.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj13);
                            try {
                                a10 = U7.a(interfaceC1517f6.q(str8, (C1518g) obj13));
                            } catch (Throwable th5) {
                                a10 = AbstractC1728g.a(new String[]{th5.getClass().getSimpleName(), th5.toString(), "Cause: " + th5.getCause() + ", Stacktrace: " + Log.getStackTraceString(th5)});
                            }
                            aVar.K(a10);
                            return;
                        case 5:
                            InterfaceC1517f interfaceC1517f7 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj14);
                            String str9 = (String) obj14;
                            Object obj15 = list7.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj15);
                            try {
                                a11 = U7.a(interfaceC1517f7.e(str9, (C1518g) obj15));
                            } catch (Throwable th6) {
                                a11 = AbstractC1728g.a(new String[]{th6.getClass().getSimpleName(), th6.toString(), "Cause: " + th6.getCause() + ", Stacktrace: " + Log.getStackTraceString(th6)});
                            }
                            aVar.K(a11);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1517f interfaceC1517f8 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj16);
                            String str10 = (String) obj16;
                            Object obj17 = list8.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Boolean", obj17);
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj18);
                            try {
                                interfaceC1517f8.o(str10, booleanValue, (C1518g) obj18);
                                a12 = U7.a(null);
                            } catch (Throwable th7) {
                                a12 = AbstractC1728g.a(new String[]{th7.getClass().getSimpleName(), th7.toString(), "Cause: " + th7.getCause() + ", Stacktrace: " + Log.getStackTraceString(th7)});
                            }
                            aVar.K(a12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1517f interfaceC1517f9 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj19);
                            String str11 = (String) obj19;
                            Object obj20 = list9.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj20);
                            try {
                                a13 = U7.a(interfaceC1517f9.p(str11, (C1518g) obj20));
                            } catch (Throwable th8) {
                                a13 = AbstractC1728g.a(new String[]{th8.getClass().getSimpleName(), th8.toString(), "Cause: " + th8.getCause() + ", Stacktrace: " + Log.getStackTraceString(th8)});
                            }
                            aVar.K(a13);
                            return;
                        case 8:
                            InterfaceC1517f interfaceC1517f10 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj21);
                            String str12 = (String) obj21;
                            Object obj22 = list10.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj22);
                            try {
                                a14 = U7.a(interfaceC1517f10.a(str12, (C1518g) obj22));
                            } catch (Throwable th9) {
                                a14 = AbstractC1728g.a(new String[]{th9.getClass().getSimpleName(), th9.toString(), "Cause: " + th9.getCause() + ", Stacktrace: " + Log.getStackTraceString(th9)});
                            }
                            aVar.K(a14);
                            return;
                        case 9:
                            InterfaceC1517f interfaceC1517f11 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj23);
                            try {
                                interfaceC1517f11.b(list12, (C1518g) obj23);
                                a15 = U7.a(null);
                            } catch (Throwable th10) {
                                a15 = AbstractC1728g.a(new String[]{th10.getClass().getSimpleName(), th10.toString(), "Cause: " + th10.getCause() + ", Stacktrace: " + Log.getStackTraceString(th10)});
                            }
                            aVar.K(a15);
                            return;
                        case 10:
                            InterfaceC1517f interfaceC1517f12 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj24);
                            try {
                                a16 = U7.a(interfaceC1517f12.l(list14, (C1518g) obj24));
                            } catch (Throwable th11) {
                                a16 = AbstractC1728g.a(new String[]{th11.getClass().getSimpleName(), th11.toString(), "Cause: " + th11.getCause() + ", Stacktrace: " + Log.getStackTraceString(th11)});
                            }
                            aVar.K(a16);
                            return;
                        case 11:
                            InterfaceC1517f interfaceC1517f13 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj25);
                            try {
                                a17 = U7.a(interfaceC1517f13.i(list16, (C1518g) obj25));
                            } catch (Throwable th12) {
                                a17 = AbstractC1728g.a(new String[]{th12.getClass().getSimpleName(), th12.toString(), "Cause: " + th12.getCause() + ", Stacktrace: " + Log.getStackTraceString(th12)});
                            }
                            aVar.K(a17);
                            return;
                        case 12:
                            InterfaceC1517f interfaceC1517f14 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj26);
                            String str13 = (String) obj26;
                            Object obj27 = list17.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj27);
                            String str14 = (String) obj27;
                            Object obj28 = list17.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj28);
                            try {
                                interfaceC1517f14.j(str13, str14, (C1518g) obj28);
                                a18 = U7.a(null);
                            } catch (Throwable th13) {
                                a18 = AbstractC1728g.a(new String[]{th13.getClass().getSimpleName(), th13.toString(), "Cause: " + th13.getCause() + ", Stacktrace: " + Log.getStackTraceString(th13)});
                            }
                            aVar.K(a18);
                            return;
                        case 13:
                            InterfaceC1517f interfaceC1517f15 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj29);
                            String str15 = (String) obj29;
                            Object obj30 = list18.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Long", obj30);
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj31);
                            try {
                                interfaceC1517f15.f(str15, longValue, (C1518g) obj31);
                                a19 = U7.a(null);
                            } catch (Throwable th14) {
                                a19 = AbstractC1728g.a(new String[]{th14.getClass().getSimpleName(), th14.toString(), "Cause: " + th14.getCause() + ", Stacktrace: " + Log.getStackTraceString(th14)});
                            }
                            aVar.K(a19);
                            return;
                        default:
                            InterfaceC1517f interfaceC1517f16 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj32);
                            String str16 = (String) obj32;
                            Object obj33 = list19.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Double", obj33);
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj34);
                            try {
                                interfaceC1517f16.c(str16, doubleValue, (C1518g) obj34);
                                a20 = U7.a(null);
                            } catch (Throwable th15) {
                                a20 = AbstractC1728g.a(new String[]{th15.getClass().getSimpleName(), th15.toString(), "Cause: " + th15.getCause() + ", Stacktrace: " + Log.getStackTraceString(th15)});
                            }
                            aVar.K(a20);
                            return;
                    }
                }
            });
        } else {
            yVar5.J(null);
        }
        O3.y yVar6 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setDeprecatedStringList", str2), (Object) a(), (Object) e5);
        if (interfaceC1517f != null) {
            final int i11 = 1;
            yVar6.J(new InterfaceC1008b() { // from class: o5.d
                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    List a6;
                    List a7;
                    List a8;
                    List a9;
                    List a10;
                    List a11;
                    List a12;
                    List a13;
                    List a14;
                    List a15;
                    List a16;
                    List a17;
                    List a18;
                    List a19;
                    List a20;
                    switch (i11) {
                        case 0:
                            InterfaceC1517f interfaceC1517f2 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj2);
                            String str3 = (String) obj2;
                            Object obj3 = list.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj3);
                            String str4 = (String) obj3;
                            Object obj4 = list.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj4);
                            try {
                                interfaceC1517f2.d(str3, str4, (C1518g) obj4);
                                a6 = U7.a(null);
                            } catch (Throwable th) {
                                a6 = AbstractC1728g.a(new String[]{th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th)});
                            }
                            aVar.K(a6);
                            return;
                        case 1:
                            InterfaceC1517f interfaceC1517f3 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj5);
                            String str5 = (String) obj5;
                            Object obj6 = list2.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", obj6);
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj7);
                            try {
                                interfaceC1517f3.m(str5, list3, (C1518g) obj7);
                                a7 = U7.a(null);
                            } catch (Throwable th2) {
                                a7 = AbstractC1728g.a(new String[]{th2.getClass().getSimpleName(), th2.toString(), "Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2)});
                            }
                            aVar.K(a7);
                            return;
                        case 2:
                            InterfaceC1517f interfaceC1517f4 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj8);
                            String str6 = (String) obj8;
                            Object obj9 = list4.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj9);
                            try {
                                a8 = U7.a(interfaceC1517f4.s(str6, (C1518g) obj9));
                            } catch (Throwable th3) {
                                a8 = AbstractC1728g.a(new String[]{th3.getClass().getSimpleName(), th3.toString(), "Cause: " + th3.getCause() + ", Stacktrace: " + Log.getStackTraceString(th3)});
                            }
                            aVar.K(a8);
                            return;
                        case 3:
                            InterfaceC1517f interfaceC1517f5 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj10);
                            String str7 = (String) obj10;
                            Object obj11 = list5.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj11);
                            try {
                                a9 = U7.a(interfaceC1517f5.r(str7, (C1518g) obj11));
                            } catch (Throwable th4) {
                                a9 = AbstractC1728g.a(new String[]{th4.getClass().getSimpleName(), th4.toString(), "Cause: " + th4.getCause() + ", Stacktrace: " + Log.getStackTraceString(th4)});
                            }
                            aVar.K(a9);
                            return;
                        case 4:
                            InterfaceC1517f interfaceC1517f6 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj12);
                            String str8 = (String) obj12;
                            Object obj13 = list6.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj13);
                            try {
                                a10 = U7.a(interfaceC1517f6.q(str8, (C1518g) obj13));
                            } catch (Throwable th5) {
                                a10 = AbstractC1728g.a(new String[]{th5.getClass().getSimpleName(), th5.toString(), "Cause: " + th5.getCause() + ", Stacktrace: " + Log.getStackTraceString(th5)});
                            }
                            aVar.K(a10);
                            return;
                        case 5:
                            InterfaceC1517f interfaceC1517f7 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj14);
                            String str9 = (String) obj14;
                            Object obj15 = list7.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj15);
                            try {
                                a11 = U7.a(interfaceC1517f7.e(str9, (C1518g) obj15));
                            } catch (Throwable th6) {
                                a11 = AbstractC1728g.a(new String[]{th6.getClass().getSimpleName(), th6.toString(), "Cause: " + th6.getCause() + ", Stacktrace: " + Log.getStackTraceString(th6)});
                            }
                            aVar.K(a11);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1517f interfaceC1517f8 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj16);
                            String str10 = (String) obj16;
                            Object obj17 = list8.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Boolean", obj17);
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj18);
                            try {
                                interfaceC1517f8.o(str10, booleanValue, (C1518g) obj18);
                                a12 = U7.a(null);
                            } catch (Throwable th7) {
                                a12 = AbstractC1728g.a(new String[]{th7.getClass().getSimpleName(), th7.toString(), "Cause: " + th7.getCause() + ", Stacktrace: " + Log.getStackTraceString(th7)});
                            }
                            aVar.K(a12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1517f interfaceC1517f9 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj19);
                            String str11 = (String) obj19;
                            Object obj20 = list9.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj20);
                            try {
                                a13 = U7.a(interfaceC1517f9.p(str11, (C1518g) obj20));
                            } catch (Throwable th8) {
                                a13 = AbstractC1728g.a(new String[]{th8.getClass().getSimpleName(), th8.toString(), "Cause: " + th8.getCause() + ", Stacktrace: " + Log.getStackTraceString(th8)});
                            }
                            aVar.K(a13);
                            return;
                        case 8:
                            InterfaceC1517f interfaceC1517f10 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj21);
                            String str12 = (String) obj21;
                            Object obj22 = list10.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj22);
                            try {
                                a14 = U7.a(interfaceC1517f10.a(str12, (C1518g) obj22));
                            } catch (Throwable th9) {
                                a14 = AbstractC1728g.a(new String[]{th9.getClass().getSimpleName(), th9.toString(), "Cause: " + th9.getCause() + ", Stacktrace: " + Log.getStackTraceString(th9)});
                            }
                            aVar.K(a14);
                            return;
                        case 9:
                            InterfaceC1517f interfaceC1517f11 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj23);
                            try {
                                interfaceC1517f11.b(list12, (C1518g) obj23);
                                a15 = U7.a(null);
                            } catch (Throwable th10) {
                                a15 = AbstractC1728g.a(new String[]{th10.getClass().getSimpleName(), th10.toString(), "Cause: " + th10.getCause() + ", Stacktrace: " + Log.getStackTraceString(th10)});
                            }
                            aVar.K(a15);
                            return;
                        case 10:
                            InterfaceC1517f interfaceC1517f12 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj24);
                            try {
                                a16 = U7.a(interfaceC1517f12.l(list14, (C1518g) obj24));
                            } catch (Throwable th11) {
                                a16 = AbstractC1728g.a(new String[]{th11.getClass().getSimpleName(), th11.toString(), "Cause: " + th11.getCause() + ", Stacktrace: " + Log.getStackTraceString(th11)});
                            }
                            aVar.K(a16);
                            return;
                        case 11:
                            InterfaceC1517f interfaceC1517f13 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj25);
                            try {
                                a17 = U7.a(interfaceC1517f13.i(list16, (C1518g) obj25));
                            } catch (Throwable th12) {
                                a17 = AbstractC1728g.a(new String[]{th12.getClass().getSimpleName(), th12.toString(), "Cause: " + th12.getCause() + ", Stacktrace: " + Log.getStackTraceString(th12)});
                            }
                            aVar.K(a17);
                            return;
                        case 12:
                            InterfaceC1517f interfaceC1517f14 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj26);
                            String str13 = (String) obj26;
                            Object obj27 = list17.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj27);
                            String str14 = (String) obj27;
                            Object obj28 = list17.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj28);
                            try {
                                interfaceC1517f14.j(str13, str14, (C1518g) obj28);
                                a18 = U7.a(null);
                            } catch (Throwable th13) {
                                a18 = AbstractC1728g.a(new String[]{th13.getClass().getSimpleName(), th13.toString(), "Cause: " + th13.getCause() + ", Stacktrace: " + Log.getStackTraceString(th13)});
                            }
                            aVar.K(a18);
                            return;
                        case 13:
                            InterfaceC1517f interfaceC1517f15 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj29);
                            String str15 = (String) obj29;
                            Object obj30 = list18.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Long", obj30);
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj31);
                            try {
                                interfaceC1517f15.f(str15, longValue, (C1518g) obj31);
                                a19 = U7.a(null);
                            } catch (Throwable th14) {
                                a19 = AbstractC1728g.a(new String[]{th14.getClass().getSimpleName(), th14.toString(), "Cause: " + th14.getCause() + ", Stacktrace: " + Log.getStackTraceString(th14)});
                            }
                            aVar.K(a19);
                            return;
                        default:
                            InterfaceC1517f interfaceC1517f16 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj32);
                            String str16 = (String) obj32;
                            Object obj33 = list19.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Double", obj33);
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj34);
                            try {
                                interfaceC1517f16.c(str16, doubleValue, (C1518g) obj34);
                                a20 = U7.a(null);
                            } catch (Throwable th15) {
                                a20 = AbstractC1728g.a(new String[]{th15.getClass().getSimpleName(), th15.toString(), "Cause: " + th15.getCause() + ", Stacktrace: " + Log.getStackTraceString(th15)});
                            }
                            aVar.K(a20);
                            return;
                    }
                }
            });
        } else {
            yVar6.J(null);
        }
        O3.y yVar7 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getString", str2), (Object) a(), (Object) e5);
        if (interfaceC1517f != null) {
            final int i12 = 2;
            yVar7.J(new InterfaceC1008b() { // from class: o5.d
                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    List a6;
                    List a7;
                    List a8;
                    List a9;
                    List a10;
                    List a11;
                    List a12;
                    List a13;
                    List a14;
                    List a15;
                    List a16;
                    List a17;
                    List a18;
                    List a19;
                    List a20;
                    switch (i12) {
                        case 0:
                            InterfaceC1517f interfaceC1517f2 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj2);
                            String str3 = (String) obj2;
                            Object obj3 = list.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj3);
                            String str4 = (String) obj3;
                            Object obj4 = list.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj4);
                            try {
                                interfaceC1517f2.d(str3, str4, (C1518g) obj4);
                                a6 = U7.a(null);
                            } catch (Throwable th) {
                                a6 = AbstractC1728g.a(new String[]{th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th)});
                            }
                            aVar.K(a6);
                            return;
                        case 1:
                            InterfaceC1517f interfaceC1517f3 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj5);
                            String str5 = (String) obj5;
                            Object obj6 = list2.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", obj6);
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj7);
                            try {
                                interfaceC1517f3.m(str5, list3, (C1518g) obj7);
                                a7 = U7.a(null);
                            } catch (Throwable th2) {
                                a7 = AbstractC1728g.a(new String[]{th2.getClass().getSimpleName(), th2.toString(), "Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2)});
                            }
                            aVar.K(a7);
                            return;
                        case 2:
                            InterfaceC1517f interfaceC1517f4 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj8);
                            String str6 = (String) obj8;
                            Object obj9 = list4.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj9);
                            try {
                                a8 = U7.a(interfaceC1517f4.s(str6, (C1518g) obj9));
                            } catch (Throwable th3) {
                                a8 = AbstractC1728g.a(new String[]{th3.getClass().getSimpleName(), th3.toString(), "Cause: " + th3.getCause() + ", Stacktrace: " + Log.getStackTraceString(th3)});
                            }
                            aVar.K(a8);
                            return;
                        case 3:
                            InterfaceC1517f interfaceC1517f5 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj10);
                            String str7 = (String) obj10;
                            Object obj11 = list5.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj11);
                            try {
                                a9 = U7.a(interfaceC1517f5.r(str7, (C1518g) obj11));
                            } catch (Throwable th4) {
                                a9 = AbstractC1728g.a(new String[]{th4.getClass().getSimpleName(), th4.toString(), "Cause: " + th4.getCause() + ", Stacktrace: " + Log.getStackTraceString(th4)});
                            }
                            aVar.K(a9);
                            return;
                        case 4:
                            InterfaceC1517f interfaceC1517f6 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj12);
                            String str8 = (String) obj12;
                            Object obj13 = list6.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj13);
                            try {
                                a10 = U7.a(interfaceC1517f6.q(str8, (C1518g) obj13));
                            } catch (Throwable th5) {
                                a10 = AbstractC1728g.a(new String[]{th5.getClass().getSimpleName(), th5.toString(), "Cause: " + th5.getCause() + ", Stacktrace: " + Log.getStackTraceString(th5)});
                            }
                            aVar.K(a10);
                            return;
                        case 5:
                            InterfaceC1517f interfaceC1517f7 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj14);
                            String str9 = (String) obj14;
                            Object obj15 = list7.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj15);
                            try {
                                a11 = U7.a(interfaceC1517f7.e(str9, (C1518g) obj15));
                            } catch (Throwable th6) {
                                a11 = AbstractC1728g.a(new String[]{th6.getClass().getSimpleName(), th6.toString(), "Cause: " + th6.getCause() + ", Stacktrace: " + Log.getStackTraceString(th6)});
                            }
                            aVar.K(a11);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1517f interfaceC1517f8 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj16);
                            String str10 = (String) obj16;
                            Object obj17 = list8.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Boolean", obj17);
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj18);
                            try {
                                interfaceC1517f8.o(str10, booleanValue, (C1518g) obj18);
                                a12 = U7.a(null);
                            } catch (Throwable th7) {
                                a12 = AbstractC1728g.a(new String[]{th7.getClass().getSimpleName(), th7.toString(), "Cause: " + th7.getCause() + ", Stacktrace: " + Log.getStackTraceString(th7)});
                            }
                            aVar.K(a12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1517f interfaceC1517f9 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj19);
                            String str11 = (String) obj19;
                            Object obj20 = list9.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj20);
                            try {
                                a13 = U7.a(interfaceC1517f9.p(str11, (C1518g) obj20));
                            } catch (Throwable th8) {
                                a13 = AbstractC1728g.a(new String[]{th8.getClass().getSimpleName(), th8.toString(), "Cause: " + th8.getCause() + ", Stacktrace: " + Log.getStackTraceString(th8)});
                            }
                            aVar.K(a13);
                            return;
                        case 8:
                            InterfaceC1517f interfaceC1517f10 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj21);
                            String str12 = (String) obj21;
                            Object obj22 = list10.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj22);
                            try {
                                a14 = U7.a(interfaceC1517f10.a(str12, (C1518g) obj22));
                            } catch (Throwable th9) {
                                a14 = AbstractC1728g.a(new String[]{th9.getClass().getSimpleName(), th9.toString(), "Cause: " + th9.getCause() + ", Stacktrace: " + Log.getStackTraceString(th9)});
                            }
                            aVar.K(a14);
                            return;
                        case 9:
                            InterfaceC1517f interfaceC1517f11 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj23);
                            try {
                                interfaceC1517f11.b(list12, (C1518g) obj23);
                                a15 = U7.a(null);
                            } catch (Throwable th10) {
                                a15 = AbstractC1728g.a(new String[]{th10.getClass().getSimpleName(), th10.toString(), "Cause: " + th10.getCause() + ", Stacktrace: " + Log.getStackTraceString(th10)});
                            }
                            aVar.K(a15);
                            return;
                        case 10:
                            InterfaceC1517f interfaceC1517f12 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj24);
                            try {
                                a16 = U7.a(interfaceC1517f12.l(list14, (C1518g) obj24));
                            } catch (Throwable th11) {
                                a16 = AbstractC1728g.a(new String[]{th11.getClass().getSimpleName(), th11.toString(), "Cause: " + th11.getCause() + ", Stacktrace: " + Log.getStackTraceString(th11)});
                            }
                            aVar.K(a16);
                            return;
                        case 11:
                            InterfaceC1517f interfaceC1517f13 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj25);
                            try {
                                a17 = U7.a(interfaceC1517f13.i(list16, (C1518g) obj25));
                            } catch (Throwable th12) {
                                a17 = AbstractC1728g.a(new String[]{th12.getClass().getSimpleName(), th12.toString(), "Cause: " + th12.getCause() + ", Stacktrace: " + Log.getStackTraceString(th12)});
                            }
                            aVar.K(a17);
                            return;
                        case 12:
                            InterfaceC1517f interfaceC1517f14 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj26);
                            String str13 = (String) obj26;
                            Object obj27 = list17.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj27);
                            String str14 = (String) obj27;
                            Object obj28 = list17.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj28);
                            try {
                                interfaceC1517f14.j(str13, str14, (C1518g) obj28);
                                a18 = U7.a(null);
                            } catch (Throwable th13) {
                                a18 = AbstractC1728g.a(new String[]{th13.getClass().getSimpleName(), th13.toString(), "Cause: " + th13.getCause() + ", Stacktrace: " + Log.getStackTraceString(th13)});
                            }
                            aVar.K(a18);
                            return;
                        case 13:
                            InterfaceC1517f interfaceC1517f15 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj29);
                            String str15 = (String) obj29;
                            Object obj30 = list18.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Long", obj30);
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj31);
                            try {
                                interfaceC1517f15.f(str15, longValue, (C1518g) obj31);
                                a19 = U7.a(null);
                            } catch (Throwable th14) {
                                a19 = AbstractC1728g.a(new String[]{th14.getClass().getSimpleName(), th14.toString(), "Cause: " + th14.getCause() + ", Stacktrace: " + Log.getStackTraceString(th14)});
                            }
                            aVar.K(a19);
                            return;
                        default:
                            InterfaceC1517f interfaceC1517f16 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj32);
                            String str16 = (String) obj32;
                            Object obj33 = list19.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Double", obj33);
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj34);
                            try {
                                interfaceC1517f16.c(str16, doubleValue, (C1518g) obj34);
                                a20 = U7.a(null);
                            } catch (Throwable th15) {
                                a20 = AbstractC1728g.a(new String[]{th15.getClass().getSimpleName(), th15.toString(), "Cause: " + th15.getCause() + ", Stacktrace: " + Log.getStackTraceString(th15)});
                            }
                            aVar.K(a20);
                            return;
                    }
                }
            });
        } else {
            yVar7.J(null);
        }
        O3.y yVar8 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getBool", str2), (Object) a(), (Object) e5);
        if (interfaceC1517f != null) {
            final int i13 = 3;
            yVar8.J(new InterfaceC1008b() { // from class: o5.d
                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    List a6;
                    List a7;
                    List a8;
                    List a9;
                    List a10;
                    List a11;
                    List a12;
                    List a13;
                    List a14;
                    List a15;
                    List a16;
                    List a17;
                    List a18;
                    List a19;
                    List a20;
                    switch (i13) {
                        case 0:
                            InterfaceC1517f interfaceC1517f2 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj2);
                            String str3 = (String) obj2;
                            Object obj3 = list.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj3);
                            String str4 = (String) obj3;
                            Object obj4 = list.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj4);
                            try {
                                interfaceC1517f2.d(str3, str4, (C1518g) obj4);
                                a6 = U7.a(null);
                            } catch (Throwable th) {
                                a6 = AbstractC1728g.a(new String[]{th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th)});
                            }
                            aVar.K(a6);
                            return;
                        case 1:
                            InterfaceC1517f interfaceC1517f3 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj5);
                            String str5 = (String) obj5;
                            Object obj6 = list2.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", obj6);
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj7);
                            try {
                                interfaceC1517f3.m(str5, list3, (C1518g) obj7);
                                a7 = U7.a(null);
                            } catch (Throwable th2) {
                                a7 = AbstractC1728g.a(new String[]{th2.getClass().getSimpleName(), th2.toString(), "Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2)});
                            }
                            aVar.K(a7);
                            return;
                        case 2:
                            InterfaceC1517f interfaceC1517f4 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj8);
                            String str6 = (String) obj8;
                            Object obj9 = list4.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj9);
                            try {
                                a8 = U7.a(interfaceC1517f4.s(str6, (C1518g) obj9));
                            } catch (Throwable th3) {
                                a8 = AbstractC1728g.a(new String[]{th3.getClass().getSimpleName(), th3.toString(), "Cause: " + th3.getCause() + ", Stacktrace: " + Log.getStackTraceString(th3)});
                            }
                            aVar.K(a8);
                            return;
                        case 3:
                            InterfaceC1517f interfaceC1517f5 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj10);
                            String str7 = (String) obj10;
                            Object obj11 = list5.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj11);
                            try {
                                a9 = U7.a(interfaceC1517f5.r(str7, (C1518g) obj11));
                            } catch (Throwable th4) {
                                a9 = AbstractC1728g.a(new String[]{th4.getClass().getSimpleName(), th4.toString(), "Cause: " + th4.getCause() + ", Stacktrace: " + Log.getStackTraceString(th4)});
                            }
                            aVar.K(a9);
                            return;
                        case 4:
                            InterfaceC1517f interfaceC1517f6 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj12);
                            String str8 = (String) obj12;
                            Object obj13 = list6.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj13);
                            try {
                                a10 = U7.a(interfaceC1517f6.q(str8, (C1518g) obj13));
                            } catch (Throwable th5) {
                                a10 = AbstractC1728g.a(new String[]{th5.getClass().getSimpleName(), th5.toString(), "Cause: " + th5.getCause() + ", Stacktrace: " + Log.getStackTraceString(th5)});
                            }
                            aVar.K(a10);
                            return;
                        case 5:
                            InterfaceC1517f interfaceC1517f7 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj14);
                            String str9 = (String) obj14;
                            Object obj15 = list7.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj15);
                            try {
                                a11 = U7.a(interfaceC1517f7.e(str9, (C1518g) obj15));
                            } catch (Throwable th6) {
                                a11 = AbstractC1728g.a(new String[]{th6.getClass().getSimpleName(), th6.toString(), "Cause: " + th6.getCause() + ", Stacktrace: " + Log.getStackTraceString(th6)});
                            }
                            aVar.K(a11);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1517f interfaceC1517f8 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj16);
                            String str10 = (String) obj16;
                            Object obj17 = list8.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Boolean", obj17);
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj18);
                            try {
                                interfaceC1517f8.o(str10, booleanValue, (C1518g) obj18);
                                a12 = U7.a(null);
                            } catch (Throwable th7) {
                                a12 = AbstractC1728g.a(new String[]{th7.getClass().getSimpleName(), th7.toString(), "Cause: " + th7.getCause() + ", Stacktrace: " + Log.getStackTraceString(th7)});
                            }
                            aVar.K(a12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1517f interfaceC1517f9 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj19);
                            String str11 = (String) obj19;
                            Object obj20 = list9.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj20);
                            try {
                                a13 = U7.a(interfaceC1517f9.p(str11, (C1518g) obj20));
                            } catch (Throwable th8) {
                                a13 = AbstractC1728g.a(new String[]{th8.getClass().getSimpleName(), th8.toString(), "Cause: " + th8.getCause() + ", Stacktrace: " + Log.getStackTraceString(th8)});
                            }
                            aVar.K(a13);
                            return;
                        case 8:
                            InterfaceC1517f interfaceC1517f10 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj21);
                            String str12 = (String) obj21;
                            Object obj22 = list10.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj22);
                            try {
                                a14 = U7.a(interfaceC1517f10.a(str12, (C1518g) obj22));
                            } catch (Throwable th9) {
                                a14 = AbstractC1728g.a(new String[]{th9.getClass().getSimpleName(), th9.toString(), "Cause: " + th9.getCause() + ", Stacktrace: " + Log.getStackTraceString(th9)});
                            }
                            aVar.K(a14);
                            return;
                        case 9:
                            InterfaceC1517f interfaceC1517f11 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj23);
                            try {
                                interfaceC1517f11.b(list12, (C1518g) obj23);
                                a15 = U7.a(null);
                            } catch (Throwable th10) {
                                a15 = AbstractC1728g.a(new String[]{th10.getClass().getSimpleName(), th10.toString(), "Cause: " + th10.getCause() + ", Stacktrace: " + Log.getStackTraceString(th10)});
                            }
                            aVar.K(a15);
                            return;
                        case 10:
                            InterfaceC1517f interfaceC1517f12 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj24);
                            try {
                                a16 = U7.a(interfaceC1517f12.l(list14, (C1518g) obj24));
                            } catch (Throwable th11) {
                                a16 = AbstractC1728g.a(new String[]{th11.getClass().getSimpleName(), th11.toString(), "Cause: " + th11.getCause() + ", Stacktrace: " + Log.getStackTraceString(th11)});
                            }
                            aVar.K(a16);
                            return;
                        case 11:
                            InterfaceC1517f interfaceC1517f13 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj25);
                            try {
                                a17 = U7.a(interfaceC1517f13.i(list16, (C1518g) obj25));
                            } catch (Throwable th12) {
                                a17 = AbstractC1728g.a(new String[]{th12.getClass().getSimpleName(), th12.toString(), "Cause: " + th12.getCause() + ", Stacktrace: " + Log.getStackTraceString(th12)});
                            }
                            aVar.K(a17);
                            return;
                        case 12:
                            InterfaceC1517f interfaceC1517f14 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj26);
                            String str13 = (String) obj26;
                            Object obj27 = list17.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj27);
                            String str14 = (String) obj27;
                            Object obj28 = list17.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj28);
                            try {
                                interfaceC1517f14.j(str13, str14, (C1518g) obj28);
                                a18 = U7.a(null);
                            } catch (Throwable th13) {
                                a18 = AbstractC1728g.a(new String[]{th13.getClass().getSimpleName(), th13.toString(), "Cause: " + th13.getCause() + ", Stacktrace: " + Log.getStackTraceString(th13)});
                            }
                            aVar.K(a18);
                            return;
                        case 13:
                            InterfaceC1517f interfaceC1517f15 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj29);
                            String str15 = (String) obj29;
                            Object obj30 = list18.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Long", obj30);
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj31);
                            try {
                                interfaceC1517f15.f(str15, longValue, (C1518g) obj31);
                                a19 = U7.a(null);
                            } catch (Throwable th14) {
                                a19 = AbstractC1728g.a(new String[]{th14.getClass().getSimpleName(), th14.toString(), "Cause: " + th14.getCause() + ", Stacktrace: " + Log.getStackTraceString(th14)});
                            }
                            aVar.K(a19);
                            return;
                        default:
                            InterfaceC1517f interfaceC1517f16 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj32);
                            String str16 = (String) obj32;
                            Object obj33 = list19.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Double", obj33);
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj34);
                            try {
                                interfaceC1517f16.c(str16, doubleValue, (C1518g) obj34);
                                a20 = U7.a(null);
                            } catch (Throwable th15) {
                                a20 = AbstractC1728g.a(new String[]{th15.getClass().getSimpleName(), th15.toString(), "Cause: " + th15.getCause() + ", Stacktrace: " + Log.getStackTraceString(th15)});
                            }
                            aVar.K(a20);
                            return;
                    }
                }
            });
        } else {
            yVar8.J(null);
        }
        O3.y yVar9 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getDouble", str2), (Object) a(), (Object) e5);
        if (interfaceC1517f != null) {
            final int i14 = 4;
            yVar9.J(new InterfaceC1008b() { // from class: o5.d
                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    List a6;
                    List a7;
                    List a8;
                    List a9;
                    List a10;
                    List a11;
                    List a12;
                    List a13;
                    List a14;
                    List a15;
                    List a16;
                    List a17;
                    List a18;
                    List a19;
                    List a20;
                    switch (i14) {
                        case 0:
                            InterfaceC1517f interfaceC1517f2 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj2);
                            String str3 = (String) obj2;
                            Object obj3 = list.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj3);
                            String str4 = (String) obj3;
                            Object obj4 = list.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj4);
                            try {
                                interfaceC1517f2.d(str3, str4, (C1518g) obj4);
                                a6 = U7.a(null);
                            } catch (Throwable th) {
                                a6 = AbstractC1728g.a(new String[]{th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th)});
                            }
                            aVar.K(a6);
                            return;
                        case 1:
                            InterfaceC1517f interfaceC1517f3 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj5);
                            String str5 = (String) obj5;
                            Object obj6 = list2.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", obj6);
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj7);
                            try {
                                interfaceC1517f3.m(str5, list3, (C1518g) obj7);
                                a7 = U7.a(null);
                            } catch (Throwable th2) {
                                a7 = AbstractC1728g.a(new String[]{th2.getClass().getSimpleName(), th2.toString(), "Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2)});
                            }
                            aVar.K(a7);
                            return;
                        case 2:
                            InterfaceC1517f interfaceC1517f4 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj8);
                            String str6 = (String) obj8;
                            Object obj9 = list4.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj9);
                            try {
                                a8 = U7.a(interfaceC1517f4.s(str6, (C1518g) obj9));
                            } catch (Throwable th3) {
                                a8 = AbstractC1728g.a(new String[]{th3.getClass().getSimpleName(), th3.toString(), "Cause: " + th3.getCause() + ", Stacktrace: " + Log.getStackTraceString(th3)});
                            }
                            aVar.K(a8);
                            return;
                        case 3:
                            InterfaceC1517f interfaceC1517f5 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj10);
                            String str7 = (String) obj10;
                            Object obj11 = list5.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj11);
                            try {
                                a9 = U7.a(interfaceC1517f5.r(str7, (C1518g) obj11));
                            } catch (Throwable th4) {
                                a9 = AbstractC1728g.a(new String[]{th4.getClass().getSimpleName(), th4.toString(), "Cause: " + th4.getCause() + ", Stacktrace: " + Log.getStackTraceString(th4)});
                            }
                            aVar.K(a9);
                            return;
                        case 4:
                            InterfaceC1517f interfaceC1517f6 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj12);
                            String str8 = (String) obj12;
                            Object obj13 = list6.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj13);
                            try {
                                a10 = U7.a(interfaceC1517f6.q(str8, (C1518g) obj13));
                            } catch (Throwable th5) {
                                a10 = AbstractC1728g.a(new String[]{th5.getClass().getSimpleName(), th5.toString(), "Cause: " + th5.getCause() + ", Stacktrace: " + Log.getStackTraceString(th5)});
                            }
                            aVar.K(a10);
                            return;
                        case 5:
                            InterfaceC1517f interfaceC1517f7 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj14);
                            String str9 = (String) obj14;
                            Object obj15 = list7.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj15);
                            try {
                                a11 = U7.a(interfaceC1517f7.e(str9, (C1518g) obj15));
                            } catch (Throwable th6) {
                                a11 = AbstractC1728g.a(new String[]{th6.getClass().getSimpleName(), th6.toString(), "Cause: " + th6.getCause() + ", Stacktrace: " + Log.getStackTraceString(th6)});
                            }
                            aVar.K(a11);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1517f interfaceC1517f8 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj16);
                            String str10 = (String) obj16;
                            Object obj17 = list8.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Boolean", obj17);
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj18);
                            try {
                                interfaceC1517f8.o(str10, booleanValue, (C1518g) obj18);
                                a12 = U7.a(null);
                            } catch (Throwable th7) {
                                a12 = AbstractC1728g.a(new String[]{th7.getClass().getSimpleName(), th7.toString(), "Cause: " + th7.getCause() + ", Stacktrace: " + Log.getStackTraceString(th7)});
                            }
                            aVar.K(a12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1517f interfaceC1517f9 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj19);
                            String str11 = (String) obj19;
                            Object obj20 = list9.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj20);
                            try {
                                a13 = U7.a(interfaceC1517f9.p(str11, (C1518g) obj20));
                            } catch (Throwable th8) {
                                a13 = AbstractC1728g.a(new String[]{th8.getClass().getSimpleName(), th8.toString(), "Cause: " + th8.getCause() + ", Stacktrace: " + Log.getStackTraceString(th8)});
                            }
                            aVar.K(a13);
                            return;
                        case 8:
                            InterfaceC1517f interfaceC1517f10 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj21);
                            String str12 = (String) obj21;
                            Object obj22 = list10.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj22);
                            try {
                                a14 = U7.a(interfaceC1517f10.a(str12, (C1518g) obj22));
                            } catch (Throwable th9) {
                                a14 = AbstractC1728g.a(new String[]{th9.getClass().getSimpleName(), th9.toString(), "Cause: " + th9.getCause() + ", Stacktrace: " + Log.getStackTraceString(th9)});
                            }
                            aVar.K(a14);
                            return;
                        case 9:
                            InterfaceC1517f interfaceC1517f11 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj23);
                            try {
                                interfaceC1517f11.b(list12, (C1518g) obj23);
                                a15 = U7.a(null);
                            } catch (Throwable th10) {
                                a15 = AbstractC1728g.a(new String[]{th10.getClass().getSimpleName(), th10.toString(), "Cause: " + th10.getCause() + ", Stacktrace: " + Log.getStackTraceString(th10)});
                            }
                            aVar.K(a15);
                            return;
                        case 10:
                            InterfaceC1517f interfaceC1517f12 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj24);
                            try {
                                a16 = U7.a(interfaceC1517f12.l(list14, (C1518g) obj24));
                            } catch (Throwable th11) {
                                a16 = AbstractC1728g.a(new String[]{th11.getClass().getSimpleName(), th11.toString(), "Cause: " + th11.getCause() + ", Stacktrace: " + Log.getStackTraceString(th11)});
                            }
                            aVar.K(a16);
                            return;
                        case 11:
                            InterfaceC1517f interfaceC1517f13 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj25);
                            try {
                                a17 = U7.a(interfaceC1517f13.i(list16, (C1518g) obj25));
                            } catch (Throwable th12) {
                                a17 = AbstractC1728g.a(new String[]{th12.getClass().getSimpleName(), th12.toString(), "Cause: " + th12.getCause() + ", Stacktrace: " + Log.getStackTraceString(th12)});
                            }
                            aVar.K(a17);
                            return;
                        case 12:
                            InterfaceC1517f interfaceC1517f14 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj26);
                            String str13 = (String) obj26;
                            Object obj27 = list17.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj27);
                            String str14 = (String) obj27;
                            Object obj28 = list17.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj28);
                            try {
                                interfaceC1517f14.j(str13, str14, (C1518g) obj28);
                                a18 = U7.a(null);
                            } catch (Throwable th13) {
                                a18 = AbstractC1728g.a(new String[]{th13.getClass().getSimpleName(), th13.toString(), "Cause: " + th13.getCause() + ", Stacktrace: " + Log.getStackTraceString(th13)});
                            }
                            aVar.K(a18);
                            return;
                        case 13:
                            InterfaceC1517f interfaceC1517f15 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj29);
                            String str15 = (String) obj29;
                            Object obj30 = list18.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Long", obj30);
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj31);
                            try {
                                interfaceC1517f15.f(str15, longValue, (C1518g) obj31);
                                a19 = U7.a(null);
                            } catch (Throwable th14) {
                                a19 = AbstractC1728g.a(new String[]{th14.getClass().getSimpleName(), th14.toString(), "Cause: " + th14.getCause() + ", Stacktrace: " + Log.getStackTraceString(th14)});
                            }
                            aVar.K(a19);
                            return;
                        default:
                            InterfaceC1517f interfaceC1517f16 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj32);
                            String str16 = (String) obj32;
                            Object obj33 = list19.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Double", obj33);
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj34);
                            try {
                                interfaceC1517f16.c(str16, doubleValue, (C1518g) obj34);
                                a20 = U7.a(null);
                            } catch (Throwable th15) {
                                a20 = AbstractC1728g.a(new String[]{th15.getClass().getSimpleName(), th15.toString(), "Cause: " + th15.getCause() + ", Stacktrace: " + Log.getStackTraceString(th15)});
                            }
                            aVar.K(a20);
                            return;
                    }
                }
            });
        } else {
            yVar9.J(null);
        }
        O3.y yVar10 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getInt", str2), (Object) a(), (Object) e5);
        if (interfaceC1517f != null) {
            final int i15 = 5;
            yVar10.J(new InterfaceC1008b() { // from class: o5.d
                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    List a6;
                    List a7;
                    List a8;
                    List a9;
                    List a10;
                    List a11;
                    List a12;
                    List a13;
                    List a14;
                    List a15;
                    List a16;
                    List a17;
                    List a18;
                    List a19;
                    List a20;
                    switch (i15) {
                        case 0:
                            InterfaceC1517f interfaceC1517f2 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj2);
                            String str3 = (String) obj2;
                            Object obj3 = list.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj3);
                            String str4 = (String) obj3;
                            Object obj4 = list.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj4);
                            try {
                                interfaceC1517f2.d(str3, str4, (C1518g) obj4);
                                a6 = U7.a(null);
                            } catch (Throwable th) {
                                a6 = AbstractC1728g.a(new String[]{th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th)});
                            }
                            aVar.K(a6);
                            return;
                        case 1:
                            InterfaceC1517f interfaceC1517f3 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj5);
                            String str5 = (String) obj5;
                            Object obj6 = list2.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", obj6);
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj7);
                            try {
                                interfaceC1517f3.m(str5, list3, (C1518g) obj7);
                                a7 = U7.a(null);
                            } catch (Throwable th2) {
                                a7 = AbstractC1728g.a(new String[]{th2.getClass().getSimpleName(), th2.toString(), "Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2)});
                            }
                            aVar.K(a7);
                            return;
                        case 2:
                            InterfaceC1517f interfaceC1517f4 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj8);
                            String str6 = (String) obj8;
                            Object obj9 = list4.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj9);
                            try {
                                a8 = U7.a(interfaceC1517f4.s(str6, (C1518g) obj9));
                            } catch (Throwable th3) {
                                a8 = AbstractC1728g.a(new String[]{th3.getClass().getSimpleName(), th3.toString(), "Cause: " + th3.getCause() + ", Stacktrace: " + Log.getStackTraceString(th3)});
                            }
                            aVar.K(a8);
                            return;
                        case 3:
                            InterfaceC1517f interfaceC1517f5 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj10);
                            String str7 = (String) obj10;
                            Object obj11 = list5.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj11);
                            try {
                                a9 = U7.a(interfaceC1517f5.r(str7, (C1518g) obj11));
                            } catch (Throwable th4) {
                                a9 = AbstractC1728g.a(new String[]{th4.getClass().getSimpleName(), th4.toString(), "Cause: " + th4.getCause() + ", Stacktrace: " + Log.getStackTraceString(th4)});
                            }
                            aVar.K(a9);
                            return;
                        case 4:
                            InterfaceC1517f interfaceC1517f6 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj12);
                            String str8 = (String) obj12;
                            Object obj13 = list6.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj13);
                            try {
                                a10 = U7.a(interfaceC1517f6.q(str8, (C1518g) obj13));
                            } catch (Throwable th5) {
                                a10 = AbstractC1728g.a(new String[]{th5.getClass().getSimpleName(), th5.toString(), "Cause: " + th5.getCause() + ", Stacktrace: " + Log.getStackTraceString(th5)});
                            }
                            aVar.K(a10);
                            return;
                        case 5:
                            InterfaceC1517f interfaceC1517f7 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj14);
                            String str9 = (String) obj14;
                            Object obj15 = list7.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj15);
                            try {
                                a11 = U7.a(interfaceC1517f7.e(str9, (C1518g) obj15));
                            } catch (Throwable th6) {
                                a11 = AbstractC1728g.a(new String[]{th6.getClass().getSimpleName(), th6.toString(), "Cause: " + th6.getCause() + ", Stacktrace: " + Log.getStackTraceString(th6)});
                            }
                            aVar.K(a11);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1517f interfaceC1517f8 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj16);
                            String str10 = (String) obj16;
                            Object obj17 = list8.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Boolean", obj17);
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj18);
                            try {
                                interfaceC1517f8.o(str10, booleanValue, (C1518g) obj18);
                                a12 = U7.a(null);
                            } catch (Throwable th7) {
                                a12 = AbstractC1728g.a(new String[]{th7.getClass().getSimpleName(), th7.toString(), "Cause: " + th7.getCause() + ", Stacktrace: " + Log.getStackTraceString(th7)});
                            }
                            aVar.K(a12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1517f interfaceC1517f9 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj19);
                            String str11 = (String) obj19;
                            Object obj20 = list9.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj20);
                            try {
                                a13 = U7.a(interfaceC1517f9.p(str11, (C1518g) obj20));
                            } catch (Throwable th8) {
                                a13 = AbstractC1728g.a(new String[]{th8.getClass().getSimpleName(), th8.toString(), "Cause: " + th8.getCause() + ", Stacktrace: " + Log.getStackTraceString(th8)});
                            }
                            aVar.K(a13);
                            return;
                        case 8:
                            InterfaceC1517f interfaceC1517f10 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj21);
                            String str12 = (String) obj21;
                            Object obj22 = list10.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj22);
                            try {
                                a14 = U7.a(interfaceC1517f10.a(str12, (C1518g) obj22));
                            } catch (Throwable th9) {
                                a14 = AbstractC1728g.a(new String[]{th9.getClass().getSimpleName(), th9.toString(), "Cause: " + th9.getCause() + ", Stacktrace: " + Log.getStackTraceString(th9)});
                            }
                            aVar.K(a14);
                            return;
                        case 9:
                            InterfaceC1517f interfaceC1517f11 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj23);
                            try {
                                interfaceC1517f11.b(list12, (C1518g) obj23);
                                a15 = U7.a(null);
                            } catch (Throwable th10) {
                                a15 = AbstractC1728g.a(new String[]{th10.getClass().getSimpleName(), th10.toString(), "Cause: " + th10.getCause() + ", Stacktrace: " + Log.getStackTraceString(th10)});
                            }
                            aVar.K(a15);
                            return;
                        case 10:
                            InterfaceC1517f interfaceC1517f12 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj24);
                            try {
                                a16 = U7.a(interfaceC1517f12.l(list14, (C1518g) obj24));
                            } catch (Throwable th11) {
                                a16 = AbstractC1728g.a(new String[]{th11.getClass().getSimpleName(), th11.toString(), "Cause: " + th11.getCause() + ", Stacktrace: " + Log.getStackTraceString(th11)});
                            }
                            aVar.K(a16);
                            return;
                        case 11:
                            InterfaceC1517f interfaceC1517f13 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj25);
                            try {
                                a17 = U7.a(interfaceC1517f13.i(list16, (C1518g) obj25));
                            } catch (Throwable th12) {
                                a17 = AbstractC1728g.a(new String[]{th12.getClass().getSimpleName(), th12.toString(), "Cause: " + th12.getCause() + ", Stacktrace: " + Log.getStackTraceString(th12)});
                            }
                            aVar.K(a17);
                            return;
                        case 12:
                            InterfaceC1517f interfaceC1517f14 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj26);
                            String str13 = (String) obj26;
                            Object obj27 = list17.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj27);
                            String str14 = (String) obj27;
                            Object obj28 = list17.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj28);
                            try {
                                interfaceC1517f14.j(str13, str14, (C1518g) obj28);
                                a18 = U7.a(null);
                            } catch (Throwable th13) {
                                a18 = AbstractC1728g.a(new String[]{th13.getClass().getSimpleName(), th13.toString(), "Cause: " + th13.getCause() + ", Stacktrace: " + Log.getStackTraceString(th13)});
                            }
                            aVar.K(a18);
                            return;
                        case 13:
                            InterfaceC1517f interfaceC1517f15 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj29);
                            String str15 = (String) obj29;
                            Object obj30 = list18.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Long", obj30);
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj31);
                            try {
                                interfaceC1517f15.f(str15, longValue, (C1518g) obj31);
                                a19 = U7.a(null);
                            } catch (Throwable th14) {
                                a19 = AbstractC1728g.a(new String[]{th14.getClass().getSimpleName(), th14.toString(), "Cause: " + th14.getCause() + ", Stacktrace: " + Log.getStackTraceString(th14)});
                            }
                            aVar.K(a19);
                            return;
                        default:
                            InterfaceC1517f interfaceC1517f16 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj32);
                            String str16 = (String) obj32;
                            Object obj33 = list19.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Double", obj33);
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj34);
                            try {
                                interfaceC1517f16.c(str16, doubleValue, (C1518g) obj34);
                                a20 = U7.a(null);
                            } catch (Throwable th15) {
                                a20 = AbstractC1728g.a(new String[]{th15.getClass().getSimpleName(), th15.toString(), "Cause: " + th15.getCause() + ", Stacktrace: " + Log.getStackTraceString(th15)});
                            }
                            aVar.K(a20);
                            return;
                    }
                }
            });
        } else {
            yVar10.J(null);
        }
        O3.y yVar11 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getPlatformEncodedStringList", str2), (Object) a(), (Object) e5);
        if (interfaceC1517f != null) {
            final int i16 = 7;
            yVar11.J(new InterfaceC1008b() { // from class: o5.d
                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    List a6;
                    List a7;
                    List a8;
                    List a9;
                    List a10;
                    List a11;
                    List a12;
                    List a13;
                    List a14;
                    List a15;
                    List a16;
                    List a17;
                    List a18;
                    List a19;
                    List a20;
                    switch (i16) {
                        case 0:
                            InterfaceC1517f interfaceC1517f2 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj2);
                            String str3 = (String) obj2;
                            Object obj3 = list.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj3);
                            String str4 = (String) obj3;
                            Object obj4 = list.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj4);
                            try {
                                interfaceC1517f2.d(str3, str4, (C1518g) obj4);
                                a6 = U7.a(null);
                            } catch (Throwable th) {
                                a6 = AbstractC1728g.a(new String[]{th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th)});
                            }
                            aVar.K(a6);
                            return;
                        case 1:
                            InterfaceC1517f interfaceC1517f3 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj5);
                            String str5 = (String) obj5;
                            Object obj6 = list2.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", obj6);
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj7);
                            try {
                                interfaceC1517f3.m(str5, list3, (C1518g) obj7);
                                a7 = U7.a(null);
                            } catch (Throwable th2) {
                                a7 = AbstractC1728g.a(new String[]{th2.getClass().getSimpleName(), th2.toString(), "Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2)});
                            }
                            aVar.K(a7);
                            return;
                        case 2:
                            InterfaceC1517f interfaceC1517f4 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj8);
                            String str6 = (String) obj8;
                            Object obj9 = list4.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj9);
                            try {
                                a8 = U7.a(interfaceC1517f4.s(str6, (C1518g) obj9));
                            } catch (Throwable th3) {
                                a8 = AbstractC1728g.a(new String[]{th3.getClass().getSimpleName(), th3.toString(), "Cause: " + th3.getCause() + ", Stacktrace: " + Log.getStackTraceString(th3)});
                            }
                            aVar.K(a8);
                            return;
                        case 3:
                            InterfaceC1517f interfaceC1517f5 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj10);
                            String str7 = (String) obj10;
                            Object obj11 = list5.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj11);
                            try {
                                a9 = U7.a(interfaceC1517f5.r(str7, (C1518g) obj11));
                            } catch (Throwable th4) {
                                a9 = AbstractC1728g.a(new String[]{th4.getClass().getSimpleName(), th4.toString(), "Cause: " + th4.getCause() + ", Stacktrace: " + Log.getStackTraceString(th4)});
                            }
                            aVar.K(a9);
                            return;
                        case 4:
                            InterfaceC1517f interfaceC1517f6 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj12);
                            String str8 = (String) obj12;
                            Object obj13 = list6.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj13);
                            try {
                                a10 = U7.a(interfaceC1517f6.q(str8, (C1518g) obj13));
                            } catch (Throwable th5) {
                                a10 = AbstractC1728g.a(new String[]{th5.getClass().getSimpleName(), th5.toString(), "Cause: " + th5.getCause() + ", Stacktrace: " + Log.getStackTraceString(th5)});
                            }
                            aVar.K(a10);
                            return;
                        case 5:
                            InterfaceC1517f interfaceC1517f7 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj14);
                            String str9 = (String) obj14;
                            Object obj15 = list7.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj15);
                            try {
                                a11 = U7.a(interfaceC1517f7.e(str9, (C1518g) obj15));
                            } catch (Throwable th6) {
                                a11 = AbstractC1728g.a(new String[]{th6.getClass().getSimpleName(), th6.toString(), "Cause: " + th6.getCause() + ", Stacktrace: " + Log.getStackTraceString(th6)});
                            }
                            aVar.K(a11);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1517f interfaceC1517f8 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj16);
                            String str10 = (String) obj16;
                            Object obj17 = list8.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Boolean", obj17);
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj18);
                            try {
                                interfaceC1517f8.o(str10, booleanValue, (C1518g) obj18);
                                a12 = U7.a(null);
                            } catch (Throwable th7) {
                                a12 = AbstractC1728g.a(new String[]{th7.getClass().getSimpleName(), th7.toString(), "Cause: " + th7.getCause() + ", Stacktrace: " + Log.getStackTraceString(th7)});
                            }
                            aVar.K(a12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1517f interfaceC1517f9 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj19);
                            String str11 = (String) obj19;
                            Object obj20 = list9.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj20);
                            try {
                                a13 = U7.a(interfaceC1517f9.p(str11, (C1518g) obj20));
                            } catch (Throwable th8) {
                                a13 = AbstractC1728g.a(new String[]{th8.getClass().getSimpleName(), th8.toString(), "Cause: " + th8.getCause() + ", Stacktrace: " + Log.getStackTraceString(th8)});
                            }
                            aVar.K(a13);
                            return;
                        case 8:
                            InterfaceC1517f interfaceC1517f10 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj21);
                            String str12 = (String) obj21;
                            Object obj22 = list10.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj22);
                            try {
                                a14 = U7.a(interfaceC1517f10.a(str12, (C1518g) obj22));
                            } catch (Throwable th9) {
                                a14 = AbstractC1728g.a(new String[]{th9.getClass().getSimpleName(), th9.toString(), "Cause: " + th9.getCause() + ", Stacktrace: " + Log.getStackTraceString(th9)});
                            }
                            aVar.K(a14);
                            return;
                        case 9:
                            InterfaceC1517f interfaceC1517f11 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj23);
                            try {
                                interfaceC1517f11.b(list12, (C1518g) obj23);
                                a15 = U7.a(null);
                            } catch (Throwable th10) {
                                a15 = AbstractC1728g.a(new String[]{th10.getClass().getSimpleName(), th10.toString(), "Cause: " + th10.getCause() + ", Stacktrace: " + Log.getStackTraceString(th10)});
                            }
                            aVar.K(a15);
                            return;
                        case 10:
                            InterfaceC1517f interfaceC1517f12 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj24);
                            try {
                                a16 = U7.a(interfaceC1517f12.l(list14, (C1518g) obj24));
                            } catch (Throwable th11) {
                                a16 = AbstractC1728g.a(new String[]{th11.getClass().getSimpleName(), th11.toString(), "Cause: " + th11.getCause() + ", Stacktrace: " + Log.getStackTraceString(th11)});
                            }
                            aVar.K(a16);
                            return;
                        case 11:
                            InterfaceC1517f interfaceC1517f13 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj25);
                            try {
                                a17 = U7.a(interfaceC1517f13.i(list16, (C1518g) obj25));
                            } catch (Throwable th12) {
                                a17 = AbstractC1728g.a(new String[]{th12.getClass().getSimpleName(), th12.toString(), "Cause: " + th12.getCause() + ", Stacktrace: " + Log.getStackTraceString(th12)});
                            }
                            aVar.K(a17);
                            return;
                        case 12:
                            InterfaceC1517f interfaceC1517f14 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj26);
                            String str13 = (String) obj26;
                            Object obj27 = list17.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj27);
                            String str14 = (String) obj27;
                            Object obj28 = list17.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj28);
                            try {
                                interfaceC1517f14.j(str13, str14, (C1518g) obj28);
                                a18 = U7.a(null);
                            } catch (Throwable th13) {
                                a18 = AbstractC1728g.a(new String[]{th13.getClass().getSimpleName(), th13.toString(), "Cause: " + th13.getCause() + ", Stacktrace: " + Log.getStackTraceString(th13)});
                            }
                            aVar.K(a18);
                            return;
                        case 13:
                            InterfaceC1517f interfaceC1517f15 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj29);
                            String str15 = (String) obj29;
                            Object obj30 = list18.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Long", obj30);
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj31);
                            try {
                                interfaceC1517f15.f(str15, longValue, (C1518g) obj31);
                                a19 = U7.a(null);
                            } catch (Throwable th14) {
                                a19 = AbstractC1728g.a(new String[]{th14.getClass().getSimpleName(), th14.toString(), "Cause: " + th14.getCause() + ", Stacktrace: " + Log.getStackTraceString(th14)});
                            }
                            aVar.K(a19);
                            return;
                        default:
                            InterfaceC1517f interfaceC1517f16 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj32);
                            String str16 = (String) obj32;
                            Object obj33 = list19.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Double", obj33);
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj34);
                            try {
                                interfaceC1517f16.c(str16, doubleValue, (C1518g) obj34);
                                a20 = U7.a(null);
                            } catch (Throwable th15) {
                                a20 = AbstractC1728g.a(new String[]{th15.getClass().getSimpleName(), th15.toString(), "Cause: " + th15.getCause() + ", Stacktrace: " + Log.getStackTraceString(th15)});
                            }
                            aVar.K(a20);
                            return;
                    }
                }
            });
        } else {
            yVar11.J(null);
        }
        O3.y yVar12 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getStringList", str2), (Object) a(), (Object) e5);
        if (interfaceC1517f != null) {
            final int i17 = 8;
            yVar12.J(new InterfaceC1008b() { // from class: o5.d
                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    List a6;
                    List a7;
                    List a8;
                    List a9;
                    List a10;
                    List a11;
                    List a12;
                    List a13;
                    List a14;
                    List a15;
                    List a16;
                    List a17;
                    List a18;
                    List a19;
                    List a20;
                    switch (i17) {
                        case 0:
                            InterfaceC1517f interfaceC1517f2 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj2);
                            String str3 = (String) obj2;
                            Object obj3 = list.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj3);
                            String str4 = (String) obj3;
                            Object obj4 = list.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj4);
                            try {
                                interfaceC1517f2.d(str3, str4, (C1518g) obj4);
                                a6 = U7.a(null);
                            } catch (Throwable th) {
                                a6 = AbstractC1728g.a(new String[]{th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th)});
                            }
                            aVar.K(a6);
                            return;
                        case 1:
                            InterfaceC1517f interfaceC1517f3 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj5);
                            String str5 = (String) obj5;
                            Object obj6 = list2.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", obj6);
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj7);
                            try {
                                interfaceC1517f3.m(str5, list3, (C1518g) obj7);
                                a7 = U7.a(null);
                            } catch (Throwable th2) {
                                a7 = AbstractC1728g.a(new String[]{th2.getClass().getSimpleName(), th2.toString(), "Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2)});
                            }
                            aVar.K(a7);
                            return;
                        case 2:
                            InterfaceC1517f interfaceC1517f4 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj8);
                            String str6 = (String) obj8;
                            Object obj9 = list4.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj9);
                            try {
                                a8 = U7.a(interfaceC1517f4.s(str6, (C1518g) obj9));
                            } catch (Throwable th3) {
                                a8 = AbstractC1728g.a(new String[]{th3.getClass().getSimpleName(), th3.toString(), "Cause: " + th3.getCause() + ", Stacktrace: " + Log.getStackTraceString(th3)});
                            }
                            aVar.K(a8);
                            return;
                        case 3:
                            InterfaceC1517f interfaceC1517f5 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj10);
                            String str7 = (String) obj10;
                            Object obj11 = list5.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj11);
                            try {
                                a9 = U7.a(interfaceC1517f5.r(str7, (C1518g) obj11));
                            } catch (Throwable th4) {
                                a9 = AbstractC1728g.a(new String[]{th4.getClass().getSimpleName(), th4.toString(), "Cause: " + th4.getCause() + ", Stacktrace: " + Log.getStackTraceString(th4)});
                            }
                            aVar.K(a9);
                            return;
                        case 4:
                            InterfaceC1517f interfaceC1517f6 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj12);
                            String str8 = (String) obj12;
                            Object obj13 = list6.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj13);
                            try {
                                a10 = U7.a(interfaceC1517f6.q(str8, (C1518g) obj13));
                            } catch (Throwable th5) {
                                a10 = AbstractC1728g.a(new String[]{th5.getClass().getSimpleName(), th5.toString(), "Cause: " + th5.getCause() + ", Stacktrace: " + Log.getStackTraceString(th5)});
                            }
                            aVar.K(a10);
                            return;
                        case 5:
                            InterfaceC1517f interfaceC1517f7 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj14);
                            String str9 = (String) obj14;
                            Object obj15 = list7.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj15);
                            try {
                                a11 = U7.a(interfaceC1517f7.e(str9, (C1518g) obj15));
                            } catch (Throwable th6) {
                                a11 = AbstractC1728g.a(new String[]{th6.getClass().getSimpleName(), th6.toString(), "Cause: " + th6.getCause() + ", Stacktrace: " + Log.getStackTraceString(th6)});
                            }
                            aVar.K(a11);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1517f interfaceC1517f8 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj16);
                            String str10 = (String) obj16;
                            Object obj17 = list8.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Boolean", obj17);
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj18);
                            try {
                                interfaceC1517f8.o(str10, booleanValue, (C1518g) obj18);
                                a12 = U7.a(null);
                            } catch (Throwable th7) {
                                a12 = AbstractC1728g.a(new String[]{th7.getClass().getSimpleName(), th7.toString(), "Cause: " + th7.getCause() + ", Stacktrace: " + Log.getStackTraceString(th7)});
                            }
                            aVar.K(a12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1517f interfaceC1517f9 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj19);
                            String str11 = (String) obj19;
                            Object obj20 = list9.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj20);
                            try {
                                a13 = U7.a(interfaceC1517f9.p(str11, (C1518g) obj20));
                            } catch (Throwable th8) {
                                a13 = AbstractC1728g.a(new String[]{th8.getClass().getSimpleName(), th8.toString(), "Cause: " + th8.getCause() + ", Stacktrace: " + Log.getStackTraceString(th8)});
                            }
                            aVar.K(a13);
                            return;
                        case 8:
                            InterfaceC1517f interfaceC1517f10 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj21);
                            String str12 = (String) obj21;
                            Object obj22 = list10.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj22);
                            try {
                                a14 = U7.a(interfaceC1517f10.a(str12, (C1518g) obj22));
                            } catch (Throwable th9) {
                                a14 = AbstractC1728g.a(new String[]{th9.getClass().getSimpleName(), th9.toString(), "Cause: " + th9.getCause() + ", Stacktrace: " + Log.getStackTraceString(th9)});
                            }
                            aVar.K(a14);
                            return;
                        case 9:
                            InterfaceC1517f interfaceC1517f11 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj23);
                            try {
                                interfaceC1517f11.b(list12, (C1518g) obj23);
                                a15 = U7.a(null);
                            } catch (Throwable th10) {
                                a15 = AbstractC1728g.a(new String[]{th10.getClass().getSimpleName(), th10.toString(), "Cause: " + th10.getCause() + ", Stacktrace: " + Log.getStackTraceString(th10)});
                            }
                            aVar.K(a15);
                            return;
                        case 10:
                            InterfaceC1517f interfaceC1517f12 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj24);
                            try {
                                a16 = U7.a(interfaceC1517f12.l(list14, (C1518g) obj24));
                            } catch (Throwable th11) {
                                a16 = AbstractC1728g.a(new String[]{th11.getClass().getSimpleName(), th11.toString(), "Cause: " + th11.getCause() + ", Stacktrace: " + Log.getStackTraceString(th11)});
                            }
                            aVar.K(a16);
                            return;
                        case 11:
                            InterfaceC1517f interfaceC1517f13 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj25);
                            try {
                                a17 = U7.a(interfaceC1517f13.i(list16, (C1518g) obj25));
                            } catch (Throwable th12) {
                                a17 = AbstractC1728g.a(new String[]{th12.getClass().getSimpleName(), th12.toString(), "Cause: " + th12.getCause() + ", Stacktrace: " + Log.getStackTraceString(th12)});
                            }
                            aVar.K(a17);
                            return;
                        case 12:
                            InterfaceC1517f interfaceC1517f14 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj26);
                            String str13 = (String) obj26;
                            Object obj27 = list17.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj27);
                            String str14 = (String) obj27;
                            Object obj28 = list17.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj28);
                            try {
                                interfaceC1517f14.j(str13, str14, (C1518g) obj28);
                                a18 = U7.a(null);
                            } catch (Throwable th13) {
                                a18 = AbstractC1728g.a(new String[]{th13.getClass().getSimpleName(), th13.toString(), "Cause: " + th13.getCause() + ", Stacktrace: " + Log.getStackTraceString(th13)});
                            }
                            aVar.K(a18);
                            return;
                        case 13:
                            InterfaceC1517f interfaceC1517f15 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj29);
                            String str15 = (String) obj29;
                            Object obj30 = list18.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Long", obj30);
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj31);
                            try {
                                interfaceC1517f15.f(str15, longValue, (C1518g) obj31);
                                a19 = U7.a(null);
                            } catch (Throwable th14) {
                                a19 = AbstractC1728g.a(new String[]{th14.getClass().getSimpleName(), th14.toString(), "Cause: " + th14.getCause() + ", Stacktrace: " + Log.getStackTraceString(th14)});
                            }
                            aVar.K(a19);
                            return;
                        default:
                            InterfaceC1517f interfaceC1517f16 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj32);
                            String str16 = (String) obj32;
                            Object obj33 = list19.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Double", obj33);
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj34);
                            try {
                                interfaceC1517f16.c(str16, doubleValue, (C1518g) obj34);
                                a20 = U7.a(null);
                            } catch (Throwable th15) {
                                a20 = AbstractC1728g.a(new String[]{th15.getClass().getSimpleName(), th15.toString(), "Cause: " + th15.getCause() + ", Stacktrace: " + Log.getStackTraceString(th15)});
                            }
                            aVar.K(a20);
                            return;
                    }
                }
            });
        } else {
            yVar12.J(null);
        }
        O3.y yVar13 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.clear", str2), (Object) a(), (Object) e5);
        if (interfaceC1517f != null) {
            final int i18 = 9;
            yVar13.J(new InterfaceC1008b() { // from class: o5.d
                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    List a6;
                    List a7;
                    List a8;
                    List a9;
                    List a10;
                    List a11;
                    List a12;
                    List a13;
                    List a14;
                    List a15;
                    List a16;
                    List a17;
                    List a18;
                    List a19;
                    List a20;
                    switch (i18) {
                        case 0:
                            InterfaceC1517f interfaceC1517f2 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj2);
                            String str3 = (String) obj2;
                            Object obj3 = list.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj3);
                            String str4 = (String) obj3;
                            Object obj4 = list.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj4);
                            try {
                                interfaceC1517f2.d(str3, str4, (C1518g) obj4);
                                a6 = U7.a(null);
                            } catch (Throwable th) {
                                a6 = AbstractC1728g.a(new String[]{th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th)});
                            }
                            aVar.K(a6);
                            return;
                        case 1:
                            InterfaceC1517f interfaceC1517f3 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj5);
                            String str5 = (String) obj5;
                            Object obj6 = list2.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", obj6);
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj7);
                            try {
                                interfaceC1517f3.m(str5, list3, (C1518g) obj7);
                                a7 = U7.a(null);
                            } catch (Throwable th2) {
                                a7 = AbstractC1728g.a(new String[]{th2.getClass().getSimpleName(), th2.toString(), "Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2)});
                            }
                            aVar.K(a7);
                            return;
                        case 2:
                            InterfaceC1517f interfaceC1517f4 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj8);
                            String str6 = (String) obj8;
                            Object obj9 = list4.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj9);
                            try {
                                a8 = U7.a(interfaceC1517f4.s(str6, (C1518g) obj9));
                            } catch (Throwable th3) {
                                a8 = AbstractC1728g.a(new String[]{th3.getClass().getSimpleName(), th3.toString(), "Cause: " + th3.getCause() + ", Stacktrace: " + Log.getStackTraceString(th3)});
                            }
                            aVar.K(a8);
                            return;
                        case 3:
                            InterfaceC1517f interfaceC1517f5 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj10);
                            String str7 = (String) obj10;
                            Object obj11 = list5.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj11);
                            try {
                                a9 = U7.a(interfaceC1517f5.r(str7, (C1518g) obj11));
                            } catch (Throwable th4) {
                                a9 = AbstractC1728g.a(new String[]{th4.getClass().getSimpleName(), th4.toString(), "Cause: " + th4.getCause() + ", Stacktrace: " + Log.getStackTraceString(th4)});
                            }
                            aVar.K(a9);
                            return;
                        case 4:
                            InterfaceC1517f interfaceC1517f6 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj12);
                            String str8 = (String) obj12;
                            Object obj13 = list6.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj13);
                            try {
                                a10 = U7.a(interfaceC1517f6.q(str8, (C1518g) obj13));
                            } catch (Throwable th5) {
                                a10 = AbstractC1728g.a(new String[]{th5.getClass().getSimpleName(), th5.toString(), "Cause: " + th5.getCause() + ", Stacktrace: " + Log.getStackTraceString(th5)});
                            }
                            aVar.K(a10);
                            return;
                        case 5:
                            InterfaceC1517f interfaceC1517f7 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj14);
                            String str9 = (String) obj14;
                            Object obj15 = list7.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj15);
                            try {
                                a11 = U7.a(interfaceC1517f7.e(str9, (C1518g) obj15));
                            } catch (Throwable th6) {
                                a11 = AbstractC1728g.a(new String[]{th6.getClass().getSimpleName(), th6.toString(), "Cause: " + th6.getCause() + ", Stacktrace: " + Log.getStackTraceString(th6)});
                            }
                            aVar.K(a11);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1517f interfaceC1517f8 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj16);
                            String str10 = (String) obj16;
                            Object obj17 = list8.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Boolean", obj17);
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj18);
                            try {
                                interfaceC1517f8.o(str10, booleanValue, (C1518g) obj18);
                                a12 = U7.a(null);
                            } catch (Throwable th7) {
                                a12 = AbstractC1728g.a(new String[]{th7.getClass().getSimpleName(), th7.toString(), "Cause: " + th7.getCause() + ", Stacktrace: " + Log.getStackTraceString(th7)});
                            }
                            aVar.K(a12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1517f interfaceC1517f9 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj19);
                            String str11 = (String) obj19;
                            Object obj20 = list9.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj20);
                            try {
                                a13 = U7.a(interfaceC1517f9.p(str11, (C1518g) obj20));
                            } catch (Throwable th8) {
                                a13 = AbstractC1728g.a(new String[]{th8.getClass().getSimpleName(), th8.toString(), "Cause: " + th8.getCause() + ", Stacktrace: " + Log.getStackTraceString(th8)});
                            }
                            aVar.K(a13);
                            return;
                        case 8:
                            InterfaceC1517f interfaceC1517f10 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj21);
                            String str12 = (String) obj21;
                            Object obj22 = list10.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj22);
                            try {
                                a14 = U7.a(interfaceC1517f10.a(str12, (C1518g) obj22));
                            } catch (Throwable th9) {
                                a14 = AbstractC1728g.a(new String[]{th9.getClass().getSimpleName(), th9.toString(), "Cause: " + th9.getCause() + ", Stacktrace: " + Log.getStackTraceString(th9)});
                            }
                            aVar.K(a14);
                            return;
                        case 9:
                            InterfaceC1517f interfaceC1517f11 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj23);
                            try {
                                interfaceC1517f11.b(list12, (C1518g) obj23);
                                a15 = U7.a(null);
                            } catch (Throwable th10) {
                                a15 = AbstractC1728g.a(new String[]{th10.getClass().getSimpleName(), th10.toString(), "Cause: " + th10.getCause() + ", Stacktrace: " + Log.getStackTraceString(th10)});
                            }
                            aVar.K(a15);
                            return;
                        case 10:
                            InterfaceC1517f interfaceC1517f12 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj24);
                            try {
                                a16 = U7.a(interfaceC1517f12.l(list14, (C1518g) obj24));
                            } catch (Throwable th11) {
                                a16 = AbstractC1728g.a(new String[]{th11.getClass().getSimpleName(), th11.toString(), "Cause: " + th11.getCause() + ", Stacktrace: " + Log.getStackTraceString(th11)});
                            }
                            aVar.K(a16);
                            return;
                        case 11:
                            InterfaceC1517f interfaceC1517f13 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj25);
                            try {
                                a17 = U7.a(interfaceC1517f13.i(list16, (C1518g) obj25));
                            } catch (Throwable th12) {
                                a17 = AbstractC1728g.a(new String[]{th12.getClass().getSimpleName(), th12.toString(), "Cause: " + th12.getCause() + ", Stacktrace: " + Log.getStackTraceString(th12)});
                            }
                            aVar.K(a17);
                            return;
                        case 12:
                            InterfaceC1517f interfaceC1517f14 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj26);
                            String str13 = (String) obj26;
                            Object obj27 = list17.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj27);
                            String str14 = (String) obj27;
                            Object obj28 = list17.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj28);
                            try {
                                interfaceC1517f14.j(str13, str14, (C1518g) obj28);
                                a18 = U7.a(null);
                            } catch (Throwable th13) {
                                a18 = AbstractC1728g.a(new String[]{th13.getClass().getSimpleName(), th13.toString(), "Cause: " + th13.getCause() + ", Stacktrace: " + Log.getStackTraceString(th13)});
                            }
                            aVar.K(a18);
                            return;
                        case 13:
                            InterfaceC1517f interfaceC1517f15 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj29);
                            String str15 = (String) obj29;
                            Object obj30 = list18.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Long", obj30);
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj31);
                            try {
                                interfaceC1517f15.f(str15, longValue, (C1518g) obj31);
                                a19 = U7.a(null);
                            } catch (Throwable th14) {
                                a19 = AbstractC1728g.a(new String[]{th14.getClass().getSimpleName(), th14.toString(), "Cause: " + th14.getCause() + ", Stacktrace: " + Log.getStackTraceString(th14)});
                            }
                            aVar.K(a19);
                            return;
                        default:
                            InterfaceC1517f interfaceC1517f16 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj32);
                            String str16 = (String) obj32;
                            Object obj33 = list19.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Double", obj33);
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj34);
                            try {
                                interfaceC1517f16.c(str16, doubleValue, (C1518g) obj34);
                                a20 = U7.a(null);
                            } catch (Throwable th15) {
                                a20 = AbstractC1728g.a(new String[]{th15.getClass().getSimpleName(), th15.toString(), "Cause: " + th15.getCause() + ", Stacktrace: " + Log.getStackTraceString(th15)});
                            }
                            aVar.K(a20);
                            return;
                    }
                }
            });
        } else {
            yVar13.J(null);
        }
        O3.y yVar14 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getAll", str2), (Object) a(), (Object) e5);
        if (interfaceC1517f != null) {
            final int i19 = 10;
            yVar14.J(new InterfaceC1008b() { // from class: o5.d
                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    List a6;
                    List a7;
                    List a8;
                    List a9;
                    List a10;
                    List a11;
                    List a12;
                    List a13;
                    List a14;
                    List a15;
                    List a16;
                    List a17;
                    List a18;
                    List a19;
                    List a20;
                    switch (i19) {
                        case 0:
                            InterfaceC1517f interfaceC1517f2 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj2);
                            String str3 = (String) obj2;
                            Object obj3 = list.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj3);
                            String str4 = (String) obj3;
                            Object obj4 = list.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj4);
                            try {
                                interfaceC1517f2.d(str3, str4, (C1518g) obj4);
                                a6 = U7.a(null);
                            } catch (Throwable th) {
                                a6 = AbstractC1728g.a(new String[]{th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th)});
                            }
                            aVar.K(a6);
                            return;
                        case 1:
                            InterfaceC1517f interfaceC1517f3 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj5);
                            String str5 = (String) obj5;
                            Object obj6 = list2.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", obj6);
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj7);
                            try {
                                interfaceC1517f3.m(str5, list3, (C1518g) obj7);
                                a7 = U7.a(null);
                            } catch (Throwable th2) {
                                a7 = AbstractC1728g.a(new String[]{th2.getClass().getSimpleName(), th2.toString(), "Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2)});
                            }
                            aVar.K(a7);
                            return;
                        case 2:
                            InterfaceC1517f interfaceC1517f4 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj8);
                            String str6 = (String) obj8;
                            Object obj9 = list4.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj9);
                            try {
                                a8 = U7.a(interfaceC1517f4.s(str6, (C1518g) obj9));
                            } catch (Throwable th3) {
                                a8 = AbstractC1728g.a(new String[]{th3.getClass().getSimpleName(), th3.toString(), "Cause: " + th3.getCause() + ", Stacktrace: " + Log.getStackTraceString(th3)});
                            }
                            aVar.K(a8);
                            return;
                        case 3:
                            InterfaceC1517f interfaceC1517f5 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj10);
                            String str7 = (String) obj10;
                            Object obj11 = list5.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj11);
                            try {
                                a9 = U7.a(interfaceC1517f5.r(str7, (C1518g) obj11));
                            } catch (Throwable th4) {
                                a9 = AbstractC1728g.a(new String[]{th4.getClass().getSimpleName(), th4.toString(), "Cause: " + th4.getCause() + ", Stacktrace: " + Log.getStackTraceString(th4)});
                            }
                            aVar.K(a9);
                            return;
                        case 4:
                            InterfaceC1517f interfaceC1517f6 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj12);
                            String str8 = (String) obj12;
                            Object obj13 = list6.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj13);
                            try {
                                a10 = U7.a(interfaceC1517f6.q(str8, (C1518g) obj13));
                            } catch (Throwable th5) {
                                a10 = AbstractC1728g.a(new String[]{th5.getClass().getSimpleName(), th5.toString(), "Cause: " + th5.getCause() + ", Stacktrace: " + Log.getStackTraceString(th5)});
                            }
                            aVar.K(a10);
                            return;
                        case 5:
                            InterfaceC1517f interfaceC1517f7 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj14);
                            String str9 = (String) obj14;
                            Object obj15 = list7.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj15);
                            try {
                                a11 = U7.a(interfaceC1517f7.e(str9, (C1518g) obj15));
                            } catch (Throwable th6) {
                                a11 = AbstractC1728g.a(new String[]{th6.getClass().getSimpleName(), th6.toString(), "Cause: " + th6.getCause() + ", Stacktrace: " + Log.getStackTraceString(th6)});
                            }
                            aVar.K(a11);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1517f interfaceC1517f8 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj16);
                            String str10 = (String) obj16;
                            Object obj17 = list8.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Boolean", obj17);
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj18);
                            try {
                                interfaceC1517f8.o(str10, booleanValue, (C1518g) obj18);
                                a12 = U7.a(null);
                            } catch (Throwable th7) {
                                a12 = AbstractC1728g.a(new String[]{th7.getClass().getSimpleName(), th7.toString(), "Cause: " + th7.getCause() + ", Stacktrace: " + Log.getStackTraceString(th7)});
                            }
                            aVar.K(a12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1517f interfaceC1517f9 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj19);
                            String str11 = (String) obj19;
                            Object obj20 = list9.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj20);
                            try {
                                a13 = U7.a(interfaceC1517f9.p(str11, (C1518g) obj20));
                            } catch (Throwable th8) {
                                a13 = AbstractC1728g.a(new String[]{th8.getClass().getSimpleName(), th8.toString(), "Cause: " + th8.getCause() + ", Stacktrace: " + Log.getStackTraceString(th8)});
                            }
                            aVar.K(a13);
                            return;
                        case 8:
                            InterfaceC1517f interfaceC1517f10 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj21);
                            String str12 = (String) obj21;
                            Object obj22 = list10.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj22);
                            try {
                                a14 = U7.a(interfaceC1517f10.a(str12, (C1518g) obj22));
                            } catch (Throwable th9) {
                                a14 = AbstractC1728g.a(new String[]{th9.getClass().getSimpleName(), th9.toString(), "Cause: " + th9.getCause() + ", Stacktrace: " + Log.getStackTraceString(th9)});
                            }
                            aVar.K(a14);
                            return;
                        case 9:
                            InterfaceC1517f interfaceC1517f11 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj23);
                            try {
                                interfaceC1517f11.b(list12, (C1518g) obj23);
                                a15 = U7.a(null);
                            } catch (Throwable th10) {
                                a15 = AbstractC1728g.a(new String[]{th10.getClass().getSimpleName(), th10.toString(), "Cause: " + th10.getCause() + ", Stacktrace: " + Log.getStackTraceString(th10)});
                            }
                            aVar.K(a15);
                            return;
                        case 10:
                            InterfaceC1517f interfaceC1517f12 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj24);
                            try {
                                a16 = U7.a(interfaceC1517f12.l(list14, (C1518g) obj24));
                            } catch (Throwable th11) {
                                a16 = AbstractC1728g.a(new String[]{th11.getClass().getSimpleName(), th11.toString(), "Cause: " + th11.getCause() + ", Stacktrace: " + Log.getStackTraceString(th11)});
                            }
                            aVar.K(a16);
                            return;
                        case 11:
                            InterfaceC1517f interfaceC1517f13 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj25);
                            try {
                                a17 = U7.a(interfaceC1517f13.i(list16, (C1518g) obj25));
                            } catch (Throwable th12) {
                                a17 = AbstractC1728g.a(new String[]{th12.getClass().getSimpleName(), th12.toString(), "Cause: " + th12.getCause() + ", Stacktrace: " + Log.getStackTraceString(th12)});
                            }
                            aVar.K(a17);
                            return;
                        case 12:
                            InterfaceC1517f interfaceC1517f14 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj26);
                            String str13 = (String) obj26;
                            Object obj27 = list17.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj27);
                            String str14 = (String) obj27;
                            Object obj28 = list17.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj28);
                            try {
                                interfaceC1517f14.j(str13, str14, (C1518g) obj28);
                                a18 = U7.a(null);
                            } catch (Throwable th13) {
                                a18 = AbstractC1728g.a(new String[]{th13.getClass().getSimpleName(), th13.toString(), "Cause: " + th13.getCause() + ", Stacktrace: " + Log.getStackTraceString(th13)});
                            }
                            aVar.K(a18);
                            return;
                        case 13:
                            InterfaceC1517f interfaceC1517f15 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj29);
                            String str15 = (String) obj29;
                            Object obj30 = list18.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Long", obj30);
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj31);
                            try {
                                interfaceC1517f15.f(str15, longValue, (C1518g) obj31);
                                a19 = U7.a(null);
                            } catch (Throwable th14) {
                                a19 = AbstractC1728g.a(new String[]{th14.getClass().getSimpleName(), th14.toString(), "Cause: " + th14.getCause() + ", Stacktrace: " + Log.getStackTraceString(th14)});
                            }
                            aVar.K(a19);
                            return;
                        default:
                            InterfaceC1517f interfaceC1517f16 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj32);
                            String str16 = (String) obj32;
                            Object obj33 = list19.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Double", obj33);
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj34);
                            try {
                                interfaceC1517f16.c(str16, doubleValue, (C1518g) obj34);
                                a20 = U7.a(null);
                            } catch (Throwable th15) {
                                a20 = AbstractC1728g.a(new String[]{th15.getClass().getSimpleName(), th15.toString(), "Cause: " + th15.getCause() + ", Stacktrace: " + Log.getStackTraceString(th15)});
                            }
                            aVar.K(a20);
                            return;
                    }
                }
            });
        } else {
            yVar14.J(null);
        }
        O3.y yVar15 = new O3.y((Object) interfaceC1012f, AbstractC0025m0.C("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getKeys", str2), (Object) a(), (Object) e5);
        if (interfaceC1517f != null) {
            final int i20 = 11;
            yVar15.J(new InterfaceC1008b() { // from class: o5.d
                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    List a6;
                    List a7;
                    List a8;
                    List a9;
                    List a10;
                    List a11;
                    List a12;
                    List a13;
                    List a14;
                    List a15;
                    List a16;
                    List a17;
                    List a18;
                    List a19;
                    List a20;
                    switch (i20) {
                        case 0:
                            InterfaceC1517f interfaceC1517f2 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj2);
                            String str3 = (String) obj2;
                            Object obj3 = list.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj3);
                            String str4 = (String) obj3;
                            Object obj4 = list.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj4);
                            try {
                                interfaceC1517f2.d(str3, str4, (C1518g) obj4);
                                a6 = U7.a(null);
                            } catch (Throwable th) {
                                a6 = AbstractC1728g.a(new String[]{th.getClass().getSimpleName(), th.toString(), "Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th)});
                            }
                            aVar.K(a6);
                            return;
                        case 1:
                            InterfaceC1517f interfaceC1517f3 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj5);
                            String str5 = (String) obj5;
                            Object obj6 = list2.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>", obj6);
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj7);
                            try {
                                interfaceC1517f3.m(str5, list3, (C1518g) obj7);
                                a7 = U7.a(null);
                            } catch (Throwable th2) {
                                a7 = AbstractC1728g.a(new String[]{th2.getClass().getSimpleName(), th2.toString(), "Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2)});
                            }
                            aVar.K(a7);
                            return;
                        case 2:
                            InterfaceC1517f interfaceC1517f4 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj8);
                            String str6 = (String) obj8;
                            Object obj9 = list4.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj9);
                            try {
                                a8 = U7.a(interfaceC1517f4.s(str6, (C1518g) obj9));
                            } catch (Throwable th3) {
                                a8 = AbstractC1728g.a(new String[]{th3.getClass().getSimpleName(), th3.toString(), "Cause: " + th3.getCause() + ", Stacktrace: " + Log.getStackTraceString(th3)});
                            }
                            aVar.K(a8);
                            return;
                        case 3:
                            InterfaceC1517f interfaceC1517f5 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj10);
                            String str7 = (String) obj10;
                            Object obj11 = list5.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj11);
                            try {
                                a9 = U7.a(interfaceC1517f5.r(str7, (C1518g) obj11));
                            } catch (Throwable th4) {
                                a9 = AbstractC1728g.a(new String[]{th4.getClass().getSimpleName(), th4.toString(), "Cause: " + th4.getCause() + ", Stacktrace: " + Log.getStackTraceString(th4)});
                            }
                            aVar.K(a9);
                            return;
                        case 4:
                            InterfaceC1517f interfaceC1517f6 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj12);
                            String str8 = (String) obj12;
                            Object obj13 = list6.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj13);
                            try {
                                a10 = U7.a(interfaceC1517f6.q(str8, (C1518g) obj13));
                            } catch (Throwable th5) {
                                a10 = AbstractC1728g.a(new String[]{th5.getClass().getSimpleName(), th5.toString(), "Cause: " + th5.getCause() + ", Stacktrace: " + Log.getStackTraceString(th5)});
                            }
                            aVar.K(a10);
                            return;
                        case 5:
                            InterfaceC1517f interfaceC1517f7 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj14);
                            String str9 = (String) obj14;
                            Object obj15 = list7.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj15);
                            try {
                                a11 = U7.a(interfaceC1517f7.e(str9, (C1518g) obj15));
                            } catch (Throwable th6) {
                                a11 = AbstractC1728g.a(new String[]{th6.getClass().getSimpleName(), th6.toString(), "Cause: " + th6.getCause() + ", Stacktrace: " + Log.getStackTraceString(th6)});
                            }
                            aVar.K(a11);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            InterfaceC1517f interfaceC1517f8 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj16);
                            String str10 = (String) obj16;
                            Object obj17 = list8.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Boolean", obj17);
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj18);
                            try {
                                interfaceC1517f8.o(str10, booleanValue, (C1518g) obj18);
                                a12 = U7.a(null);
                            } catch (Throwable th7) {
                                a12 = AbstractC1728g.a(new String[]{th7.getClass().getSimpleName(), th7.toString(), "Cause: " + th7.getCause() + ", Stacktrace: " + Log.getStackTraceString(th7)});
                            }
                            aVar.K(a12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            InterfaceC1517f interfaceC1517f9 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj19);
                            String str11 = (String) obj19;
                            Object obj20 = list9.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj20);
                            try {
                                a13 = U7.a(interfaceC1517f9.p(str11, (C1518g) obj20));
                            } catch (Throwable th8) {
                                a13 = AbstractC1728g.a(new String[]{th8.getClass().getSimpleName(), th8.toString(), "Cause: " + th8.getCause() + ", Stacktrace: " + Log.getStackTraceString(th8)});
                            }
                            aVar.K(a13);
                            return;
                        case 8:
                            InterfaceC1517f interfaceC1517f10 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj21);
                            String str12 = (String) obj21;
                            Object obj22 = list10.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj22);
                            try {
                                a14 = U7.a(interfaceC1517f10.a(str12, (C1518g) obj22));
                            } catch (Throwable th9) {
                                a14 = AbstractC1728g.a(new String[]{th9.getClass().getSimpleName(), th9.toString(), "Cause: " + th9.getCause() + ", Stacktrace: " + Log.getStackTraceString(th9)});
                            }
                            aVar.K(a14);
                            return;
                        case 9:
                            InterfaceC1517f interfaceC1517f11 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj23);
                            try {
                                interfaceC1517f11.b(list12, (C1518g) obj23);
                                a15 = U7.a(null);
                            } catch (Throwable th10) {
                                a15 = AbstractC1728g.a(new String[]{th10.getClass().getSimpleName(), th10.toString(), "Cause: " + th10.getCause() + ", Stacktrace: " + Log.getStackTraceString(th10)});
                            }
                            aVar.K(a15);
                            return;
                        case 10:
                            InterfaceC1517f interfaceC1517f12 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj24);
                            try {
                                a16 = U7.a(interfaceC1517f12.l(list14, (C1518g) obj24));
                            } catch (Throwable th11) {
                                a16 = AbstractC1728g.a(new String[]{th11.getClass().getSimpleName(), th11.toString(), "Cause: " + th11.getCause() + ", Stacktrace: " + Log.getStackTraceString(th11)});
                            }
                            aVar.K(a16);
                            return;
                        case 11:
                            InterfaceC1517f interfaceC1517f13 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj25);
                            try {
                                a17 = U7.a(interfaceC1517f13.i(list16, (C1518g) obj25));
                            } catch (Throwable th12) {
                                a17 = AbstractC1728g.a(new String[]{th12.getClass().getSimpleName(), th12.toString(), "Cause: " + th12.getCause() + ", Stacktrace: " + Log.getStackTraceString(th12)});
                            }
                            aVar.K(a17);
                            return;
                        case 12:
                            InterfaceC1517f interfaceC1517f14 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj26);
                            String str13 = (String) obj26;
                            Object obj27 = list17.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj27);
                            String str14 = (String) obj27;
                            Object obj28 = list17.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj28);
                            try {
                                interfaceC1517f14.j(str13, str14, (C1518g) obj28);
                                a18 = U7.a(null);
                            } catch (Throwable th13) {
                                a18 = AbstractC1728g.a(new String[]{th13.getClass().getSimpleName(), th13.toString(), "Cause: " + th13.getCause() + ", Stacktrace: " + Log.getStackTraceString(th13)});
                            }
                            aVar.K(a18);
                            return;
                        case 13:
                            InterfaceC1517f interfaceC1517f15 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj29);
                            String str15 = (String) obj29;
                            Object obj30 = list18.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Long", obj30);
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj31);
                            try {
                                interfaceC1517f15.f(str15, longValue, (C1518g) obj31);
                                a19 = U7.a(null);
                            } catch (Throwable th14) {
                                a19 = AbstractC1728g.a(new String[]{th14.getClass().getSimpleName(), th14.toString(), "Cause: " + th14.getCause() + ", Stacktrace: " + Log.getStackTraceString(th14)});
                            }
                            aVar.K(a19);
                            return;
                        default:
                            InterfaceC1517f interfaceC1517f16 = interfaceC1517f;
                            G5.i.d("null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>", obj);
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            G5.i.d("null cannot be cast to non-null type kotlin.String", obj32);
                            String str16 = (String) obj32;
                            Object obj33 = list19.get(1);
                            G5.i.d("null cannot be cast to non-null type kotlin.Double", obj33);
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            G5.i.d("null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions", obj34);
                            try {
                                interfaceC1517f16.c(str16, doubleValue, (C1518g) obj34);
                                a20 = U7.a(null);
                            } catch (Throwable th15) {
                                a20 = AbstractC1728g.a(new String[]{th15.getClass().getSimpleName(), th15.toString(), "Cause: " + th15.getCause() + ", Stacktrace: " + Log.getStackTraceString(th15)});
                            }
                            aVar.K(a20);
                            return;
                    }
                }
            });
        } else {
            yVar15.J(null);
        }
    }
}
