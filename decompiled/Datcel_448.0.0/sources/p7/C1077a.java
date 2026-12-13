package p7;

import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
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
import w0.AbstractC1404c;
import z5.C1563d;

/* renamed from: p7.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1077a implements V6.b {

    /* renamed from: a, reason: collision with root package name */
    public SharedPreferences f15020a;

    /* renamed from: b, reason: collision with root package name */
    public final Y7.b f15021b = new Y7.b(29);

    public static void d(Z6.f fVar, final C1077a c1077a) {
        C1563d h9 = fVar.h();
        C1078b c1078b = C1078b.f15022e;
        J5.B b9 = new J5.B((Object) fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.remove", (Object) c1078b, (Object) h9, 16);
        if (c1077a != null) {
            final int i9 = 0;
            b9.F(new Z6.b(c1077a) { // from class: p7.c

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1077a f15025b;

                {
                    this.f15025b = c1077a;
                }

                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    switch (i9) {
                        case 0:
                            C1077a c1077a2 = this.f15025b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1077a2.f15020a.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC1404c.w(th);
                            }
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1077a c1077a3 = this.f15025b;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1077a3.f15020a.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC1404c.w(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1077a c1077a4 = this.f15025b;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1077a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC1404c.w(th3);
                            }
                            c3.h(arrayList4);
                            break;
                        case 3:
                            C1077a c1077a5 = this.f15025b;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1077a5.f15020a.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC1404c.w(th4);
                            }
                            c3.h(arrayList6);
                            break;
                        case 4:
                            C1077a c1077a6 = this.f15025b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d4 = (Double) arrayList9.get(1);
                            try {
                                c1077a6.getClass();
                                String d7 = Double.toString(d4.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1077a6.f15020a.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d7).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC1404c.w(th5);
                            }
                            c3.h(arrayList8);
                            break;
                        case 5:
                            C1077a c1077a7 = this.f15025b;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1077a7.f15020a.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC1404c.w(th6);
                            }
                            c3.h(arrayList10);
                            break;
                        case 6:
                            C1077a c1077a8 = this.f15025b;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1077a8.f15020a.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1077a8.f15021b.m(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC1404c.w(th7);
                            }
                            c3.h(arrayList12);
                            break;
                        case 7:
                            C1077a c1077a9 = this.f15025b;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1077a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC1404c.w(th8);
                            }
                            c3.h(arrayList14);
                            break;
                        default:
                            C1077a c1077a10 = this.f15025b;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1077a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC1404c.w(th9);
                            }
                            c3.h(arrayList16);
                            break;
                    }
                }
            });
        } else {
            b9.F(null);
        }
        J5.B b10 = new J5.B((Object) fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setBool", (Object) c1078b, (Object) h9, 16);
        if (c1077a != null) {
            final int i10 = 1;
            b10.F(new Z6.b(c1077a) { // from class: p7.c

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1077a f15025b;

                {
                    this.f15025b = c1077a;
                }

                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    switch (i10) {
                        case 0:
                            C1077a c1077a2 = this.f15025b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1077a2.f15020a.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC1404c.w(th);
                            }
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1077a c1077a3 = this.f15025b;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1077a3.f15020a.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC1404c.w(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1077a c1077a4 = this.f15025b;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1077a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC1404c.w(th3);
                            }
                            c3.h(arrayList4);
                            break;
                        case 3:
                            C1077a c1077a5 = this.f15025b;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1077a5.f15020a.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC1404c.w(th4);
                            }
                            c3.h(arrayList6);
                            break;
                        case 4:
                            C1077a c1077a6 = this.f15025b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d4 = (Double) arrayList9.get(1);
                            try {
                                c1077a6.getClass();
                                String d7 = Double.toString(d4.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1077a6.f15020a.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d7).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC1404c.w(th5);
                            }
                            c3.h(arrayList8);
                            break;
                        case 5:
                            C1077a c1077a7 = this.f15025b;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1077a7.f15020a.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC1404c.w(th6);
                            }
                            c3.h(arrayList10);
                            break;
                        case 6:
                            C1077a c1077a8 = this.f15025b;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1077a8.f15020a.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1077a8.f15021b.m(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC1404c.w(th7);
                            }
                            c3.h(arrayList12);
                            break;
                        case 7:
                            C1077a c1077a9 = this.f15025b;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1077a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC1404c.w(th8);
                            }
                            c3.h(arrayList14);
                            break;
                        default:
                            C1077a c1077a10 = this.f15025b;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1077a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC1404c.w(th9);
                            }
                            c3.h(arrayList16);
                            break;
                    }
                }
            });
        } else {
            b10.F(null);
        }
        J5.B b11 = new J5.B((Object) fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setString", (Object) c1078b, (Object) h9, 16);
        if (c1077a != null) {
            final int i11 = 2;
            b11.F(new Z6.b(c1077a) { // from class: p7.c

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1077a f15025b;

                {
                    this.f15025b = c1077a;
                }

                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    switch (i11) {
                        case 0:
                            C1077a c1077a2 = this.f15025b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1077a2.f15020a.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC1404c.w(th);
                            }
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1077a c1077a3 = this.f15025b;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1077a3.f15020a.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC1404c.w(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1077a c1077a4 = this.f15025b;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1077a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC1404c.w(th3);
                            }
                            c3.h(arrayList4);
                            break;
                        case 3:
                            C1077a c1077a5 = this.f15025b;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1077a5.f15020a.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC1404c.w(th4);
                            }
                            c3.h(arrayList6);
                            break;
                        case 4:
                            C1077a c1077a6 = this.f15025b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d4 = (Double) arrayList9.get(1);
                            try {
                                c1077a6.getClass();
                                String d7 = Double.toString(d4.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1077a6.f15020a.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d7).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC1404c.w(th5);
                            }
                            c3.h(arrayList8);
                            break;
                        case 5:
                            C1077a c1077a7 = this.f15025b;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1077a7.f15020a.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC1404c.w(th6);
                            }
                            c3.h(arrayList10);
                            break;
                        case 6:
                            C1077a c1077a8 = this.f15025b;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1077a8.f15020a.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1077a8.f15021b.m(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC1404c.w(th7);
                            }
                            c3.h(arrayList12);
                            break;
                        case 7:
                            C1077a c1077a9 = this.f15025b;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1077a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC1404c.w(th8);
                            }
                            c3.h(arrayList14);
                            break;
                        default:
                            C1077a c1077a10 = this.f15025b;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1077a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC1404c.w(th9);
                            }
                            c3.h(arrayList16);
                            break;
                    }
                }
            });
        } else {
            b11.F(null);
        }
        J5.B b12 = new J5.B((Object) fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setInt", (Object) c1078b, (Object) h9, 16);
        if (c1077a != null) {
            final int i12 = 3;
            b12.F(new Z6.b(c1077a) { // from class: p7.c

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1077a f15025b;

                {
                    this.f15025b = c1077a;
                }

                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    switch (i12) {
                        case 0:
                            C1077a c1077a2 = this.f15025b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1077a2.f15020a.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC1404c.w(th);
                            }
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1077a c1077a3 = this.f15025b;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1077a3.f15020a.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC1404c.w(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1077a c1077a4 = this.f15025b;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1077a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC1404c.w(th3);
                            }
                            c3.h(arrayList4);
                            break;
                        case 3:
                            C1077a c1077a5 = this.f15025b;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1077a5.f15020a.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC1404c.w(th4);
                            }
                            c3.h(arrayList6);
                            break;
                        case 4:
                            C1077a c1077a6 = this.f15025b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d4 = (Double) arrayList9.get(1);
                            try {
                                c1077a6.getClass();
                                String d7 = Double.toString(d4.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1077a6.f15020a.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d7).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC1404c.w(th5);
                            }
                            c3.h(arrayList8);
                            break;
                        case 5:
                            C1077a c1077a7 = this.f15025b;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1077a7.f15020a.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC1404c.w(th6);
                            }
                            c3.h(arrayList10);
                            break;
                        case 6:
                            C1077a c1077a8 = this.f15025b;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1077a8.f15020a.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1077a8.f15021b.m(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC1404c.w(th7);
                            }
                            c3.h(arrayList12);
                            break;
                        case 7:
                            C1077a c1077a9 = this.f15025b;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1077a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC1404c.w(th8);
                            }
                            c3.h(arrayList14);
                            break;
                        default:
                            C1077a c1077a10 = this.f15025b;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1077a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC1404c.w(th9);
                            }
                            c3.h(arrayList16);
                            break;
                    }
                }
            });
        } else {
            b12.F(null);
        }
        J5.B b13 = new J5.B((Object) fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setDouble", (Object) c1078b, (Object) h9, 16);
        if (c1077a != null) {
            final int i13 = 4;
            b13.F(new Z6.b(c1077a) { // from class: p7.c

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1077a f15025b;

                {
                    this.f15025b = c1077a;
                }

                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    switch (i13) {
                        case 0:
                            C1077a c1077a2 = this.f15025b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1077a2.f15020a.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC1404c.w(th);
                            }
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1077a c1077a3 = this.f15025b;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1077a3.f15020a.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC1404c.w(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1077a c1077a4 = this.f15025b;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1077a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC1404c.w(th3);
                            }
                            c3.h(arrayList4);
                            break;
                        case 3:
                            C1077a c1077a5 = this.f15025b;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1077a5.f15020a.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC1404c.w(th4);
                            }
                            c3.h(arrayList6);
                            break;
                        case 4:
                            C1077a c1077a6 = this.f15025b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d4 = (Double) arrayList9.get(1);
                            try {
                                c1077a6.getClass();
                                String d7 = Double.toString(d4.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1077a6.f15020a.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d7).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC1404c.w(th5);
                            }
                            c3.h(arrayList8);
                            break;
                        case 5:
                            C1077a c1077a7 = this.f15025b;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1077a7.f15020a.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC1404c.w(th6);
                            }
                            c3.h(arrayList10);
                            break;
                        case 6:
                            C1077a c1077a8 = this.f15025b;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1077a8.f15020a.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1077a8.f15021b.m(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC1404c.w(th7);
                            }
                            c3.h(arrayList12);
                            break;
                        case 7:
                            C1077a c1077a9 = this.f15025b;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1077a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC1404c.w(th8);
                            }
                            c3.h(arrayList14);
                            break;
                        default:
                            C1077a c1077a10 = this.f15025b;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1077a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC1404c.w(th9);
                            }
                            c3.h(arrayList16);
                            break;
                    }
                }
            });
        } else {
            b13.F(null);
        }
        J5.B b14 = new J5.B((Object) fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setEncodedStringList", (Object) c1078b, (Object) h9, 16);
        if (c1077a != null) {
            final int i14 = 5;
            b14.F(new Z6.b(c1077a) { // from class: p7.c

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1077a f15025b;

                {
                    this.f15025b = c1077a;
                }

                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    switch (i14) {
                        case 0:
                            C1077a c1077a2 = this.f15025b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1077a2.f15020a.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC1404c.w(th);
                            }
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1077a c1077a3 = this.f15025b;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1077a3.f15020a.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC1404c.w(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1077a c1077a4 = this.f15025b;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1077a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC1404c.w(th3);
                            }
                            c3.h(arrayList4);
                            break;
                        case 3:
                            C1077a c1077a5 = this.f15025b;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1077a5.f15020a.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC1404c.w(th4);
                            }
                            c3.h(arrayList6);
                            break;
                        case 4:
                            C1077a c1077a6 = this.f15025b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d4 = (Double) arrayList9.get(1);
                            try {
                                c1077a6.getClass();
                                String d7 = Double.toString(d4.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1077a6.f15020a.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d7).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC1404c.w(th5);
                            }
                            c3.h(arrayList8);
                            break;
                        case 5:
                            C1077a c1077a7 = this.f15025b;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1077a7.f15020a.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC1404c.w(th6);
                            }
                            c3.h(arrayList10);
                            break;
                        case 6:
                            C1077a c1077a8 = this.f15025b;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1077a8.f15020a.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1077a8.f15021b.m(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC1404c.w(th7);
                            }
                            c3.h(arrayList12);
                            break;
                        case 7:
                            C1077a c1077a9 = this.f15025b;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1077a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC1404c.w(th8);
                            }
                            c3.h(arrayList14);
                            break;
                        default:
                            C1077a c1077a10 = this.f15025b;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1077a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC1404c.w(th9);
                            }
                            c3.h(arrayList16);
                            break;
                    }
                }
            });
        } else {
            b14.F(null);
        }
        J5.B b15 = new J5.B((Object) fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setDeprecatedStringList", (Object) c1078b, (Object) h9, 16);
        if (c1077a != null) {
            final int i15 = 6;
            b15.F(new Z6.b(c1077a) { // from class: p7.c

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1077a f15025b;

                {
                    this.f15025b = c1077a;
                }

                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    switch (i15) {
                        case 0:
                            C1077a c1077a2 = this.f15025b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1077a2.f15020a.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC1404c.w(th);
                            }
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1077a c1077a3 = this.f15025b;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1077a3.f15020a.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC1404c.w(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1077a c1077a4 = this.f15025b;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1077a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC1404c.w(th3);
                            }
                            c3.h(arrayList4);
                            break;
                        case 3:
                            C1077a c1077a5 = this.f15025b;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1077a5.f15020a.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC1404c.w(th4);
                            }
                            c3.h(arrayList6);
                            break;
                        case 4:
                            C1077a c1077a6 = this.f15025b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d4 = (Double) arrayList9.get(1);
                            try {
                                c1077a6.getClass();
                                String d7 = Double.toString(d4.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1077a6.f15020a.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d7).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC1404c.w(th5);
                            }
                            c3.h(arrayList8);
                            break;
                        case 5:
                            C1077a c1077a7 = this.f15025b;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1077a7.f15020a.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC1404c.w(th6);
                            }
                            c3.h(arrayList10);
                            break;
                        case 6:
                            C1077a c1077a8 = this.f15025b;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1077a8.f15020a.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1077a8.f15021b.m(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC1404c.w(th7);
                            }
                            c3.h(arrayList12);
                            break;
                        case 7:
                            C1077a c1077a9 = this.f15025b;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1077a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC1404c.w(th8);
                            }
                            c3.h(arrayList14);
                            break;
                        default:
                            C1077a c1077a10 = this.f15025b;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1077a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC1404c.w(th9);
                            }
                            c3.h(arrayList16);
                            break;
                    }
                }
            });
        } else {
            b15.F(null);
        }
        J5.B b16 = new J5.B((Object) fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.clear", (Object) c1078b, (Object) h9, 16);
        if (c1077a != null) {
            final int i16 = 7;
            b16.F(new Z6.b(c1077a) { // from class: p7.c

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1077a f15025b;

                {
                    this.f15025b = c1077a;
                }

                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    switch (i16) {
                        case 0:
                            C1077a c1077a2 = this.f15025b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1077a2.f15020a.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC1404c.w(th);
                            }
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1077a c1077a3 = this.f15025b;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1077a3.f15020a.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC1404c.w(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1077a c1077a4 = this.f15025b;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1077a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC1404c.w(th3);
                            }
                            c3.h(arrayList4);
                            break;
                        case 3:
                            C1077a c1077a5 = this.f15025b;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1077a5.f15020a.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC1404c.w(th4);
                            }
                            c3.h(arrayList6);
                            break;
                        case 4:
                            C1077a c1077a6 = this.f15025b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d4 = (Double) arrayList9.get(1);
                            try {
                                c1077a6.getClass();
                                String d7 = Double.toString(d4.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1077a6.f15020a.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d7).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC1404c.w(th5);
                            }
                            c3.h(arrayList8);
                            break;
                        case 5:
                            C1077a c1077a7 = this.f15025b;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1077a7.f15020a.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC1404c.w(th6);
                            }
                            c3.h(arrayList10);
                            break;
                        case 6:
                            C1077a c1077a8 = this.f15025b;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1077a8.f15020a.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1077a8.f15021b.m(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC1404c.w(th7);
                            }
                            c3.h(arrayList12);
                            break;
                        case 7:
                            C1077a c1077a9 = this.f15025b;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1077a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC1404c.w(th8);
                            }
                            c3.h(arrayList14);
                            break;
                        default:
                            C1077a c1077a10 = this.f15025b;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1077a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC1404c.w(th9);
                            }
                            c3.h(arrayList16);
                            break;
                    }
                }
            });
        } else {
            b16.F(null);
        }
        J5.B b17 = new J5.B((Object) fVar, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.getAll", (Object) c1078b, (Object) h9, 16);
        if (c1077a == null) {
            b17.F(null);
        } else {
            final int i17 = 8;
            b17.F(new Z6.b(c1077a) { // from class: p7.c

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1077a f15025b;

                {
                    this.f15025b = c1077a;
                }

                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    switch (i17) {
                        case 0:
                            C1077a c1077a2 = this.f15025b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, Boolean.valueOf(c1077a2.f15020a.edit().remove((String) ((ArrayList) obj).get(0)).commit()));
                            } catch (Throwable th) {
                                arrayList = AbstractC1404c.w(th);
                            }
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1077a c1077a3 = this.f15025b;
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            try {
                                arrayList2.add(0, Boolean.valueOf(c1077a3.f15020a.edit().putBoolean((String) arrayList3.get(0), ((Boolean) arrayList3.get(1)).booleanValue()).commit()));
                            } catch (Throwable th2) {
                                arrayList2 = AbstractC1404c.w(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1077a c1077a4 = this.f15025b;
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj;
                            try {
                                arrayList4.add(0, c1077a4.c((String) arrayList5.get(0), (String) arrayList5.get(1)));
                            } catch (Throwable th3) {
                                arrayList4 = AbstractC1404c.w(th3);
                            }
                            c3.h(arrayList4);
                            break;
                        case 3:
                            C1077a c1077a5 = this.f15025b;
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = (ArrayList) obj;
                            try {
                                arrayList6.add(0, Boolean.valueOf(c1077a5.f15020a.edit().putLong((String) arrayList7.get(0), ((Long) arrayList7.get(1)).longValue()).commit()));
                            } catch (Throwable th4) {
                                arrayList6 = AbstractC1404c.w(th4);
                            }
                            c3.h(arrayList6);
                            break;
                        case 4:
                            C1077a c1077a6 = this.f15025b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Double d4 = (Double) arrayList9.get(1);
                            try {
                                c1077a6.getClass();
                                String d7 = Double.toString(d4.doubleValue());
                                arrayList8.add(0, Boolean.valueOf(c1077a6.f15020a.edit().putString(str, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + d7).commit()));
                            } catch (Throwable th5) {
                                arrayList8 = AbstractC1404c.w(th5);
                            }
                            c3.h(arrayList8);
                            break;
                        case 5:
                            C1077a c1077a7 = this.f15025b;
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            try {
                                arrayList10.add(0, Boolean.valueOf(c1077a7.f15020a.edit().putString((String) arrayList11.get(0), (String) arrayList11.get(1)).commit()));
                            } catch (Throwable th6) {
                                arrayList10 = AbstractC1404c.w(th6);
                            }
                            c3.h(arrayList10);
                            break;
                        case 6:
                            C1077a c1077a8 = this.f15025b;
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            String str2 = (String) arrayList13.get(0);
                            List list = (List) arrayList13.get(1);
                            try {
                                arrayList12.add(0, Boolean.valueOf(c1077a8.f15020a.edit().putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + c1077a8.f15021b.m(list)).commit()));
                            } catch (Throwable th7) {
                                arrayList12 = AbstractC1404c.w(th7);
                            }
                            c3.h(arrayList12);
                            break;
                        case 7:
                            C1077a c1077a9 = this.f15025b;
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            try {
                                arrayList14.add(0, c1077a9.a((String) arrayList15.get(0), (List) arrayList15.get(1)));
                            } catch (Throwable th8) {
                                arrayList14 = AbstractC1404c.w(th8);
                            }
                            c3.h(arrayList14);
                            break;
                        default:
                            C1077a c1077a10 = this.f15025b;
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            try {
                                arrayList16.add(0, c1077a10.b((String) arrayList17.get(0), (List) arrayList17.get(1)));
                            } catch (Throwable th9) {
                                arrayList16 = AbstractC1404c.w(th9);
                            }
                            c3.h(arrayList16);
                            break;
                    }
                }
            });
        }
    }

    public final Boolean a(String str, List list) {
        SharedPreferences.Editor edit = this.f15020a.edit();
        Map<String, ?> all = this.f15020a.getAll();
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
        Object obj;
        Set hashSet = list == null ? null : new HashSet(list);
        Map<String, ?> all = this.f15020a.getAll();
        HashMap hashMap = new HashMap();
        for (String str2 : all.keySet()) {
            if (str2.startsWith(str) && (hashSet == null || hashSet.contains(str2))) {
                Object obj2 = all.get(str2);
                Objects.requireNonNull(obj2);
                boolean z8 = obj2 instanceof String;
                Y7.b bVar = this.f15021b;
                if (z8) {
                    String str3 = (String) obj2;
                    if (str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu")) {
                        if (!str3.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!")) {
                            String substring = str3.substring(40);
                            bVar.getClass();
                            try {
                                obj2 = (List) new C1075M(new ByteArrayInputStream(Base64.decode(substring, 0)), 0).readObject();
                            } catch (IOException | ClassNotFoundException e9) {
                                throw new RuntimeException(e9);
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
                        this.f15020a.edit().remove(str2).putString(str2, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + bVar.m(arrayList)).apply();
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
        if (str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") || str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBCaWdJbnRlZ2Vy") || str2.startsWith("VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu")) {
            throw new RuntimeException("StorageError: This string cannot be stored as it clashes with special identifier prefixes");
        }
        return Boolean.valueOf(this.f15020a.edit().putString(str, str2).commit());
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        Z6.f fVar = aVar.f7108c;
        this.f15020a = aVar.f7106a.getSharedPreferences("FlutterSharedPreferences", 0);
        try {
            d(fVar, this);
        } catch (Exception e9) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesPlugin", e9);
        }
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        d(aVar.f7108c, null);
    }
}
