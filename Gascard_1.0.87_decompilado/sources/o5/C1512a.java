package o5;

import O2.AbstractC0331r7;
import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import c5.InterfaceC0783a;
import g5.InterfaceC1008b;
import g5.InterfaceC1012f;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1512a implements InterfaceC0783a {

    /* renamed from: H, reason: collision with root package name */
    public SharedPreferences f12241H;

    /* renamed from: L, reason: collision with root package name */
    public final F3.f f12242L = new F3.f(14);

    public static void d(InterfaceC1012f interfaceC1012f, final C1512a c1512a) {
        F3.f e5 = interfaceC1012f.e();
        C1513b c1513b = C1513b.f12243e;
        O3.y yVar = new O3.y((Object) interfaceC1012f, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.remove", (Object) c1513b, (Object) e5);
        if (c1512a != null) {
            final int i6 = 0;
            yVar.J(new InterfaceC1008b(c1512a) { // from class: o5.c

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ C1512a f12246L;

                {
                    this.f12246L = c1512a;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    switch (i6) {
                        case 0:
                            C1512a c1512a2 = this.f12246L;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1512a2.f12241H.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC0331r7.a(th);
                            }
                            aVar.K(arrayList);
                            return;
                        case 1:
                            C1512a c1512a3 = this.f12246L;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1512a3.f12241H.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0331r7.a(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            C1512a c1512a4 = this.f12246L;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1512a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0331r7.a(th3);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 3:
                            C1512a c1512a5 = this.f12246L;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1512a5.f12241H.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0331r7.a(th4);
                            }
                            aVar.K(arrayList6);
                            return;
                        case 4:
                            C1512a c1512a6 = this.f12246L;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d6 = (Double) arrayList9.get(1);
                            try {
                                c1512a6.getClass();
                                String d7 = Double.toString(d6.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1512a6.f12241H.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d7).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC0331r7.a(th5);
                            }
                            aVar.K(arrayList8);
                            return;
                        case 5:
                            C1512a c1512a7 = this.f12246L;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1512a7.f12241H.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC0331r7.a(th6);
                            }
                            aVar.K(arrayList10);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1512a c1512a8 = this.f12246L;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1512a8.f12241H.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1512a8.f12242L.e(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC0331r7.a(th7);
                            }
                            aVar.K(arrayList12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1512a c1512a9 = this.f12246L;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1512a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC0331r7.a(th8);
                            }
                            aVar.K(arrayList14);
                            return;
                        default:
                            C1512a c1512a10 = this.f12246L;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1512a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC0331r7.a(th9);
                            }
                            aVar.K(arrayList16);
                            return;
                    }
                }
            });
        } else {
            yVar.J(null);
        }
        O3.y yVar2 = new O3.y((Object) interfaceC1012f, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setBool", (Object) c1513b, (Object) e5);
        if (c1512a != null) {
            final int i7 = 1;
            yVar2.J(new InterfaceC1008b(c1512a) { // from class: o5.c

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ C1512a f12246L;

                {
                    this.f12246L = c1512a;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    switch (i7) {
                        case 0:
                            C1512a c1512a2 = this.f12246L;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1512a2.f12241H.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC0331r7.a(th);
                            }
                            aVar.K(arrayList);
                            return;
                        case 1:
                            C1512a c1512a3 = this.f12246L;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1512a3.f12241H.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0331r7.a(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            C1512a c1512a4 = this.f12246L;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1512a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0331r7.a(th3);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 3:
                            C1512a c1512a5 = this.f12246L;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1512a5.f12241H.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0331r7.a(th4);
                            }
                            aVar.K(arrayList6);
                            return;
                        case 4:
                            C1512a c1512a6 = this.f12246L;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d6 = (Double) arrayList9.get(1);
                            try {
                                c1512a6.getClass();
                                String d7 = Double.toString(d6.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1512a6.f12241H.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d7).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC0331r7.a(th5);
                            }
                            aVar.K(arrayList8);
                            return;
                        case 5:
                            C1512a c1512a7 = this.f12246L;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1512a7.f12241H.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC0331r7.a(th6);
                            }
                            aVar.K(arrayList10);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1512a c1512a8 = this.f12246L;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1512a8.f12241H.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1512a8.f12242L.e(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC0331r7.a(th7);
                            }
                            aVar.K(arrayList12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1512a c1512a9 = this.f12246L;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1512a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC0331r7.a(th8);
                            }
                            aVar.K(arrayList14);
                            return;
                        default:
                            C1512a c1512a10 = this.f12246L;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1512a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC0331r7.a(th9);
                            }
                            aVar.K(arrayList16);
                            return;
                    }
                }
            });
        } else {
            yVar2.J(null);
        }
        O3.y yVar3 = new O3.y((Object) interfaceC1012f, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setString", (Object) c1513b, (Object) e5);
        if (c1512a != null) {
            final int i8 = 2;
            yVar3.J(new InterfaceC1008b(c1512a) { // from class: o5.c

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ C1512a f12246L;

                {
                    this.f12246L = c1512a;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    switch (i8) {
                        case 0:
                            C1512a c1512a2 = this.f12246L;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1512a2.f12241H.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC0331r7.a(th);
                            }
                            aVar.K(arrayList);
                            return;
                        case 1:
                            C1512a c1512a3 = this.f12246L;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1512a3.f12241H.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0331r7.a(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            C1512a c1512a4 = this.f12246L;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1512a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0331r7.a(th3);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 3:
                            C1512a c1512a5 = this.f12246L;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1512a5.f12241H.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0331r7.a(th4);
                            }
                            aVar.K(arrayList6);
                            return;
                        case 4:
                            C1512a c1512a6 = this.f12246L;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d6 = (Double) arrayList9.get(1);
                            try {
                                c1512a6.getClass();
                                String d7 = Double.toString(d6.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1512a6.f12241H.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d7).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC0331r7.a(th5);
                            }
                            aVar.K(arrayList8);
                            return;
                        case 5:
                            C1512a c1512a7 = this.f12246L;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1512a7.f12241H.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC0331r7.a(th6);
                            }
                            aVar.K(arrayList10);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1512a c1512a8 = this.f12246L;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1512a8.f12241H.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1512a8.f12242L.e(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC0331r7.a(th7);
                            }
                            aVar.K(arrayList12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1512a c1512a9 = this.f12246L;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1512a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC0331r7.a(th8);
                            }
                            aVar.K(arrayList14);
                            return;
                        default:
                            C1512a c1512a10 = this.f12246L;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1512a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC0331r7.a(th9);
                            }
                            aVar.K(arrayList16);
                            return;
                    }
                }
            });
        } else {
            yVar3.J(null);
        }
        O3.y yVar4 = new O3.y((Object) interfaceC1012f, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setInt", (Object) c1513b, (Object) e5);
        if (c1512a != null) {
            final int i9 = 3;
            yVar4.J(new InterfaceC1008b(c1512a) { // from class: o5.c

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ C1512a f12246L;

                {
                    this.f12246L = c1512a;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    switch (i9) {
                        case 0:
                            C1512a c1512a2 = this.f12246L;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1512a2.f12241H.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC0331r7.a(th);
                            }
                            aVar.K(arrayList);
                            return;
                        case 1:
                            C1512a c1512a3 = this.f12246L;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1512a3.f12241H.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0331r7.a(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            C1512a c1512a4 = this.f12246L;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1512a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0331r7.a(th3);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 3:
                            C1512a c1512a5 = this.f12246L;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1512a5.f12241H.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0331r7.a(th4);
                            }
                            aVar.K(arrayList6);
                            return;
                        case 4:
                            C1512a c1512a6 = this.f12246L;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d6 = (Double) arrayList9.get(1);
                            try {
                                c1512a6.getClass();
                                String d7 = Double.toString(d6.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1512a6.f12241H.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d7).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC0331r7.a(th5);
                            }
                            aVar.K(arrayList8);
                            return;
                        case 5:
                            C1512a c1512a7 = this.f12246L;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1512a7.f12241H.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC0331r7.a(th6);
                            }
                            aVar.K(arrayList10);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1512a c1512a8 = this.f12246L;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1512a8.f12241H.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1512a8.f12242L.e(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC0331r7.a(th7);
                            }
                            aVar.K(arrayList12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1512a c1512a9 = this.f12246L;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1512a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC0331r7.a(th8);
                            }
                            aVar.K(arrayList14);
                            return;
                        default:
                            C1512a c1512a10 = this.f12246L;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1512a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC0331r7.a(th9);
                            }
                            aVar.K(arrayList16);
                            return;
                    }
                }
            });
        } else {
            yVar4.J(null);
        }
        O3.y yVar5 = new O3.y((Object) interfaceC1012f, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setDouble", (Object) c1513b, (Object) e5);
        if (c1512a != null) {
            final int i10 = 4;
            yVar5.J(new InterfaceC1008b(c1512a) { // from class: o5.c

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ C1512a f12246L;

                {
                    this.f12246L = c1512a;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    switch (i10) {
                        case 0:
                            C1512a c1512a2 = this.f12246L;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1512a2.f12241H.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC0331r7.a(th);
                            }
                            aVar.K(arrayList);
                            return;
                        case 1:
                            C1512a c1512a3 = this.f12246L;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1512a3.f12241H.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0331r7.a(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            C1512a c1512a4 = this.f12246L;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1512a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0331r7.a(th3);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 3:
                            C1512a c1512a5 = this.f12246L;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1512a5.f12241H.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0331r7.a(th4);
                            }
                            aVar.K(arrayList6);
                            return;
                        case 4:
                            C1512a c1512a6 = this.f12246L;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d6 = (Double) arrayList9.get(1);
                            try {
                                c1512a6.getClass();
                                String d7 = Double.toString(d6.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1512a6.f12241H.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d7).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC0331r7.a(th5);
                            }
                            aVar.K(arrayList8);
                            return;
                        case 5:
                            C1512a c1512a7 = this.f12246L;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1512a7.f12241H.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC0331r7.a(th6);
                            }
                            aVar.K(arrayList10);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1512a c1512a8 = this.f12246L;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1512a8.f12241H.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1512a8.f12242L.e(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC0331r7.a(th7);
                            }
                            aVar.K(arrayList12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1512a c1512a9 = this.f12246L;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1512a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC0331r7.a(th8);
                            }
                            aVar.K(arrayList14);
                            return;
                        default:
                            C1512a c1512a10 = this.f12246L;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1512a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC0331r7.a(th9);
                            }
                            aVar.K(arrayList16);
                            return;
                    }
                }
            });
        } else {
            yVar5.J(null);
        }
        O3.y yVar6 = new O3.y((Object) interfaceC1012f, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setEncodedStringList", (Object) c1513b, (Object) e5);
        if (c1512a != null) {
            final int i11 = 5;
            yVar6.J(new InterfaceC1008b(c1512a) { // from class: o5.c

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ C1512a f12246L;

                {
                    this.f12246L = c1512a;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    switch (i11) {
                        case 0:
                            C1512a c1512a2 = this.f12246L;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1512a2.f12241H.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC0331r7.a(th);
                            }
                            aVar.K(arrayList);
                            return;
                        case 1:
                            C1512a c1512a3 = this.f12246L;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1512a3.f12241H.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0331r7.a(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            C1512a c1512a4 = this.f12246L;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1512a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0331r7.a(th3);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 3:
                            C1512a c1512a5 = this.f12246L;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1512a5.f12241H.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0331r7.a(th4);
                            }
                            aVar.K(arrayList6);
                            return;
                        case 4:
                            C1512a c1512a6 = this.f12246L;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d6 = (Double) arrayList9.get(1);
                            try {
                                c1512a6.getClass();
                                String d7 = Double.toString(d6.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1512a6.f12241H.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d7).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC0331r7.a(th5);
                            }
                            aVar.K(arrayList8);
                            return;
                        case 5:
                            C1512a c1512a7 = this.f12246L;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1512a7.f12241H.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC0331r7.a(th6);
                            }
                            aVar.K(arrayList10);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1512a c1512a8 = this.f12246L;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1512a8.f12241H.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1512a8.f12242L.e(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC0331r7.a(th7);
                            }
                            aVar.K(arrayList12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1512a c1512a9 = this.f12246L;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1512a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC0331r7.a(th8);
                            }
                            aVar.K(arrayList14);
                            return;
                        default:
                            C1512a c1512a10 = this.f12246L;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1512a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC0331r7.a(th9);
                            }
                            aVar.K(arrayList16);
                            return;
                    }
                }
            });
        } else {
            yVar6.J(null);
        }
        O3.y yVar7 = new O3.y((Object) interfaceC1012f, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setDeprecatedStringList", (Object) c1513b, (Object) e5);
        if (c1512a != null) {
            final int i12 = 6;
            yVar7.J(new InterfaceC1008b(c1512a) { // from class: o5.c

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ C1512a f12246L;

                {
                    this.f12246L = c1512a;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    switch (i12) {
                        case 0:
                            C1512a c1512a2 = this.f12246L;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1512a2.f12241H.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC0331r7.a(th);
                            }
                            aVar.K(arrayList);
                            return;
                        case 1:
                            C1512a c1512a3 = this.f12246L;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1512a3.f12241H.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0331r7.a(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            C1512a c1512a4 = this.f12246L;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1512a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0331r7.a(th3);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 3:
                            C1512a c1512a5 = this.f12246L;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1512a5.f12241H.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0331r7.a(th4);
                            }
                            aVar.K(arrayList6);
                            return;
                        case 4:
                            C1512a c1512a6 = this.f12246L;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d6 = (Double) arrayList9.get(1);
                            try {
                                c1512a6.getClass();
                                String d7 = Double.toString(d6.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1512a6.f12241H.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d7).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC0331r7.a(th5);
                            }
                            aVar.K(arrayList8);
                            return;
                        case 5:
                            C1512a c1512a7 = this.f12246L;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1512a7.f12241H.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC0331r7.a(th6);
                            }
                            aVar.K(arrayList10);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1512a c1512a8 = this.f12246L;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1512a8.f12241H.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1512a8.f12242L.e(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC0331r7.a(th7);
                            }
                            aVar.K(arrayList12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1512a c1512a9 = this.f12246L;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1512a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC0331r7.a(th8);
                            }
                            aVar.K(arrayList14);
                            return;
                        default:
                            C1512a c1512a10 = this.f12246L;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1512a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC0331r7.a(th9);
                            }
                            aVar.K(arrayList16);
                            return;
                    }
                }
            });
        } else {
            yVar7.J(null);
        }
        O3.y yVar8 = new O3.y((Object) interfaceC1012f, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.clear", (Object) c1513b, (Object) e5);
        if (c1512a != null) {
            final int i13 = 7;
            yVar8.J(new InterfaceC1008b(c1512a) { // from class: o5.c

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ C1512a f12246L;

                {
                    this.f12246L = c1512a;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    switch (i13) {
                        case 0:
                            C1512a c1512a2 = this.f12246L;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1512a2.f12241H.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC0331r7.a(th);
                            }
                            aVar.K(arrayList);
                            return;
                        case 1:
                            C1512a c1512a3 = this.f12246L;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1512a3.f12241H.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0331r7.a(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            C1512a c1512a4 = this.f12246L;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1512a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0331r7.a(th3);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 3:
                            C1512a c1512a5 = this.f12246L;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1512a5.f12241H.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0331r7.a(th4);
                            }
                            aVar.K(arrayList6);
                            return;
                        case 4:
                            C1512a c1512a6 = this.f12246L;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d6 = (Double) arrayList9.get(1);
                            try {
                                c1512a6.getClass();
                                String d7 = Double.toString(d6.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1512a6.f12241H.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d7).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC0331r7.a(th5);
                            }
                            aVar.K(arrayList8);
                            return;
                        case 5:
                            C1512a c1512a7 = this.f12246L;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1512a7.f12241H.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC0331r7.a(th6);
                            }
                            aVar.K(arrayList10);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1512a c1512a8 = this.f12246L;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1512a8.f12241H.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1512a8.f12242L.e(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC0331r7.a(th7);
                            }
                            aVar.K(arrayList12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1512a c1512a9 = this.f12246L;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1512a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC0331r7.a(th8);
                            }
                            aVar.K(arrayList14);
                            return;
                        default:
                            C1512a c1512a10 = this.f12246L;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1512a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC0331r7.a(th9);
                            }
                            aVar.K(arrayList16);
                            return;
                    }
                }
            });
        } else {
            yVar8.J(null);
        }
        O3.y yVar9 = new O3.y((Object) interfaceC1012f, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.getAll", (Object) c1513b, (Object) e5);
        if (c1512a != null) {
            final int i14 = 8;
            yVar9.J(new InterfaceC1008b(c1512a) { // from class: o5.c

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ C1512a f12246L;

                {
                    this.f12246L = c1512a;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    switch (i14) {
                        case 0:
                            C1512a c1512a2 = this.f12246L;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1512a2.f12241H.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC0331r7.a(th);
                            }
                            aVar.K(arrayList);
                            return;
                        case 1:
                            C1512a c1512a3 = this.f12246L;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1512a3.f12241H.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC0331r7.a(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            C1512a c1512a4 = this.f12246L;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1512a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC0331r7.a(th3);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 3:
                            C1512a c1512a5 = this.f12246L;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1512a5.f12241H.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC0331r7.a(th4);
                            }
                            aVar.K(arrayList6);
                            return;
                        case 4:
                            C1512a c1512a6 = this.f12246L;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d6 = (Double) arrayList9.get(1);
                            try {
                                c1512a6.getClass();
                                String d7 = Double.toString(d6.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1512a6.f12241H.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d7).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC0331r7.a(th5);
                            }
                            aVar.K(arrayList8);
                            return;
                        case 5:
                            C1512a c1512a7 = this.f12246L;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1512a7.f12241H.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC0331r7.a(th6);
                            }
                            aVar.K(arrayList10);
                            return;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            C1512a c1512a8 = this.f12246L;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1512a8.f12241H.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1512a8.f12242L.e(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC0331r7.a(th7);
                            }
                            aVar.K(arrayList12);
                            return;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            C1512a c1512a9 = this.f12246L;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1512a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC0331r7.a(th8);
                            }
                            aVar.K(arrayList14);
                            return;
                        default:
                            C1512a c1512a10 = this.f12246L;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1512a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC0331r7.a(th9);
                            }
                            aVar.K(arrayList16);
                            return;
                    }
                }
            });
        } else {
            yVar9.J(null);
        }
    }

    public final Boolean a(String str, List list) {
        SharedPreferences.Editor edit = this.f12241H.edit();
        Map<String, ?> all = this.f12241H.getAll();
        ArrayList arrayList = new ArrayList();
        for (String str2 : all.keySet()) {
            if (str2.startsWith(str) && (list == null || list.contains(str2))) {
                arrayList.add(str2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            edit.remove((String) it.next());
        }
        return Boolean.valueOf(edit.commit());
    }

    public final HashMap b(String str, List list) {
        Set hashSet;
        Object obj;
        if (list == null) {
            hashSet = null;
        } else {
            hashSet = new HashSet(list);
        }
        Map<String, ?> all = this.f12241H.getAll();
        HashMap hashMap = new HashMap();
        for (String str2 : all.keySet()) {
            if (str2.startsWith(str) && (hashSet == null || hashSet.contains(str2))) {
                Object obj2 = all.get(str2);
                Objects.requireNonNull(obj2);
                boolean z3 = obj2 instanceof String;
                F3.f fVar = this.f12242L;
                if (z3) {
                    String str3 = (String) obj2;
                    if (str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu")) {
                        if (!str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!")) {
                            String substring = str3.substring(40);
                            fVar.getClass();
                            try {
                                obj2 = (List) new C1510G(new ByteArrayInputStream(Base64.decode(substring, 0)), 0).readObject();
                            } catch (IOException | ClassNotFoundException e5) {
                                throw new RuntimeException(e5);
                            }
                        }
                    } else if (str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBCaWdJbnRlZ2Vy")) {
                        obj = new BigInteger(str3.substring(44), 36);
                        obj2 = obj;
                    } else if (str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) {
                        obj2 = Double.valueOf(str3.substring(40));
                    }
                    hashMap.put(str2, obj2);
                } else {
                    if (obj2 instanceof Set) {
                        ArrayList arrayList = new ArrayList((Set) obj2);
                        this.f12241H.edit().remove(str2).putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + fVar.e(arrayList)).apply();
                        obj = arrayList;
                        obj2 = obj;
                    }
                    hashMap.put(str2, obj2);
                }
            }
        }
        return hashMap;
    }

    public final Boolean c(String str, String str2) {
        if (!str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") && !str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBCaWdJbnRlZ2Vy") && !str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) {
            return Boolean.valueOf(this.f12241H.edit().putString(str, str2).commit());
        }
        throw new RuntimeException("StorageError: This string cannot be stored as it clashes with special identifier prefixes");
    }

    @Override // c5.InterfaceC0783a
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        InterfaceC1012f interfaceC1012f = flutterPlugin$FlutterPluginBinding.f7746b;
        this.f12241H = flutterPlugin$FlutterPluginBinding.f7745a.getSharedPreferences("FlutterSharedPreferences", 0);
        try {
            d(interfaceC1012f, this);
        } catch (Exception e5) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesPlugin", e5);
        }
    }

    @Override // c5.InterfaceC0783a
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        d(flutterPlugin$FlutterPluginBinding.f7746b, null);
    }
}
