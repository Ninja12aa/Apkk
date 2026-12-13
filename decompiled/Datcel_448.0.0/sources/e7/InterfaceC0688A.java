package e7;

import X4.C0307g;
import Y4.C0329g;
import Y4.C0331i;
import Y4.C0340s;
import com.google.firebase.auth.FirebaseAuth;
import java.util.ArrayList;
import java.util.Iterator;
import r2.AbstractC1198l;

/* renamed from: e7.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC0688A {
    static void a(Z6.f fVar, final InterfaceC0688A interfaceC0688A) {
        r rVar = r.f11818i;
        Object obj = null;
        J5.B b9 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.MultiFactorUserHostApi.enrollPhone", (Object) rVar, obj, 16);
        if (interfaceC0688A != null) {
            final int i9 = 0;
            b9.F(new Z6.b(interfaceC0688A) { // from class: e7.z

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ InterfaceC0688A f11832b;

                {
                    this.f11832b = interfaceC0688A;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r7v0, types: [X4.g, Y4.H] */
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    ArrayList arrayList;
                    switch (i9) {
                        case 0:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj2;
                            C0702n c0702n = (C0702n) arrayList3.get(0);
                            K k2 = (K) arrayList3.get(1);
                            String str = (String) arrayList3.get(2);
                            w wVar = new w(arrayList2, c3, 1);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                C0700l.c(c0702n).a(new X4.y(X4.u.k(k2.f11716a, k2.f11717b)), str).addOnCompleteListener(new J5.M(wVar, 27));
                                break;
                            } catch (H5.a e9) {
                                wVar.b(e9);
                                return;
                            }
                        case 1:
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj2;
                            C0702n c0702n2 = (C0702n) arrayList5.get(0);
                            String str2 = (String) arrayList5.get(1);
                            String str3 = (String) arrayList5.get(2);
                            w wVar2 = new w(arrayList4, c3, 2);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                C0700l.c(c0702n2).a((X4.s) C0700l.f11804d.get(str2), str3).addOnCompleteListener(new J5.M(wVar2, 25));
                                break;
                            } catch (H5.a e10) {
                                wVar2.b(e10);
                                return;
                            }
                        case 2:
                            ArrayList arrayList6 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj2).get(0);
                            w wVar3 = new w(arrayList6, c3, 3);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                C0331i c9 = C0700l.c(c0702n3);
                                C0329g c0329g = c9.f7980a;
                                c0329g.getClass();
                                FirebaseAuth.getInstance(Q4.i.g(c0329g.f7967c)).i(c0329g, false).continueWithTask(new C0340s(c9, 1)).addOnCompleteListener(new J5.M(wVar3, 24));
                                break;
                            } catch (H5.a e11) {
                                wVar3.b(e11);
                                return;
                            }
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            C0702n c0702n4 = (C0702n) arrayList8.get(0);
                            String str4 = (String) arrayList8.get(1);
                            w wVar4 = new w(arrayList7, c3, 4);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                C0331i c10 = C0700l.c(c0702n4);
                                c10.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                C0329g c0329g2 = c10.f7980a;
                                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(c0329g2.f7967c));
                                firebaseAuth.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                firebaseAuth.f10926e.zza(firebaseAuth.f10922a, c0329g2, str4, firebaseAuth.f10932k, (Y4.H) new C0307g(firebaseAuth, 0)).continueWithTask(new i4.e(27)).addOnCompleteListener(new J5.M(wVar4, 26));
                                break;
                            } catch (H5.a e12) {
                                wVar4.b(AbstractC1198l.v(e12));
                                return;
                            }
                        default:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj2).get(0);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                Y4.y yVar = C0700l.c(c0702n5).f7980a.f7976y;
                                if (yVar != null) {
                                    arrayList = new ArrayList();
                                    Iterator it = yVar.f8021a.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add((X4.z) it.next());
                                    }
                                    Iterator it2 = yVar.f8022b.iterator();
                                    while (it2.hasNext()) {
                                        arrayList.add((X4.C) it2.next());
                                    }
                                } else {
                                    arrayList = new ArrayList();
                                }
                                arrayList9.add(0, t2.c.t(arrayList));
                                c3.h(arrayList9);
                                break;
                            } catch (H5.a e13) {
                                c3.h(s8.k.x(e13));
                            }
                    }
                }
            });
        } else {
            b9.F(null);
        }
        J5.B b10 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.MultiFactorUserHostApi.enrollTotp", (Object) rVar, obj, 16);
        if (interfaceC0688A != null) {
            final int i10 = 1;
            b10.F(new Z6.b(interfaceC0688A) { // from class: e7.z

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ InterfaceC0688A f11832b;

                {
                    this.f11832b = interfaceC0688A;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r7v0, types: [X4.g, Y4.H] */
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    ArrayList arrayList;
                    switch (i10) {
                        case 0:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj2;
                            C0702n c0702n = (C0702n) arrayList3.get(0);
                            K k2 = (K) arrayList3.get(1);
                            String str = (String) arrayList3.get(2);
                            w wVar = new w(arrayList2, c3, 1);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                C0700l.c(c0702n).a(new X4.y(X4.u.k(k2.f11716a, k2.f11717b)), str).addOnCompleteListener(new J5.M(wVar, 27));
                                break;
                            } catch (H5.a e9) {
                                wVar.b(e9);
                                return;
                            }
                        case 1:
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj2;
                            C0702n c0702n2 = (C0702n) arrayList5.get(0);
                            String str2 = (String) arrayList5.get(1);
                            String str3 = (String) arrayList5.get(2);
                            w wVar2 = new w(arrayList4, c3, 2);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                C0700l.c(c0702n2).a((X4.s) C0700l.f11804d.get(str2), str3).addOnCompleteListener(new J5.M(wVar2, 25));
                                break;
                            } catch (H5.a e10) {
                                wVar2.b(e10);
                                return;
                            }
                        case 2:
                            ArrayList arrayList6 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj2).get(0);
                            w wVar3 = new w(arrayList6, c3, 3);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                C0331i c9 = C0700l.c(c0702n3);
                                C0329g c0329g = c9.f7980a;
                                c0329g.getClass();
                                FirebaseAuth.getInstance(Q4.i.g(c0329g.f7967c)).i(c0329g, false).continueWithTask(new C0340s(c9, 1)).addOnCompleteListener(new J5.M(wVar3, 24));
                                break;
                            } catch (H5.a e11) {
                                wVar3.b(e11);
                                return;
                            }
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            C0702n c0702n4 = (C0702n) arrayList8.get(0);
                            String str4 = (String) arrayList8.get(1);
                            w wVar4 = new w(arrayList7, c3, 4);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                C0331i c10 = C0700l.c(c0702n4);
                                c10.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                C0329g c0329g2 = c10.f7980a;
                                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(c0329g2.f7967c));
                                firebaseAuth.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                firebaseAuth.f10926e.zza(firebaseAuth.f10922a, c0329g2, str4, firebaseAuth.f10932k, (Y4.H) new C0307g(firebaseAuth, 0)).continueWithTask(new i4.e(27)).addOnCompleteListener(new J5.M(wVar4, 26));
                                break;
                            } catch (H5.a e12) {
                                wVar4.b(AbstractC1198l.v(e12));
                                return;
                            }
                        default:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj2).get(0);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                Y4.y yVar = C0700l.c(c0702n5).f7980a.f7976y;
                                if (yVar != null) {
                                    arrayList = new ArrayList();
                                    Iterator it = yVar.f8021a.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add((X4.z) it.next());
                                    }
                                    Iterator it2 = yVar.f8022b.iterator();
                                    while (it2.hasNext()) {
                                        arrayList.add((X4.C) it2.next());
                                    }
                                } else {
                                    arrayList = new ArrayList();
                                }
                                arrayList9.add(0, t2.c.t(arrayList));
                                c3.h(arrayList9);
                                break;
                            } catch (H5.a e13) {
                                c3.h(s8.k.x(e13));
                            }
                    }
                }
            });
        } else {
            b10.F(null);
        }
        J5.B b11 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.MultiFactorUserHostApi.getSession", (Object) rVar, obj, 16);
        if (interfaceC0688A != null) {
            final int i11 = 2;
            b11.F(new Z6.b(interfaceC0688A) { // from class: e7.z

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ InterfaceC0688A f11832b;

                {
                    this.f11832b = interfaceC0688A;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r7v0, types: [X4.g, Y4.H] */
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    ArrayList arrayList;
                    switch (i11) {
                        case 0:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj2;
                            C0702n c0702n = (C0702n) arrayList3.get(0);
                            K k2 = (K) arrayList3.get(1);
                            String str = (String) arrayList3.get(2);
                            w wVar = new w(arrayList2, c3, 1);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                C0700l.c(c0702n).a(new X4.y(X4.u.k(k2.f11716a, k2.f11717b)), str).addOnCompleteListener(new J5.M(wVar, 27));
                                break;
                            } catch (H5.a e9) {
                                wVar.b(e9);
                                return;
                            }
                        case 1:
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj2;
                            C0702n c0702n2 = (C0702n) arrayList5.get(0);
                            String str2 = (String) arrayList5.get(1);
                            String str3 = (String) arrayList5.get(2);
                            w wVar2 = new w(arrayList4, c3, 2);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                C0700l.c(c0702n2).a((X4.s) C0700l.f11804d.get(str2), str3).addOnCompleteListener(new J5.M(wVar2, 25));
                                break;
                            } catch (H5.a e10) {
                                wVar2.b(e10);
                                return;
                            }
                        case 2:
                            ArrayList arrayList6 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj2).get(0);
                            w wVar3 = new w(arrayList6, c3, 3);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                C0331i c9 = C0700l.c(c0702n3);
                                C0329g c0329g = c9.f7980a;
                                c0329g.getClass();
                                FirebaseAuth.getInstance(Q4.i.g(c0329g.f7967c)).i(c0329g, false).continueWithTask(new C0340s(c9, 1)).addOnCompleteListener(new J5.M(wVar3, 24));
                                break;
                            } catch (H5.a e11) {
                                wVar3.b(e11);
                                return;
                            }
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            C0702n c0702n4 = (C0702n) arrayList8.get(0);
                            String str4 = (String) arrayList8.get(1);
                            w wVar4 = new w(arrayList7, c3, 4);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                C0331i c10 = C0700l.c(c0702n4);
                                c10.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                C0329g c0329g2 = c10.f7980a;
                                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(c0329g2.f7967c));
                                firebaseAuth.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                firebaseAuth.f10926e.zza(firebaseAuth.f10922a, c0329g2, str4, firebaseAuth.f10932k, (Y4.H) new C0307g(firebaseAuth, 0)).continueWithTask(new i4.e(27)).addOnCompleteListener(new J5.M(wVar4, 26));
                                break;
                            } catch (H5.a e12) {
                                wVar4.b(AbstractC1198l.v(e12));
                                return;
                            }
                        default:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj2).get(0);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                Y4.y yVar = C0700l.c(c0702n5).f7980a.f7976y;
                                if (yVar != null) {
                                    arrayList = new ArrayList();
                                    Iterator it = yVar.f8021a.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add((X4.z) it.next());
                                    }
                                    Iterator it2 = yVar.f8022b.iterator();
                                    while (it2.hasNext()) {
                                        arrayList.add((X4.C) it2.next());
                                    }
                                } else {
                                    arrayList = new ArrayList();
                                }
                                arrayList9.add(0, t2.c.t(arrayList));
                                c3.h(arrayList9);
                                break;
                            } catch (H5.a e13) {
                                c3.h(s8.k.x(e13));
                            }
                    }
                }
            });
        } else {
            b11.F(null);
        }
        J5.B b12 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.MultiFactorUserHostApi.unenroll", (Object) rVar, obj, 16);
        if (interfaceC0688A != null) {
            final int i12 = 3;
            b12.F(new Z6.b(interfaceC0688A) { // from class: e7.z

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ InterfaceC0688A f11832b;

                {
                    this.f11832b = interfaceC0688A;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r7v0, types: [X4.g, Y4.H] */
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    ArrayList arrayList;
                    switch (i12) {
                        case 0:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj2;
                            C0702n c0702n = (C0702n) arrayList3.get(0);
                            K k2 = (K) arrayList3.get(1);
                            String str = (String) arrayList3.get(2);
                            w wVar = new w(arrayList2, c3, 1);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                C0700l.c(c0702n).a(new X4.y(X4.u.k(k2.f11716a, k2.f11717b)), str).addOnCompleteListener(new J5.M(wVar, 27));
                                break;
                            } catch (H5.a e9) {
                                wVar.b(e9);
                                return;
                            }
                        case 1:
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj2;
                            C0702n c0702n2 = (C0702n) arrayList5.get(0);
                            String str2 = (String) arrayList5.get(1);
                            String str3 = (String) arrayList5.get(2);
                            w wVar2 = new w(arrayList4, c3, 2);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                C0700l.c(c0702n2).a((X4.s) C0700l.f11804d.get(str2), str3).addOnCompleteListener(new J5.M(wVar2, 25));
                                break;
                            } catch (H5.a e10) {
                                wVar2.b(e10);
                                return;
                            }
                        case 2:
                            ArrayList arrayList6 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj2).get(0);
                            w wVar3 = new w(arrayList6, c3, 3);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                C0331i c9 = C0700l.c(c0702n3);
                                C0329g c0329g = c9.f7980a;
                                c0329g.getClass();
                                FirebaseAuth.getInstance(Q4.i.g(c0329g.f7967c)).i(c0329g, false).continueWithTask(new C0340s(c9, 1)).addOnCompleteListener(new J5.M(wVar3, 24));
                                break;
                            } catch (H5.a e11) {
                                wVar3.b(e11);
                                return;
                            }
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            C0702n c0702n4 = (C0702n) arrayList8.get(0);
                            String str4 = (String) arrayList8.get(1);
                            w wVar4 = new w(arrayList7, c3, 4);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                C0331i c10 = C0700l.c(c0702n4);
                                c10.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                C0329g c0329g2 = c10.f7980a;
                                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(c0329g2.f7967c));
                                firebaseAuth.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                firebaseAuth.f10926e.zza(firebaseAuth.f10922a, c0329g2, str4, firebaseAuth.f10932k, (Y4.H) new C0307g(firebaseAuth, 0)).continueWithTask(new i4.e(27)).addOnCompleteListener(new J5.M(wVar4, 26));
                                break;
                            } catch (H5.a e12) {
                                wVar4.b(AbstractC1198l.v(e12));
                                return;
                            }
                        default:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj2).get(0);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                Y4.y yVar = C0700l.c(c0702n5).f7980a.f7976y;
                                if (yVar != null) {
                                    arrayList = new ArrayList();
                                    Iterator it = yVar.f8021a.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add((X4.z) it.next());
                                    }
                                    Iterator it2 = yVar.f8022b.iterator();
                                    while (it2.hasNext()) {
                                        arrayList.add((X4.C) it2.next());
                                    }
                                } else {
                                    arrayList = new ArrayList();
                                }
                                arrayList9.add(0, t2.c.t(arrayList));
                                c3.h(arrayList9);
                                break;
                            } catch (H5.a e13) {
                                c3.h(s8.k.x(e13));
                            }
                    }
                }
            });
        } else {
            b12.F(null);
        }
        J5.B b13 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.MultiFactorUserHostApi.getEnrolledFactors", (Object) rVar, obj, 16);
        if (interfaceC0688A == null) {
            b13.F(null);
        } else {
            final int i13 = 4;
            b13.F(new Z6.b(interfaceC0688A) { // from class: e7.z

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ InterfaceC0688A f11832b;

                {
                    this.f11832b = interfaceC0688A;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r7v0, types: [X4.g, Y4.H] */
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    ArrayList arrayList;
                    switch (i13) {
                        case 0:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj2;
                            C0702n c0702n = (C0702n) arrayList3.get(0);
                            K k2 = (K) arrayList3.get(1);
                            String str = (String) arrayList3.get(2);
                            w wVar = new w(arrayList2, c3, 1);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                C0700l.c(c0702n).a(new X4.y(X4.u.k(k2.f11716a, k2.f11717b)), str).addOnCompleteListener(new J5.M(wVar, 27));
                                break;
                            } catch (H5.a e9) {
                                wVar.b(e9);
                                return;
                            }
                        case 1:
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj2;
                            C0702n c0702n2 = (C0702n) arrayList5.get(0);
                            String str2 = (String) arrayList5.get(1);
                            String str3 = (String) arrayList5.get(2);
                            w wVar2 = new w(arrayList4, c3, 2);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                C0700l.c(c0702n2).a((X4.s) C0700l.f11804d.get(str2), str3).addOnCompleteListener(new J5.M(wVar2, 25));
                                break;
                            } catch (H5.a e10) {
                                wVar2.b(e10);
                                return;
                            }
                        case 2:
                            ArrayList arrayList6 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj2).get(0);
                            w wVar3 = new w(arrayList6, c3, 3);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                C0331i c9 = C0700l.c(c0702n3);
                                C0329g c0329g = c9.f7980a;
                                c0329g.getClass();
                                FirebaseAuth.getInstance(Q4.i.g(c0329g.f7967c)).i(c0329g, false).continueWithTask(new C0340s(c9, 1)).addOnCompleteListener(new J5.M(wVar3, 24));
                                break;
                            } catch (H5.a e11) {
                                wVar3.b(e11);
                                return;
                            }
                        case 3:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            C0702n c0702n4 = (C0702n) arrayList8.get(0);
                            String str4 = (String) arrayList8.get(1);
                            w wVar4 = new w(arrayList7, c3, 4);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                C0331i c10 = C0700l.c(c0702n4);
                                c10.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                C0329g c0329g2 = c10.f7980a;
                                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(c0329g2.f7967c));
                                firebaseAuth.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                firebaseAuth.f10926e.zza(firebaseAuth.f10922a, c0329g2, str4, firebaseAuth.f10932k, (Y4.H) new C0307g(firebaseAuth, 0)).continueWithTask(new i4.e(27)).addOnCompleteListener(new J5.M(wVar4, 26));
                                break;
                            } catch (H5.a e12) {
                                wVar4.b(AbstractC1198l.v(e12));
                                return;
                            }
                        default:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj2).get(0);
                            ((C0700l) this.f11832b).getClass();
                            try {
                                Y4.y yVar = C0700l.c(c0702n5).f7980a.f7976y;
                                if (yVar != null) {
                                    arrayList = new ArrayList();
                                    Iterator it = yVar.f8021a.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add((X4.z) it.next());
                                    }
                                    Iterator it2 = yVar.f8022b.iterator();
                                    while (it2.hasNext()) {
                                        arrayList.add((X4.C) it2.next());
                                    }
                                } else {
                                    arrayList = new ArrayList();
                                }
                                arrayList9.add(0, t2.c.t(arrayList));
                                c3.h(arrayList9);
                                break;
                            } catch (H5.a e13) {
                                c3.h(s8.k.x(e13));
                            }
                    }
                }
            });
        }
    }
}
