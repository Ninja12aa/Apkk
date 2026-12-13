package e7;

import Y4.C0333k;
import com.google.firebase.auth.FirebaseAuth;
import java.util.ArrayList;
import java.util.UUID;

/* loaded from: classes.dex */
public interface x {
    static void a(Z6.f fVar, final x xVar) {
        r rVar = r.f11817h;
        Object obj = null;
        J5.B b9 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.MultiFactorTotpHostApi.generateSecret", (Object) rVar, obj, 16);
        if (xVar != null) {
            final int i9 = 0;
            b9.F(new Z6.b(xVar) { // from class: e7.v

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ x f11825b;

                {
                    this.f11825b = xVar;
                }

                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    switch (i9) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            String str = (String) ((ArrayList) obj2).get(0);
                            w wVar = new w(arrayList, c3, 0);
                            ((C0701m) this.f11825b).getClass();
                            C0333k c0333k = (C0333k) C0700l.f11802b.get(str);
                            com.google.android.gms.common.internal.D.g(c0333k);
                            FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(c0333k.f7991e.f7967c));
                            firebaseAuth.getClass();
                            firebaseAuth.f10926e.zza(c0333k, firebaseAuth.f10932k).continueWithTask(new L5.c(firebaseAuth)).addOnCompleteListener(new J5.M(wVar, 28));
                            break;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj2;
                            String str2 = (String) arrayList3.get(0);
                            String str3 = (String) arrayList3.get(1);
                            ((C0701m) this.f11825b).getClass();
                            Y4.E e9 = (Y4.E) C0701m.f11805a.get(str2);
                            com.google.android.gms.common.internal.D.g(str3);
                            com.google.android.gms.common.internal.D.g(e9);
                            X4.B b10 = new X4.B(str3, e9, null);
                            String uuid = UUID.randomUUID().toString();
                            C0700l.f11804d.put(uuid, b10);
                            arrayList2.add(0, uuid);
                            c3.h(arrayList2);
                            break;
                        default:
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj2;
                            String str4 = (String) arrayList5.get(0);
                            String str5 = (String) arrayList5.get(1);
                            ((C0701m) this.f11825b).getClass();
                            com.google.android.gms.common.internal.D.g(str5);
                            com.google.android.gms.common.internal.D.g(str4);
                            X4.B b11 = new X4.B(str5, null, str4);
                            String uuid2 = UUID.randomUUID().toString();
                            C0700l.f11804d.put(uuid2, b11);
                            arrayList4.add(0, uuid2);
                            c3.h(arrayList4);
                            break;
                    }
                }
            });
        } else {
            b9.F(null);
        }
        J5.B b10 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.MultiFactorTotpHostApi.getAssertionForEnrollment", (Object) rVar, obj, 16);
        if (xVar != null) {
            final int i10 = 1;
            b10.F(new Z6.b(xVar) { // from class: e7.v

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ x f11825b;

                {
                    this.f11825b = xVar;
                }

                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    switch (i10) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            String str = (String) ((ArrayList) obj2).get(0);
                            w wVar = new w(arrayList, c3, 0);
                            ((C0701m) this.f11825b).getClass();
                            C0333k c0333k = (C0333k) C0700l.f11802b.get(str);
                            com.google.android.gms.common.internal.D.g(c0333k);
                            FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(c0333k.f7991e.f7967c));
                            firebaseAuth.getClass();
                            firebaseAuth.f10926e.zza(c0333k, firebaseAuth.f10932k).continueWithTask(new L5.c(firebaseAuth)).addOnCompleteListener(new J5.M(wVar, 28));
                            break;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj2;
                            String str2 = (String) arrayList3.get(0);
                            String str3 = (String) arrayList3.get(1);
                            ((C0701m) this.f11825b).getClass();
                            Y4.E e9 = (Y4.E) C0701m.f11805a.get(str2);
                            com.google.android.gms.common.internal.D.g(str3);
                            com.google.android.gms.common.internal.D.g(e9);
                            X4.B b102 = new X4.B(str3, e9, null);
                            String uuid = UUID.randomUUID().toString();
                            C0700l.f11804d.put(uuid, b102);
                            arrayList2.add(0, uuid);
                            c3.h(arrayList2);
                            break;
                        default:
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj2;
                            String str4 = (String) arrayList5.get(0);
                            String str5 = (String) arrayList5.get(1);
                            ((C0701m) this.f11825b).getClass();
                            com.google.android.gms.common.internal.D.g(str5);
                            com.google.android.gms.common.internal.D.g(str4);
                            X4.B b11 = new X4.B(str5, null, str4);
                            String uuid2 = UUID.randomUUID().toString();
                            C0700l.f11804d.put(uuid2, b11);
                            arrayList4.add(0, uuid2);
                            c3.h(arrayList4);
                            break;
                    }
                }
            });
        } else {
            b10.F(null);
        }
        J5.B b11 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.MultiFactorTotpHostApi.getAssertionForSignIn", (Object) rVar, obj, 16);
        if (xVar == null) {
            b11.F(null);
        } else {
            final int i11 = 2;
            b11.F(new Z6.b(xVar) { // from class: e7.v

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ x f11825b;

                {
                    this.f11825b = xVar;
                }

                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    switch (i11) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            String str = (String) ((ArrayList) obj2).get(0);
                            w wVar = new w(arrayList, c3, 0);
                            ((C0701m) this.f11825b).getClass();
                            C0333k c0333k = (C0333k) C0700l.f11802b.get(str);
                            com.google.android.gms.common.internal.D.g(c0333k);
                            FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(c0333k.f7991e.f7967c));
                            firebaseAuth.getClass();
                            firebaseAuth.f10926e.zza(c0333k, firebaseAuth.f10932k).continueWithTask(new L5.c(firebaseAuth)).addOnCompleteListener(new J5.M(wVar, 28));
                            break;
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj2;
                            String str2 = (String) arrayList3.get(0);
                            String str3 = (String) arrayList3.get(1);
                            ((C0701m) this.f11825b).getClass();
                            Y4.E e9 = (Y4.E) C0701m.f11805a.get(str2);
                            com.google.android.gms.common.internal.D.g(str3);
                            com.google.android.gms.common.internal.D.g(e9);
                            X4.B b102 = new X4.B(str3, e9, null);
                            String uuid = UUID.randomUUID().toString();
                            C0700l.f11804d.put(uuid, b102);
                            arrayList2.add(0, uuid);
                            c3.h(arrayList2);
                            break;
                        default:
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = (ArrayList) obj2;
                            String str4 = (String) arrayList5.get(0);
                            String str5 = (String) arrayList5.get(1);
                            ((C0701m) this.f11825b).getClass();
                            com.google.android.gms.common.internal.D.g(str5);
                            com.google.android.gms.common.internal.D.g(str4);
                            X4.B b112 = new X4.B(str5, null, str4);
                            String uuid2 = UUID.randomUUID().toString();
                            C0700l.f11804d.put(uuid2, b112);
                            arrayList4.add(0, uuid2);
                            c3.h(arrayList4);
                            break;
                    }
                }
            });
        }
    }
}
