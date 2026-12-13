package e7;

import S0.f0;
import X4.AbstractC0304d;
import X4.AbstractC0315o;
import X4.C0302b;
import X4.C0308h;
import Y4.C0327e;
import Y4.C0329g;
import Y4.C0332j;
import Y4.C0333k;
import Y4.C0334l;
import Y4.W;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.internal.p002firebaseauthapi.zzaei;
import com.google.android.gms.internal.p002firebaseauthapi.zzaev;
import com.google.android.gms.internal.p002firebaseauthapi.zzagd;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.internal.GenericIdpActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import l0.AbstractActivityC0918A;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.XMLReaderUtils;
import r2.AbstractC1198l;

/* renamed from: e7.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC0705q {
    static void a(Z6.f fVar, final C0692d c0692d) {
        r rVar = r.f11814e;
        J5.B b9 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.registerIdTokenListener", (Object) rVar, (Object) null, 16);
        if (c0692d != null) {
            final int i9 = 0;
            b9.F(new Z6.b() { // from class: e7.o
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    Task<W> zza;
                    Task task;
                    Map map;
                    String str;
                    switch (i9) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d2 = c0692d;
                            c0692d2.getClass();
                            try {
                                FirebaseAuth b10 = C0692d.b(c0702n);
                                com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b10, 2);
                                StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_auth/id-token/");
                                Q4.i iVar = b10.f10922a;
                                iVar.b();
                                sb.append(iVar.f5449b);
                                String sb2 = sb.toString();
                                Z6.j jVar = new Z6.j(c0692d2.f11776a, sb2);
                                jVar.a(aVar);
                                c0692d2.f11779d.put(jVar, aVar);
                                arrayList.add(0, sb2);
                                c3.h(arrayList);
                                return;
                            } catch (Exception e9) {
                                c3.h(s8.k.x(e9));
                                return;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            C0702n c0702n2 = (C0702n) arrayList3.get(0);
                            String str2 = (String) arrayList3.get(1);
                            C0704p c0704p = new C0704p(arrayList2, c3, 7);
                            c0692d.getClass();
                            FirebaseAuth b11 = C0692d.b(c0702n2);
                            b11.getClass();
                            com.google.android.gms.common.internal.D.d(str2);
                            b11.f10926e.zzd(b11.f10922a, str2, b11.f10932k).addOnCompleteListener(new J5.M(c0704p, 6));
                            return;
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d3 = c0692d;
                            c0692d3.getClass();
                            try {
                                FirebaseAuth b12 = C0692d.b(c0702n3);
                                com.dexterous.flutterlocalnotifications.a aVar2 = new com.dexterous.flutterlocalnotifications.a(b12, 1);
                                StringBuilder sb3 = new StringBuilder("plugins.flutter.io/firebase_auth/auth-state/");
                                Q4.i iVar2 = b12.f10922a;
                                iVar2.b();
                                sb3.append(iVar2.f5449b);
                                String sb4 = sb3.toString();
                                Z6.j jVar2 = new Z6.j(c0692d3.f11776a, sb4);
                                jVar2.a(aVar2);
                                c0692d3.f11779d.put(jVar2, aVar2);
                                arrayList4.add(0, sb4);
                                c3.h(arrayList4);
                                return;
                            } catch (Exception e10) {
                                c3.h(s8.k.x(e10));
                                return;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            S s5 = (S) arrayList6.get(1);
                            C0692d c0692d4 = c0692d;
                            c0692d4.getClass();
                            try {
                                String str3 = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID().toString();
                                Z6.j jVar3 = new Z6.j(c0692d4.f11776a, str3);
                                String str4 = s5.f11751f;
                                X4.z zVar = null;
                                C0333k c0333k = str4 != null ? (C0333k) C0700l.f11802b.get(str4) : null;
                                String str5 = s5.f11750e;
                                if (str5 != null) {
                                    Iterator it = C0700l.f11803c.keySet().iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = ((C0332j) C0700l.f11803c.get((String) it.next())).h().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                X4.t tVar = (X4.t) it2.next();
                                                if (tVar.a().equals(str5) && (tVar instanceof X4.z)) {
                                                    zVar = (X4.z) tVar;
                                                }
                                            }
                                        }
                                    }
                                }
                                V v9 = new V(c0692d4.f11778c, c0702n4, s5, c0333k, zVar, new f0(20));
                                jVar3.a(v9);
                                c0692d4.f11779d.put(jVar3, v9);
                                arrayList5.add(0, str3);
                                c3.h(arrayList5);
                                return;
                            } catch (Exception e11) {
                                c3.h(s8.k.x(e11));
                                return;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            c0692d.getClass();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p2 = new C0704p(arrayList9, c3, 8);
                            c0692d.getClass();
                            C0692d.b(c0702n5).c().addOnCompleteListener(new J5.M(c0704p2, 15));
                            return;
                        case 6:
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            C0702n c0702n6 = (C0702n) arrayList11.get(0);
                            boolean z8 = true;
                            String str6 = (String) arrayList11.get(1);
                            Number number = (Number) arrayList11.get(2);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0692d.getClass();
                            try {
                                FirebaseAuth b13 = C0692d.b(c0702n6);
                                int intValue = valueOf.intValue();
                                b13.getClass();
                                com.google.android.gms.common.internal.D.d(str6);
                                if (intValue < 0 || intValue > 65535) {
                                    z8 = false;
                                }
                                com.google.android.gms.common.internal.D.a("Port number must be in the range 0-65535", z8);
                                zzagd.zza(b13.f10922a, str6, intValue);
                                arrayList10.add(0, null);
                                c3.h(arrayList10);
                                return;
                            } catch (Exception e12) {
                                c3.h(s8.k.x(e12));
                                return;
                            }
                        case 7:
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            C0702n c0702n7 = (C0702n) arrayList13.get(0);
                            String str7 = (String) arrayList13.get(1);
                            C0704p c0704p3 = new C0704p(arrayList12, c3, 9);
                            c0692d.getClass();
                            FirebaseAuth b14 = C0692d.b(c0702n7);
                            b14.getClass();
                            com.google.android.gms.common.internal.D.d(str7);
                            b14.f10926e.zza(b14.f10922a, str7, b14.f10932k).addOnCompleteListener(new J5.M(c0704p3, 5));
                            return;
                        case 8:
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            C0702n c0702n8 = (C0702n) arrayList15.get(0);
                            String str8 = (String) arrayList15.get(1);
                            C0704p c0704p4 = new C0704p(arrayList14, c3, 10);
                            c0692d.getClass();
                            FirebaseAuth b15 = C0692d.b(c0702n8);
                            b15.getClass();
                            com.google.android.gms.common.internal.D.d(str8);
                            b15.f10926e.zzb(b15.f10922a, str8, b15.f10932k).addOnCompleteListener(new J5.M(c0704p4, 8));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            C0702n c0702n9 = (C0702n) arrayList17.get(0);
                            String str9 = (String) arrayList17.get(1);
                            String str10 = (String) arrayList17.get(2);
                            C0704p c0704p5 = new C0704p(arrayList16, c3, 11);
                            c0692d.getClass();
                            FirebaseAuth b16 = C0692d.b(c0702n9);
                            b16.getClass();
                            com.google.android.gms.common.internal.D.d(str9);
                            com.google.android.gms.common.internal.D.d(str10);
                            b16.f10926e.zza(b16.f10922a, str9, str10, b16.f10932k).addOnCompleteListener(new J5.M(c0704p5, 11));
                            return;
                        case 10:
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = (ArrayList) obj;
                            C0702n c0702n10 = (C0702n) arrayList19.get(0);
                            String str11 = (String) arrayList19.get(1);
                            String str12 = (String) arrayList19.get(2);
                            C0704p c0704p6 = new C0704p(arrayList18, c3, 12);
                            c0692d.getClass();
                            FirebaseAuth b17 = C0692d.b(c0702n10);
                            b17.getClass();
                            com.google.android.gms.common.internal.D.d(str11);
                            com.google.android.gms.common.internal.D.d(str12);
                            new X4.N(b17, str11, str12, 1).z(b17, b17.f10932k, b17.f10934o).addOnCompleteListener(new J5.M(c0704p6, 16));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList20 = new ArrayList();
                            ArrayList arrayList21 = (ArrayList) obj;
                            C0702n c0702n11 = (C0702n) arrayList21.get(0);
                            String str13 = (String) arrayList21.get(1);
                            String str14 = (String) arrayList21.get(2);
                            C0704p c0704p7 = new C0704p(arrayList20, c3, 1);
                            c0692d.getClass();
                            FirebaseAuth b18 = C0692d.b(c0702n11);
                            b18.getClass();
                            com.google.android.gms.common.internal.D.d(str13);
                            com.google.android.gms.common.internal.D.d(str14);
                            String str15 = b18.f10932k;
                            new X4.H(b18, str13, false, null, str14, str15).z(b18, str15, b18.f10933n).addOnCompleteListener(new J5.M(c0704p7, 4));
                            return;
                        case 12:
                            ArrayList arrayList22 = new ArrayList();
                            C0702n c0702n12 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p8 = new C0704p(arrayList22, c3, 13);
                            c0692d.getClass();
                            FirebaseAuth b19 = C0692d.b(c0702n12);
                            AbstractC0315o abstractC0315o = b19.f10927f;
                            if (abstractC0315o == null || !abstractC0315o.i()) {
                                zza = b19.f10926e.zza(b19.f10922a, new C0308h(b19), b19.f10932k);
                            } else {
                                C0329g c0329g = (C0329g) b19.f10927f;
                                c0329g.f7974w = false;
                                zza = Tasks.forResult(new W(c0329g));
                            }
                            zza.addOnCompleteListener(new J5.M(c0704p8, 13));
                            return;
                        case 13:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map2 = (Map) arrayList24.get(1);
                            C0704p c0704p9 = new C0704p(arrayList23, c3, 14);
                            c0692d.getClass();
                            FirebaseAuth b20 = C0692d.b(c0702n13);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (n2 == null) {
                                throw AbstractC1198l.k();
                            }
                            b20.g(n2).addOnCompleteListener(new J5.M(c0704p9, 9));
                            return;
                        case 14:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            String str16 = (String) arrayList26.get(1);
                            C0704p c0704p10 = new C0704p(arrayList25, c3, 0);
                            c0692d.getClass();
                            FirebaseAuth b21 = C0692d.b(c0702n14);
                            b21.getClass();
                            com.google.android.gms.common.internal.D.d(str16);
                            b21.f10926e.zza(b21.f10922a, str16, b21.f10932k, new C0308h(b21)).addOnCompleteListener(new J5.M(c0704p10, 7));
                            return;
                        case 15:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj;
                            C0702n c0702n15 = (C0702n) arrayList28.get(0);
                            String str17 = (String) arrayList28.get(1);
                            String str18 = (String) arrayList28.get(2);
                            C0704p c0704p11 = new C0704p(arrayList27, c3, 2);
                            c0692d.getClass();
                            FirebaseAuth b22 = C0692d.b(c0702n15);
                            b22.getClass();
                            b22.g(D3.c.H(str17, str18)).addOnCompleteListener(new J5.M(c0704p11, 3));
                            return;
                        case 16:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj;
                            C0702n c0702n16 = (C0702n) arrayList30.get(0);
                            L l = (L) arrayList30.get(1);
                            C0704p c0704p12 = new C0704p(arrayList29, c3, 3);
                            C0692d c0692d5 = c0692d;
                            c0692d5.getClass();
                            FirebaseAuth b23 = C0692d.b(c0702n16);
                            R2.C y8 = E2.e.y(l.f11718a, b23);
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0692d5.f11778c;
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (b23.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, b23, null)) {
                                Y4.z.b(abstractActivityC0918A.getApplicationContext(), b23);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 10));
                            return;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList31 = new ArrayList();
                            C0702n c0702n17 = (C0702n) ((ArrayList) obj).get(0);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b24 = C0692d.b(c0702n17);
                                if (b24.f10927f != null && (map = (Map) C0700l.f11801a.get(c0702n17.f11806a)) != null) {
                                    map.remove(((C0329g) b24.f10927f).f7966b.f7952a);
                                }
                                b24.q();
                                Y4.D d4 = b24.f10943x;
                                if (d4 != null) {
                                    C0334l c0334l = d4.f7898b;
                                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                                }
                                arrayList31.add(0, null);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(s8.k.x(e13));
                                return;
                            }
                        case 18:
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = (ArrayList) obj;
                            C0702n c0702n18 = (C0702n) arrayList33.get(0);
                            String str19 = (String) arrayList33.get(1);
                            C0704p c0704p13 = new C0704p(arrayList32, c3, 4);
                            c0692d.getClass();
                            FirebaseAuth b25 = C0692d.b(c0702n18);
                            b25.getClass();
                            com.google.android.gms.common.internal.D.d(str19);
                            b25.f10926e.zzc(b25.f10922a, str19, b25.f10932k).addOnCompleteListener(new J5.M(c0704p13, 14));
                            return;
                        case 19:
                            ArrayList arrayList34 = new ArrayList();
                            ArrayList arrayList35 = (ArrayList) obj;
                            C0702n c0702n19 = (C0702n) arrayList35.get(0);
                            String str20 = (String) arrayList35.get(1);
                            D d7 = (D) arrayList35.get(2);
                            final C0704p c0704p14 = new C0704p(arrayList34, c3, 5);
                            c0692d.getClass();
                            FirebaseAuth b26 = C0692d.b(c0702n19);
                            if (d7 != null) {
                                final int i10 = 1;
                                b26.d(str20, t2.c.l(d7)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i10) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            } else {
                                b26.getClass();
                                com.google.android.gms.common.internal.D.d(str20);
                                final int i11 = 0;
                                b26.d(str20, null).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i11) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ArrayList arrayList36 = new ArrayList();
                            ArrayList arrayList37 = (ArrayList) obj;
                            C0702n c0702n20 = (C0702n) arrayList37.get(0);
                            String str21 = (String) arrayList37.get(1);
                            D d9 = (D) arrayList37.get(2);
                            C0704p c0704p15 = new C0704p(arrayList36, c3, 6);
                            c0692d.getClass();
                            FirebaseAuth b27 = C0692d.b(c0702n20);
                            C0302b l8 = t2.c.l(d9);
                            b27.getClass();
                            com.google.android.gms.common.internal.D.d(str21);
                            if (!l8.f7540t) {
                                throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
                            }
                            String str22 = b27.f10930i;
                            if (str22 != null) {
                                l8.f7541u = str22;
                            }
                            new X4.P(b27, str21, l8, 1).z(b27, b27.f10932k, b27.m).addOnCompleteListener(new J5.M(c0704p15, 12));
                            return;
                        case 21:
                            C0692d c0692d6 = c0692d;
                            ArrayList arrayList38 = new ArrayList();
                            ArrayList arrayList39 = (ArrayList) obj;
                            C0702n c0702n21 = (C0702n) arrayList39.get(0);
                            String str23 = (String) arrayList39.get(1);
                            c0692d6.getClass();
                            try {
                                FirebaseAuth b28 = C0692d.b(c0702n21);
                                if (str23 == null) {
                                    synchronized (b28.f10929h) {
                                        b28.f10930i = zzaev.zza();
                                    }
                                    arrayList38.add(0, b28.a());
                                    c3.h(arrayList38);
                                    return;
                                }
                                b28.getClass();
                                com.google.android.gms.common.internal.D.d(str23);
                                synchronized (b28.f10929h) {
                                    b28.f10930i = str23;
                                }
                                arrayList38.add(0, b28.a());
                                c3.h(arrayList38);
                                return;
                            } catch (Exception e14) {
                                c3.h(s8.k.x(e14));
                                return;
                            }
                        default:
                            ArrayList arrayList40 = new ArrayList();
                            ArrayList arrayList41 = (ArrayList) obj;
                            C0702n c0702n22 = (C0702n) arrayList41.get(0);
                            G g2 = (G) arrayList41.get(1);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b29 = C0692d.b(c0702n22);
                                b29.f10928g.f7961a = g2.f11698a.booleanValue();
                                Boolean bool = g2.f11702e;
                                C0327e c0327e = b29.f10928g;
                                if (bool != null) {
                                    c0327e.f7962b = bool.booleanValue();
                                }
                                String str24 = g2.f11700c;
                                if (str24 != null && (str = g2.f11701d) != null) {
                                    c0327e.f7963c = str24;
                                    c0327e.f7964d = str;
                                }
                                arrayList40.add(0, null);
                                c3.h(arrayList40);
                                return;
                            } catch (Exception e15) {
                                c3.h(s8.k.x(e15));
                                return;
                            }
                    }
                }
            });
        } else {
            b9.F(null);
        }
        J5.B b10 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.registerAuthStateListener", (Object) rVar, (Object) null, 16);
        if (c0692d != null) {
            final int i10 = 2;
            b10.F(new Z6.b() { // from class: e7.o
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    Task<W> zza;
                    Task task;
                    Map map;
                    String str;
                    switch (i10) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d2 = c0692d;
                            c0692d2.getClass();
                            try {
                                FirebaseAuth b102 = C0692d.b(c0702n);
                                com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b102, 2);
                                StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_auth/id-token/");
                                Q4.i iVar = b102.f10922a;
                                iVar.b();
                                sb.append(iVar.f5449b);
                                String sb2 = sb.toString();
                                Z6.j jVar = new Z6.j(c0692d2.f11776a, sb2);
                                jVar.a(aVar);
                                c0692d2.f11779d.put(jVar, aVar);
                                arrayList.add(0, sb2);
                                c3.h(arrayList);
                                return;
                            } catch (Exception e9) {
                                c3.h(s8.k.x(e9));
                                return;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            C0702n c0702n2 = (C0702n) arrayList3.get(0);
                            String str2 = (String) arrayList3.get(1);
                            C0704p c0704p = new C0704p(arrayList2, c3, 7);
                            c0692d.getClass();
                            FirebaseAuth b11 = C0692d.b(c0702n2);
                            b11.getClass();
                            com.google.android.gms.common.internal.D.d(str2);
                            b11.f10926e.zzd(b11.f10922a, str2, b11.f10932k).addOnCompleteListener(new J5.M(c0704p, 6));
                            return;
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d3 = c0692d;
                            c0692d3.getClass();
                            try {
                                FirebaseAuth b12 = C0692d.b(c0702n3);
                                com.dexterous.flutterlocalnotifications.a aVar2 = new com.dexterous.flutterlocalnotifications.a(b12, 1);
                                StringBuilder sb3 = new StringBuilder("plugins.flutter.io/firebase_auth/auth-state/");
                                Q4.i iVar2 = b12.f10922a;
                                iVar2.b();
                                sb3.append(iVar2.f5449b);
                                String sb4 = sb3.toString();
                                Z6.j jVar2 = new Z6.j(c0692d3.f11776a, sb4);
                                jVar2.a(aVar2);
                                c0692d3.f11779d.put(jVar2, aVar2);
                                arrayList4.add(0, sb4);
                                c3.h(arrayList4);
                                return;
                            } catch (Exception e10) {
                                c3.h(s8.k.x(e10));
                                return;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            S s5 = (S) arrayList6.get(1);
                            C0692d c0692d4 = c0692d;
                            c0692d4.getClass();
                            try {
                                String str3 = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID().toString();
                                Z6.j jVar3 = new Z6.j(c0692d4.f11776a, str3);
                                String str4 = s5.f11751f;
                                X4.z zVar = null;
                                C0333k c0333k = str4 != null ? (C0333k) C0700l.f11802b.get(str4) : null;
                                String str5 = s5.f11750e;
                                if (str5 != null) {
                                    Iterator it = C0700l.f11803c.keySet().iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = ((C0332j) C0700l.f11803c.get((String) it.next())).h().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                X4.t tVar = (X4.t) it2.next();
                                                if (tVar.a().equals(str5) && (tVar instanceof X4.z)) {
                                                    zVar = (X4.z) tVar;
                                                }
                                            }
                                        }
                                    }
                                }
                                V v9 = new V(c0692d4.f11778c, c0702n4, s5, c0333k, zVar, new f0(20));
                                jVar3.a(v9);
                                c0692d4.f11779d.put(jVar3, v9);
                                arrayList5.add(0, str3);
                                c3.h(arrayList5);
                                return;
                            } catch (Exception e11) {
                                c3.h(s8.k.x(e11));
                                return;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            c0692d.getClass();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p2 = new C0704p(arrayList9, c3, 8);
                            c0692d.getClass();
                            C0692d.b(c0702n5).c().addOnCompleteListener(new J5.M(c0704p2, 15));
                            return;
                        case 6:
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            C0702n c0702n6 = (C0702n) arrayList11.get(0);
                            boolean z8 = true;
                            String str6 = (String) arrayList11.get(1);
                            Number number = (Number) arrayList11.get(2);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0692d.getClass();
                            try {
                                FirebaseAuth b13 = C0692d.b(c0702n6);
                                int intValue = valueOf.intValue();
                                b13.getClass();
                                com.google.android.gms.common.internal.D.d(str6);
                                if (intValue < 0 || intValue > 65535) {
                                    z8 = false;
                                }
                                com.google.android.gms.common.internal.D.a("Port number must be in the range 0-65535", z8);
                                zzagd.zza(b13.f10922a, str6, intValue);
                                arrayList10.add(0, null);
                                c3.h(arrayList10);
                                return;
                            } catch (Exception e12) {
                                c3.h(s8.k.x(e12));
                                return;
                            }
                        case 7:
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            C0702n c0702n7 = (C0702n) arrayList13.get(0);
                            String str7 = (String) arrayList13.get(1);
                            C0704p c0704p3 = new C0704p(arrayList12, c3, 9);
                            c0692d.getClass();
                            FirebaseAuth b14 = C0692d.b(c0702n7);
                            b14.getClass();
                            com.google.android.gms.common.internal.D.d(str7);
                            b14.f10926e.zza(b14.f10922a, str7, b14.f10932k).addOnCompleteListener(new J5.M(c0704p3, 5));
                            return;
                        case 8:
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            C0702n c0702n8 = (C0702n) arrayList15.get(0);
                            String str8 = (String) arrayList15.get(1);
                            C0704p c0704p4 = new C0704p(arrayList14, c3, 10);
                            c0692d.getClass();
                            FirebaseAuth b15 = C0692d.b(c0702n8);
                            b15.getClass();
                            com.google.android.gms.common.internal.D.d(str8);
                            b15.f10926e.zzb(b15.f10922a, str8, b15.f10932k).addOnCompleteListener(new J5.M(c0704p4, 8));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            C0702n c0702n9 = (C0702n) arrayList17.get(0);
                            String str9 = (String) arrayList17.get(1);
                            String str10 = (String) arrayList17.get(2);
                            C0704p c0704p5 = new C0704p(arrayList16, c3, 11);
                            c0692d.getClass();
                            FirebaseAuth b16 = C0692d.b(c0702n9);
                            b16.getClass();
                            com.google.android.gms.common.internal.D.d(str9);
                            com.google.android.gms.common.internal.D.d(str10);
                            b16.f10926e.zza(b16.f10922a, str9, str10, b16.f10932k).addOnCompleteListener(new J5.M(c0704p5, 11));
                            return;
                        case 10:
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = (ArrayList) obj;
                            C0702n c0702n10 = (C0702n) arrayList19.get(0);
                            String str11 = (String) arrayList19.get(1);
                            String str12 = (String) arrayList19.get(2);
                            C0704p c0704p6 = new C0704p(arrayList18, c3, 12);
                            c0692d.getClass();
                            FirebaseAuth b17 = C0692d.b(c0702n10);
                            b17.getClass();
                            com.google.android.gms.common.internal.D.d(str11);
                            com.google.android.gms.common.internal.D.d(str12);
                            new X4.N(b17, str11, str12, 1).z(b17, b17.f10932k, b17.f10934o).addOnCompleteListener(new J5.M(c0704p6, 16));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList20 = new ArrayList();
                            ArrayList arrayList21 = (ArrayList) obj;
                            C0702n c0702n11 = (C0702n) arrayList21.get(0);
                            String str13 = (String) arrayList21.get(1);
                            String str14 = (String) arrayList21.get(2);
                            C0704p c0704p7 = new C0704p(arrayList20, c3, 1);
                            c0692d.getClass();
                            FirebaseAuth b18 = C0692d.b(c0702n11);
                            b18.getClass();
                            com.google.android.gms.common.internal.D.d(str13);
                            com.google.android.gms.common.internal.D.d(str14);
                            String str15 = b18.f10932k;
                            new X4.H(b18, str13, false, null, str14, str15).z(b18, str15, b18.f10933n).addOnCompleteListener(new J5.M(c0704p7, 4));
                            return;
                        case 12:
                            ArrayList arrayList22 = new ArrayList();
                            C0702n c0702n12 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p8 = new C0704p(arrayList22, c3, 13);
                            c0692d.getClass();
                            FirebaseAuth b19 = C0692d.b(c0702n12);
                            AbstractC0315o abstractC0315o = b19.f10927f;
                            if (abstractC0315o == null || !abstractC0315o.i()) {
                                zza = b19.f10926e.zza(b19.f10922a, new C0308h(b19), b19.f10932k);
                            } else {
                                C0329g c0329g = (C0329g) b19.f10927f;
                                c0329g.f7974w = false;
                                zza = Tasks.forResult(new W(c0329g));
                            }
                            zza.addOnCompleteListener(new J5.M(c0704p8, 13));
                            return;
                        case 13:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map2 = (Map) arrayList24.get(1);
                            C0704p c0704p9 = new C0704p(arrayList23, c3, 14);
                            c0692d.getClass();
                            FirebaseAuth b20 = C0692d.b(c0702n13);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (n2 == null) {
                                throw AbstractC1198l.k();
                            }
                            b20.g(n2).addOnCompleteListener(new J5.M(c0704p9, 9));
                            return;
                        case 14:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            String str16 = (String) arrayList26.get(1);
                            C0704p c0704p10 = new C0704p(arrayList25, c3, 0);
                            c0692d.getClass();
                            FirebaseAuth b21 = C0692d.b(c0702n14);
                            b21.getClass();
                            com.google.android.gms.common.internal.D.d(str16);
                            b21.f10926e.zza(b21.f10922a, str16, b21.f10932k, new C0308h(b21)).addOnCompleteListener(new J5.M(c0704p10, 7));
                            return;
                        case 15:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj;
                            C0702n c0702n15 = (C0702n) arrayList28.get(0);
                            String str17 = (String) arrayList28.get(1);
                            String str18 = (String) arrayList28.get(2);
                            C0704p c0704p11 = new C0704p(arrayList27, c3, 2);
                            c0692d.getClass();
                            FirebaseAuth b22 = C0692d.b(c0702n15);
                            b22.getClass();
                            b22.g(D3.c.H(str17, str18)).addOnCompleteListener(new J5.M(c0704p11, 3));
                            return;
                        case 16:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj;
                            C0702n c0702n16 = (C0702n) arrayList30.get(0);
                            L l = (L) arrayList30.get(1);
                            C0704p c0704p12 = new C0704p(arrayList29, c3, 3);
                            C0692d c0692d5 = c0692d;
                            c0692d5.getClass();
                            FirebaseAuth b23 = C0692d.b(c0702n16);
                            R2.C y8 = E2.e.y(l.f11718a, b23);
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0692d5.f11778c;
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (b23.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, b23, null)) {
                                Y4.z.b(abstractActivityC0918A.getApplicationContext(), b23);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 10));
                            return;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList31 = new ArrayList();
                            C0702n c0702n17 = (C0702n) ((ArrayList) obj).get(0);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b24 = C0692d.b(c0702n17);
                                if (b24.f10927f != null && (map = (Map) C0700l.f11801a.get(c0702n17.f11806a)) != null) {
                                    map.remove(((C0329g) b24.f10927f).f7966b.f7952a);
                                }
                                b24.q();
                                Y4.D d4 = b24.f10943x;
                                if (d4 != null) {
                                    C0334l c0334l = d4.f7898b;
                                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                                }
                                arrayList31.add(0, null);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(s8.k.x(e13));
                                return;
                            }
                        case 18:
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = (ArrayList) obj;
                            C0702n c0702n18 = (C0702n) arrayList33.get(0);
                            String str19 = (String) arrayList33.get(1);
                            C0704p c0704p13 = new C0704p(arrayList32, c3, 4);
                            c0692d.getClass();
                            FirebaseAuth b25 = C0692d.b(c0702n18);
                            b25.getClass();
                            com.google.android.gms.common.internal.D.d(str19);
                            b25.f10926e.zzc(b25.f10922a, str19, b25.f10932k).addOnCompleteListener(new J5.M(c0704p13, 14));
                            return;
                        case 19:
                            ArrayList arrayList34 = new ArrayList();
                            ArrayList arrayList35 = (ArrayList) obj;
                            C0702n c0702n19 = (C0702n) arrayList35.get(0);
                            String str20 = (String) arrayList35.get(1);
                            D d7 = (D) arrayList35.get(2);
                            final C0704p c0704p14 = new C0704p(arrayList34, c3, 5);
                            c0692d.getClass();
                            FirebaseAuth b26 = C0692d.b(c0702n19);
                            if (d7 != null) {
                                final int i102 = 1;
                                b26.d(str20, t2.c.l(d7)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i102) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            } else {
                                b26.getClass();
                                com.google.android.gms.common.internal.D.d(str20);
                                final int i11 = 0;
                                b26.d(str20, null).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i11) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ArrayList arrayList36 = new ArrayList();
                            ArrayList arrayList37 = (ArrayList) obj;
                            C0702n c0702n20 = (C0702n) arrayList37.get(0);
                            String str21 = (String) arrayList37.get(1);
                            D d9 = (D) arrayList37.get(2);
                            C0704p c0704p15 = new C0704p(arrayList36, c3, 6);
                            c0692d.getClass();
                            FirebaseAuth b27 = C0692d.b(c0702n20);
                            C0302b l8 = t2.c.l(d9);
                            b27.getClass();
                            com.google.android.gms.common.internal.D.d(str21);
                            if (!l8.f7540t) {
                                throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
                            }
                            String str22 = b27.f10930i;
                            if (str22 != null) {
                                l8.f7541u = str22;
                            }
                            new X4.P(b27, str21, l8, 1).z(b27, b27.f10932k, b27.m).addOnCompleteListener(new J5.M(c0704p15, 12));
                            return;
                        case 21:
                            C0692d c0692d6 = c0692d;
                            ArrayList arrayList38 = new ArrayList();
                            ArrayList arrayList39 = (ArrayList) obj;
                            C0702n c0702n21 = (C0702n) arrayList39.get(0);
                            String str23 = (String) arrayList39.get(1);
                            c0692d6.getClass();
                            try {
                                FirebaseAuth b28 = C0692d.b(c0702n21);
                                if (str23 == null) {
                                    synchronized (b28.f10929h) {
                                        b28.f10930i = zzaev.zza();
                                    }
                                    arrayList38.add(0, b28.a());
                                    c3.h(arrayList38);
                                    return;
                                }
                                b28.getClass();
                                com.google.android.gms.common.internal.D.d(str23);
                                synchronized (b28.f10929h) {
                                    b28.f10930i = str23;
                                }
                                arrayList38.add(0, b28.a());
                                c3.h(arrayList38);
                                return;
                            } catch (Exception e14) {
                                c3.h(s8.k.x(e14));
                                return;
                            }
                        default:
                            ArrayList arrayList40 = new ArrayList();
                            ArrayList arrayList41 = (ArrayList) obj;
                            C0702n c0702n22 = (C0702n) arrayList41.get(0);
                            G g2 = (G) arrayList41.get(1);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b29 = C0692d.b(c0702n22);
                                b29.f10928g.f7961a = g2.f11698a.booleanValue();
                                Boolean bool = g2.f11702e;
                                C0327e c0327e = b29.f10928g;
                                if (bool != null) {
                                    c0327e.f7962b = bool.booleanValue();
                                }
                                String str24 = g2.f11700c;
                                if (str24 != null && (str = g2.f11701d) != null) {
                                    c0327e.f7963c = str24;
                                    c0327e.f7964d = str;
                                }
                                arrayList40.add(0, null);
                                c3.h(arrayList40);
                                return;
                            } catch (Exception e15) {
                                c3.h(s8.k.x(e15));
                                return;
                            }
                    }
                }
            });
        } else {
            b10.F(null);
        }
        J5.B b11 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.useEmulator", (Object) rVar, (Object) null, 16);
        if (c0692d != null) {
            final int i11 = 6;
            b11.F(new Z6.b() { // from class: e7.o
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    Task<W> zza;
                    Task task;
                    Map map;
                    String str;
                    switch (i11) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d2 = c0692d;
                            c0692d2.getClass();
                            try {
                                FirebaseAuth b102 = C0692d.b(c0702n);
                                com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b102, 2);
                                StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_auth/id-token/");
                                Q4.i iVar = b102.f10922a;
                                iVar.b();
                                sb.append(iVar.f5449b);
                                String sb2 = sb.toString();
                                Z6.j jVar = new Z6.j(c0692d2.f11776a, sb2);
                                jVar.a(aVar);
                                c0692d2.f11779d.put(jVar, aVar);
                                arrayList.add(0, sb2);
                                c3.h(arrayList);
                                return;
                            } catch (Exception e9) {
                                c3.h(s8.k.x(e9));
                                return;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            C0702n c0702n2 = (C0702n) arrayList3.get(0);
                            String str2 = (String) arrayList3.get(1);
                            C0704p c0704p = new C0704p(arrayList2, c3, 7);
                            c0692d.getClass();
                            FirebaseAuth b112 = C0692d.b(c0702n2);
                            b112.getClass();
                            com.google.android.gms.common.internal.D.d(str2);
                            b112.f10926e.zzd(b112.f10922a, str2, b112.f10932k).addOnCompleteListener(new J5.M(c0704p, 6));
                            return;
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d3 = c0692d;
                            c0692d3.getClass();
                            try {
                                FirebaseAuth b12 = C0692d.b(c0702n3);
                                com.dexterous.flutterlocalnotifications.a aVar2 = new com.dexterous.flutterlocalnotifications.a(b12, 1);
                                StringBuilder sb3 = new StringBuilder("plugins.flutter.io/firebase_auth/auth-state/");
                                Q4.i iVar2 = b12.f10922a;
                                iVar2.b();
                                sb3.append(iVar2.f5449b);
                                String sb4 = sb3.toString();
                                Z6.j jVar2 = new Z6.j(c0692d3.f11776a, sb4);
                                jVar2.a(aVar2);
                                c0692d3.f11779d.put(jVar2, aVar2);
                                arrayList4.add(0, sb4);
                                c3.h(arrayList4);
                                return;
                            } catch (Exception e10) {
                                c3.h(s8.k.x(e10));
                                return;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            S s5 = (S) arrayList6.get(1);
                            C0692d c0692d4 = c0692d;
                            c0692d4.getClass();
                            try {
                                String str3 = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID().toString();
                                Z6.j jVar3 = new Z6.j(c0692d4.f11776a, str3);
                                String str4 = s5.f11751f;
                                X4.z zVar = null;
                                C0333k c0333k = str4 != null ? (C0333k) C0700l.f11802b.get(str4) : null;
                                String str5 = s5.f11750e;
                                if (str5 != null) {
                                    Iterator it = C0700l.f11803c.keySet().iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = ((C0332j) C0700l.f11803c.get((String) it.next())).h().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                X4.t tVar = (X4.t) it2.next();
                                                if (tVar.a().equals(str5) && (tVar instanceof X4.z)) {
                                                    zVar = (X4.z) tVar;
                                                }
                                            }
                                        }
                                    }
                                }
                                V v9 = new V(c0692d4.f11778c, c0702n4, s5, c0333k, zVar, new f0(20));
                                jVar3.a(v9);
                                c0692d4.f11779d.put(jVar3, v9);
                                arrayList5.add(0, str3);
                                c3.h(arrayList5);
                                return;
                            } catch (Exception e11) {
                                c3.h(s8.k.x(e11));
                                return;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            c0692d.getClass();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p2 = new C0704p(arrayList9, c3, 8);
                            c0692d.getClass();
                            C0692d.b(c0702n5).c().addOnCompleteListener(new J5.M(c0704p2, 15));
                            return;
                        case 6:
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            C0702n c0702n6 = (C0702n) arrayList11.get(0);
                            boolean z8 = true;
                            String str6 = (String) arrayList11.get(1);
                            Number number = (Number) arrayList11.get(2);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0692d.getClass();
                            try {
                                FirebaseAuth b13 = C0692d.b(c0702n6);
                                int intValue = valueOf.intValue();
                                b13.getClass();
                                com.google.android.gms.common.internal.D.d(str6);
                                if (intValue < 0 || intValue > 65535) {
                                    z8 = false;
                                }
                                com.google.android.gms.common.internal.D.a("Port number must be in the range 0-65535", z8);
                                zzagd.zza(b13.f10922a, str6, intValue);
                                arrayList10.add(0, null);
                                c3.h(arrayList10);
                                return;
                            } catch (Exception e12) {
                                c3.h(s8.k.x(e12));
                                return;
                            }
                        case 7:
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            C0702n c0702n7 = (C0702n) arrayList13.get(0);
                            String str7 = (String) arrayList13.get(1);
                            C0704p c0704p3 = new C0704p(arrayList12, c3, 9);
                            c0692d.getClass();
                            FirebaseAuth b14 = C0692d.b(c0702n7);
                            b14.getClass();
                            com.google.android.gms.common.internal.D.d(str7);
                            b14.f10926e.zza(b14.f10922a, str7, b14.f10932k).addOnCompleteListener(new J5.M(c0704p3, 5));
                            return;
                        case 8:
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            C0702n c0702n8 = (C0702n) arrayList15.get(0);
                            String str8 = (String) arrayList15.get(1);
                            C0704p c0704p4 = new C0704p(arrayList14, c3, 10);
                            c0692d.getClass();
                            FirebaseAuth b15 = C0692d.b(c0702n8);
                            b15.getClass();
                            com.google.android.gms.common.internal.D.d(str8);
                            b15.f10926e.zzb(b15.f10922a, str8, b15.f10932k).addOnCompleteListener(new J5.M(c0704p4, 8));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            C0702n c0702n9 = (C0702n) arrayList17.get(0);
                            String str9 = (String) arrayList17.get(1);
                            String str10 = (String) arrayList17.get(2);
                            C0704p c0704p5 = new C0704p(arrayList16, c3, 11);
                            c0692d.getClass();
                            FirebaseAuth b16 = C0692d.b(c0702n9);
                            b16.getClass();
                            com.google.android.gms.common.internal.D.d(str9);
                            com.google.android.gms.common.internal.D.d(str10);
                            b16.f10926e.zza(b16.f10922a, str9, str10, b16.f10932k).addOnCompleteListener(new J5.M(c0704p5, 11));
                            return;
                        case 10:
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = (ArrayList) obj;
                            C0702n c0702n10 = (C0702n) arrayList19.get(0);
                            String str11 = (String) arrayList19.get(1);
                            String str12 = (String) arrayList19.get(2);
                            C0704p c0704p6 = new C0704p(arrayList18, c3, 12);
                            c0692d.getClass();
                            FirebaseAuth b17 = C0692d.b(c0702n10);
                            b17.getClass();
                            com.google.android.gms.common.internal.D.d(str11);
                            com.google.android.gms.common.internal.D.d(str12);
                            new X4.N(b17, str11, str12, 1).z(b17, b17.f10932k, b17.f10934o).addOnCompleteListener(new J5.M(c0704p6, 16));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList20 = new ArrayList();
                            ArrayList arrayList21 = (ArrayList) obj;
                            C0702n c0702n11 = (C0702n) arrayList21.get(0);
                            String str13 = (String) arrayList21.get(1);
                            String str14 = (String) arrayList21.get(2);
                            C0704p c0704p7 = new C0704p(arrayList20, c3, 1);
                            c0692d.getClass();
                            FirebaseAuth b18 = C0692d.b(c0702n11);
                            b18.getClass();
                            com.google.android.gms.common.internal.D.d(str13);
                            com.google.android.gms.common.internal.D.d(str14);
                            String str15 = b18.f10932k;
                            new X4.H(b18, str13, false, null, str14, str15).z(b18, str15, b18.f10933n).addOnCompleteListener(new J5.M(c0704p7, 4));
                            return;
                        case 12:
                            ArrayList arrayList22 = new ArrayList();
                            C0702n c0702n12 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p8 = new C0704p(arrayList22, c3, 13);
                            c0692d.getClass();
                            FirebaseAuth b19 = C0692d.b(c0702n12);
                            AbstractC0315o abstractC0315o = b19.f10927f;
                            if (abstractC0315o == null || !abstractC0315o.i()) {
                                zza = b19.f10926e.zza(b19.f10922a, new C0308h(b19), b19.f10932k);
                            } else {
                                C0329g c0329g = (C0329g) b19.f10927f;
                                c0329g.f7974w = false;
                                zza = Tasks.forResult(new W(c0329g));
                            }
                            zza.addOnCompleteListener(new J5.M(c0704p8, 13));
                            return;
                        case 13:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map2 = (Map) arrayList24.get(1);
                            C0704p c0704p9 = new C0704p(arrayList23, c3, 14);
                            c0692d.getClass();
                            FirebaseAuth b20 = C0692d.b(c0702n13);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (n2 == null) {
                                throw AbstractC1198l.k();
                            }
                            b20.g(n2).addOnCompleteListener(new J5.M(c0704p9, 9));
                            return;
                        case 14:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            String str16 = (String) arrayList26.get(1);
                            C0704p c0704p10 = new C0704p(arrayList25, c3, 0);
                            c0692d.getClass();
                            FirebaseAuth b21 = C0692d.b(c0702n14);
                            b21.getClass();
                            com.google.android.gms.common.internal.D.d(str16);
                            b21.f10926e.zza(b21.f10922a, str16, b21.f10932k, new C0308h(b21)).addOnCompleteListener(new J5.M(c0704p10, 7));
                            return;
                        case 15:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj;
                            C0702n c0702n15 = (C0702n) arrayList28.get(0);
                            String str17 = (String) arrayList28.get(1);
                            String str18 = (String) arrayList28.get(2);
                            C0704p c0704p11 = new C0704p(arrayList27, c3, 2);
                            c0692d.getClass();
                            FirebaseAuth b22 = C0692d.b(c0702n15);
                            b22.getClass();
                            b22.g(D3.c.H(str17, str18)).addOnCompleteListener(new J5.M(c0704p11, 3));
                            return;
                        case 16:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj;
                            C0702n c0702n16 = (C0702n) arrayList30.get(0);
                            L l = (L) arrayList30.get(1);
                            C0704p c0704p12 = new C0704p(arrayList29, c3, 3);
                            C0692d c0692d5 = c0692d;
                            c0692d5.getClass();
                            FirebaseAuth b23 = C0692d.b(c0702n16);
                            R2.C y8 = E2.e.y(l.f11718a, b23);
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0692d5.f11778c;
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (b23.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, b23, null)) {
                                Y4.z.b(abstractActivityC0918A.getApplicationContext(), b23);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 10));
                            return;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList31 = new ArrayList();
                            C0702n c0702n17 = (C0702n) ((ArrayList) obj).get(0);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b24 = C0692d.b(c0702n17);
                                if (b24.f10927f != null && (map = (Map) C0700l.f11801a.get(c0702n17.f11806a)) != null) {
                                    map.remove(((C0329g) b24.f10927f).f7966b.f7952a);
                                }
                                b24.q();
                                Y4.D d4 = b24.f10943x;
                                if (d4 != null) {
                                    C0334l c0334l = d4.f7898b;
                                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                                }
                                arrayList31.add(0, null);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(s8.k.x(e13));
                                return;
                            }
                        case 18:
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = (ArrayList) obj;
                            C0702n c0702n18 = (C0702n) arrayList33.get(0);
                            String str19 = (String) arrayList33.get(1);
                            C0704p c0704p13 = new C0704p(arrayList32, c3, 4);
                            c0692d.getClass();
                            FirebaseAuth b25 = C0692d.b(c0702n18);
                            b25.getClass();
                            com.google.android.gms.common.internal.D.d(str19);
                            b25.f10926e.zzc(b25.f10922a, str19, b25.f10932k).addOnCompleteListener(new J5.M(c0704p13, 14));
                            return;
                        case 19:
                            ArrayList arrayList34 = new ArrayList();
                            ArrayList arrayList35 = (ArrayList) obj;
                            C0702n c0702n19 = (C0702n) arrayList35.get(0);
                            String str20 = (String) arrayList35.get(1);
                            D d7 = (D) arrayList35.get(2);
                            final C0704p c0704p14 = new C0704p(arrayList34, c3, 5);
                            c0692d.getClass();
                            FirebaseAuth b26 = C0692d.b(c0702n19);
                            if (d7 != null) {
                                final int i102 = 1;
                                b26.d(str20, t2.c.l(d7)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i102) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            } else {
                                b26.getClass();
                                com.google.android.gms.common.internal.D.d(str20);
                                final int i112 = 0;
                                b26.d(str20, null).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i112) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ArrayList arrayList36 = new ArrayList();
                            ArrayList arrayList37 = (ArrayList) obj;
                            C0702n c0702n20 = (C0702n) arrayList37.get(0);
                            String str21 = (String) arrayList37.get(1);
                            D d9 = (D) arrayList37.get(2);
                            C0704p c0704p15 = new C0704p(arrayList36, c3, 6);
                            c0692d.getClass();
                            FirebaseAuth b27 = C0692d.b(c0702n20);
                            C0302b l8 = t2.c.l(d9);
                            b27.getClass();
                            com.google.android.gms.common.internal.D.d(str21);
                            if (!l8.f7540t) {
                                throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
                            }
                            String str22 = b27.f10930i;
                            if (str22 != null) {
                                l8.f7541u = str22;
                            }
                            new X4.P(b27, str21, l8, 1).z(b27, b27.f10932k, b27.m).addOnCompleteListener(new J5.M(c0704p15, 12));
                            return;
                        case 21:
                            C0692d c0692d6 = c0692d;
                            ArrayList arrayList38 = new ArrayList();
                            ArrayList arrayList39 = (ArrayList) obj;
                            C0702n c0702n21 = (C0702n) arrayList39.get(0);
                            String str23 = (String) arrayList39.get(1);
                            c0692d6.getClass();
                            try {
                                FirebaseAuth b28 = C0692d.b(c0702n21);
                                if (str23 == null) {
                                    synchronized (b28.f10929h) {
                                        b28.f10930i = zzaev.zza();
                                    }
                                    arrayList38.add(0, b28.a());
                                    c3.h(arrayList38);
                                    return;
                                }
                                b28.getClass();
                                com.google.android.gms.common.internal.D.d(str23);
                                synchronized (b28.f10929h) {
                                    b28.f10930i = str23;
                                }
                                arrayList38.add(0, b28.a());
                                c3.h(arrayList38);
                                return;
                            } catch (Exception e14) {
                                c3.h(s8.k.x(e14));
                                return;
                            }
                        default:
                            ArrayList arrayList40 = new ArrayList();
                            ArrayList arrayList41 = (ArrayList) obj;
                            C0702n c0702n22 = (C0702n) arrayList41.get(0);
                            G g2 = (G) arrayList41.get(1);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b29 = C0692d.b(c0702n22);
                                b29.f10928g.f7961a = g2.f11698a.booleanValue();
                                Boolean bool = g2.f11702e;
                                C0327e c0327e = b29.f10928g;
                                if (bool != null) {
                                    c0327e.f7962b = bool.booleanValue();
                                }
                                String str24 = g2.f11700c;
                                if (str24 != null && (str = g2.f11701d) != null) {
                                    c0327e.f7963c = str24;
                                    c0327e.f7964d = str;
                                }
                                arrayList40.add(0, null);
                                c3.h(arrayList40);
                                return;
                            } catch (Exception e15) {
                                c3.h(s8.k.x(e15));
                                return;
                            }
                    }
                }
            });
        } else {
            b11.F(null);
        }
        J5.B b12 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.applyActionCode", (Object) rVar, (Object) null, 16);
        if (c0692d != null) {
            final int i12 = 7;
            b12.F(new Z6.b() { // from class: e7.o
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    Task<W> zza;
                    Task task;
                    Map map;
                    String str;
                    switch (i12) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d2 = c0692d;
                            c0692d2.getClass();
                            try {
                                FirebaseAuth b102 = C0692d.b(c0702n);
                                com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b102, 2);
                                StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_auth/id-token/");
                                Q4.i iVar = b102.f10922a;
                                iVar.b();
                                sb.append(iVar.f5449b);
                                String sb2 = sb.toString();
                                Z6.j jVar = new Z6.j(c0692d2.f11776a, sb2);
                                jVar.a(aVar);
                                c0692d2.f11779d.put(jVar, aVar);
                                arrayList.add(0, sb2);
                                c3.h(arrayList);
                                return;
                            } catch (Exception e9) {
                                c3.h(s8.k.x(e9));
                                return;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            C0702n c0702n2 = (C0702n) arrayList3.get(0);
                            String str2 = (String) arrayList3.get(1);
                            C0704p c0704p = new C0704p(arrayList2, c3, 7);
                            c0692d.getClass();
                            FirebaseAuth b112 = C0692d.b(c0702n2);
                            b112.getClass();
                            com.google.android.gms.common.internal.D.d(str2);
                            b112.f10926e.zzd(b112.f10922a, str2, b112.f10932k).addOnCompleteListener(new J5.M(c0704p, 6));
                            return;
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d3 = c0692d;
                            c0692d3.getClass();
                            try {
                                FirebaseAuth b122 = C0692d.b(c0702n3);
                                com.dexterous.flutterlocalnotifications.a aVar2 = new com.dexterous.flutterlocalnotifications.a(b122, 1);
                                StringBuilder sb3 = new StringBuilder("plugins.flutter.io/firebase_auth/auth-state/");
                                Q4.i iVar2 = b122.f10922a;
                                iVar2.b();
                                sb3.append(iVar2.f5449b);
                                String sb4 = sb3.toString();
                                Z6.j jVar2 = new Z6.j(c0692d3.f11776a, sb4);
                                jVar2.a(aVar2);
                                c0692d3.f11779d.put(jVar2, aVar2);
                                arrayList4.add(0, sb4);
                                c3.h(arrayList4);
                                return;
                            } catch (Exception e10) {
                                c3.h(s8.k.x(e10));
                                return;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            S s5 = (S) arrayList6.get(1);
                            C0692d c0692d4 = c0692d;
                            c0692d4.getClass();
                            try {
                                String str3 = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID().toString();
                                Z6.j jVar3 = new Z6.j(c0692d4.f11776a, str3);
                                String str4 = s5.f11751f;
                                X4.z zVar = null;
                                C0333k c0333k = str4 != null ? (C0333k) C0700l.f11802b.get(str4) : null;
                                String str5 = s5.f11750e;
                                if (str5 != null) {
                                    Iterator it = C0700l.f11803c.keySet().iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = ((C0332j) C0700l.f11803c.get((String) it.next())).h().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                X4.t tVar = (X4.t) it2.next();
                                                if (tVar.a().equals(str5) && (tVar instanceof X4.z)) {
                                                    zVar = (X4.z) tVar;
                                                }
                                            }
                                        }
                                    }
                                }
                                V v9 = new V(c0692d4.f11778c, c0702n4, s5, c0333k, zVar, new f0(20));
                                jVar3.a(v9);
                                c0692d4.f11779d.put(jVar3, v9);
                                arrayList5.add(0, str3);
                                c3.h(arrayList5);
                                return;
                            } catch (Exception e11) {
                                c3.h(s8.k.x(e11));
                                return;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            c0692d.getClass();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p2 = new C0704p(arrayList9, c3, 8);
                            c0692d.getClass();
                            C0692d.b(c0702n5).c().addOnCompleteListener(new J5.M(c0704p2, 15));
                            return;
                        case 6:
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            C0702n c0702n6 = (C0702n) arrayList11.get(0);
                            boolean z8 = true;
                            String str6 = (String) arrayList11.get(1);
                            Number number = (Number) arrayList11.get(2);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0692d.getClass();
                            try {
                                FirebaseAuth b13 = C0692d.b(c0702n6);
                                int intValue = valueOf.intValue();
                                b13.getClass();
                                com.google.android.gms.common.internal.D.d(str6);
                                if (intValue < 0 || intValue > 65535) {
                                    z8 = false;
                                }
                                com.google.android.gms.common.internal.D.a("Port number must be in the range 0-65535", z8);
                                zzagd.zza(b13.f10922a, str6, intValue);
                                arrayList10.add(0, null);
                                c3.h(arrayList10);
                                return;
                            } catch (Exception e12) {
                                c3.h(s8.k.x(e12));
                                return;
                            }
                        case 7:
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            C0702n c0702n7 = (C0702n) arrayList13.get(0);
                            String str7 = (String) arrayList13.get(1);
                            C0704p c0704p3 = new C0704p(arrayList12, c3, 9);
                            c0692d.getClass();
                            FirebaseAuth b14 = C0692d.b(c0702n7);
                            b14.getClass();
                            com.google.android.gms.common.internal.D.d(str7);
                            b14.f10926e.zza(b14.f10922a, str7, b14.f10932k).addOnCompleteListener(new J5.M(c0704p3, 5));
                            return;
                        case 8:
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            C0702n c0702n8 = (C0702n) arrayList15.get(0);
                            String str8 = (String) arrayList15.get(1);
                            C0704p c0704p4 = new C0704p(arrayList14, c3, 10);
                            c0692d.getClass();
                            FirebaseAuth b15 = C0692d.b(c0702n8);
                            b15.getClass();
                            com.google.android.gms.common.internal.D.d(str8);
                            b15.f10926e.zzb(b15.f10922a, str8, b15.f10932k).addOnCompleteListener(new J5.M(c0704p4, 8));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            C0702n c0702n9 = (C0702n) arrayList17.get(0);
                            String str9 = (String) arrayList17.get(1);
                            String str10 = (String) arrayList17.get(2);
                            C0704p c0704p5 = new C0704p(arrayList16, c3, 11);
                            c0692d.getClass();
                            FirebaseAuth b16 = C0692d.b(c0702n9);
                            b16.getClass();
                            com.google.android.gms.common.internal.D.d(str9);
                            com.google.android.gms.common.internal.D.d(str10);
                            b16.f10926e.zza(b16.f10922a, str9, str10, b16.f10932k).addOnCompleteListener(new J5.M(c0704p5, 11));
                            return;
                        case 10:
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = (ArrayList) obj;
                            C0702n c0702n10 = (C0702n) arrayList19.get(0);
                            String str11 = (String) arrayList19.get(1);
                            String str12 = (String) arrayList19.get(2);
                            C0704p c0704p6 = new C0704p(arrayList18, c3, 12);
                            c0692d.getClass();
                            FirebaseAuth b17 = C0692d.b(c0702n10);
                            b17.getClass();
                            com.google.android.gms.common.internal.D.d(str11);
                            com.google.android.gms.common.internal.D.d(str12);
                            new X4.N(b17, str11, str12, 1).z(b17, b17.f10932k, b17.f10934o).addOnCompleteListener(new J5.M(c0704p6, 16));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList20 = new ArrayList();
                            ArrayList arrayList21 = (ArrayList) obj;
                            C0702n c0702n11 = (C0702n) arrayList21.get(0);
                            String str13 = (String) arrayList21.get(1);
                            String str14 = (String) arrayList21.get(2);
                            C0704p c0704p7 = new C0704p(arrayList20, c3, 1);
                            c0692d.getClass();
                            FirebaseAuth b18 = C0692d.b(c0702n11);
                            b18.getClass();
                            com.google.android.gms.common.internal.D.d(str13);
                            com.google.android.gms.common.internal.D.d(str14);
                            String str15 = b18.f10932k;
                            new X4.H(b18, str13, false, null, str14, str15).z(b18, str15, b18.f10933n).addOnCompleteListener(new J5.M(c0704p7, 4));
                            return;
                        case 12:
                            ArrayList arrayList22 = new ArrayList();
                            C0702n c0702n12 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p8 = new C0704p(arrayList22, c3, 13);
                            c0692d.getClass();
                            FirebaseAuth b19 = C0692d.b(c0702n12);
                            AbstractC0315o abstractC0315o = b19.f10927f;
                            if (abstractC0315o == null || !abstractC0315o.i()) {
                                zza = b19.f10926e.zza(b19.f10922a, new C0308h(b19), b19.f10932k);
                            } else {
                                C0329g c0329g = (C0329g) b19.f10927f;
                                c0329g.f7974w = false;
                                zza = Tasks.forResult(new W(c0329g));
                            }
                            zza.addOnCompleteListener(new J5.M(c0704p8, 13));
                            return;
                        case 13:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map2 = (Map) arrayList24.get(1);
                            C0704p c0704p9 = new C0704p(arrayList23, c3, 14);
                            c0692d.getClass();
                            FirebaseAuth b20 = C0692d.b(c0702n13);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (n2 == null) {
                                throw AbstractC1198l.k();
                            }
                            b20.g(n2).addOnCompleteListener(new J5.M(c0704p9, 9));
                            return;
                        case 14:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            String str16 = (String) arrayList26.get(1);
                            C0704p c0704p10 = new C0704p(arrayList25, c3, 0);
                            c0692d.getClass();
                            FirebaseAuth b21 = C0692d.b(c0702n14);
                            b21.getClass();
                            com.google.android.gms.common.internal.D.d(str16);
                            b21.f10926e.zza(b21.f10922a, str16, b21.f10932k, new C0308h(b21)).addOnCompleteListener(new J5.M(c0704p10, 7));
                            return;
                        case 15:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj;
                            C0702n c0702n15 = (C0702n) arrayList28.get(0);
                            String str17 = (String) arrayList28.get(1);
                            String str18 = (String) arrayList28.get(2);
                            C0704p c0704p11 = new C0704p(arrayList27, c3, 2);
                            c0692d.getClass();
                            FirebaseAuth b22 = C0692d.b(c0702n15);
                            b22.getClass();
                            b22.g(D3.c.H(str17, str18)).addOnCompleteListener(new J5.M(c0704p11, 3));
                            return;
                        case 16:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj;
                            C0702n c0702n16 = (C0702n) arrayList30.get(0);
                            L l = (L) arrayList30.get(1);
                            C0704p c0704p12 = new C0704p(arrayList29, c3, 3);
                            C0692d c0692d5 = c0692d;
                            c0692d5.getClass();
                            FirebaseAuth b23 = C0692d.b(c0702n16);
                            R2.C y8 = E2.e.y(l.f11718a, b23);
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0692d5.f11778c;
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (b23.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, b23, null)) {
                                Y4.z.b(abstractActivityC0918A.getApplicationContext(), b23);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 10));
                            return;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList31 = new ArrayList();
                            C0702n c0702n17 = (C0702n) ((ArrayList) obj).get(0);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b24 = C0692d.b(c0702n17);
                                if (b24.f10927f != null && (map = (Map) C0700l.f11801a.get(c0702n17.f11806a)) != null) {
                                    map.remove(((C0329g) b24.f10927f).f7966b.f7952a);
                                }
                                b24.q();
                                Y4.D d4 = b24.f10943x;
                                if (d4 != null) {
                                    C0334l c0334l = d4.f7898b;
                                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                                }
                                arrayList31.add(0, null);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(s8.k.x(e13));
                                return;
                            }
                        case 18:
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = (ArrayList) obj;
                            C0702n c0702n18 = (C0702n) arrayList33.get(0);
                            String str19 = (String) arrayList33.get(1);
                            C0704p c0704p13 = new C0704p(arrayList32, c3, 4);
                            c0692d.getClass();
                            FirebaseAuth b25 = C0692d.b(c0702n18);
                            b25.getClass();
                            com.google.android.gms.common.internal.D.d(str19);
                            b25.f10926e.zzc(b25.f10922a, str19, b25.f10932k).addOnCompleteListener(new J5.M(c0704p13, 14));
                            return;
                        case 19:
                            ArrayList arrayList34 = new ArrayList();
                            ArrayList arrayList35 = (ArrayList) obj;
                            C0702n c0702n19 = (C0702n) arrayList35.get(0);
                            String str20 = (String) arrayList35.get(1);
                            D d7 = (D) arrayList35.get(2);
                            final C0704p c0704p14 = new C0704p(arrayList34, c3, 5);
                            c0692d.getClass();
                            FirebaseAuth b26 = C0692d.b(c0702n19);
                            if (d7 != null) {
                                final int i102 = 1;
                                b26.d(str20, t2.c.l(d7)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i102) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            } else {
                                b26.getClass();
                                com.google.android.gms.common.internal.D.d(str20);
                                final int i112 = 0;
                                b26.d(str20, null).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i112) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ArrayList arrayList36 = new ArrayList();
                            ArrayList arrayList37 = (ArrayList) obj;
                            C0702n c0702n20 = (C0702n) arrayList37.get(0);
                            String str21 = (String) arrayList37.get(1);
                            D d9 = (D) arrayList37.get(2);
                            C0704p c0704p15 = new C0704p(arrayList36, c3, 6);
                            c0692d.getClass();
                            FirebaseAuth b27 = C0692d.b(c0702n20);
                            C0302b l8 = t2.c.l(d9);
                            b27.getClass();
                            com.google.android.gms.common.internal.D.d(str21);
                            if (!l8.f7540t) {
                                throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
                            }
                            String str22 = b27.f10930i;
                            if (str22 != null) {
                                l8.f7541u = str22;
                            }
                            new X4.P(b27, str21, l8, 1).z(b27, b27.f10932k, b27.m).addOnCompleteListener(new J5.M(c0704p15, 12));
                            return;
                        case 21:
                            C0692d c0692d6 = c0692d;
                            ArrayList arrayList38 = new ArrayList();
                            ArrayList arrayList39 = (ArrayList) obj;
                            C0702n c0702n21 = (C0702n) arrayList39.get(0);
                            String str23 = (String) arrayList39.get(1);
                            c0692d6.getClass();
                            try {
                                FirebaseAuth b28 = C0692d.b(c0702n21);
                                if (str23 == null) {
                                    synchronized (b28.f10929h) {
                                        b28.f10930i = zzaev.zza();
                                    }
                                    arrayList38.add(0, b28.a());
                                    c3.h(arrayList38);
                                    return;
                                }
                                b28.getClass();
                                com.google.android.gms.common.internal.D.d(str23);
                                synchronized (b28.f10929h) {
                                    b28.f10930i = str23;
                                }
                                arrayList38.add(0, b28.a());
                                c3.h(arrayList38);
                                return;
                            } catch (Exception e14) {
                                c3.h(s8.k.x(e14));
                                return;
                            }
                        default:
                            ArrayList arrayList40 = new ArrayList();
                            ArrayList arrayList41 = (ArrayList) obj;
                            C0702n c0702n22 = (C0702n) arrayList41.get(0);
                            G g2 = (G) arrayList41.get(1);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b29 = C0692d.b(c0702n22);
                                b29.f10928g.f7961a = g2.f11698a.booleanValue();
                                Boolean bool = g2.f11702e;
                                C0327e c0327e = b29.f10928g;
                                if (bool != null) {
                                    c0327e.f7962b = bool.booleanValue();
                                }
                                String str24 = g2.f11700c;
                                if (str24 != null && (str = g2.f11701d) != null) {
                                    c0327e.f7963c = str24;
                                    c0327e.f7964d = str;
                                }
                                arrayList40.add(0, null);
                                c3.h(arrayList40);
                                return;
                            } catch (Exception e15) {
                                c3.h(s8.k.x(e15));
                                return;
                            }
                    }
                }
            });
        } else {
            b12.F(null);
        }
        J5.B b13 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.checkActionCode", (Object) rVar, (Object) null, 16);
        if (c0692d != null) {
            final int i13 = 8;
            b13.F(new Z6.b() { // from class: e7.o
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    Task<W> zza;
                    Task task;
                    Map map;
                    String str;
                    switch (i13) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d2 = c0692d;
                            c0692d2.getClass();
                            try {
                                FirebaseAuth b102 = C0692d.b(c0702n);
                                com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b102, 2);
                                StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_auth/id-token/");
                                Q4.i iVar = b102.f10922a;
                                iVar.b();
                                sb.append(iVar.f5449b);
                                String sb2 = sb.toString();
                                Z6.j jVar = new Z6.j(c0692d2.f11776a, sb2);
                                jVar.a(aVar);
                                c0692d2.f11779d.put(jVar, aVar);
                                arrayList.add(0, sb2);
                                c3.h(arrayList);
                                return;
                            } catch (Exception e9) {
                                c3.h(s8.k.x(e9));
                                return;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            C0702n c0702n2 = (C0702n) arrayList3.get(0);
                            String str2 = (String) arrayList3.get(1);
                            C0704p c0704p = new C0704p(arrayList2, c3, 7);
                            c0692d.getClass();
                            FirebaseAuth b112 = C0692d.b(c0702n2);
                            b112.getClass();
                            com.google.android.gms.common.internal.D.d(str2);
                            b112.f10926e.zzd(b112.f10922a, str2, b112.f10932k).addOnCompleteListener(new J5.M(c0704p, 6));
                            return;
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d3 = c0692d;
                            c0692d3.getClass();
                            try {
                                FirebaseAuth b122 = C0692d.b(c0702n3);
                                com.dexterous.flutterlocalnotifications.a aVar2 = new com.dexterous.flutterlocalnotifications.a(b122, 1);
                                StringBuilder sb3 = new StringBuilder("plugins.flutter.io/firebase_auth/auth-state/");
                                Q4.i iVar2 = b122.f10922a;
                                iVar2.b();
                                sb3.append(iVar2.f5449b);
                                String sb4 = sb3.toString();
                                Z6.j jVar2 = new Z6.j(c0692d3.f11776a, sb4);
                                jVar2.a(aVar2);
                                c0692d3.f11779d.put(jVar2, aVar2);
                                arrayList4.add(0, sb4);
                                c3.h(arrayList4);
                                return;
                            } catch (Exception e10) {
                                c3.h(s8.k.x(e10));
                                return;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            S s5 = (S) arrayList6.get(1);
                            C0692d c0692d4 = c0692d;
                            c0692d4.getClass();
                            try {
                                String str3 = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID().toString();
                                Z6.j jVar3 = new Z6.j(c0692d4.f11776a, str3);
                                String str4 = s5.f11751f;
                                X4.z zVar = null;
                                C0333k c0333k = str4 != null ? (C0333k) C0700l.f11802b.get(str4) : null;
                                String str5 = s5.f11750e;
                                if (str5 != null) {
                                    Iterator it = C0700l.f11803c.keySet().iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = ((C0332j) C0700l.f11803c.get((String) it.next())).h().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                X4.t tVar = (X4.t) it2.next();
                                                if (tVar.a().equals(str5) && (tVar instanceof X4.z)) {
                                                    zVar = (X4.z) tVar;
                                                }
                                            }
                                        }
                                    }
                                }
                                V v9 = new V(c0692d4.f11778c, c0702n4, s5, c0333k, zVar, new f0(20));
                                jVar3.a(v9);
                                c0692d4.f11779d.put(jVar3, v9);
                                arrayList5.add(0, str3);
                                c3.h(arrayList5);
                                return;
                            } catch (Exception e11) {
                                c3.h(s8.k.x(e11));
                                return;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            c0692d.getClass();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p2 = new C0704p(arrayList9, c3, 8);
                            c0692d.getClass();
                            C0692d.b(c0702n5).c().addOnCompleteListener(new J5.M(c0704p2, 15));
                            return;
                        case 6:
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            C0702n c0702n6 = (C0702n) arrayList11.get(0);
                            boolean z8 = true;
                            String str6 = (String) arrayList11.get(1);
                            Number number = (Number) arrayList11.get(2);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0692d.getClass();
                            try {
                                FirebaseAuth b132 = C0692d.b(c0702n6);
                                int intValue = valueOf.intValue();
                                b132.getClass();
                                com.google.android.gms.common.internal.D.d(str6);
                                if (intValue < 0 || intValue > 65535) {
                                    z8 = false;
                                }
                                com.google.android.gms.common.internal.D.a("Port number must be in the range 0-65535", z8);
                                zzagd.zza(b132.f10922a, str6, intValue);
                                arrayList10.add(0, null);
                                c3.h(arrayList10);
                                return;
                            } catch (Exception e12) {
                                c3.h(s8.k.x(e12));
                                return;
                            }
                        case 7:
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            C0702n c0702n7 = (C0702n) arrayList13.get(0);
                            String str7 = (String) arrayList13.get(1);
                            C0704p c0704p3 = new C0704p(arrayList12, c3, 9);
                            c0692d.getClass();
                            FirebaseAuth b14 = C0692d.b(c0702n7);
                            b14.getClass();
                            com.google.android.gms.common.internal.D.d(str7);
                            b14.f10926e.zza(b14.f10922a, str7, b14.f10932k).addOnCompleteListener(new J5.M(c0704p3, 5));
                            return;
                        case 8:
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            C0702n c0702n8 = (C0702n) arrayList15.get(0);
                            String str8 = (String) arrayList15.get(1);
                            C0704p c0704p4 = new C0704p(arrayList14, c3, 10);
                            c0692d.getClass();
                            FirebaseAuth b15 = C0692d.b(c0702n8);
                            b15.getClass();
                            com.google.android.gms.common.internal.D.d(str8);
                            b15.f10926e.zzb(b15.f10922a, str8, b15.f10932k).addOnCompleteListener(new J5.M(c0704p4, 8));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            C0702n c0702n9 = (C0702n) arrayList17.get(0);
                            String str9 = (String) arrayList17.get(1);
                            String str10 = (String) arrayList17.get(2);
                            C0704p c0704p5 = new C0704p(arrayList16, c3, 11);
                            c0692d.getClass();
                            FirebaseAuth b16 = C0692d.b(c0702n9);
                            b16.getClass();
                            com.google.android.gms.common.internal.D.d(str9);
                            com.google.android.gms.common.internal.D.d(str10);
                            b16.f10926e.zza(b16.f10922a, str9, str10, b16.f10932k).addOnCompleteListener(new J5.M(c0704p5, 11));
                            return;
                        case 10:
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = (ArrayList) obj;
                            C0702n c0702n10 = (C0702n) arrayList19.get(0);
                            String str11 = (String) arrayList19.get(1);
                            String str12 = (String) arrayList19.get(2);
                            C0704p c0704p6 = new C0704p(arrayList18, c3, 12);
                            c0692d.getClass();
                            FirebaseAuth b17 = C0692d.b(c0702n10);
                            b17.getClass();
                            com.google.android.gms.common.internal.D.d(str11);
                            com.google.android.gms.common.internal.D.d(str12);
                            new X4.N(b17, str11, str12, 1).z(b17, b17.f10932k, b17.f10934o).addOnCompleteListener(new J5.M(c0704p6, 16));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList20 = new ArrayList();
                            ArrayList arrayList21 = (ArrayList) obj;
                            C0702n c0702n11 = (C0702n) arrayList21.get(0);
                            String str13 = (String) arrayList21.get(1);
                            String str14 = (String) arrayList21.get(2);
                            C0704p c0704p7 = new C0704p(arrayList20, c3, 1);
                            c0692d.getClass();
                            FirebaseAuth b18 = C0692d.b(c0702n11);
                            b18.getClass();
                            com.google.android.gms.common.internal.D.d(str13);
                            com.google.android.gms.common.internal.D.d(str14);
                            String str15 = b18.f10932k;
                            new X4.H(b18, str13, false, null, str14, str15).z(b18, str15, b18.f10933n).addOnCompleteListener(new J5.M(c0704p7, 4));
                            return;
                        case 12:
                            ArrayList arrayList22 = new ArrayList();
                            C0702n c0702n12 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p8 = new C0704p(arrayList22, c3, 13);
                            c0692d.getClass();
                            FirebaseAuth b19 = C0692d.b(c0702n12);
                            AbstractC0315o abstractC0315o = b19.f10927f;
                            if (abstractC0315o == null || !abstractC0315o.i()) {
                                zza = b19.f10926e.zza(b19.f10922a, new C0308h(b19), b19.f10932k);
                            } else {
                                C0329g c0329g = (C0329g) b19.f10927f;
                                c0329g.f7974w = false;
                                zza = Tasks.forResult(new W(c0329g));
                            }
                            zza.addOnCompleteListener(new J5.M(c0704p8, 13));
                            return;
                        case 13:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map2 = (Map) arrayList24.get(1);
                            C0704p c0704p9 = new C0704p(arrayList23, c3, 14);
                            c0692d.getClass();
                            FirebaseAuth b20 = C0692d.b(c0702n13);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (n2 == null) {
                                throw AbstractC1198l.k();
                            }
                            b20.g(n2).addOnCompleteListener(new J5.M(c0704p9, 9));
                            return;
                        case 14:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            String str16 = (String) arrayList26.get(1);
                            C0704p c0704p10 = new C0704p(arrayList25, c3, 0);
                            c0692d.getClass();
                            FirebaseAuth b21 = C0692d.b(c0702n14);
                            b21.getClass();
                            com.google.android.gms.common.internal.D.d(str16);
                            b21.f10926e.zza(b21.f10922a, str16, b21.f10932k, new C0308h(b21)).addOnCompleteListener(new J5.M(c0704p10, 7));
                            return;
                        case 15:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj;
                            C0702n c0702n15 = (C0702n) arrayList28.get(0);
                            String str17 = (String) arrayList28.get(1);
                            String str18 = (String) arrayList28.get(2);
                            C0704p c0704p11 = new C0704p(arrayList27, c3, 2);
                            c0692d.getClass();
                            FirebaseAuth b22 = C0692d.b(c0702n15);
                            b22.getClass();
                            b22.g(D3.c.H(str17, str18)).addOnCompleteListener(new J5.M(c0704p11, 3));
                            return;
                        case 16:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj;
                            C0702n c0702n16 = (C0702n) arrayList30.get(0);
                            L l = (L) arrayList30.get(1);
                            C0704p c0704p12 = new C0704p(arrayList29, c3, 3);
                            C0692d c0692d5 = c0692d;
                            c0692d5.getClass();
                            FirebaseAuth b23 = C0692d.b(c0702n16);
                            R2.C y8 = E2.e.y(l.f11718a, b23);
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0692d5.f11778c;
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (b23.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, b23, null)) {
                                Y4.z.b(abstractActivityC0918A.getApplicationContext(), b23);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 10));
                            return;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList31 = new ArrayList();
                            C0702n c0702n17 = (C0702n) ((ArrayList) obj).get(0);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b24 = C0692d.b(c0702n17);
                                if (b24.f10927f != null && (map = (Map) C0700l.f11801a.get(c0702n17.f11806a)) != null) {
                                    map.remove(((C0329g) b24.f10927f).f7966b.f7952a);
                                }
                                b24.q();
                                Y4.D d4 = b24.f10943x;
                                if (d4 != null) {
                                    C0334l c0334l = d4.f7898b;
                                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                                }
                                arrayList31.add(0, null);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(s8.k.x(e13));
                                return;
                            }
                        case 18:
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = (ArrayList) obj;
                            C0702n c0702n18 = (C0702n) arrayList33.get(0);
                            String str19 = (String) arrayList33.get(1);
                            C0704p c0704p13 = new C0704p(arrayList32, c3, 4);
                            c0692d.getClass();
                            FirebaseAuth b25 = C0692d.b(c0702n18);
                            b25.getClass();
                            com.google.android.gms.common.internal.D.d(str19);
                            b25.f10926e.zzc(b25.f10922a, str19, b25.f10932k).addOnCompleteListener(new J5.M(c0704p13, 14));
                            return;
                        case 19:
                            ArrayList arrayList34 = new ArrayList();
                            ArrayList arrayList35 = (ArrayList) obj;
                            C0702n c0702n19 = (C0702n) arrayList35.get(0);
                            String str20 = (String) arrayList35.get(1);
                            D d7 = (D) arrayList35.get(2);
                            final C0704p c0704p14 = new C0704p(arrayList34, c3, 5);
                            c0692d.getClass();
                            FirebaseAuth b26 = C0692d.b(c0702n19);
                            if (d7 != null) {
                                final int i102 = 1;
                                b26.d(str20, t2.c.l(d7)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i102) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            } else {
                                b26.getClass();
                                com.google.android.gms.common.internal.D.d(str20);
                                final int i112 = 0;
                                b26.d(str20, null).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i112) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ArrayList arrayList36 = new ArrayList();
                            ArrayList arrayList37 = (ArrayList) obj;
                            C0702n c0702n20 = (C0702n) arrayList37.get(0);
                            String str21 = (String) arrayList37.get(1);
                            D d9 = (D) arrayList37.get(2);
                            C0704p c0704p15 = new C0704p(arrayList36, c3, 6);
                            c0692d.getClass();
                            FirebaseAuth b27 = C0692d.b(c0702n20);
                            C0302b l8 = t2.c.l(d9);
                            b27.getClass();
                            com.google.android.gms.common.internal.D.d(str21);
                            if (!l8.f7540t) {
                                throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
                            }
                            String str22 = b27.f10930i;
                            if (str22 != null) {
                                l8.f7541u = str22;
                            }
                            new X4.P(b27, str21, l8, 1).z(b27, b27.f10932k, b27.m).addOnCompleteListener(new J5.M(c0704p15, 12));
                            return;
                        case 21:
                            C0692d c0692d6 = c0692d;
                            ArrayList arrayList38 = new ArrayList();
                            ArrayList arrayList39 = (ArrayList) obj;
                            C0702n c0702n21 = (C0702n) arrayList39.get(0);
                            String str23 = (String) arrayList39.get(1);
                            c0692d6.getClass();
                            try {
                                FirebaseAuth b28 = C0692d.b(c0702n21);
                                if (str23 == null) {
                                    synchronized (b28.f10929h) {
                                        b28.f10930i = zzaev.zza();
                                    }
                                    arrayList38.add(0, b28.a());
                                    c3.h(arrayList38);
                                    return;
                                }
                                b28.getClass();
                                com.google.android.gms.common.internal.D.d(str23);
                                synchronized (b28.f10929h) {
                                    b28.f10930i = str23;
                                }
                                arrayList38.add(0, b28.a());
                                c3.h(arrayList38);
                                return;
                            } catch (Exception e14) {
                                c3.h(s8.k.x(e14));
                                return;
                            }
                        default:
                            ArrayList arrayList40 = new ArrayList();
                            ArrayList arrayList41 = (ArrayList) obj;
                            C0702n c0702n22 = (C0702n) arrayList41.get(0);
                            G g2 = (G) arrayList41.get(1);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b29 = C0692d.b(c0702n22);
                                b29.f10928g.f7961a = g2.f11698a.booleanValue();
                                Boolean bool = g2.f11702e;
                                C0327e c0327e = b29.f10928g;
                                if (bool != null) {
                                    c0327e.f7962b = bool.booleanValue();
                                }
                                String str24 = g2.f11700c;
                                if (str24 != null && (str = g2.f11701d) != null) {
                                    c0327e.f7963c = str24;
                                    c0327e.f7964d = str;
                                }
                                arrayList40.add(0, null);
                                c3.h(arrayList40);
                                return;
                            } catch (Exception e15) {
                                c3.h(s8.k.x(e15));
                                return;
                            }
                    }
                }
            });
        } else {
            b13.F(null);
        }
        J5.B b14 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.confirmPasswordReset", (Object) rVar, (Object) null, 16);
        if (c0692d != null) {
            final int i14 = 9;
            b14.F(new Z6.b() { // from class: e7.o
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    Task<W> zza;
                    Task task;
                    Map map;
                    String str;
                    switch (i14) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d2 = c0692d;
                            c0692d2.getClass();
                            try {
                                FirebaseAuth b102 = C0692d.b(c0702n);
                                com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b102, 2);
                                StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_auth/id-token/");
                                Q4.i iVar = b102.f10922a;
                                iVar.b();
                                sb.append(iVar.f5449b);
                                String sb2 = sb.toString();
                                Z6.j jVar = new Z6.j(c0692d2.f11776a, sb2);
                                jVar.a(aVar);
                                c0692d2.f11779d.put(jVar, aVar);
                                arrayList.add(0, sb2);
                                c3.h(arrayList);
                                return;
                            } catch (Exception e9) {
                                c3.h(s8.k.x(e9));
                                return;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            C0702n c0702n2 = (C0702n) arrayList3.get(0);
                            String str2 = (String) arrayList3.get(1);
                            C0704p c0704p = new C0704p(arrayList2, c3, 7);
                            c0692d.getClass();
                            FirebaseAuth b112 = C0692d.b(c0702n2);
                            b112.getClass();
                            com.google.android.gms.common.internal.D.d(str2);
                            b112.f10926e.zzd(b112.f10922a, str2, b112.f10932k).addOnCompleteListener(new J5.M(c0704p, 6));
                            return;
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d3 = c0692d;
                            c0692d3.getClass();
                            try {
                                FirebaseAuth b122 = C0692d.b(c0702n3);
                                com.dexterous.flutterlocalnotifications.a aVar2 = new com.dexterous.flutterlocalnotifications.a(b122, 1);
                                StringBuilder sb3 = new StringBuilder("plugins.flutter.io/firebase_auth/auth-state/");
                                Q4.i iVar2 = b122.f10922a;
                                iVar2.b();
                                sb3.append(iVar2.f5449b);
                                String sb4 = sb3.toString();
                                Z6.j jVar2 = new Z6.j(c0692d3.f11776a, sb4);
                                jVar2.a(aVar2);
                                c0692d3.f11779d.put(jVar2, aVar2);
                                arrayList4.add(0, sb4);
                                c3.h(arrayList4);
                                return;
                            } catch (Exception e10) {
                                c3.h(s8.k.x(e10));
                                return;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            S s5 = (S) arrayList6.get(1);
                            C0692d c0692d4 = c0692d;
                            c0692d4.getClass();
                            try {
                                String str3 = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID().toString();
                                Z6.j jVar3 = new Z6.j(c0692d4.f11776a, str3);
                                String str4 = s5.f11751f;
                                X4.z zVar = null;
                                C0333k c0333k = str4 != null ? (C0333k) C0700l.f11802b.get(str4) : null;
                                String str5 = s5.f11750e;
                                if (str5 != null) {
                                    Iterator it = C0700l.f11803c.keySet().iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = ((C0332j) C0700l.f11803c.get((String) it.next())).h().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                X4.t tVar = (X4.t) it2.next();
                                                if (tVar.a().equals(str5) && (tVar instanceof X4.z)) {
                                                    zVar = (X4.z) tVar;
                                                }
                                            }
                                        }
                                    }
                                }
                                V v9 = new V(c0692d4.f11778c, c0702n4, s5, c0333k, zVar, new f0(20));
                                jVar3.a(v9);
                                c0692d4.f11779d.put(jVar3, v9);
                                arrayList5.add(0, str3);
                                c3.h(arrayList5);
                                return;
                            } catch (Exception e11) {
                                c3.h(s8.k.x(e11));
                                return;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            c0692d.getClass();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p2 = new C0704p(arrayList9, c3, 8);
                            c0692d.getClass();
                            C0692d.b(c0702n5).c().addOnCompleteListener(new J5.M(c0704p2, 15));
                            return;
                        case 6:
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            C0702n c0702n6 = (C0702n) arrayList11.get(0);
                            boolean z8 = true;
                            String str6 = (String) arrayList11.get(1);
                            Number number = (Number) arrayList11.get(2);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0692d.getClass();
                            try {
                                FirebaseAuth b132 = C0692d.b(c0702n6);
                                int intValue = valueOf.intValue();
                                b132.getClass();
                                com.google.android.gms.common.internal.D.d(str6);
                                if (intValue < 0 || intValue > 65535) {
                                    z8 = false;
                                }
                                com.google.android.gms.common.internal.D.a("Port number must be in the range 0-65535", z8);
                                zzagd.zza(b132.f10922a, str6, intValue);
                                arrayList10.add(0, null);
                                c3.h(arrayList10);
                                return;
                            } catch (Exception e12) {
                                c3.h(s8.k.x(e12));
                                return;
                            }
                        case 7:
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            C0702n c0702n7 = (C0702n) arrayList13.get(0);
                            String str7 = (String) arrayList13.get(1);
                            C0704p c0704p3 = new C0704p(arrayList12, c3, 9);
                            c0692d.getClass();
                            FirebaseAuth b142 = C0692d.b(c0702n7);
                            b142.getClass();
                            com.google.android.gms.common.internal.D.d(str7);
                            b142.f10926e.zza(b142.f10922a, str7, b142.f10932k).addOnCompleteListener(new J5.M(c0704p3, 5));
                            return;
                        case 8:
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            C0702n c0702n8 = (C0702n) arrayList15.get(0);
                            String str8 = (String) arrayList15.get(1);
                            C0704p c0704p4 = new C0704p(arrayList14, c3, 10);
                            c0692d.getClass();
                            FirebaseAuth b15 = C0692d.b(c0702n8);
                            b15.getClass();
                            com.google.android.gms.common.internal.D.d(str8);
                            b15.f10926e.zzb(b15.f10922a, str8, b15.f10932k).addOnCompleteListener(new J5.M(c0704p4, 8));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            C0702n c0702n9 = (C0702n) arrayList17.get(0);
                            String str9 = (String) arrayList17.get(1);
                            String str10 = (String) arrayList17.get(2);
                            C0704p c0704p5 = new C0704p(arrayList16, c3, 11);
                            c0692d.getClass();
                            FirebaseAuth b16 = C0692d.b(c0702n9);
                            b16.getClass();
                            com.google.android.gms.common.internal.D.d(str9);
                            com.google.android.gms.common.internal.D.d(str10);
                            b16.f10926e.zza(b16.f10922a, str9, str10, b16.f10932k).addOnCompleteListener(new J5.M(c0704p5, 11));
                            return;
                        case 10:
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = (ArrayList) obj;
                            C0702n c0702n10 = (C0702n) arrayList19.get(0);
                            String str11 = (String) arrayList19.get(1);
                            String str12 = (String) arrayList19.get(2);
                            C0704p c0704p6 = new C0704p(arrayList18, c3, 12);
                            c0692d.getClass();
                            FirebaseAuth b17 = C0692d.b(c0702n10);
                            b17.getClass();
                            com.google.android.gms.common.internal.D.d(str11);
                            com.google.android.gms.common.internal.D.d(str12);
                            new X4.N(b17, str11, str12, 1).z(b17, b17.f10932k, b17.f10934o).addOnCompleteListener(new J5.M(c0704p6, 16));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList20 = new ArrayList();
                            ArrayList arrayList21 = (ArrayList) obj;
                            C0702n c0702n11 = (C0702n) arrayList21.get(0);
                            String str13 = (String) arrayList21.get(1);
                            String str14 = (String) arrayList21.get(2);
                            C0704p c0704p7 = new C0704p(arrayList20, c3, 1);
                            c0692d.getClass();
                            FirebaseAuth b18 = C0692d.b(c0702n11);
                            b18.getClass();
                            com.google.android.gms.common.internal.D.d(str13);
                            com.google.android.gms.common.internal.D.d(str14);
                            String str15 = b18.f10932k;
                            new X4.H(b18, str13, false, null, str14, str15).z(b18, str15, b18.f10933n).addOnCompleteListener(new J5.M(c0704p7, 4));
                            return;
                        case 12:
                            ArrayList arrayList22 = new ArrayList();
                            C0702n c0702n12 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p8 = new C0704p(arrayList22, c3, 13);
                            c0692d.getClass();
                            FirebaseAuth b19 = C0692d.b(c0702n12);
                            AbstractC0315o abstractC0315o = b19.f10927f;
                            if (abstractC0315o == null || !abstractC0315o.i()) {
                                zza = b19.f10926e.zza(b19.f10922a, new C0308h(b19), b19.f10932k);
                            } else {
                                C0329g c0329g = (C0329g) b19.f10927f;
                                c0329g.f7974w = false;
                                zza = Tasks.forResult(new W(c0329g));
                            }
                            zza.addOnCompleteListener(new J5.M(c0704p8, 13));
                            return;
                        case 13:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map2 = (Map) arrayList24.get(1);
                            C0704p c0704p9 = new C0704p(arrayList23, c3, 14);
                            c0692d.getClass();
                            FirebaseAuth b20 = C0692d.b(c0702n13);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (n2 == null) {
                                throw AbstractC1198l.k();
                            }
                            b20.g(n2).addOnCompleteListener(new J5.M(c0704p9, 9));
                            return;
                        case 14:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            String str16 = (String) arrayList26.get(1);
                            C0704p c0704p10 = new C0704p(arrayList25, c3, 0);
                            c0692d.getClass();
                            FirebaseAuth b21 = C0692d.b(c0702n14);
                            b21.getClass();
                            com.google.android.gms.common.internal.D.d(str16);
                            b21.f10926e.zza(b21.f10922a, str16, b21.f10932k, new C0308h(b21)).addOnCompleteListener(new J5.M(c0704p10, 7));
                            return;
                        case 15:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj;
                            C0702n c0702n15 = (C0702n) arrayList28.get(0);
                            String str17 = (String) arrayList28.get(1);
                            String str18 = (String) arrayList28.get(2);
                            C0704p c0704p11 = new C0704p(arrayList27, c3, 2);
                            c0692d.getClass();
                            FirebaseAuth b22 = C0692d.b(c0702n15);
                            b22.getClass();
                            b22.g(D3.c.H(str17, str18)).addOnCompleteListener(new J5.M(c0704p11, 3));
                            return;
                        case 16:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj;
                            C0702n c0702n16 = (C0702n) arrayList30.get(0);
                            L l = (L) arrayList30.get(1);
                            C0704p c0704p12 = new C0704p(arrayList29, c3, 3);
                            C0692d c0692d5 = c0692d;
                            c0692d5.getClass();
                            FirebaseAuth b23 = C0692d.b(c0702n16);
                            R2.C y8 = E2.e.y(l.f11718a, b23);
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0692d5.f11778c;
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (b23.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, b23, null)) {
                                Y4.z.b(abstractActivityC0918A.getApplicationContext(), b23);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 10));
                            return;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList31 = new ArrayList();
                            C0702n c0702n17 = (C0702n) ((ArrayList) obj).get(0);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b24 = C0692d.b(c0702n17);
                                if (b24.f10927f != null && (map = (Map) C0700l.f11801a.get(c0702n17.f11806a)) != null) {
                                    map.remove(((C0329g) b24.f10927f).f7966b.f7952a);
                                }
                                b24.q();
                                Y4.D d4 = b24.f10943x;
                                if (d4 != null) {
                                    C0334l c0334l = d4.f7898b;
                                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                                }
                                arrayList31.add(0, null);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(s8.k.x(e13));
                                return;
                            }
                        case 18:
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = (ArrayList) obj;
                            C0702n c0702n18 = (C0702n) arrayList33.get(0);
                            String str19 = (String) arrayList33.get(1);
                            C0704p c0704p13 = new C0704p(arrayList32, c3, 4);
                            c0692d.getClass();
                            FirebaseAuth b25 = C0692d.b(c0702n18);
                            b25.getClass();
                            com.google.android.gms.common.internal.D.d(str19);
                            b25.f10926e.zzc(b25.f10922a, str19, b25.f10932k).addOnCompleteListener(new J5.M(c0704p13, 14));
                            return;
                        case 19:
                            ArrayList arrayList34 = new ArrayList();
                            ArrayList arrayList35 = (ArrayList) obj;
                            C0702n c0702n19 = (C0702n) arrayList35.get(0);
                            String str20 = (String) arrayList35.get(1);
                            D d7 = (D) arrayList35.get(2);
                            final C0704p c0704p14 = new C0704p(arrayList34, c3, 5);
                            c0692d.getClass();
                            FirebaseAuth b26 = C0692d.b(c0702n19);
                            if (d7 != null) {
                                final int i102 = 1;
                                b26.d(str20, t2.c.l(d7)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i102) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            } else {
                                b26.getClass();
                                com.google.android.gms.common.internal.D.d(str20);
                                final int i112 = 0;
                                b26.d(str20, null).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i112) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ArrayList arrayList36 = new ArrayList();
                            ArrayList arrayList37 = (ArrayList) obj;
                            C0702n c0702n20 = (C0702n) arrayList37.get(0);
                            String str21 = (String) arrayList37.get(1);
                            D d9 = (D) arrayList37.get(2);
                            C0704p c0704p15 = new C0704p(arrayList36, c3, 6);
                            c0692d.getClass();
                            FirebaseAuth b27 = C0692d.b(c0702n20);
                            C0302b l8 = t2.c.l(d9);
                            b27.getClass();
                            com.google.android.gms.common.internal.D.d(str21);
                            if (!l8.f7540t) {
                                throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
                            }
                            String str22 = b27.f10930i;
                            if (str22 != null) {
                                l8.f7541u = str22;
                            }
                            new X4.P(b27, str21, l8, 1).z(b27, b27.f10932k, b27.m).addOnCompleteListener(new J5.M(c0704p15, 12));
                            return;
                        case 21:
                            C0692d c0692d6 = c0692d;
                            ArrayList arrayList38 = new ArrayList();
                            ArrayList arrayList39 = (ArrayList) obj;
                            C0702n c0702n21 = (C0702n) arrayList39.get(0);
                            String str23 = (String) arrayList39.get(1);
                            c0692d6.getClass();
                            try {
                                FirebaseAuth b28 = C0692d.b(c0702n21);
                                if (str23 == null) {
                                    synchronized (b28.f10929h) {
                                        b28.f10930i = zzaev.zza();
                                    }
                                    arrayList38.add(0, b28.a());
                                    c3.h(arrayList38);
                                    return;
                                }
                                b28.getClass();
                                com.google.android.gms.common.internal.D.d(str23);
                                synchronized (b28.f10929h) {
                                    b28.f10930i = str23;
                                }
                                arrayList38.add(0, b28.a());
                                c3.h(arrayList38);
                                return;
                            } catch (Exception e14) {
                                c3.h(s8.k.x(e14));
                                return;
                            }
                        default:
                            ArrayList arrayList40 = new ArrayList();
                            ArrayList arrayList41 = (ArrayList) obj;
                            C0702n c0702n22 = (C0702n) arrayList41.get(0);
                            G g2 = (G) arrayList41.get(1);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b29 = C0692d.b(c0702n22);
                                b29.f10928g.f7961a = g2.f11698a.booleanValue();
                                Boolean bool = g2.f11702e;
                                C0327e c0327e = b29.f10928g;
                                if (bool != null) {
                                    c0327e.f7962b = bool.booleanValue();
                                }
                                String str24 = g2.f11700c;
                                if (str24 != null && (str = g2.f11701d) != null) {
                                    c0327e.f7963c = str24;
                                    c0327e.f7964d = str;
                                }
                                arrayList40.add(0, null);
                                c3.h(arrayList40);
                                return;
                            } catch (Exception e15) {
                                c3.h(s8.k.x(e15));
                                return;
                            }
                    }
                }
            });
        } else {
            b14.F(null);
        }
        J5.B b15 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.createUserWithEmailAndPassword", (Object) rVar, (Object) null, 16);
        if (c0692d != null) {
            final int i15 = 10;
            b15.F(new Z6.b() { // from class: e7.o
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    Task<W> zza;
                    Task task;
                    Map map;
                    String str;
                    switch (i15) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d2 = c0692d;
                            c0692d2.getClass();
                            try {
                                FirebaseAuth b102 = C0692d.b(c0702n);
                                com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b102, 2);
                                StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_auth/id-token/");
                                Q4.i iVar = b102.f10922a;
                                iVar.b();
                                sb.append(iVar.f5449b);
                                String sb2 = sb.toString();
                                Z6.j jVar = new Z6.j(c0692d2.f11776a, sb2);
                                jVar.a(aVar);
                                c0692d2.f11779d.put(jVar, aVar);
                                arrayList.add(0, sb2);
                                c3.h(arrayList);
                                return;
                            } catch (Exception e9) {
                                c3.h(s8.k.x(e9));
                                return;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            C0702n c0702n2 = (C0702n) arrayList3.get(0);
                            String str2 = (String) arrayList3.get(1);
                            C0704p c0704p = new C0704p(arrayList2, c3, 7);
                            c0692d.getClass();
                            FirebaseAuth b112 = C0692d.b(c0702n2);
                            b112.getClass();
                            com.google.android.gms.common.internal.D.d(str2);
                            b112.f10926e.zzd(b112.f10922a, str2, b112.f10932k).addOnCompleteListener(new J5.M(c0704p, 6));
                            return;
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d3 = c0692d;
                            c0692d3.getClass();
                            try {
                                FirebaseAuth b122 = C0692d.b(c0702n3);
                                com.dexterous.flutterlocalnotifications.a aVar2 = new com.dexterous.flutterlocalnotifications.a(b122, 1);
                                StringBuilder sb3 = new StringBuilder("plugins.flutter.io/firebase_auth/auth-state/");
                                Q4.i iVar2 = b122.f10922a;
                                iVar2.b();
                                sb3.append(iVar2.f5449b);
                                String sb4 = sb3.toString();
                                Z6.j jVar2 = new Z6.j(c0692d3.f11776a, sb4);
                                jVar2.a(aVar2);
                                c0692d3.f11779d.put(jVar2, aVar2);
                                arrayList4.add(0, sb4);
                                c3.h(arrayList4);
                                return;
                            } catch (Exception e10) {
                                c3.h(s8.k.x(e10));
                                return;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            S s5 = (S) arrayList6.get(1);
                            C0692d c0692d4 = c0692d;
                            c0692d4.getClass();
                            try {
                                String str3 = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID().toString();
                                Z6.j jVar3 = new Z6.j(c0692d4.f11776a, str3);
                                String str4 = s5.f11751f;
                                X4.z zVar = null;
                                C0333k c0333k = str4 != null ? (C0333k) C0700l.f11802b.get(str4) : null;
                                String str5 = s5.f11750e;
                                if (str5 != null) {
                                    Iterator it = C0700l.f11803c.keySet().iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = ((C0332j) C0700l.f11803c.get((String) it.next())).h().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                X4.t tVar = (X4.t) it2.next();
                                                if (tVar.a().equals(str5) && (tVar instanceof X4.z)) {
                                                    zVar = (X4.z) tVar;
                                                }
                                            }
                                        }
                                    }
                                }
                                V v9 = new V(c0692d4.f11778c, c0702n4, s5, c0333k, zVar, new f0(20));
                                jVar3.a(v9);
                                c0692d4.f11779d.put(jVar3, v9);
                                arrayList5.add(0, str3);
                                c3.h(arrayList5);
                                return;
                            } catch (Exception e11) {
                                c3.h(s8.k.x(e11));
                                return;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            c0692d.getClass();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p2 = new C0704p(arrayList9, c3, 8);
                            c0692d.getClass();
                            C0692d.b(c0702n5).c().addOnCompleteListener(new J5.M(c0704p2, 15));
                            return;
                        case 6:
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            C0702n c0702n6 = (C0702n) arrayList11.get(0);
                            boolean z8 = true;
                            String str6 = (String) arrayList11.get(1);
                            Number number = (Number) arrayList11.get(2);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0692d.getClass();
                            try {
                                FirebaseAuth b132 = C0692d.b(c0702n6);
                                int intValue = valueOf.intValue();
                                b132.getClass();
                                com.google.android.gms.common.internal.D.d(str6);
                                if (intValue < 0 || intValue > 65535) {
                                    z8 = false;
                                }
                                com.google.android.gms.common.internal.D.a("Port number must be in the range 0-65535", z8);
                                zzagd.zza(b132.f10922a, str6, intValue);
                                arrayList10.add(0, null);
                                c3.h(arrayList10);
                                return;
                            } catch (Exception e12) {
                                c3.h(s8.k.x(e12));
                                return;
                            }
                        case 7:
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            C0702n c0702n7 = (C0702n) arrayList13.get(0);
                            String str7 = (String) arrayList13.get(1);
                            C0704p c0704p3 = new C0704p(arrayList12, c3, 9);
                            c0692d.getClass();
                            FirebaseAuth b142 = C0692d.b(c0702n7);
                            b142.getClass();
                            com.google.android.gms.common.internal.D.d(str7);
                            b142.f10926e.zza(b142.f10922a, str7, b142.f10932k).addOnCompleteListener(new J5.M(c0704p3, 5));
                            return;
                        case 8:
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            C0702n c0702n8 = (C0702n) arrayList15.get(0);
                            String str8 = (String) arrayList15.get(1);
                            C0704p c0704p4 = new C0704p(arrayList14, c3, 10);
                            c0692d.getClass();
                            FirebaseAuth b152 = C0692d.b(c0702n8);
                            b152.getClass();
                            com.google.android.gms.common.internal.D.d(str8);
                            b152.f10926e.zzb(b152.f10922a, str8, b152.f10932k).addOnCompleteListener(new J5.M(c0704p4, 8));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            C0702n c0702n9 = (C0702n) arrayList17.get(0);
                            String str9 = (String) arrayList17.get(1);
                            String str10 = (String) arrayList17.get(2);
                            C0704p c0704p5 = new C0704p(arrayList16, c3, 11);
                            c0692d.getClass();
                            FirebaseAuth b16 = C0692d.b(c0702n9);
                            b16.getClass();
                            com.google.android.gms.common.internal.D.d(str9);
                            com.google.android.gms.common.internal.D.d(str10);
                            b16.f10926e.zza(b16.f10922a, str9, str10, b16.f10932k).addOnCompleteListener(new J5.M(c0704p5, 11));
                            return;
                        case 10:
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = (ArrayList) obj;
                            C0702n c0702n10 = (C0702n) arrayList19.get(0);
                            String str11 = (String) arrayList19.get(1);
                            String str12 = (String) arrayList19.get(2);
                            C0704p c0704p6 = new C0704p(arrayList18, c3, 12);
                            c0692d.getClass();
                            FirebaseAuth b17 = C0692d.b(c0702n10);
                            b17.getClass();
                            com.google.android.gms.common.internal.D.d(str11);
                            com.google.android.gms.common.internal.D.d(str12);
                            new X4.N(b17, str11, str12, 1).z(b17, b17.f10932k, b17.f10934o).addOnCompleteListener(new J5.M(c0704p6, 16));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList20 = new ArrayList();
                            ArrayList arrayList21 = (ArrayList) obj;
                            C0702n c0702n11 = (C0702n) arrayList21.get(0);
                            String str13 = (String) arrayList21.get(1);
                            String str14 = (String) arrayList21.get(2);
                            C0704p c0704p7 = new C0704p(arrayList20, c3, 1);
                            c0692d.getClass();
                            FirebaseAuth b18 = C0692d.b(c0702n11);
                            b18.getClass();
                            com.google.android.gms.common.internal.D.d(str13);
                            com.google.android.gms.common.internal.D.d(str14);
                            String str15 = b18.f10932k;
                            new X4.H(b18, str13, false, null, str14, str15).z(b18, str15, b18.f10933n).addOnCompleteListener(new J5.M(c0704p7, 4));
                            return;
                        case 12:
                            ArrayList arrayList22 = new ArrayList();
                            C0702n c0702n12 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p8 = new C0704p(arrayList22, c3, 13);
                            c0692d.getClass();
                            FirebaseAuth b19 = C0692d.b(c0702n12);
                            AbstractC0315o abstractC0315o = b19.f10927f;
                            if (abstractC0315o == null || !abstractC0315o.i()) {
                                zza = b19.f10926e.zza(b19.f10922a, new C0308h(b19), b19.f10932k);
                            } else {
                                C0329g c0329g = (C0329g) b19.f10927f;
                                c0329g.f7974w = false;
                                zza = Tasks.forResult(new W(c0329g));
                            }
                            zza.addOnCompleteListener(new J5.M(c0704p8, 13));
                            return;
                        case 13:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map2 = (Map) arrayList24.get(1);
                            C0704p c0704p9 = new C0704p(arrayList23, c3, 14);
                            c0692d.getClass();
                            FirebaseAuth b20 = C0692d.b(c0702n13);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (n2 == null) {
                                throw AbstractC1198l.k();
                            }
                            b20.g(n2).addOnCompleteListener(new J5.M(c0704p9, 9));
                            return;
                        case 14:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            String str16 = (String) arrayList26.get(1);
                            C0704p c0704p10 = new C0704p(arrayList25, c3, 0);
                            c0692d.getClass();
                            FirebaseAuth b21 = C0692d.b(c0702n14);
                            b21.getClass();
                            com.google.android.gms.common.internal.D.d(str16);
                            b21.f10926e.zza(b21.f10922a, str16, b21.f10932k, new C0308h(b21)).addOnCompleteListener(new J5.M(c0704p10, 7));
                            return;
                        case 15:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj;
                            C0702n c0702n15 = (C0702n) arrayList28.get(0);
                            String str17 = (String) arrayList28.get(1);
                            String str18 = (String) arrayList28.get(2);
                            C0704p c0704p11 = new C0704p(arrayList27, c3, 2);
                            c0692d.getClass();
                            FirebaseAuth b22 = C0692d.b(c0702n15);
                            b22.getClass();
                            b22.g(D3.c.H(str17, str18)).addOnCompleteListener(new J5.M(c0704p11, 3));
                            return;
                        case 16:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj;
                            C0702n c0702n16 = (C0702n) arrayList30.get(0);
                            L l = (L) arrayList30.get(1);
                            C0704p c0704p12 = new C0704p(arrayList29, c3, 3);
                            C0692d c0692d5 = c0692d;
                            c0692d5.getClass();
                            FirebaseAuth b23 = C0692d.b(c0702n16);
                            R2.C y8 = E2.e.y(l.f11718a, b23);
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0692d5.f11778c;
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (b23.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, b23, null)) {
                                Y4.z.b(abstractActivityC0918A.getApplicationContext(), b23);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 10));
                            return;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList31 = new ArrayList();
                            C0702n c0702n17 = (C0702n) ((ArrayList) obj).get(0);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b24 = C0692d.b(c0702n17);
                                if (b24.f10927f != null && (map = (Map) C0700l.f11801a.get(c0702n17.f11806a)) != null) {
                                    map.remove(((C0329g) b24.f10927f).f7966b.f7952a);
                                }
                                b24.q();
                                Y4.D d4 = b24.f10943x;
                                if (d4 != null) {
                                    C0334l c0334l = d4.f7898b;
                                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                                }
                                arrayList31.add(0, null);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(s8.k.x(e13));
                                return;
                            }
                        case 18:
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = (ArrayList) obj;
                            C0702n c0702n18 = (C0702n) arrayList33.get(0);
                            String str19 = (String) arrayList33.get(1);
                            C0704p c0704p13 = new C0704p(arrayList32, c3, 4);
                            c0692d.getClass();
                            FirebaseAuth b25 = C0692d.b(c0702n18);
                            b25.getClass();
                            com.google.android.gms.common.internal.D.d(str19);
                            b25.f10926e.zzc(b25.f10922a, str19, b25.f10932k).addOnCompleteListener(new J5.M(c0704p13, 14));
                            return;
                        case 19:
                            ArrayList arrayList34 = new ArrayList();
                            ArrayList arrayList35 = (ArrayList) obj;
                            C0702n c0702n19 = (C0702n) arrayList35.get(0);
                            String str20 = (String) arrayList35.get(1);
                            D d7 = (D) arrayList35.get(2);
                            final C0704p c0704p14 = new C0704p(arrayList34, c3, 5);
                            c0692d.getClass();
                            FirebaseAuth b26 = C0692d.b(c0702n19);
                            if (d7 != null) {
                                final int i102 = 1;
                                b26.d(str20, t2.c.l(d7)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i102) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            } else {
                                b26.getClass();
                                com.google.android.gms.common.internal.D.d(str20);
                                final int i112 = 0;
                                b26.d(str20, null).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i112) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ArrayList arrayList36 = new ArrayList();
                            ArrayList arrayList37 = (ArrayList) obj;
                            C0702n c0702n20 = (C0702n) arrayList37.get(0);
                            String str21 = (String) arrayList37.get(1);
                            D d9 = (D) arrayList37.get(2);
                            C0704p c0704p15 = new C0704p(arrayList36, c3, 6);
                            c0692d.getClass();
                            FirebaseAuth b27 = C0692d.b(c0702n20);
                            C0302b l8 = t2.c.l(d9);
                            b27.getClass();
                            com.google.android.gms.common.internal.D.d(str21);
                            if (!l8.f7540t) {
                                throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
                            }
                            String str22 = b27.f10930i;
                            if (str22 != null) {
                                l8.f7541u = str22;
                            }
                            new X4.P(b27, str21, l8, 1).z(b27, b27.f10932k, b27.m).addOnCompleteListener(new J5.M(c0704p15, 12));
                            return;
                        case 21:
                            C0692d c0692d6 = c0692d;
                            ArrayList arrayList38 = new ArrayList();
                            ArrayList arrayList39 = (ArrayList) obj;
                            C0702n c0702n21 = (C0702n) arrayList39.get(0);
                            String str23 = (String) arrayList39.get(1);
                            c0692d6.getClass();
                            try {
                                FirebaseAuth b28 = C0692d.b(c0702n21);
                                if (str23 == null) {
                                    synchronized (b28.f10929h) {
                                        b28.f10930i = zzaev.zza();
                                    }
                                    arrayList38.add(0, b28.a());
                                    c3.h(arrayList38);
                                    return;
                                }
                                b28.getClass();
                                com.google.android.gms.common.internal.D.d(str23);
                                synchronized (b28.f10929h) {
                                    b28.f10930i = str23;
                                }
                                arrayList38.add(0, b28.a());
                                c3.h(arrayList38);
                                return;
                            } catch (Exception e14) {
                                c3.h(s8.k.x(e14));
                                return;
                            }
                        default:
                            ArrayList arrayList40 = new ArrayList();
                            ArrayList arrayList41 = (ArrayList) obj;
                            C0702n c0702n22 = (C0702n) arrayList41.get(0);
                            G g2 = (G) arrayList41.get(1);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b29 = C0692d.b(c0702n22);
                                b29.f10928g.f7961a = g2.f11698a.booleanValue();
                                Boolean bool = g2.f11702e;
                                C0327e c0327e = b29.f10928g;
                                if (bool != null) {
                                    c0327e.f7962b = bool.booleanValue();
                                }
                                String str24 = g2.f11700c;
                                if (str24 != null && (str = g2.f11701d) != null) {
                                    c0327e.f7963c = str24;
                                    c0327e.f7964d = str;
                                }
                                arrayList40.add(0, null);
                                c3.h(arrayList40);
                                return;
                            } catch (Exception e15) {
                                c3.h(s8.k.x(e15));
                                return;
                            }
                    }
                }
            });
        } else {
            b15.F(null);
        }
        J5.B b16 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.signInAnonymously", (Object) rVar, (Object) null, 16);
        if (c0692d != null) {
            final int i16 = 12;
            b16.F(new Z6.b() { // from class: e7.o
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    Task<W> zza;
                    Task task;
                    Map map;
                    String str;
                    switch (i16) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d2 = c0692d;
                            c0692d2.getClass();
                            try {
                                FirebaseAuth b102 = C0692d.b(c0702n);
                                com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b102, 2);
                                StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_auth/id-token/");
                                Q4.i iVar = b102.f10922a;
                                iVar.b();
                                sb.append(iVar.f5449b);
                                String sb2 = sb.toString();
                                Z6.j jVar = new Z6.j(c0692d2.f11776a, sb2);
                                jVar.a(aVar);
                                c0692d2.f11779d.put(jVar, aVar);
                                arrayList.add(0, sb2);
                                c3.h(arrayList);
                                return;
                            } catch (Exception e9) {
                                c3.h(s8.k.x(e9));
                                return;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            C0702n c0702n2 = (C0702n) arrayList3.get(0);
                            String str2 = (String) arrayList3.get(1);
                            C0704p c0704p = new C0704p(arrayList2, c3, 7);
                            c0692d.getClass();
                            FirebaseAuth b112 = C0692d.b(c0702n2);
                            b112.getClass();
                            com.google.android.gms.common.internal.D.d(str2);
                            b112.f10926e.zzd(b112.f10922a, str2, b112.f10932k).addOnCompleteListener(new J5.M(c0704p, 6));
                            return;
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d3 = c0692d;
                            c0692d3.getClass();
                            try {
                                FirebaseAuth b122 = C0692d.b(c0702n3);
                                com.dexterous.flutterlocalnotifications.a aVar2 = new com.dexterous.flutterlocalnotifications.a(b122, 1);
                                StringBuilder sb3 = new StringBuilder("plugins.flutter.io/firebase_auth/auth-state/");
                                Q4.i iVar2 = b122.f10922a;
                                iVar2.b();
                                sb3.append(iVar2.f5449b);
                                String sb4 = sb3.toString();
                                Z6.j jVar2 = new Z6.j(c0692d3.f11776a, sb4);
                                jVar2.a(aVar2);
                                c0692d3.f11779d.put(jVar2, aVar2);
                                arrayList4.add(0, sb4);
                                c3.h(arrayList4);
                                return;
                            } catch (Exception e10) {
                                c3.h(s8.k.x(e10));
                                return;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            S s5 = (S) arrayList6.get(1);
                            C0692d c0692d4 = c0692d;
                            c0692d4.getClass();
                            try {
                                String str3 = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID().toString();
                                Z6.j jVar3 = new Z6.j(c0692d4.f11776a, str3);
                                String str4 = s5.f11751f;
                                X4.z zVar = null;
                                C0333k c0333k = str4 != null ? (C0333k) C0700l.f11802b.get(str4) : null;
                                String str5 = s5.f11750e;
                                if (str5 != null) {
                                    Iterator it = C0700l.f11803c.keySet().iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = ((C0332j) C0700l.f11803c.get((String) it.next())).h().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                X4.t tVar = (X4.t) it2.next();
                                                if (tVar.a().equals(str5) && (tVar instanceof X4.z)) {
                                                    zVar = (X4.z) tVar;
                                                }
                                            }
                                        }
                                    }
                                }
                                V v9 = new V(c0692d4.f11778c, c0702n4, s5, c0333k, zVar, new f0(20));
                                jVar3.a(v9);
                                c0692d4.f11779d.put(jVar3, v9);
                                arrayList5.add(0, str3);
                                c3.h(arrayList5);
                                return;
                            } catch (Exception e11) {
                                c3.h(s8.k.x(e11));
                                return;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            c0692d.getClass();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p2 = new C0704p(arrayList9, c3, 8);
                            c0692d.getClass();
                            C0692d.b(c0702n5).c().addOnCompleteListener(new J5.M(c0704p2, 15));
                            return;
                        case 6:
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            C0702n c0702n6 = (C0702n) arrayList11.get(0);
                            boolean z8 = true;
                            String str6 = (String) arrayList11.get(1);
                            Number number = (Number) arrayList11.get(2);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0692d.getClass();
                            try {
                                FirebaseAuth b132 = C0692d.b(c0702n6);
                                int intValue = valueOf.intValue();
                                b132.getClass();
                                com.google.android.gms.common.internal.D.d(str6);
                                if (intValue < 0 || intValue > 65535) {
                                    z8 = false;
                                }
                                com.google.android.gms.common.internal.D.a("Port number must be in the range 0-65535", z8);
                                zzagd.zza(b132.f10922a, str6, intValue);
                                arrayList10.add(0, null);
                                c3.h(arrayList10);
                                return;
                            } catch (Exception e12) {
                                c3.h(s8.k.x(e12));
                                return;
                            }
                        case 7:
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            C0702n c0702n7 = (C0702n) arrayList13.get(0);
                            String str7 = (String) arrayList13.get(1);
                            C0704p c0704p3 = new C0704p(arrayList12, c3, 9);
                            c0692d.getClass();
                            FirebaseAuth b142 = C0692d.b(c0702n7);
                            b142.getClass();
                            com.google.android.gms.common.internal.D.d(str7);
                            b142.f10926e.zza(b142.f10922a, str7, b142.f10932k).addOnCompleteListener(new J5.M(c0704p3, 5));
                            return;
                        case 8:
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            C0702n c0702n8 = (C0702n) arrayList15.get(0);
                            String str8 = (String) arrayList15.get(1);
                            C0704p c0704p4 = new C0704p(arrayList14, c3, 10);
                            c0692d.getClass();
                            FirebaseAuth b152 = C0692d.b(c0702n8);
                            b152.getClass();
                            com.google.android.gms.common.internal.D.d(str8);
                            b152.f10926e.zzb(b152.f10922a, str8, b152.f10932k).addOnCompleteListener(new J5.M(c0704p4, 8));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            C0702n c0702n9 = (C0702n) arrayList17.get(0);
                            String str9 = (String) arrayList17.get(1);
                            String str10 = (String) arrayList17.get(2);
                            C0704p c0704p5 = new C0704p(arrayList16, c3, 11);
                            c0692d.getClass();
                            FirebaseAuth b162 = C0692d.b(c0702n9);
                            b162.getClass();
                            com.google.android.gms.common.internal.D.d(str9);
                            com.google.android.gms.common.internal.D.d(str10);
                            b162.f10926e.zza(b162.f10922a, str9, str10, b162.f10932k).addOnCompleteListener(new J5.M(c0704p5, 11));
                            return;
                        case 10:
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = (ArrayList) obj;
                            C0702n c0702n10 = (C0702n) arrayList19.get(0);
                            String str11 = (String) arrayList19.get(1);
                            String str12 = (String) arrayList19.get(2);
                            C0704p c0704p6 = new C0704p(arrayList18, c3, 12);
                            c0692d.getClass();
                            FirebaseAuth b17 = C0692d.b(c0702n10);
                            b17.getClass();
                            com.google.android.gms.common.internal.D.d(str11);
                            com.google.android.gms.common.internal.D.d(str12);
                            new X4.N(b17, str11, str12, 1).z(b17, b17.f10932k, b17.f10934o).addOnCompleteListener(new J5.M(c0704p6, 16));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList20 = new ArrayList();
                            ArrayList arrayList21 = (ArrayList) obj;
                            C0702n c0702n11 = (C0702n) arrayList21.get(0);
                            String str13 = (String) arrayList21.get(1);
                            String str14 = (String) arrayList21.get(2);
                            C0704p c0704p7 = new C0704p(arrayList20, c3, 1);
                            c0692d.getClass();
                            FirebaseAuth b18 = C0692d.b(c0702n11);
                            b18.getClass();
                            com.google.android.gms.common.internal.D.d(str13);
                            com.google.android.gms.common.internal.D.d(str14);
                            String str15 = b18.f10932k;
                            new X4.H(b18, str13, false, null, str14, str15).z(b18, str15, b18.f10933n).addOnCompleteListener(new J5.M(c0704p7, 4));
                            return;
                        case 12:
                            ArrayList arrayList22 = new ArrayList();
                            C0702n c0702n12 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p8 = new C0704p(arrayList22, c3, 13);
                            c0692d.getClass();
                            FirebaseAuth b19 = C0692d.b(c0702n12);
                            AbstractC0315o abstractC0315o = b19.f10927f;
                            if (abstractC0315o == null || !abstractC0315o.i()) {
                                zza = b19.f10926e.zza(b19.f10922a, new C0308h(b19), b19.f10932k);
                            } else {
                                C0329g c0329g = (C0329g) b19.f10927f;
                                c0329g.f7974w = false;
                                zza = Tasks.forResult(new W(c0329g));
                            }
                            zza.addOnCompleteListener(new J5.M(c0704p8, 13));
                            return;
                        case 13:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map2 = (Map) arrayList24.get(1);
                            C0704p c0704p9 = new C0704p(arrayList23, c3, 14);
                            c0692d.getClass();
                            FirebaseAuth b20 = C0692d.b(c0702n13);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (n2 == null) {
                                throw AbstractC1198l.k();
                            }
                            b20.g(n2).addOnCompleteListener(new J5.M(c0704p9, 9));
                            return;
                        case 14:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            String str16 = (String) arrayList26.get(1);
                            C0704p c0704p10 = new C0704p(arrayList25, c3, 0);
                            c0692d.getClass();
                            FirebaseAuth b21 = C0692d.b(c0702n14);
                            b21.getClass();
                            com.google.android.gms.common.internal.D.d(str16);
                            b21.f10926e.zza(b21.f10922a, str16, b21.f10932k, new C0308h(b21)).addOnCompleteListener(new J5.M(c0704p10, 7));
                            return;
                        case 15:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj;
                            C0702n c0702n15 = (C0702n) arrayList28.get(0);
                            String str17 = (String) arrayList28.get(1);
                            String str18 = (String) arrayList28.get(2);
                            C0704p c0704p11 = new C0704p(arrayList27, c3, 2);
                            c0692d.getClass();
                            FirebaseAuth b22 = C0692d.b(c0702n15);
                            b22.getClass();
                            b22.g(D3.c.H(str17, str18)).addOnCompleteListener(new J5.M(c0704p11, 3));
                            return;
                        case 16:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj;
                            C0702n c0702n16 = (C0702n) arrayList30.get(0);
                            L l = (L) arrayList30.get(1);
                            C0704p c0704p12 = new C0704p(arrayList29, c3, 3);
                            C0692d c0692d5 = c0692d;
                            c0692d5.getClass();
                            FirebaseAuth b23 = C0692d.b(c0702n16);
                            R2.C y8 = E2.e.y(l.f11718a, b23);
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0692d5.f11778c;
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (b23.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, b23, null)) {
                                Y4.z.b(abstractActivityC0918A.getApplicationContext(), b23);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 10));
                            return;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList31 = new ArrayList();
                            C0702n c0702n17 = (C0702n) ((ArrayList) obj).get(0);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b24 = C0692d.b(c0702n17);
                                if (b24.f10927f != null && (map = (Map) C0700l.f11801a.get(c0702n17.f11806a)) != null) {
                                    map.remove(((C0329g) b24.f10927f).f7966b.f7952a);
                                }
                                b24.q();
                                Y4.D d4 = b24.f10943x;
                                if (d4 != null) {
                                    C0334l c0334l = d4.f7898b;
                                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                                }
                                arrayList31.add(0, null);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(s8.k.x(e13));
                                return;
                            }
                        case 18:
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = (ArrayList) obj;
                            C0702n c0702n18 = (C0702n) arrayList33.get(0);
                            String str19 = (String) arrayList33.get(1);
                            C0704p c0704p13 = new C0704p(arrayList32, c3, 4);
                            c0692d.getClass();
                            FirebaseAuth b25 = C0692d.b(c0702n18);
                            b25.getClass();
                            com.google.android.gms.common.internal.D.d(str19);
                            b25.f10926e.zzc(b25.f10922a, str19, b25.f10932k).addOnCompleteListener(new J5.M(c0704p13, 14));
                            return;
                        case 19:
                            ArrayList arrayList34 = new ArrayList();
                            ArrayList arrayList35 = (ArrayList) obj;
                            C0702n c0702n19 = (C0702n) arrayList35.get(0);
                            String str20 = (String) arrayList35.get(1);
                            D d7 = (D) arrayList35.get(2);
                            final C0704p c0704p14 = new C0704p(arrayList34, c3, 5);
                            c0692d.getClass();
                            FirebaseAuth b26 = C0692d.b(c0702n19);
                            if (d7 != null) {
                                final int i102 = 1;
                                b26.d(str20, t2.c.l(d7)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i102) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            } else {
                                b26.getClass();
                                com.google.android.gms.common.internal.D.d(str20);
                                final int i112 = 0;
                                b26.d(str20, null).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i112) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ArrayList arrayList36 = new ArrayList();
                            ArrayList arrayList37 = (ArrayList) obj;
                            C0702n c0702n20 = (C0702n) arrayList37.get(0);
                            String str21 = (String) arrayList37.get(1);
                            D d9 = (D) arrayList37.get(2);
                            C0704p c0704p15 = new C0704p(arrayList36, c3, 6);
                            c0692d.getClass();
                            FirebaseAuth b27 = C0692d.b(c0702n20);
                            C0302b l8 = t2.c.l(d9);
                            b27.getClass();
                            com.google.android.gms.common.internal.D.d(str21);
                            if (!l8.f7540t) {
                                throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
                            }
                            String str22 = b27.f10930i;
                            if (str22 != null) {
                                l8.f7541u = str22;
                            }
                            new X4.P(b27, str21, l8, 1).z(b27, b27.f10932k, b27.m).addOnCompleteListener(new J5.M(c0704p15, 12));
                            return;
                        case 21:
                            C0692d c0692d6 = c0692d;
                            ArrayList arrayList38 = new ArrayList();
                            ArrayList arrayList39 = (ArrayList) obj;
                            C0702n c0702n21 = (C0702n) arrayList39.get(0);
                            String str23 = (String) arrayList39.get(1);
                            c0692d6.getClass();
                            try {
                                FirebaseAuth b28 = C0692d.b(c0702n21);
                                if (str23 == null) {
                                    synchronized (b28.f10929h) {
                                        b28.f10930i = zzaev.zza();
                                    }
                                    arrayList38.add(0, b28.a());
                                    c3.h(arrayList38);
                                    return;
                                }
                                b28.getClass();
                                com.google.android.gms.common.internal.D.d(str23);
                                synchronized (b28.f10929h) {
                                    b28.f10930i = str23;
                                }
                                arrayList38.add(0, b28.a());
                                c3.h(arrayList38);
                                return;
                            } catch (Exception e14) {
                                c3.h(s8.k.x(e14));
                                return;
                            }
                        default:
                            ArrayList arrayList40 = new ArrayList();
                            ArrayList arrayList41 = (ArrayList) obj;
                            C0702n c0702n22 = (C0702n) arrayList41.get(0);
                            G g2 = (G) arrayList41.get(1);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b29 = C0692d.b(c0702n22);
                                b29.f10928g.f7961a = g2.f11698a.booleanValue();
                                Boolean bool = g2.f11702e;
                                C0327e c0327e = b29.f10928g;
                                if (bool != null) {
                                    c0327e.f7962b = bool.booleanValue();
                                }
                                String str24 = g2.f11700c;
                                if (str24 != null && (str = g2.f11701d) != null) {
                                    c0327e.f7963c = str24;
                                    c0327e.f7964d = str;
                                }
                                arrayList40.add(0, null);
                                c3.h(arrayList40);
                                return;
                            } catch (Exception e15) {
                                c3.h(s8.k.x(e15));
                                return;
                            }
                    }
                }
            });
        } else {
            b16.F(null);
        }
        J5.B b17 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.signInWithCredential", (Object) rVar, (Object) null, 16);
        if (c0692d != null) {
            final int i17 = 13;
            b17.F(new Z6.b() { // from class: e7.o
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    Task<W> zza;
                    Task task;
                    Map map;
                    String str;
                    switch (i17) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d2 = c0692d;
                            c0692d2.getClass();
                            try {
                                FirebaseAuth b102 = C0692d.b(c0702n);
                                com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b102, 2);
                                StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_auth/id-token/");
                                Q4.i iVar = b102.f10922a;
                                iVar.b();
                                sb.append(iVar.f5449b);
                                String sb2 = sb.toString();
                                Z6.j jVar = new Z6.j(c0692d2.f11776a, sb2);
                                jVar.a(aVar);
                                c0692d2.f11779d.put(jVar, aVar);
                                arrayList.add(0, sb2);
                                c3.h(arrayList);
                                return;
                            } catch (Exception e9) {
                                c3.h(s8.k.x(e9));
                                return;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            C0702n c0702n2 = (C0702n) arrayList3.get(0);
                            String str2 = (String) arrayList3.get(1);
                            C0704p c0704p = new C0704p(arrayList2, c3, 7);
                            c0692d.getClass();
                            FirebaseAuth b112 = C0692d.b(c0702n2);
                            b112.getClass();
                            com.google.android.gms.common.internal.D.d(str2);
                            b112.f10926e.zzd(b112.f10922a, str2, b112.f10932k).addOnCompleteListener(new J5.M(c0704p, 6));
                            return;
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d3 = c0692d;
                            c0692d3.getClass();
                            try {
                                FirebaseAuth b122 = C0692d.b(c0702n3);
                                com.dexterous.flutterlocalnotifications.a aVar2 = new com.dexterous.flutterlocalnotifications.a(b122, 1);
                                StringBuilder sb3 = new StringBuilder("plugins.flutter.io/firebase_auth/auth-state/");
                                Q4.i iVar2 = b122.f10922a;
                                iVar2.b();
                                sb3.append(iVar2.f5449b);
                                String sb4 = sb3.toString();
                                Z6.j jVar2 = new Z6.j(c0692d3.f11776a, sb4);
                                jVar2.a(aVar2);
                                c0692d3.f11779d.put(jVar2, aVar2);
                                arrayList4.add(0, sb4);
                                c3.h(arrayList4);
                                return;
                            } catch (Exception e10) {
                                c3.h(s8.k.x(e10));
                                return;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            S s5 = (S) arrayList6.get(1);
                            C0692d c0692d4 = c0692d;
                            c0692d4.getClass();
                            try {
                                String str3 = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID().toString();
                                Z6.j jVar3 = new Z6.j(c0692d4.f11776a, str3);
                                String str4 = s5.f11751f;
                                X4.z zVar = null;
                                C0333k c0333k = str4 != null ? (C0333k) C0700l.f11802b.get(str4) : null;
                                String str5 = s5.f11750e;
                                if (str5 != null) {
                                    Iterator it = C0700l.f11803c.keySet().iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = ((C0332j) C0700l.f11803c.get((String) it.next())).h().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                X4.t tVar = (X4.t) it2.next();
                                                if (tVar.a().equals(str5) && (tVar instanceof X4.z)) {
                                                    zVar = (X4.z) tVar;
                                                }
                                            }
                                        }
                                    }
                                }
                                V v9 = new V(c0692d4.f11778c, c0702n4, s5, c0333k, zVar, new f0(20));
                                jVar3.a(v9);
                                c0692d4.f11779d.put(jVar3, v9);
                                arrayList5.add(0, str3);
                                c3.h(arrayList5);
                                return;
                            } catch (Exception e11) {
                                c3.h(s8.k.x(e11));
                                return;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            c0692d.getClass();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p2 = new C0704p(arrayList9, c3, 8);
                            c0692d.getClass();
                            C0692d.b(c0702n5).c().addOnCompleteListener(new J5.M(c0704p2, 15));
                            return;
                        case 6:
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            C0702n c0702n6 = (C0702n) arrayList11.get(0);
                            boolean z8 = true;
                            String str6 = (String) arrayList11.get(1);
                            Number number = (Number) arrayList11.get(2);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0692d.getClass();
                            try {
                                FirebaseAuth b132 = C0692d.b(c0702n6);
                                int intValue = valueOf.intValue();
                                b132.getClass();
                                com.google.android.gms.common.internal.D.d(str6);
                                if (intValue < 0 || intValue > 65535) {
                                    z8 = false;
                                }
                                com.google.android.gms.common.internal.D.a("Port number must be in the range 0-65535", z8);
                                zzagd.zza(b132.f10922a, str6, intValue);
                                arrayList10.add(0, null);
                                c3.h(arrayList10);
                                return;
                            } catch (Exception e12) {
                                c3.h(s8.k.x(e12));
                                return;
                            }
                        case 7:
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            C0702n c0702n7 = (C0702n) arrayList13.get(0);
                            String str7 = (String) arrayList13.get(1);
                            C0704p c0704p3 = new C0704p(arrayList12, c3, 9);
                            c0692d.getClass();
                            FirebaseAuth b142 = C0692d.b(c0702n7);
                            b142.getClass();
                            com.google.android.gms.common.internal.D.d(str7);
                            b142.f10926e.zza(b142.f10922a, str7, b142.f10932k).addOnCompleteListener(new J5.M(c0704p3, 5));
                            return;
                        case 8:
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            C0702n c0702n8 = (C0702n) arrayList15.get(0);
                            String str8 = (String) arrayList15.get(1);
                            C0704p c0704p4 = new C0704p(arrayList14, c3, 10);
                            c0692d.getClass();
                            FirebaseAuth b152 = C0692d.b(c0702n8);
                            b152.getClass();
                            com.google.android.gms.common.internal.D.d(str8);
                            b152.f10926e.zzb(b152.f10922a, str8, b152.f10932k).addOnCompleteListener(new J5.M(c0704p4, 8));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            C0702n c0702n9 = (C0702n) arrayList17.get(0);
                            String str9 = (String) arrayList17.get(1);
                            String str10 = (String) arrayList17.get(2);
                            C0704p c0704p5 = new C0704p(arrayList16, c3, 11);
                            c0692d.getClass();
                            FirebaseAuth b162 = C0692d.b(c0702n9);
                            b162.getClass();
                            com.google.android.gms.common.internal.D.d(str9);
                            com.google.android.gms.common.internal.D.d(str10);
                            b162.f10926e.zza(b162.f10922a, str9, str10, b162.f10932k).addOnCompleteListener(new J5.M(c0704p5, 11));
                            return;
                        case 10:
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = (ArrayList) obj;
                            C0702n c0702n10 = (C0702n) arrayList19.get(0);
                            String str11 = (String) arrayList19.get(1);
                            String str12 = (String) arrayList19.get(2);
                            C0704p c0704p6 = new C0704p(arrayList18, c3, 12);
                            c0692d.getClass();
                            FirebaseAuth b172 = C0692d.b(c0702n10);
                            b172.getClass();
                            com.google.android.gms.common.internal.D.d(str11);
                            com.google.android.gms.common.internal.D.d(str12);
                            new X4.N(b172, str11, str12, 1).z(b172, b172.f10932k, b172.f10934o).addOnCompleteListener(new J5.M(c0704p6, 16));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList20 = new ArrayList();
                            ArrayList arrayList21 = (ArrayList) obj;
                            C0702n c0702n11 = (C0702n) arrayList21.get(0);
                            String str13 = (String) arrayList21.get(1);
                            String str14 = (String) arrayList21.get(2);
                            C0704p c0704p7 = new C0704p(arrayList20, c3, 1);
                            c0692d.getClass();
                            FirebaseAuth b18 = C0692d.b(c0702n11);
                            b18.getClass();
                            com.google.android.gms.common.internal.D.d(str13);
                            com.google.android.gms.common.internal.D.d(str14);
                            String str15 = b18.f10932k;
                            new X4.H(b18, str13, false, null, str14, str15).z(b18, str15, b18.f10933n).addOnCompleteListener(new J5.M(c0704p7, 4));
                            return;
                        case 12:
                            ArrayList arrayList22 = new ArrayList();
                            C0702n c0702n12 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p8 = new C0704p(arrayList22, c3, 13);
                            c0692d.getClass();
                            FirebaseAuth b19 = C0692d.b(c0702n12);
                            AbstractC0315o abstractC0315o = b19.f10927f;
                            if (abstractC0315o == null || !abstractC0315o.i()) {
                                zza = b19.f10926e.zza(b19.f10922a, new C0308h(b19), b19.f10932k);
                            } else {
                                C0329g c0329g = (C0329g) b19.f10927f;
                                c0329g.f7974w = false;
                                zza = Tasks.forResult(new W(c0329g));
                            }
                            zza.addOnCompleteListener(new J5.M(c0704p8, 13));
                            return;
                        case 13:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map2 = (Map) arrayList24.get(1);
                            C0704p c0704p9 = new C0704p(arrayList23, c3, 14);
                            c0692d.getClass();
                            FirebaseAuth b20 = C0692d.b(c0702n13);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (n2 == null) {
                                throw AbstractC1198l.k();
                            }
                            b20.g(n2).addOnCompleteListener(new J5.M(c0704p9, 9));
                            return;
                        case 14:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            String str16 = (String) arrayList26.get(1);
                            C0704p c0704p10 = new C0704p(arrayList25, c3, 0);
                            c0692d.getClass();
                            FirebaseAuth b21 = C0692d.b(c0702n14);
                            b21.getClass();
                            com.google.android.gms.common.internal.D.d(str16);
                            b21.f10926e.zza(b21.f10922a, str16, b21.f10932k, new C0308h(b21)).addOnCompleteListener(new J5.M(c0704p10, 7));
                            return;
                        case 15:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj;
                            C0702n c0702n15 = (C0702n) arrayList28.get(0);
                            String str17 = (String) arrayList28.get(1);
                            String str18 = (String) arrayList28.get(2);
                            C0704p c0704p11 = new C0704p(arrayList27, c3, 2);
                            c0692d.getClass();
                            FirebaseAuth b22 = C0692d.b(c0702n15);
                            b22.getClass();
                            b22.g(D3.c.H(str17, str18)).addOnCompleteListener(new J5.M(c0704p11, 3));
                            return;
                        case 16:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj;
                            C0702n c0702n16 = (C0702n) arrayList30.get(0);
                            L l = (L) arrayList30.get(1);
                            C0704p c0704p12 = new C0704p(arrayList29, c3, 3);
                            C0692d c0692d5 = c0692d;
                            c0692d5.getClass();
                            FirebaseAuth b23 = C0692d.b(c0702n16);
                            R2.C y8 = E2.e.y(l.f11718a, b23);
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0692d5.f11778c;
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (b23.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, b23, null)) {
                                Y4.z.b(abstractActivityC0918A.getApplicationContext(), b23);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 10));
                            return;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList31 = new ArrayList();
                            C0702n c0702n17 = (C0702n) ((ArrayList) obj).get(0);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b24 = C0692d.b(c0702n17);
                                if (b24.f10927f != null && (map = (Map) C0700l.f11801a.get(c0702n17.f11806a)) != null) {
                                    map.remove(((C0329g) b24.f10927f).f7966b.f7952a);
                                }
                                b24.q();
                                Y4.D d4 = b24.f10943x;
                                if (d4 != null) {
                                    C0334l c0334l = d4.f7898b;
                                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                                }
                                arrayList31.add(0, null);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(s8.k.x(e13));
                                return;
                            }
                        case 18:
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = (ArrayList) obj;
                            C0702n c0702n18 = (C0702n) arrayList33.get(0);
                            String str19 = (String) arrayList33.get(1);
                            C0704p c0704p13 = new C0704p(arrayList32, c3, 4);
                            c0692d.getClass();
                            FirebaseAuth b25 = C0692d.b(c0702n18);
                            b25.getClass();
                            com.google.android.gms.common.internal.D.d(str19);
                            b25.f10926e.zzc(b25.f10922a, str19, b25.f10932k).addOnCompleteListener(new J5.M(c0704p13, 14));
                            return;
                        case 19:
                            ArrayList arrayList34 = new ArrayList();
                            ArrayList arrayList35 = (ArrayList) obj;
                            C0702n c0702n19 = (C0702n) arrayList35.get(0);
                            String str20 = (String) arrayList35.get(1);
                            D d7 = (D) arrayList35.get(2);
                            final C0704p c0704p14 = new C0704p(arrayList34, c3, 5);
                            c0692d.getClass();
                            FirebaseAuth b26 = C0692d.b(c0702n19);
                            if (d7 != null) {
                                final int i102 = 1;
                                b26.d(str20, t2.c.l(d7)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i102) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            } else {
                                b26.getClass();
                                com.google.android.gms.common.internal.D.d(str20);
                                final int i112 = 0;
                                b26.d(str20, null).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i112) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ArrayList arrayList36 = new ArrayList();
                            ArrayList arrayList37 = (ArrayList) obj;
                            C0702n c0702n20 = (C0702n) arrayList37.get(0);
                            String str21 = (String) arrayList37.get(1);
                            D d9 = (D) arrayList37.get(2);
                            C0704p c0704p15 = new C0704p(arrayList36, c3, 6);
                            c0692d.getClass();
                            FirebaseAuth b27 = C0692d.b(c0702n20);
                            C0302b l8 = t2.c.l(d9);
                            b27.getClass();
                            com.google.android.gms.common.internal.D.d(str21);
                            if (!l8.f7540t) {
                                throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
                            }
                            String str22 = b27.f10930i;
                            if (str22 != null) {
                                l8.f7541u = str22;
                            }
                            new X4.P(b27, str21, l8, 1).z(b27, b27.f10932k, b27.m).addOnCompleteListener(new J5.M(c0704p15, 12));
                            return;
                        case 21:
                            C0692d c0692d6 = c0692d;
                            ArrayList arrayList38 = new ArrayList();
                            ArrayList arrayList39 = (ArrayList) obj;
                            C0702n c0702n21 = (C0702n) arrayList39.get(0);
                            String str23 = (String) arrayList39.get(1);
                            c0692d6.getClass();
                            try {
                                FirebaseAuth b28 = C0692d.b(c0702n21);
                                if (str23 == null) {
                                    synchronized (b28.f10929h) {
                                        b28.f10930i = zzaev.zza();
                                    }
                                    arrayList38.add(0, b28.a());
                                    c3.h(arrayList38);
                                    return;
                                }
                                b28.getClass();
                                com.google.android.gms.common.internal.D.d(str23);
                                synchronized (b28.f10929h) {
                                    b28.f10930i = str23;
                                }
                                arrayList38.add(0, b28.a());
                                c3.h(arrayList38);
                                return;
                            } catch (Exception e14) {
                                c3.h(s8.k.x(e14));
                                return;
                            }
                        default:
                            ArrayList arrayList40 = new ArrayList();
                            ArrayList arrayList41 = (ArrayList) obj;
                            C0702n c0702n22 = (C0702n) arrayList41.get(0);
                            G g2 = (G) arrayList41.get(1);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b29 = C0692d.b(c0702n22);
                                b29.f10928g.f7961a = g2.f11698a.booleanValue();
                                Boolean bool = g2.f11702e;
                                C0327e c0327e = b29.f10928g;
                                if (bool != null) {
                                    c0327e.f7962b = bool.booleanValue();
                                }
                                String str24 = g2.f11700c;
                                if (str24 != null && (str = g2.f11701d) != null) {
                                    c0327e.f7963c = str24;
                                    c0327e.f7964d = str;
                                }
                                arrayList40.add(0, null);
                                c3.h(arrayList40);
                                return;
                            } catch (Exception e15) {
                                c3.h(s8.k.x(e15));
                                return;
                            }
                    }
                }
            });
        } else {
            b17.F(null);
        }
        J5.B b18 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.signInWithCustomToken", (Object) rVar, (Object) null, 16);
        if (c0692d != null) {
            final int i18 = 14;
            b18.F(new Z6.b() { // from class: e7.o
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    Task<W> zza;
                    Task task;
                    Map map;
                    String str;
                    switch (i18) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d2 = c0692d;
                            c0692d2.getClass();
                            try {
                                FirebaseAuth b102 = C0692d.b(c0702n);
                                com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b102, 2);
                                StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_auth/id-token/");
                                Q4.i iVar = b102.f10922a;
                                iVar.b();
                                sb.append(iVar.f5449b);
                                String sb2 = sb.toString();
                                Z6.j jVar = new Z6.j(c0692d2.f11776a, sb2);
                                jVar.a(aVar);
                                c0692d2.f11779d.put(jVar, aVar);
                                arrayList.add(0, sb2);
                                c3.h(arrayList);
                                return;
                            } catch (Exception e9) {
                                c3.h(s8.k.x(e9));
                                return;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            C0702n c0702n2 = (C0702n) arrayList3.get(0);
                            String str2 = (String) arrayList3.get(1);
                            C0704p c0704p = new C0704p(arrayList2, c3, 7);
                            c0692d.getClass();
                            FirebaseAuth b112 = C0692d.b(c0702n2);
                            b112.getClass();
                            com.google.android.gms.common.internal.D.d(str2);
                            b112.f10926e.zzd(b112.f10922a, str2, b112.f10932k).addOnCompleteListener(new J5.M(c0704p, 6));
                            return;
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d3 = c0692d;
                            c0692d3.getClass();
                            try {
                                FirebaseAuth b122 = C0692d.b(c0702n3);
                                com.dexterous.flutterlocalnotifications.a aVar2 = new com.dexterous.flutterlocalnotifications.a(b122, 1);
                                StringBuilder sb3 = new StringBuilder("plugins.flutter.io/firebase_auth/auth-state/");
                                Q4.i iVar2 = b122.f10922a;
                                iVar2.b();
                                sb3.append(iVar2.f5449b);
                                String sb4 = sb3.toString();
                                Z6.j jVar2 = new Z6.j(c0692d3.f11776a, sb4);
                                jVar2.a(aVar2);
                                c0692d3.f11779d.put(jVar2, aVar2);
                                arrayList4.add(0, sb4);
                                c3.h(arrayList4);
                                return;
                            } catch (Exception e10) {
                                c3.h(s8.k.x(e10));
                                return;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            S s5 = (S) arrayList6.get(1);
                            C0692d c0692d4 = c0692d;
                            c0692d4.getClass();
                            try {
                                String str3 = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID().toString();
                                Z6.j jVar3 = new Z6.j(c0692d4.f11776a, str3);
                                String str4 = s5.f11751f;
                                X4.z zVar = null;
                                C0333k c0333k = str4 != null ? (C0333k) C0700l.f11802b.get(str4) : null;
                                String str5 = s5.f11750e;
                                if (str5 != null) {
                                    Iterator it = C0700l.f11803c.keySet().iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = ((C0332j) C0700l.f11803c.get((String) it.next())).h().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                X4.t tVar = (X4.t) it2.next();
                                                if (tVar.a().equals(str5) && (tVar instanceof X4.z)) {
                                                    zVar = (X4.z) tVar;
                                                }
                                            }
                                        }
                                    }
                                }
                                V v9 = new V(c0692d4.f11778c, c0702n4, s5, c0333k, zVar, new f0(20));
                                jVar3.a(v9);
                                c0692d4.f11779d.put(jVar3, v9);
                                arrayList5.add(0, str3);
                                c3.h(arrayList5);
                                return;
                            } catch (Exception e11) {
                                c3.h(s8.k.x(e11));
                                return;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            c0692d.getClass();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p2 = new C0704p(arrayList9, c3, 8);
                            c0692d.getClass();
                            C0692d.b(c0702n5).c().addOnCompleteListener(new J5.M(c0704p2, 15));
                            return;
                        case 6:
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            C0702n c0702n6 = (C0702n) arrayList11.get(0);
                            boolean z8 = true;
                            String str6 = (String) arrayList11.get(1);
                            Number number = (Number) arrayList11.get(2);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0692d.getClass();
                            try {
                                FirebaseAuth b132 = C0692d.b(c0702n6);
                                int intValue = valueOf.intValue();
                                b132.getClass();
                                com.google.android.gms.common.internal.D.d(str6);
                                if (intValue < 0 || intValue > 65535) {
                                    z8 = false;
                                }
                                com.google.android.gms.common.internal.D.a("Port number must be in the range 0-65535", z8);
                                zzagd.zza(b132.f10922a, str6, intValue);
                                arrayList10.add(0, null);
                                c3.h(arrayList10);
                                return;
                            } catch (Exception e12) {
                                c3.h(s8.k.x(e12));
                                return;
                            }
                        case 7:
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            C0702n c0702n7 = (C0702n) arrayList13.get(0);
                            String str7 = (String) arrayList13.get(1);
                            C0704p c0704p3 = new C0704p(arrayList12, c3, 9);
                            c0692d.getClass();
                            FirebaseAuth b142 = C0692d.b(c0702n7);
                            b142.getClass();
                            com.google.android.gms.common.internal.D.d(str7);
                            b142.f10926e.zza(b142.f10922a, str7, b142.f10932k).addOnCompleteListener(new J5.M(c0704p3, 5));
                            return;
                        case 8:
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            C0702n c0702n8 = (C0702n) arrayList15.get(0);
                            String str8 = (String) arrayList15.get(1);
                            C0704p c0704p4 = new C0704p(arrayList14, c3, 10);
                            c0692d.getClass();
                            FirebaseAuth b152 = C0692d.b(c0702n8);
                            b152.getClass();
                            com.google.android.gms.common.internal.D.d(str8);
                            b152.f10926e.zzb(b152.f10922a, str8, b152.f10932k).addOnCompleteListener(new J5.M(c0704p4, 8));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            C0702n c0702n9 = (C0702n) arrayList17.get(0);
                            String str9 = (String) arrayList17.get(1);
                            String str10 = (String) arrayList17.get(2);
                            C0704p c0704p5 = new C0704p(arrayList16, c3, 11);
                            c0692d.getClass();
                            FirebaseAuth b162 = C0692d.b(c0702n9);
                            b162.getClass();
                            com.google.android.gms.common.internal.D.d(str9);
                            com.google.android.gms.common.internal.D.d(str10);
                            b162.f10926e.zza(b162.f10922a, str9, str10, b162.f10932k).addOnCompleteListener(new J5.M(c0704p5, 11));
                            return;
                        case 10:
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = (ArrayList) obj;
                            C0702n c0702n10 = (C0702n) arrayList19.get(0);
                            String str11 = (String) arrayList19.get(1);
                            String str12 = (String) arrayList19.get(2);
                            C0704p c0704p6 = new C0704p(arrayList18, c3, 12);
                            c0692d.getClass();
                            FirebaseAuth b172 = C0692d.b(c0702n10);
                            b172.getClass();
                            com.google.android.gms.common.internal.D.d(str11);
                            com.google.android.gms.common.internal.D.d(str12);
                            new X4.N(b172, str11, str12, 1).z(b172, b172.f10932k, b172.f10934o).addOnCompleteListener(new J5.M(c0704p6, 16));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList20 = new ArrayList();
                            ArrayList arrayList21 = (ArrayList) obj;
                            C0702n c0702n11 = (C0702n) arrayList21.get(0);
                            String str13 = (String) arrayList21.get(1);
                            String str14 = (String) arrayList21.get(2);
                            C0704p c0704p7 = new C0704p(arrayList20, c3, 1);
                            c0692d.getClass();
                            FirebaseAuth b182 = C0692d.b(c0702n11);
                            b182.getClass();
                            com.google.android.gms.common.internal.D.d(str13);
                            com.google.android.gms.common.internal.D.d(str14);
                            String str15 = b182.f10932k;
                            new X4.H(b182, str13, false, null, str14, str15).z(b182, str15, b182.f10933n).addOnCompleteListener(new J5.M(c0704p7, 4));
                            return;
                        case 12:
                            ArrayList arrayList22 = new ArrayList();
                            C0702n c0702n12 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p8 = new C0704p(arrayList22, c3, 13);
                            c0692d.getClass();
                            FirebaseAuth b19 = C0692d.b(c0702n12);
                            AbstractC0315o abstractC0315o = b19.f10927f;
                            if (abstractC0315o == null || !abstractC0315o.i()) {
                                zza = b19.f10926e.zza(b19.f10922a, new C0308h(b19), b19.f10932k);
                            } else {
                                C0329g c0329g = (C0329g) b19.f10927f;
                                c0329g.f7974w = false;
                                zza = Tasks.forResult(new W(c0329g));
                            }
                            zza.addOnCompleteListener(new J5.M(c0704p8, 13));
                            return;
                        case 13:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map2 = (Map) arrayList24.get(1);
                            C0704p c0704p9 = new C0704p(arrayList23, c3, 14);
                            c0692d.getClass();
                            FirebaseAuth b20 = C0692d.b(c0702n13);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (n2 == null) {
                                throw AbstractC1198l.k();
                            }
                            b20.g(n2).addOnCompleteListener(new J5.M(c0704p9, 9));
                            return;
                        case 14:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            String str16 = (String) arrayList26.get(1);
                            C0704p c0704p10 = new C0704p(arrayList25, c3, 0);
                            c0692d.getClass();
                            FirebaseAuth b21 = C0692d.b(c0702n14);
                            b21.getClass();
                            com.google.android.gms.common.internal.D.d(str16);
                            b21.f10926e.zza(b21.f10922a, str16, b21.f10932k, new C0308h(b21)).addOnCompleteListener(new J5.M(c0704p10, 7));
                            return;
                        case 15:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj;
                            C0702n c0702n15 = (C0702n) arrayList28.get(0);
                            String str17 = (String) arrayList28.get(1);
                            String str18 = (String) arrayList28.get(2);
                            C0704p c0704p11 = new C0704p(arrayList27, c3, 2);
                            c0692d.getClass();
                            FirebaseAuth b22 = C0692d.b(c0702n15);
                            b22.getClass();
                            b22.g(D3.c.H(str17, str18)).addOnCompleteListener(new J5.M(c0704p11, 3));
                            return;
                        case 16:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj;
                            C0702n c0702n16 = (C0702n) arrayList30.get(0);
                            L l = (L) arrayList30.get(1);
                            C0704p c0704p12 = new C0704p(arrayList29, c3, 3);
                            C0692d c0692d5 = c0692d;
                            c0692d5.getClass();
                            FirebaseAuth b23 = C0692d.b(c0702n16);
                            R2.C y8 = E2.e.y(l.f11718a, b23);
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0692d5.f11778c;
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (b23.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, b23, null)) {
                                Y4.z.b(abstractActivityC0918A.getApplicationContext(), b23);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 10));
                            return;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList31 = new ArrayList();
                            C0702n c0702n17 = (C0702n) ((ArrayList) obj).get(0);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b24 = C0692d.b(c0702n17);
                                if (b24.f10927f != null && (map = (Map) C0700l.f11801a.get(c0702n17.f11806a)) != null) {
                                    map.remove(((C0329g) b24.f10927f).f7966b.f7952a);
                                }
                                b24.q();
                                Y4.D d4 = b24.f10943x;
                                if (d4 != null) {
                                    C0334l c0334l = d4.f7898b;
                                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                                }
                                arrayList31.add(0, null);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(s8.k.x(e13));
                                return;
                            }
                        case 18:
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = (ArrayList) obj;
                            C0702n c0702n18 = (C0702n) arrayList33.get(0);
                            String str19 = (String) arrayList33.get(1);
                            C0704p c0704p13 = new C0704p(arrayList32, c3, 4);
                            c0692d.getClass();
                            FirebaseAuth b25 = C0692d.b(c0702n18);
                            b25.getClass();
                            com.google.android.gms.common.internal.D.d(str19);
                            b25.f10926e.zzc(b25.f10922a, str19, b25.f10932k).addOnCompleteListener(new J5.M(c0704p13, 14));
                            return;
                        case 19:
                            ArrayList arrayList34 = new ArrayList();
                            ArrayList arrayList35 = (ArrayList) obj;
                            C0702n c0702n19 = (C0702n) arrayList35.get(0);
                            String str20 = (String) arrayList35.get(1);
                            D d7 = (D) arrayList35.get(2);
                            final C0704p c0704p14 = new C0704p(arrayList34, c3, 5);
                            c0692d.getClass();
                            FirebaseAuth b26 = C0692d.b(c0702n19);
                            if (d7 != null) {
                                final int i102 = 1;
                                b26.d(str20, t2.c.l(d7)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i102) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            } else {
                                b26.getClass();
                                com.google.android.gms.common.internal.D.d(str20);
                                final int i112 = 0;
                                b26.d(str20, null).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i112) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ArrayList arrayList36 = new ArrayList();
                            ArrayList arrayList37 = (ArrayList) obj;
                            C0702n c0702n20 = (C0702n) arrayList37.get(0);
                            String str21 = (String) arrayList37.get(1);
                            D d9 = (D) arrayList37.get(2);
                            C0704p c0704p15 = new C0704p(arrayList36, c3, 6);
                            c0692d.getClass();
                            FirebaseAuth b27 = C0692d.b(c0702n20);
                            C0302b l8 = t2.c.l(d9);
                            b27.getClass();
                            com.google.android.gms.common.internal.D.d(str21);
                            if (!l8.f7540t) {
                                throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
                            }
                            String str22 = b27.f10930i;
                            if (str22 != null) {
                                l8.f7541u = str22;
                            }
                            new X4.P(b27, str21, l8, 1).z(b27, b27.f10932k, b27.m).addOnCompleteListener(new J5.M(c0704p15, 12));
                            return;
                        case 21:
                            C0692d c0692d6 = c0692d;
                            ArrayList arrayList38 = new ArrayList();
                            ArrayList arrayList39 = (ArrayList) obj;
                            C0702n c0702n21 = (C0702n) arrayList39.get(0);
                            String str23 = (String) arrayList39.get(1);
                            c0692d6.getClass();
                            try {
                                FirebaseAuth b28 = C0692d.b(c0702n21);
                                if (str23 == null) {
                                    synchronized (b28.f10929h) {
                                        b28.f10930i = zzaev.zza();
                                    }
                                    arrayList38.add(0, b28.a());
                                    c3.h(arrayList38);
                                    return;
                                }
                                b28.getClass();
                                com.google.android.gms.common.internal.D.d(str23);
                                synchronized (b28.f10929h) {
                                    b28.f10930i = str23;
                                }
                                arrayList38.add(0, b28.a());
                                c3.h(arrayList38);
                                return;
                            } catch (Exception e14) {
                                c3.h(s8.k.x(e14));
                                return;
                            }
                        default:
                            ArrayList arrayList40 = new ArrayList();
                            ArrayList arrayList41 = (ArrayList) obj;
                            C0702n c0702n22 = (C0702n) arrayList41.get(0);
                            G g2 = (G) arrayList41.get(1);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b29 = C0692d.b(c0702n22);
                                b29.f10928g.f7961a = g2.f11698a.booleanValue();
                                Boolean bool = g2.f11702e;
                                C0327e c0327e = b29.f10928g;
                                if (bool != null) {
                                    c0327e.f7962b = bool.booleanValue();
                                }
                                String str24 = g2.f11700c;
                                if (str24 != null && (str = g2.f11701d) != null) {
                                    c0327e.f7963c = str24;
                                    c0327e.f7964d = str;
                                }
                                arrayList40.add(0, null);
                                c3.h(arrayList40);
                                return;
                            } catch (Exception e15) {
                                c3.h(s8.k.x(e15));
                                return;
                            }
                    }
                }
            });
        } else {
            b18.F(null);
        }
        J5.B b19 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.signInWithEmailAndPassword", (Object) rVar, (Object) null, 16);
        if (c0692d != null) {
            final int i19 = 11;
            b19.F(new Z6.b() { // from class: e7.o
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    Task<W> zza;
                    Task task;
                    Map map;
                    String str;
                    switch (i19) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d2 = c0692d;
                            c0692d2.getClass();
                            try {
                                FirebaseAuth b102 = C0692d.b(c0702n);
                                com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b102, 2);
                                StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_auth/id-token/");
                                Q4.i iVar = b102.f10922a;
                                iVar.b();
                                sb.append(iVar.f5449b);
                                String sb2 = sb.toString();
                                Z6.j jVar = new Z6.j(c0692d2.f11776a, sb2);
                                jVar.a(aVar);
                                c0692d2.f11779d.put(jVar, aVar);
                                arrayList.add(0, sb2);
                                c3.h(arrayList);
                                return;
                            } catch (Exception e9) {
                                c3.h(s8.k.x(e9));
                                return;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            C0702n c0702n2 = (C0702n) arrayList3.get(0);
                            String str2 = (String) arrayList3.get(1);
                            C0704p c0704p = new C0704p(arrayList2, c3, 7);
                            c0692d.getClass();
                            FirebaseAuth b112 = C0692d.b(c0702n2);
                            b112.getClass();
                            com.google.android.gms.common.internal.D.d(str2);
                            b112.f10926e.zzd(b112.f10922a, str2, b112.f10932k).addOnCompleteListener(new J5.M(c0704p, 6));
                            return;
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d3 = c0692d;
                            c0692d3.getClass();
                            try {
                                FirebaseAuth b122 = C0692d.b(c0702n3);
                                com.dexterous.flutterlocalnotifications.a aVar2 = new com.dexterous.flutterlocalnotifications.a(b122, 1);
                                StringBuilder sb3 = new StringBuilder("plugins.flutter.io/firebase_auth/auth-state/");
                                Q4.i iVar2 = b122.f10922a;
                                iVar2.b();
                                sb3.append(iVar2.f5449b);
                                String sb4 = sb3.toString();
                                Z6.j jVar2 = new Z6.j(c0692d3.f11776a, sb4);
                                jVar2.a(aVar2);
                                c0692d3.f11779d.put(jVar2, aVar2);
                                arrayList4.add(0, sb4);
                                c3.h(arrayList4);
                                return;
                            } catch (Exception e10) {
                                c3.h(s8.k.x(e10));
                                return;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            S s5 = (S) arrayList6.get(1);
                            C0692d c0692d4 = c0692d;
                            c0692d4.getClass();
                            try {
                                String str3 = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID().toString();
                                Z6.j jVar3 = new Z6.j(c0692d4.f11776a, str3);
                                String str4 = s5.f11751f;
                                X4.z zVar = null;
                                C0333k c0333k = str4 != null ? (C0333k) C0700l.f11802b.get(str4) : null;
                                String str5 = s5.f11750e;
                                if (str5 != null) {
                                    Iterator it = C0700l.f11803c.keySet().iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = ((C0332j) C0700l.f11803c.get((String) it.next())).h().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                X4.t tVar = (X4.t) it2.next();
                                                if (tVar.a().equals(str5) && (tVar instanceof X4.z)) {
                                                    zVar = (X4.z) tVar;
                                                }
                                            }
                                        }
                                    }
                                }
                                V v9 = new V(c0692d4.f11778c, c0702n4, s5, c0333k, zVar, new f0(20));
                                jVar3.a(v9);
                                c0692d4.f11779d.put(jVar3, v9);
                                arrayList5.add(0, str3);
                                c3.h(arrayList5);
                                return;
                            } catch (Exception e11) {
                                c3.h(s8.k.x(e11));
                                return;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            c0692d.getClass();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p2 = new C0704p(arrayList9, c3, 8);
                            c0692d.getClass();
                            C0692d.b(c0702n5).c().addOnCompleteListener(new J5.M(c0704p2, 15));
                            return;
                        case 6:
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            C0702n c0702n6 = (C0702n) arrayList11.get(0);
                            boolean z8 = true;
                            String str6 = (String) arrayList11.get(1);
                            Number number = (Number) arrayList11.get(2);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0692d.getClass();
                            try {
                                FirebaseAuth b132 = C0692d.b(c0702n6);
                                int intValue = valueOf.intValue();
                                b132.getClass();
                                com.google.android.gms.common.internal.D.d(str6);
                                if (intValue < 0 || intValue > 65535) {
                                    z8 = false;
                                }
                                com.google.android.gms.common.internal.D.a("Port number must be in the range 0-65535", z8);
                                zzagd.zza(b132.f10922a, str6, intValue);
                                arrayList10.add(0, null);
                                c3.h(arrayList10);
                                return;
                            } catch (Exception e12) {
                                c3.h(s8.k.x(e12));
                                return;
                            }
                        case 7:
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            C0702n c0702n7 = (C0702n) arrayList13.get(0);
                            String str7 = (String) arrayList13.get(1);
                            C0704p c0704p3 = new C0704p(arrayList12, c3, 9);
                            c0692d.getClass();
                            FirebaseAuth b142 = C0692d.b(c0702n7);
                            b142.getClass();
                            com.google.android.gms.common.internal.D.d(str7);
                            b142.f10926e.zza(b142.f10922a, str7, b142.f10932k).addOnCompleteListener(new J5.M(c0704p3, 5));
                            return;
                        case 8:
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            C0702n c0702n8 = (C0702n) arrayList15.get(0);
                            String str8 = (String) arrayList15.get(1);
                            C0704p c0704p4 = new C0704p(arrayList14, c3, 10);
                            c0692d.getClass();
                            FirebaseAuth b152 = C0692d.b(c0702n8);
                            b152.getClass();
                            com.google.android.gms.common.internal.D.d(str8);
                            b152.f10926e.zzb(b152.f10922a, str8, b152.f10932k).addOnCompleteListener(new J5.M(c0704p4, 8));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            C0702n c0702n9 = (C0702n) arrayList17.get(0);
                            String str9 = (String) arrayList17.get(1);
                            String str10 = (String) arrayList17.get(2);
                            C0704p c0704p5 = new C0704p(arrayList16, c3, 11);
                            c0692d.getClass();
                            FirebaseAuth b162 = C0692d.b(c0702n9);
                            b162.getClass();
                            com.google.android.gms.common.internal.D.d(str9);
                            com.google.android.gms.common.internal.D.d(str10);
                            b162.f10926e.zza(b162.f10922a, str9, str10, b162.f10932k).addOnCompleteListener(new J5.M(c0704p5, 11));
                            return;
                        case 10:
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = (ArrayList) obj;
                            C0702n c0702n10 = (C0702n) arrayList19.get(0);
                            String str11 = (String) arrayList19.get(1);
                            String str12 = (String) arrayList19.get(2);
                            C0704p c0704p6 = new C0704p(arrayList18, c3, 12);
                            c0692d.getClass();
                            FirebaseAuth b172 = C0692d.b(c0702n10);
                            b172.getClass();
                            com.google.android.gms.common.internal.D.d(str11);
                            com.google.android.gms.common.internal.D.d(str12);
                            new X4.N(b172, str11, str12, 1).z(b172, b172.f10932k, b172.f10934o).addOnCompleteListener(new J5.M(c0704p6, 16));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList20 = new ArrayList();
                            ArrayList arrayList21 = (ArrayList) obj;
                            C0702n c0702n11 = (C0702n) arrayList21.get(0);
                            String str13 = (String) arrayList21.get(1);
                            String str14 = (String) arrayList21.get(2);
                            C0704p c0704p7 = new C0704p(arrayList20, c3, 1);
                            c0692d.getClass();
                            FirebaseAuth b182 = C0692d.b(c0702n11);
                            b182.getClass();
                            com.google.android.gms.common.internal.D.d(str13);
                            com.google.android.gms.common.internal.D.d(str14);
                            String str15 = b182.f10932k;
                            new X4.H(b182, str13, false, null, str14, str15).z(b182, str15, b182.f10933n).addOnCompleteListener(new J5.M(c0704p7, 4));
                            return;
                        case 12:
                            ArrayList arrayList22 = new ArrayList();
                            C0702n c0702n12 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p8 = new C0704p(arrayList22, c3, 13);
                            c0692d.getClass();
                            FirebaseAuth b192 = C0692d.b(c0702n12);
                            AbstractC0315o abstractC0315o = b192.f10927f;
                            if (abstractC0315o == null || !abstractC0315o.i()) {
                                zza = b192.f10926e.zza(b192.f10922a, new C0308h(b192), b192.f10932k);
                            } else {
                                C0329g c0329g = (C0329g) b192.f10927f;
                                c0329g.f7974w = false;
                                zza = Tasks.forResult(new W(c0329g));
                            }
                            zza.addOnCompleteListener(new J5.M(c0704p8, 13));
                            return;
                        case 13:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map2 = (Map) arrayList24.get(1);
                            C0704p c0704p9 = new C0704p(arrayList23, c3, 14);
                            c0692d.getClass();
                            FirebaseAuth b20 = C0692d.b(c0702n13);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (n2 == null) {
                                throw AbstractC1198l.k();
                            }
                            b20.g(n2).addOnCompleteListener(new J5.M(c0704p9, 9));
                            return;
                        case 14:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            String str16 = (String) arrayList26.get(1);
                            C0704p c0704p10 = new C0704p(arrayList25, c3, 0);
                            c0692d.getClass();
                            FirebaseAuth b21 = C0692d.b(c0702n14);
                            b21.getClass();
                            com.google.android.gms.common.internal.D.d(str16);
                            b21.f10926e.zza(b21.f10922a, str16, b21.f10932k, new C0308h(b21)).addOnCompleteListener(new J5.M(c0704p10, 7));
                            return;
                        case 15:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj;
                            C0702n c0702n15 = (C0702n) arrayList28.get(0);
                            String str17 = (String) arrayList28.get(1);
                            String str18 = (String) arrayList28.get(2);
                            C0704p c0704p11 = new C0704p(arrayList27, c3, 2);
                            c0692d.getClass();
                            FirebaseAuth b22 = C0692d.b(c0702n15);
                            b22.getClass();
                            b22.g(D3.c.H(str17, str18)).addOnCompleteListener(new J5.M(c0704p11, 3));
                            return;
                        case 16:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj;
                            C0702n c0702n16 = (C0702n) arrayList30.get(0);
                            L l = (L) arrayList30.get(1);
                            C0704p c0704p12 = new C0704p(arrayList29, c3, 3);
                            C0692d c0692d5 = c0692d;
                            c0692d5.getClass();
                            FirebaseAuth b23 = C0692d.b(c0702n16);
                            R2.C y8 = E2.e.y(l.f11718a, b23);
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0692d5.f11778c;
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (b23.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, b23, null)) {
                                Y4.z.b(abstractActivityC0918A.getApplicationContext(), b23);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 10));
                            return;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList31 = new ArrayList();
                            C0702n c0702n17 = (C0702n) ((ArrayList) obj).get(0);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b24 = C0692d.b(c0702n17);
                                if (b24.f10927f != null && (map = (Map) C0700l.f11801a.get(c0702n17.f11806a)) != null) {
                                    map.remove(((C0329g) b24.f10927f).f7966b.f7952a);
                                }
                                b24.q();
                                Y4.D d4 = b24.f10943x;
                                if (d4 != null) {
                                    C0334l c0334l = d4.f7898b;
                                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                                }
                                arrayList31.add(0, null);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(s8.k.x(e13));
                                return;
                            }
                        case 18:
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = (ArrayList) obj;
                            C0702n c0702n18 = (C0702n) arrayList33.get(0);
                            String str19 = (String) arrayList33.get(1);
                            C0704p c0704p13 = new C0704p(arrayList32, c3, 4);
                            c0692d.getClass();
                            FirebaseAuth b25 = C0692d.b(c0702n18);
                            b25.getClass();
                            com.google.android.gms.common.internal.D.d(str19);
                            b25.f10926e.zzc(b25.f10922a, str19, b25.f10932k).addOnCompleteListener(new J5.M(c0704p13, 14));
                            return;
                        case 19:
                            ArrayList arrayList34 = new ArrayList();
                            ArrayList arrayList35 = (ArrayList) obj;
                            C0702n c0702n19 = (C0702n) arrayList35.get(0);
                            String str20 = (String) arrayList35.get(1);
                            D d7 = (D) arrayList35.get(2);
                            final C0704p c0704p14 = new C0704p(arrayList34, c3, 5);
                            c0692d.getClass();
                            FirebaseAuth b26 = C0692d.b(c0702n19);
                            if (d7 != null) {
                                final int i102 = 1;
                                b26.d(str20, t2.c.l(d7)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i102) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            } else {
                                b26.getClass();
                                com.google.android.gms.common.internal.D.d(str20);
                                final int i112 = 0;
                                b26.d(str20, null).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i112) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ArrayList arrayList36 = new ArrayList();
                            ArrayList arrayList37 = (ArrayList) obj;
                            C0702n c0702n20 = (C0702n) arrayList37.get(0);
                            String str21 = (String) arrayList37.get(1);
                            D d9 = (D) arrayList37.get(2);
                            C0704p c0704p15 = new C0704p(arrayList36, c3, 6);
                            c0692d.getClass();
                            FirebaseAuth b27 = C0692d.b(c0702n20);
                            C0302b l8 = t2.c.l(d9);
                            b27.getClass();
                            com.google.android.gms.common.internal.D.d(str21);
                            if (!l8.f7540t) {
                                throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
                            }
                            String str22 = b27.f10930i;
                            if (str22 != null) {
                                l8.f7541u = str22;
                            }
                            new X4.P(b27, str21, l8, 1).z(b27, b27.f10932k, b27.m).addOnCompleteListener(new J5.M(c0704p15, 12));
                            return;
                        case 21:
                            C0692d c0692d6 = c0692d;
                            ArrayList arrayList38 = new ArrayList();
                            ArrayList arrayList39 = (ArrayList) obj;
                            C0702n c0702n21 = (C0702n) arrayList39.get(0);
                            String str23 = (String) arrayList39.get(1);
                            c0692d6.getClass();
                            try {
                                FirebaseAuth b28 = C0692d.b(c0702n21);
                                if (str23 == null) {
                                    synchronized (b28.f10929h) {
                                        b28.f10930i = zzaev.zza();
                                    }
                                    arrayList38.add(0, b28.a());
                                    c3.h(arrayList38);
                                    return;
                                }
                                b28.getClass();
                                com.google.android.gms.common.internal.D.d(str23);
                                synchronized (b28.f10929h) {
                                    b28.f10930i = str23;
                                }
                                arrayList38.add(0, b28.a());
                                c3.h(arrayList38);
                                return;
                            } catch (Exception e14) {
                                c3.h(s8.k.x(e14));
                                return;
                            }
                        default:
                            ArrayList arrayList40 = new ArrayList();
                            ArrayList arrayList41 = (ArrayList) obj;
                            C0702n c0702n22 = (C0702n) arrayList41.get(0);
                            G g2 = (G) arrayList41.get(1);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b29 = C0692d.b(c0702n22);
                                b29.f10928g.f7961a = g2.f11698a.booleanValue();
                                Boolean bool = g2.f11702e;
                                C0327e c0327e = b29.f10928g;
                                if (bool != null) {
                                    c0327e.f7962b = bool.booleanValue();
                                }
                                String str24 = g2.f11700c;
                                if (str24 != null && (str = g2.f11701d) != null) {
                                    c0327e.f7963c = str24;
                                    c0327e.f7964d = str;
                                }
                                arrayList40.add(0, null);
                                c3.h(arrayList40);
                                return;
                            } catch (Exception e15) {
                                c3.h(s8.k.x(e15));
                                return;
                            }
                    }
                }
            });
        } else {
            b19.F(null);
        }
        J5.B b20 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.signInWithEmailLink", (Object) rVar, (Object) null, 16);
        if (c0692d != null) {
            final int i20 = 15;
            b20.F(new Z6.b() { // from class: e7.o
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    Task<W> zza;
                    Task task;
                    Map map;
                    String str;
                    switch (i20) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d2 = c0692d;
                            c0692d2.getClass();
                            try {
                                FirebaseAuth b102 = C0692d.b(c0702n);
                                com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b102, 2);
                                StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_auth/id-token/");
                                Q4.i iVar = b102.f10922a;
                                iVar.b();
                                sb.append(iVar.f5449b);
                                String sb2 = sb.toString();
                                Z6.j jVar = new Z6.j(c0692d2.f11776a, sb2);
                                jVar.a(aVar);
                                c0692d2.f11779d.put(jVar, aVar);
                                arrayList.add(0, sb2);
                                c3.h(arrayList);
                                return;
                            } catch (Exception e9) {
                                c3.h(s8.k.x(e9));
                                return;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            C0702n c0702n2 = (C0702n) arrayList3.get(0);
                            String str2 = (String) arrayList3.get(1);
                            C0704p c0704p = new C0704p(arrayList2, c3, 7);
                            c0692d.getClass();
                            FirebaseAuth b112 = C0692d.b(c0702n2);
                            b112.getClass();
                            com.google.android.gms.common.internal.D.d(str2);
                            b112.f10926e.zzd(b112.f10922a, str2, b112.f10932k).addOnCompleteListener(new J5.M(c0704p, 6));
                            return;
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d3 = c0692d;
                            c0692d3.getClass();
                            try {
                                FirebaseAuth b122 = C0692d.b(c0702n3);
                                com.dexterous.flutterlocalnotifications.a aVar2 = new com.dexterous.flutterlocalnotifications.a(b122, 1);
                                StringBuilder sb3 = new StringBuilder("plugins.flutter.io/firebase_auth/auth-state/");
                                Q4.i iVar2 = b122.f10922a;
                                iVar2.b();
                                sb3.append(iVar2.f5449b);
                                String sb4 = sb3.toString();
                                Z6.j jVar2 = new Z6.j(c0692d3.f11776a, sb4);
                                jVar2.a(aVar2);
                                c0692d3.f11779d.put(jVar2, aVar2);
                                arrayList4.add(0, sb4);
                                c3.h(arrayList4);
                                return;
                            } catch (Exception e10) {
                                c3.h(s8.k.x(e10));
                                return;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            S s5 = (S) arrayList6.get(1);
                            C0692d c0692d4 = c0692d;
                            c0692d4.getClass();
                            try {
                                String str3 = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID().toString();
                                Z6.j jVar3 = new Z6.j(c0692d4.f11776a, str3);
                                String str4 = s5.f11751f;
                                X4.z zVar = null;
                                C0333k c0333k = str4 != null ? (C0333k) C0700l.f11802b.get(str4) : null;
                                String str5 = s5.f11750e;
                                if (str5 != null) {
                                    Iterator it = C0700l.f11803c.keySet().iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = ((C0332j) C0700l.f11803c.get((String) it.next())).h().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                X4.t tVar = (X4.t) it2.next();
                                                if (tVar.a().equals(str5) && (tVar instanceof X4.z)) {
                                                    zVar = (X4.z) tVar;
                                                }
                                            }
                                        }
                                    }
                                }
                                V v9 = new V(c0692d4.f11778c, c0702n4, s5, c0333k, zVar, new f0(20));
                                jVar3.a(v9);
                                c0692d4.f11779d.put(jVar3, v9);
                                arrayList5.add(0, str3);
                                c3.h(arrayList5);
                                return;
                            } catch (Exception e11) {
                                c3.h(s8.k.x(e11));
                                return;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            c0692d.getClass();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p2 = new C0704p(arrayList9, c3, 8);
                            c0692d.getClass();
                            C0692d.b(c0702n5).c().addOnCompleteListener(new J5.M(c0704p2, 15));
                            return;
                        case 6:
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            C0702n c0702n6 = (C0702n) arrayList11.get(0);
                            boolean z8 = true;
                            String str6 = (String) arrayList11.get(1);
                            Number number = (Number) arrayList11.get(2);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0692d.getClass();
                            try {
                                FirebaseAuth b132 = C0692d.b(c0702n6);
                                int intValue = valueOf.intValue();
                                b132.getClass();
                                com.google.android.gms.common.internal.D.d(str6);
                                if (intValue < 0 || intValue > 65535) {
                                    z8 = false;
                                }
                                com.google.android.gms.common.internal.D.a("Port number must be in the range 0-65535", z8);
                                zzagd.zza(b132.f10922a, str6, intValue);
                                arrayList10.add(0, null);
                                c3.h(arrayList10);
                                return;
                            } catch (Exception e12) {
                                c3.h(s8.k.x(e12));
                                return;
                            }
                        case 7:
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            C0702n c0702n7 = (C0702n) arrayList13.get(0);
                            String str7 = (String) arrayList13.get(1);
                            C0704p c0704p3 = new C0704p(arrayList12, c3, 9);
                            c0692d.getClass();
                            FirebaseAuth b142 = C0692d.b(c0702n7);
                            b142.getClass();
                            com.google.android.gms.common.internal.D.d(str7);
                            b142.f10926e.zza(b142.f10922a, str7, b142.f10932k).addOnCompleteListener(new J5.M(c0704p3, 5));
                            return;
                        case 8:
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            C0702n c0702n8 = (C0702n) arrayList15.get(0);
                            String str8 = (String) arrayList15.get(1);
                            C0704p c0704p4 = new C0704p(arrayList14, c3, 10);
                            c0692d.getClass();
                            FirebaseAuth b152 = C0692d.b(c0702n8);
                            b152.getClass();
                            com.google.android.gms.common.internal.D.d(str8);
                            b152.f10926e.zzb(b152.f10922a, str8, b152.f10932k).addOnCompleteListener(new J5.M(c0704p4, 8));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            C0702n c0702n9 = (C0702n) arrayList17.get(0);
                            String str9 = (String) arrayList17.get(1);
                            String str10 = (String) arrayList17.get(2);
                            C0704p c0704p5 = new C0704p(arrayList16, c3, 11);
                            c0692d.getClass();
                            FirebaseAuth b162 = C0692d.b(c0702n9);
                            b162.getClass();
                            com.google.android.gms.common.internal.D.d(str9);
                            com.google.android.gms.common.internal.D.d(str10);
                            b162.f10926e.zza(b162.f10922a, str9, str10, b162.f10932k).addOnCompleteListener(new J5.M(c0704p5, 11));
                            return;
                        case 10:
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = (ArrayList) obj;
                            C0702n c0702n10 = (C0702n) arrayList19.get(0);
                            String str11 = (String) arrayList19.get(1);
                            String str12 = (String) arrayList19.get(2);
                            C0704p c0704p6 = new C0704p(arrayList18, c3, 12);
                            c0692d.getClass();
                            FirebaseAuth b172 = C0692d.b(c0702n10);
                            b172.getClass();
                            com.google.android.gms.common.internal.D.d(str11);
                            com.google.android.gms.common.internal.D.d(str12);
                            new X4.N(b172, str11, str12, 1).z(b172, b172.f10932k, b172.f10934o).addOnCompleteListener(new J5.M(c0704p6, 16));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList20 = new ArrayList();
                            ArrayList arrayList21 = (ArrayList) obj;
                            C0702n c0702n11 = (C0702n) arrayList21.get(0);
                            String str13 = (String) arrayList21.get(1);
                            String str14 = (String) arrayList21.get(2);
                            C0704p c0704p7 = new C0704p(arrayList20, c3, 1);
                            c0692d.getClass();
                            FirebaseAuth b182 = C0692d.b(c0702n11);
                            b182.getClass();
                            com.google.android.gms.common.internal.D.d(str13);
                            com.google.android.gms.common.internal.D.d(str14);
                            String str15 = b182.f10932k;
                            new X4.H(b182, str13, false, null, str14, str15).z(b182, str15, b182.f10933n).addOnCompleteListener(new J5.M(c0704p7, 4));
                            return;
                        case 12:
                            ArrayList arrayList22 = new ArrayList();
                            C0702n c0702n12 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p8 = new C0704p(arrayList22, c3, 13);
                            c0692d.getClass();
                            FirebaseAuth b192 = C0692d.b(c0702n12);
                            AbstractC0315o abstractC0315o = b192.f10927f;
                            if (abstractC0315o == null || !abstractC0315o.i()) {
                                zza = b192.f10926e.zza(b192.f10922a, new C0308h(b192), b192.f10932k);
                            } else {
                                C0329g c0329g = (C0329g) b192.f10927f;
                                c0329g.f7974w = false;
                                zza = Tasks.forResult(new W(c0329g));
                            }
                            zza.addOnCompleteListener(new J5.M(c0704p8, 13));
                            return;
                        case 13:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map2 = (Map) arrayList24.get(1);
                            C0704p c0704p9 = new C0704p(arrayList23, c3, 14);
                            c0692d.getClass();
                            FirebaseAuth b202 = C0692d.b(c0702n13);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (n2 == null) {
                                throw AbstractC1198l.k();
                            }
                            b202.g(n2).addOnCompleteListener(new J5.M(c0704p9, 9));
                            return;
                        case 14:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            String str16 = (String) arrayList26.get(1);
                            C0704p c0704p10 = new C0704p(arrayList25, c3, 0);
                            c0692d.getClass();
                            FirebaseAuth b21 = C0692d.b(c0702n14);
                            b21.getClass();
                            com.google.android.gms.common.internal.D.d(str16);
                            b21.f10926e.zza(b21.f10922a, str16, b21.f10932k, new C0308h(b21)).addOnCompleteListener(new J5.M(c0704p10, 7));
                            return;
                        case 15:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj;
                            C0702n c0702n15 = (C0702n) arrayList28.get(0);
                            String str17 = (String) arrayList28.get(1);
                            String str18 = (String) arrayList28.get(2);
                            C0704p c0704p11 = new C0704p(arrayList27, c3, 2);
                            c0692d.getClass();
                            FirebaseAuth b22 = C0692d.b(c0702n15);
                            b22.getClass();
                            b22.g(D3.c.H(str17, str18)).addOnCompleteListener(new J5.M(c0704p11, 3));
                            return;
                        case 16:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj;
                            C0702n c0702n16 = (C0702n) arrayList30.get(0);
                            L l = (L) arrayList30.get(1);
                            C0704p c0704p12 = new C0704p(arrayList29, c3, 3);
                            C0692d c0692d5 = c0692d;
                            c0692d5.getClass();
                            FirebaseAuth b23 = C0692d.b(c0702n16);
                            R2.C y8 = E2.e.y(l.f11718a, b23);
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0692d5.f11778c;
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (b23.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, b23, null)) {
                                Y4.z.b(abstractActivityC0918A.getApplicationContext(), b23);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 10));
                            return;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList31 = new ArrayList();
                            C0702n c0702n17 = (C0702n) ((ArrayList) obj).get(0);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b24 = C0692d.b(c0702n17);
                                if (b24.f10927f != null && (map = (Map) C0700l.f11801a.get(c0702n17.f11806a)) != null) {
                                    map.remove(((C0329g) b24.f10927f).f7966b.f7952a);
                                }
                                b24.q();
                                Y4.D d4 = b24.f10943x;
                                if (d4 != null) {
                                    C0334l c0334l = d4.f7898b;
                                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                                }
                                arrayList31.add(0, null);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(s8.k.x(e13));
                                return;
                            }
                        case 18:
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = (ArrayList) obj;
                            C0702n c0702n18 = (C0702n) arrayList33.get(0);
                            String str19 = (String) arrayList33.get(1);
                            C0704p c0704p13 = new C0704p(arrayList32, c3, 4);
                            c0692d.getClass();
                            FirebaseAuth b25 = C0692d.b(c0702n18);
                            b25.getClass();
                            com.google.android.gms.common.internal.D.d(str19);
                            b25.f10926e.zzc(b25.f10922a, str19, b25.f10932k).addOnCompleteListener(new J5.M(c0704p13, 14));
                            return;
                        case 19:
                            ArrayList arrayList34 = new ArrayList();
                            ArrayList arrayList35 = (ArrayList) obj;
                            C0702n c0702n19 = (C0702n) arrayList35.get(0);
                            String str20 = (String) arrayList35.get(1);
                            D d7 = (D) arrayList35.get(2);
                            final C0704p c0704p14 = new C0704p(arrayList34, c3, 5);
                            c0692d.getClass();
                            FirebaseAuth b26 = C0692d.b(c0702n19);
                            if (d7 != null) {
                                final int i102 = 1;
                                b26.d(str20, t2.c.l(d7)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i102) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            } else {
                                b26.getClass();
                                com.google.android.gms.common.internal.D.d(str20);
                                final int i112 = 0;
                                b26.d(str20, null).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i112) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ArrayList arrayList36 = new ArrayList();
                            ArrayList arrayList37 = (ArrayList) obj;
                            C0702n c0702n20 = (C0702n) arrayList37.get(0);
                            String str21 = (String) arrayList37.get(1);
                            D d9 = (D) arrayList37.get(2);
                            C0704p c0704p15 = new C0704p(arrayList36, c3, 6);
                            c0692d.getClass();
                            FirebaseAuth b27 = C0692d.b(c0702n20);
                            C0302b l8 = t2.c.l(d9);
                            b27.getClass();
                            com.google.android.gms.common.internal.D.d(str21);
                            if (!l8.f7540t) {
                                throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
                            }
                            String str22 = b27.f10930i;
                            if (str22 != null) {
                                l8.f7541u = str22;
                            }
                            new X4.P(b27, str21, l8, 1).z(b27, b27.f10932k, b27.m).addOnCompleteListener(new J5.M(c0704p15, 12));
                            return;
                        case 21:
                            C0692d c0692d6 = c0692d;
                            ArrayList arrayList38 = new ArrayList();
                            ArrayList arrayList39 = (ArrayList) obj;
                            C0702n c0702n21 = (C0702n) arrayList39.get(0);
                            String str23 = (String) arrayList39.get(1);
                            c0692d6.getClass();
                            try {
                                FirebaseAuth b28 = C0692d.b(c0702n21);
                                if (str23 == null) {
                                    synchronized (b28.f10929h) {
                                        b28.f10930i = zzaev.zza();
                                    }
                                    arrayList38.add(0, b28.a());
                                    c3.h(arrayList38);
                                    return;
                                }
                                b28.getClass();
                                com.google.android.gms.common.internal.D.d(str23);
                                synchronized (b28.f10929h) {
                                    b28.f10930i = str23;
                                }
                                arrayList38.add(0, b28.a());
                                c3.h(arrayList38);
                                return;
                            } catch (Exception e14) {
                                c3.h(s8.k.x(e14));
                                return;
                            }
                        default:
                            ArrayList arrayList40 = new ArrayList();
                            ArrayList arrayList41 = (ArrayList) obj;
                            C0702n c0702n22 = (C0702n) arrayList41.get(0);
                            G g2 = (G) arrayList41.get(1);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b29 = C0692d.b(c0702n22);
                                b29.f10928g.f7961a = g2.f11698a.booleanValue();
                                Boolean bool = g2.f11702e;
                                C0327e c0327e = b29.f10928g;
                                if (bool != null) {
                                    c0327e.f7962b = bool.booleanValue();
                                }
                                String str24 = g2.f11700c;
                                if (str24 != null && (str = g2.f11701d) != null) {
                                    c0327e.f7963c = str24;
                                    c0327e.f7964d = str;
                                }
                                arrayList40.add(0, null);
                                c3.h(arrayList40);
                                return;
                            } catch (Exception e15) {
                                c3.h(s8.k.x(e15));
                                return;
                            }
                    }
                }
            });
        } else {
            b20.F(null);
        }
        J5.B b21 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.signInWithProvider", (Object) rVar, (Object) null, 16);
        if (c0692d != null) {
            final int i21 = 16;
            b21.F(new Z6.b() { // from class: e7.o
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    Task<W> zza;
                    Task task;
                    Map map;
                    String str;
                    switch (i21) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d2 = c0692d;
                            c0692d2.getClass();
                            try {
                                FirebaseAuth b102 = C0692d.b(c0702n);
                                com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b102, 2);
                                StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_auth/id-token/");
                                Q4.i iVar = b102.f10922a;
                                iVar.b();
                                sb.append(iVar.f5449b);
                                String sb2 = sb.toString();
                                Z6.j jVar = new Z6.j(c0692d2.f11776a, sb2);
                                jVar.a(aVar);
                                c0692d2.f11779d.put(jVar, aVar);
                                arrayList.add(0, sb2);
                                c3.h(arrayList);
                                return;
                            } catch (Exception e9) {
                                c3.h(s8.k.x(e9));
                                return;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            C0702n c0702n2 = (C0702n) arrayList3.get(0);
                            String str2 = (String) arrayList3.get(1);
                            C0704p c0704p = new C0704p(arrayList2, c3, 7);
                            c0692d.getClass();
                            FirebaseAuth b112 = C0692d.b(c0702n2);
                            b112.getClass();
                            com.google.android.gms.common.internal.D.d(str2);
                            b112.f10926e.zzd(b112.f10922a, str2, b112.f10932k).addOnCompleteListener(new J5.M(c0704p, 6));
                            return;
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d3 = c0692d;
                            c0692d3.getClass();
                            try {
                                FirebaseAuth b122 = C0692d.b(c0702n3);
                                com.dexterous.flutterlocalnotifications.a aVar2 = new com.dexterous.flutterlocalnotifications.a(b122, 1);
                                StringBuilder sb3 = new StringBuilder("plugins.flutter.io/firebase_auth/auth-state/");
                                Q4.i iVar2 = b122.f10922a;
                                iVar2.b();
                                sb3.append(iVar2.f5449b);
                                String sb4 = sb3.toString();
                                Z6.j jVar2 = new Z6.j(c0692d3.f11776a, sb4);
                                jVar2.a(aVar2);
                                c0692d3.f11779d.put(jVar2, aVar2);
                                arrayList4.add(0, sb4);
                                c3.h(arrayList4);
                                return;
                            } catch (Exception e10) {
                                c3.h(s8.k.x(e10));
                                return;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            S s5 = (S) arrayList6.get(1);
                            C0692d c0692d4 = c0692d;
                            c0692d4.getClass();
                            try {
                                String str3 = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID().toString();
                                Z6.j jVar3 = new Z6.j(c0692d4.f11776a, str3);
                                String str4 = s5.f11751f;
                                X4.z zVar = null;
                                C0333k c0333k = str4 != null ? (C0333k) C0700l.f11802b.get(str4) : null;
                                String str5 = s5.f11750e;
                                if (str5 != null) {
                                    Iterator it = C0700l.f11803c.keySet().iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = ((C0332j) C0700l.f11803c.get((String) it.next())).h().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                X4.t tVar = (X4.t) it2.next();
                                                if (tVar.a().equals(str5) && (tVar instanceof X4.z)) {
                                                    zVar = (X4.z) tVar;
                                                }
                                            }
                                        }
                                    }
                                }
                                V v9 = new V(c0692d4.f11778c, c0702n4, s5, c0333k, zVar, new f0(20));
                                jVar3.a(v9);
                                c0692d4.f11779d.put(jVar3, v9);
                                arrayList5.add(0, str3);
                                c3.h(arrayList5);
                                return;
                            } catch (Exception e11) {
                                c3.h(s8.k.x(e11));
                                return;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            c0692d.getClass();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p2 = new C0704p(arrayList9, c3, 8);
                            c0692d.getClass();
                            C0692d.b(c0702n5).c().addOnCompleteListener(new J5.M(c0704p2, 15));
                            return;
                        case 6:
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            C0702n c0702n6 = (C0702n) arrayList11.get(0);
                            boolean z8 = true;
                            String str6 = (String) arrayList11.get(1);
                            Number number = (Number) arrayList11.get(2);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0692d.getClass();
                            try {
                                FirebaseAuth b132 = C0692d.b(c0702n6);
                                int intValue = valueOf.intValue();
                                b132.getClass();
                                com.google.android.gms.common.internal.D.d(str6);
                                if (intValue < 0 || intValue > 65535) {
                                    z8 = false;
                                }
                                com.google.android.gms.common.internal.D.a("Port number must be in the range 0-65535", z8);
                                zzagd.zza(b132.f10922a, str6, intValue);
                                arrayList10.add(0, null);
                                c3.h(arrayList10);
                                return;
                            } catch (Exception e12) {
                                c3.h(s8.k.x(e12));
                                return;
                            }
                        case 7:
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            C0702n c0702n7 = (C0702n) arrayList13.get(0);
                            String str7 = (String) arrayList13.get(1);
                            C0704p c0704p3 = new C0704p(arrayList12, c3, 9);
                            c0692d.getClass();
                            FirebaseAuth b142 = C0692d.b(c0702n7);
                            b142.getClass();
                            com.google.android.gms.common.internal.D.d(str7);
                            b142.f10926e.zza(b142.f10922a, str7, b142.f10932k).addOnCompleteListener(new J5.M(c0704p3, 5));
                            return;
                        case 8:
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            C0702n c0702n8 = (C0702n) arrayList15.get(0);
                            String str8 = (String) arrayList15.get(1);
                            C0704p c0704p4 = new C0704p(arrayList14, c3, 10);
                            c0692d.getClass();
                            FirebaseAuth b152 = C0692d.b(c0702n8);
                            b152.getClass();
                            com.google.android.gms.common.internal.D.d(str8);
                            b152.f10926e.zzb(b152.f10922a, str8, b152.f10932k).addOnCompleteListener(new J5.M(c0704p4, 8));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            C0702n c0702n9 = (C0702n) arrayList17.get(0);
                            String str9 = (String) arrayList17.get(1);
                            String str10 = (String) arrayList17.get(2);
                            C0704p c0704p5 = new C0704p(arrayList16, c3, 11);
                            c0692d.getClass();
                            FirebaseAuth b162 = C0692d.b(c0702n9);
                            b162.getClass();
                            com.google.android.gms.common.internal.D.d(str9);
                            com.google.android.gms.common.internal.D.d(str10);
                            b162.f10926e.zza(b162.f10922a, str9, str10, b162.f10932k).addOnCompleteListener(new J5.M(c0704p5, 11));
                            return;
                        case 10:
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = (ArrayList) obj;
                            C0702n c0702n10 = (C0702n) arrayList19.get(0);
                            String str11 = (String) arrayList19.get(1);
                            String str12 = (String) arrayList19.get(2);
                            C0704p c0704p6 = new C0704p(arrayList18, c3, 12);
                            c0692d.getClass();
                            FirebaseAuth b172 = C0692d.b(c0702n10);
                            b172.getClass();
                            com.google.android.gms.common.internal.D.d(str11);
                            com.google.android.gms.common.internal.D.d(str12);
                            new X4.N(b172, str11, str12, 1).z(b172, b172.f10932k, b172.f10934o).addOnCompleteListener(new J5.M(c0704p6, 16));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList20 = new ArrayList();
                            ArrayList arrayList21 = (ArrayList) obj;
                            C0702n c0702n11 = (C0702n) arrayList21.get(0);
                            String str13 = (String) arrayList21.get(1);
                            String str14 = (String) arrayList21.get(2);
                            C0704p c0704p7 = new C0704p(arrayList20, c3, 1);
                            c0692d.getClass();
                            FirebaseAuth b182 = C0692d.b(c0702n11);
                            b182.getClass();
                            com.google.android.gms.common.internal.D.d(str13);
                            com.google.android.gms.common.internal.D.d(str14);
                            String str15 = b182.f10932k;
                            new X4.H(b182, str13, false, null, str14, str15).z(b182, str15, b182.f10933n).addOnCompleteListener(new J5.M(c0704p7, 4));
                            return;
                        case 12:
                            ArrayList arrayList22 = new ArrayList();
                            C0702n c0702n12 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p8 = new C0704p(arrayList22, c3, 13);
                            c0692d.getClass();
                            FirebaseAuth b192 = C0692d.b(c0702n12);
                            AbstractC0315o abstractC0315o = b192.f10927f;
                            if (abstractC0315o == null || !abstractC0315o.i()) {
                                zza = b192.f10926e.zza(b192.f10922a, new C0308h(b192), b192.f10932k);
                            } else {
                                C0329g c0329g = (C0329g) b192.f10927f;
                                c0329g.f7974w = false;
                                zza = Tasks.forResult(new W(c0329g));
                            }
                            zza.addOnCompleteListener(new J5.M(c0704p8, 13));
                            return;
                        case 13:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map2 = (Map) arrayList24.get(1);
                            C0704p c0704p9 = new C0704p(arrayList23, c3, 14);
                            c0692d.getClass();
                            FirebaseAuth b202 = C0692d.b(c0702n13);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (n2 == null) {
                                throw AbstractC1198l.k();
                            }
                            b202.g(n2).addOnCompleteListener(new J5.M(c0704p9, 9));
                            return;
                        case 14:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            String str16 = (String) arrayList26.get(1);
                            C0704p c0704p10 = new C0704p(arrayList25, c3, 0);
                            c0692d.getClass();
                            FirebaseAuth b212 = C0692d.b(c0702n14);
                            b212.getClass();
                            com.google.android.gms.common.internal.D.d(str16);
                            b212.f10926e.zza(b212.f10922a, str16, b212.f10932k, new C0308h(b212)).addOnCompleteListener(new J5.M(c0704p10, 7));
                            return;
                        case 15:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj;
                            C0702n c0702n15 = (C0702n) arrayList28.get(0);
                            String str17 = (String) arrayList28.get(1);
                            String str18 = (String) arrayList28.get(2);
                            C0704p c0704p11 = new C0704p(arrayList27, c3, 2);
                            c0692d.getClass();
                            FirebaseAuth b22 = C0692d.b(c0702n15);
                            b22.getClass();
                            b22.g(D3.c.H(str17, str18)).addOnCompleteListener(new J5.M(c0704p11, 3));
                            return;
                        case 16:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj;
                            C0702n c0702n16 = (C0702n) arrayList30.get(0);
                            L l = (L) arrayList30.get(1);
                            C0704p c0704p12 = new C0704p(arrayList29, c3, 3);
                            C0692d c0692d5 = c0692d;
                            c0692d5.getClass();
                            FirebaseAuth b23 = C0692d.b(c0702n16);
                            R2.C y8 = E2.e.y(l.f11718a, b23);
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0692d5.f11778c;
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (b23.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, b23, null)) {
                                Y4.z.b(abstractActivityC0918A.getApplicationContext(), b23);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 10));
                            return;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList31 = new ArrayList();
                            C0702n c0702n17 = (C0702n) ((ArrayList) obj).get(0);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b24 = C0692d.b(c0702n17);
                                if (b24.f10927f != null && (map = (Map) C0700l.f11801a.get(c0702n17.f11806a)) != null) {
                                    map.remove(((C0329g) b24.f10927f).f7966b.f7952a);
                                }
                                b24.q();
                                Y4.D d4 = b24.f10943x;
                                if (d4 != null) {
                                    C0334l c0334l = d4.f7898b;
                                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                                }
                                arrayList31.add(0, null);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(s8.k.x(e13));
                                return;
                            }
                        case 18:
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = (ArrayList) obj;
                            C0702n c0702n18 = (C0702n) arrayList33.get(0);
                            String str19 = (String) arrayList33.get(1);
                            C0704p c0704p13 = new C0704p(arrayList32, c3, 4);
                            c0692d.getClass();
                            FirebaseAuth b25 = C0692d.b(c0702n18);
                            b25.getClass();
                            com.google.android.gms.common.internal.D.d(str19);
                            b25.f10926e.zzc(b25.f10922a, str19, b25.f10932k).addOnCompleteListener(new J5.M(c0704p13, 14));
                            return;
                        case 19:
                            ArrayList arrayList34 = new ArrayList();
                            ArrayList arrayList35 = (ArrayList) obj;
                            C0702n c0702n19 = (C0702n) arrayList35.get(0);
                            String str20 = (String) arrayList35.get(1);
                            D d7 = (D) arrayList35.get(2);
                            final C0704p c0704p14 = new C0704p(arrayList34, c3, 5);
                            c0692d.getClass();
                            FirebaseAuth b26 = C0692d.b(c0702n19);
                            if (d7 != null) {
                                final int i102 = 1;
                                b26.d(str20, t2.c.l(d7)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i102) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            } else {
                                b26.getClass();
                                com.google.android.gms.common.internal.D.d(str20);
                                final int i112 = 0;
                                b26.d(str20, null).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i112) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ArrayList arrayList36 = new ArrayList();
                            ArrayList arrayList37 = (ArrayList) obj;
                            C0702n c0702n20 = (C0702n) arrayList37.get(0);
                            String str21 = (String) arrayList37.get(1);
                            D d9 = (D) arrayList37.get(2);
                            C0704p c0704p15 = new C0704p(arrayList36, c3, 6);
                            c0692d.getClass();
                            FirebaseAuth b27 = C0692d.b(c0702n20);
                            C0302b l8 = t2.c.l(d9);
                            b27.getClass();
                            com.google.android.gms.common.internal.D.d(str21);
                            if (!l8.f7540t) {
                                throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
                            }
                            String str22 = b27.f10930i;
                            if (str22 != null) {
                                l8.f7541u = str22;
                            }
                            new X4.P(b27, str21, l8, 1).z(b27, b27.f10932k, b27.m).addOnCompleteListener(new J5.M(c0704p15, 12));
                            return;
                        case 21:
                            C0692d c0692d6 = c0692d;
                            ArrayList arrayList38 = new ArrayList();
                            ArrayList arrayList39 = (ArrayList) obj;
                            C0702n c0702n21 = (C0702n) arrayList39.get(0);
                            String str23 = (String) arrayList39.get(1);
                            c0692d6.getClass();
                            try {
                                FirebaseAuth b28 = C0692d.b(c0702n21);
                                if (str23 == null) {
                                    synchronized (b28.f10929h) {
                                        b28.f10930i = zzaev.zza();
                                    }
                                    arrayList38.add(0, b28.a());
                                    c3.h(arrayList38);
                                    return;
                                }
                                b28.getClass();
                                com.google.android.gms.common.internal.D.d(str23);
                                synchronized (b28.f10929h) {
                                    b28.f10930i = str23;
                                }
                                arrayList38.add(0, b28.a());
                                c3.h(arrayList38);
                                return;
                            } catch (Exception e14) {
                                c3.h(s8.k.x(e14));
                                return;
                            }
                        default:
                            ArrayList arrayList40 = new ArrayList();
                            ArrayList arrayList41 = (ArrayList) obj;
                            C0702n c0702n22 = (C0702n) arrayList41.get(0);
                            G g2 = (G) arrayList41.get(1);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b29 = C0692d.b(c0702n22);
                                b29.f10928g.f7961a = g2.f11698a.booleanValue();
                                Boolean bool = g2.f11702e;
                                C0327e c0327e = b29.f10928g;
                                if (bool != null) {
                                    c0327e.f7962b = bool.booleanValue();
                                }
                                String str24 = g2.f11700c;
                                if (str24 != null && (str = g2.f11701d) != null) {
                                    c0327e.f7963c = str24;
                                    c0327e.f7964d = str;
                                }
                                arrayList40.add(0, null);
                                c3.h(arrayList40);
                                return;
                            } catch (Exception e15) {
                                c3.h(s8.k.x(e15));
                                return;
                            }
                    }
                }
            });
        } else {
            b21.F(null);
        }
        J5.B b22 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.signOut", (Object) rVar, (Object) null, 16);
        if (c0692d != null) {
            final int i22 = 17;
            b22.F(new Z6.b() { // from class: e7.o
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    Task<W> zza;
                    Task task;
                    Map map;
                    String str;
                    switch (i22) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d2 = c0692d;
                            c0692d2.getClass();
                            try {
                                FirebaseAuth b102 = C0692d.b(c0702n);
                                com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b102, 2);
                                StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_auth/id-token/");
                                Q4.i iVar = b102.f10922a;
                                iVar.b();
                                sb.append(iVar.f5449b);
                                String sb2 = sb.toString();
                                Z6.j jVar = new Z6.j(c0692d2.f11776a, sb2);
                                jVar.a(aVar);
                                c0692d2.f11779d.put(jVar, aVar);
                                arrayList.add(0, sb2);
                                c3.h(arrayList);
                                return;
                            } catch (Exception e9) {
                                c3.h(s8.k.x(e9));
                                return;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            C0702n c0702n2 = (C0702n) arrayList3.get(0);
                            String str2 = (String) arrayList3.get(1);
                            C0704p c0704p = new C0704p(arrayList2, c3, 7);
                            c0692d.getClass();
                            FirebaseAuth b112 = C0692d.b(c0702n2);
                            b112.getClass();
                            com.google.android.gms.common.internal.D.d(str2);
                            b112.f10926e.zzd(b112.f10922a, str2, b112.f10932k).addOnCompleteListener(new J5.M(c0704p, 6));
                            return;
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d3 = c0692d;
                            c0692d3.getClass();
                            try {
                                FirebaseAuth b122 = C0692d.b(c0702n3);
                                com.dexterous.flutterlocalnotifications.a aVar2 = new com.dexterous.flutterlocalnotifications.a(b122, 1);
                                StringBuilder sb3 = new StringBuilder("plugins.flutter.io/firebase_auth/auth-state/");
                                Q4.i iVar2 = b122.f10922a;
                                iVar2.b();
                                sb3.append(iVar2.f5449b);
                                String sb4 = sb3.toString();
                                Z6.j jVar2 = new Z6.j(c0692d3.f11776a, sb4);
                                jVar2.a(aVar2);
                                c0692d3.f11779d.put(jVar2, aVar2);
                                arrayList4.add(0, sb4);
                                c3.h(arrayList4);
                                return;
                            } catch (Exception e10) {
                                c3.h(s8.k.x(e10));
                                return;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            S s5 = (S) arrayList6.get(1);
                            C0692d c0692d4 = c0692d;
                            c0692d4.getClass();
                            try {
                                String str3 = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID().toString();
                                Z6.j jVar3 = new Z6.j(c0692d4.f11776a, str3);
                                String str4 = s5.f11751f;
                                X4.z zVar = null;
                                C0333k c0333k = str4 != null ? (C0333k) C0700l.f11802b.get(str4) : null;
                                String str5 = s5.f11750e;
                                if (str5 != null) {
                                    Iterator it = C0700l.f11803c.keySet().iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = ((C0332j) C0700l.f11803c.get((String) it.next())).h().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                X4.t tVar = (X4.t) it2.next();
                                                if (tVar.a().equals(str5) && (tVar instanceof X4.z)) {
                                                    zVar = (X4.z) tVar;
                                                }
                                            }
                                        }
                                    }
                                }
                                V v9 = new V(c0692d4.f11778c, c0702n4, s5, c0333k, zVar, new f0(20));
                                jVar3.a(v9);
                                c0692d4.f11779d.put(jVar3, v9);
                                arrayList5.add(0, str3);
                                c3.h(arrayList5);
                                return;
                            } catch (Exception e11) {
                                c3.h(s8.k.x(e11));
                                return;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            c0692d.getClass();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p2 = new C0704p(arrayList9, c3, 8);
                            c0692d.getClass();
                            C0692d.b(c0702n5).c().addOnCompleteListener(new J5.M(c0704p2, 15));
                            return;
                        case 6:
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            C0702n c0702n6 = (C0702n) arrayList11.get(0);
                            boolean z8 = true;
                            String str6 = (String) arrayList11.get(1);
                            Number number = (Number) arrayList11.get(2);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0692d.getClass();
                            try {
                                FirebaseAuth b132 = C0692d.b(c0702n6);
                                int intValue = valueOf.intValue();
                                b132.getClass();
                                com.google.android.gms.common.internal.D.d(str6);
                                if (intValue < 0 || intValue > 65535) {
                                    z8 = false;
                                }
                                com.google.android.gms.common.internal.D.a("Port number must be in the range 0-65535", z8);
                                zzagd.zza(b132.f10922a, str6, intValue);
                                arrayList10.add(0, null);
                                c3.h(arrayList10);
                                return;
                            } catch (Exception e12) {
                                c3.h(s8.k.x(e12));
                                return;
                            }
                        case 7:
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            C0702n c0702n7 = (C0702n) arrayList13.get(0);
                            String str7 = (String) arrayList13.get(1);
                            C0704p c0704p3 = new C0704p(arrayList12, c3, 9);
                            c0692d.getClass();
                            FirebaseAuth b142 = C0692d.b(c0702n7);
                            b142.getClass();
                            com.google.android.gms.common.internal.D.d(str7);
                            b142.f10926e.zza(b142.f10922a, str7, b142.f10932k).addOnCompleteListener(new J5.M(c0704p3, 5));
                            return;
                        case 8:
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            C0702n c0702n8 = (C0702n) arrayList15.get(0);
                            String str8 = (String) arrayList15.get(1);
                            C0704p c0704p4 = new C0704p(arrayList14, c3, 10);
                            c0692d.getClass();
                            FirebaseAuth b152 = C0692d.b(c0702n8);
                            b152.getClass();
                            com.google.android.gms.common.internal.D.d(str8);
                            b152.f10926e.zzb(b152.f10922a, str8, b152.f10932k).addOnCompleteListener(new J5.M(c0704p4, 8));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            C0702n c0702n9 = (C0702n) arrayList17.get(0);
                            String str9 = (String) arrayList17.get(1);
                            String str10 = (String) arrayList17.get(2);
                            C0704p c0704p5 = new C0704p(arrayList16, c3, 11);
                            c0692d.getClass();
                            FirebaseAuth b162 = C0692d.b(c0702n9);
                            b162.getClass();
                            com.google.android.gms.common.internal.D.d(str9);
                            com.google.android.gms.common.internal.D.d(str10);
                            b162.f10926e.zza(b162.f10922a, str9, str10, b162.f10932k).addOnCompleteListener(new J5.M(c0704p5, 11));
                            return;
                        case 10:
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = (ArrayList) obj;
                            C0702n c0702n10 = (C0702n) arrayList19.get(0);
                            String str11 = (String) arrayList19.get(1);
                            String str12 = (String) arrayList19.get(2);
                            C0704p c0704p6 = new C0704p(arrayList18, c3, 12);
                            c0692d.getClass();
                            FirebaseAuth b172 = C0692d.b(c0702n10);
                            b172.getClass();
                            com.google.android.gms.common.internal.D.d(str11);
                            com.google.android.gms.common.internal.D.d(str12);
                            new X4.N(b172, str11, str12, 1).z(b172, b172.f10932k, b172.f10934o).addOnCompleteListener(new J5.M(c0704p6, 16));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList20 = new ArrayList();
                            ArrayList arrayList21 = (ArrayList) obj;
                            C0702n c0702n11 = (C0702n) arrayList21.get(0);
                            String str13 = (String) arrayList21.get(1);
                            String str14 = (String) arrayList21.get(2);
                            C0704p c0704p7 = new C0704p(arrayList20, c3, 1);
                            c0692d.getClass();
                            FirebaseAuth b182 = C0692d.b(c0702n11);
                            b182.getClass();
                            com.google.android.gms.common.internal.D.d(str13);
                            com.google.android.gms.common.internal.D.d(str14);
                            String str15 = b182.f10932k;
                            new X4.H(b182, str13, false, null, str14, str15).z(b182, str15, b182.f10933n).addOnCompleteListener(new J5.M(c0704p7, 4));
                            return;
                        case 12:
                            ArrayList arrayList22 = new ArrayList();
                            C0702n c0702n12 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p8 = new C0704p(arrayList22, c3, 13);
                            c0692d.getClass();
                            FirebaseAuth b192 = C0692d.b(c0702n12);
                            AbstractC0315o abstractC0315o = b192.f10927f;
                            if (abstractC0315o == null || !abstractC0315o.i()) {
                                zza = b192.f10926e.zza(b192.f10922a, new C0308h(b192), b192.f10932k);
                            } else {
                                C0329g c0329g = (C0329g) b192.f10927f;
                                c0329g.f7974w = false;
                                zza = Tasks.forResult(new W(c0329g));
                            }
                            zza.addOnCompleteListener(new J5.M(c0704p8, 13));
                            return;
                        case 13:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map2 = (Map) arrayList24.get(1);
                            C0704p c0704p9 = new C0704p(arrayList23, c3, 14);
                            c0692d.getClass();
                            FirebaseAuth b202 = C0692d.b(c0702n13);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (n2 == null) {
                                throw AbstractC1198l.k();
                            }
                            b202.g(n2).addOnCompleteListener(new J5.M(c0704p9, 9));
                            return;
                        case 14:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            String str16 = (String) arrayList26.get(1);
                            C0704p c0704p10 = new C0704p(arrayList25, c3, 0);
                            c0692d.getClass();
                            FirebaseAuth b212 = C0692d.b(c0702n14);
                            b212.getClass();
                            com.google.android.gms.common.internal.D.d(str16);
                            b212.f10926e.zza(b212.f10922a, str16, b212.f10932k, new C0308h(b212)).addOnCompleteListener(new J5.M(c0704p10, 7));
                            return;
                        case 15:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj;
                            C0702n c0702n15 = (C0702n) arrayList28.get(0);
                            String str17 = (String) arrayList28.get(1);
                            String str18 = (String) arrayList28.get(2);
                            C0704p c0704p11 = new C0704p(arrayList27, c3, 2);
                            c0692d.getClass();
                            FirebaseAuth b222 = C0692d.b(c0702n15);
                            b222.getClass();
                            b222.g(D3.c.H(str17, str18)).addOnCompleteListener(new J5.M(c0704p11, 3));
                            return;
                        case 16:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj;
                            C0702n c0702n16 = (C0702n) arrayList30.get(0);
                            L l = (L) arrayList30.get(1);
                            C0704p c0704p12 = new C0704p(arrayList29, c3, 3);
                            C0692d c0692d5 = c0692d;
                            c0692d5.getClass();
                            FirebaseAuth b23 = C0692d.b(c0702n16);
                            R2.C y8 = E2.e.y(l.f11718a, b23);
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0692d5.f11778c;
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (b23.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, b23, null)) {
                                Y4.z.b(abstractActivityC0918A.getApplicationContext(), b23);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 10));
                            return;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList31 = new ArrayList();
                            C0702n c0702n17 = (C0702n) ((ArrayList) obj).get(0);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b24 = C0692d.b(c0702n17);
                                if (b24.f10927f != null && (map = (Map) C0700l.f11801a.get(c0702n17.f11806a)) != null) {
                                    map.remove(((C0329g) b24.f10927f).f7966b.f7952a);
                                }
                                b24.q();
                                Y4.D d4 = b24.f10943x;
                                if (d4 != null) {
                                    C0334l c0334l = d4.f7898b;
                                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                                }
                                arrayList31.add(0, null);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(s8.k.x(e13));
                                return;
                            }
                        case 18:
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = (ArrayList) obj;
                            C0702n c0702n18 = (C0702n) arrayList33.get(0);
                            String str19 = (String) arrayList33.get(1);
                            C0704p c0704p13 = new C0704p(arrayList32, c3, 4);
                            c0692d.getClass();
                            FirebaseAuth b25 = C0692d.b(c0702n18);
                            b25.getClass();
                            com.google.android.gms.common.internal.D.d(str19);
                            b25.f10926e.zzc(b25.f10922a, str19, b25.f10932k).addOnCompleteListener(new J5.M(c0704p13, 14));
                            return;
                        case 19:
                            ArrayList arrayList34 = new ArrayList();
                            ArrayList arrayList35 = (ArrayList) obj;
                            C0702n c0702n19 = (C0702n) arrayList35.get(0);
                            String str20 = (String) arrayList35.get(1);
                            D d7 = (D) arrayList35.get(2);
                            final C0704p c0704p14 = new C0704p(arrayList34, c3, 5);
                            c0692d.getClass();
                            FirebaseAuth b26 = C0692d.b(c0702n19);
                            if (d7 != null) {
                                final int i102 = 1;
                                b26.d(str20, t2.c.l(d7)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i102) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            } else {
                                b26.getClass();
                                com.google.android.gms.common.internal.D.d(str20);
                                final int i112 = 0;
                                b26.d(str20, null).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i112) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ArrayList arrayList36 = new ArrayList();
                            ArrayList arrayList37 = (ArrayList) obj;
                            C0702n c0702n20 = (C0702n) arrayList37.get(0);
                            String str21 = (String) arrayList37.get(1);
                            D d9 = (D) arrayList37.get(2);
                            C0704p c0704p15 = new C0704p(arrayList36, c3, 6);
                            c0692d.getClass();
                            FirebaseAuth b27 = C0692d.b(c0702n20);
                            C0302b l8 = t2.c.l(d9);
                            b27.getClass();
                            com.google.android.gms.common.internal.D.d(str21);
                            if (!l8.f7540t) {
                                throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
                            }
                            String str22 = b27.f10930i;
                            if (str22 != null) {
                                l8.f7541u = str22;
                            }
                            new X4.P(b27, str21, l8, 1).z(b27, b27.f10932k, b27.m).addOnCompleteListener(new J5.M(c0704p15, 12));
                            return;
                        case 21:
                            C0692d c0692d6 = c0692d;
                            ArrayList arrayList38 = new ArrayList();
                            ArrayList arrayList39 = (ArrayList) obj;
                            C0702n c0702n21 = (C0702n) arrayList39.get(0);
                            String str23 = (String) arrayList39.get(1);
                            c0692d6.getClass();
                            try {
                                FirebaseAuth b28 = C0692d.b(c0702n21);
                                if (str23 == null) {
                                    synchronized (b28.f10929h) {
                                        b28.f10930i = zzaev.zza();
                                    }
                                    arrayList38.add(0, b28.a());
                                    c3.h(arrayList38);
                                    return;
                                }
                                b28.getClass();
                                com.google.android.gms.common.internal.D.d(str23);
                                synchronized (b28.f10929h) {
                                    b28.f10930i = str23;
                                }
                                arrayList38.add(0, b28.a());
                                c3.h(arrayList38);
                                return;
                            } catch (Exception e14) {
                                c3.h(s8.k.x(e14));
                                return;
                            }
                        default:
                            ArrayList arrayList40 = new ArrayList();
                            ArrayList arrayList41 = (ArrayList) obj;
                            C0702n c0702n22 = (C0702n) arrayList41.get(0);
                            G g2 = (G) arrayList41.get(1);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b29 = C0692d.b(c0702n22);
                                b29.f10928g.f7961a = g2.f11698a.booleanValue();
                                Boolean bool = g2.f11702e;
                                C0327e c0327e = b29.f10928g;
                                if (bool != null) {
                                    c0327e.f7962b = bool.booleanValue();
                                }
                                String str24 = g2.f11700c;
                                if (str24 != null && (str = g2.f11701d) != null) {
                                    c0327e.f7963c = str24;
                                    c0327e.f7964d = str;
                                }
                                arrayList40.add(0, null);
                                c3.h(arrayList40);
                                return;
                            } catch (Exception e15) {
                                c3.h(s8.k.x(e15));
                                return;
                            }
                    }
                }
            });
        } else {
            b22.F(null);
        }
        J5.B b23 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.fetchSignInMethodsForEmail", (Object) rVar, (Object) null, 16);
        if (c0692d != null) {
            final int i23 = 18;
            b23.F(new Z6.b() { // from class: e7.o
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    Task<W> zza;
                    Task task;
                    Map map;
                    String str;
                    switch (i23) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d2 = c0692d;
                            c0692d2.getClass();
                            try {
                                FirebaseAuth b102 = C0692d.b(c0702n);
                                com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b102, 2);
                                StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_auth/id-token/");
                                Q4.i iVar = b102.f10922a;
                                iVar.b();
                                sb.append(iVar.f5449b);
                                String sb2 = sb.toString();
                                Z6.j jVar = new Z6.j(c0692d2.f11776a, sb2);
                                jVar.a(aVar);
                                c0692d2.f11779d.put(jVar, aVar);
                                arrayList.add(0, sb2);
                                c3.h(arrayList);
                                return;
                            } catch (Exception e9) {
                                c3.h(s8.k.x(e9));
                                return;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            C0702n c0702n2 = (C0702n) arrayList3.get(0);
                            String str2 = (String) arrayList3.get(1);
                            C0704p c0704p = new C0704p(arrayList2, c3, 7);
                            c0692d.getClass();
                            FirebaseAuth b112 = C0692d.b(c0702n2);
                            b112.getClass();
                            com.google.android.gms.common.internal.D.d(str2);
                            b112.f10926e.zzd(b112.f10922a, str2, b112.f10932k).addOnCompleteListener(new J5.M(c0704p, 6));
                            return;
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d3 = c0692d;
                            c0692d3.getClass();
                            try {
                                FirebaseAuth b122 = C0692d.b(c0702n3);
                                com.dexterous.flutterlocalnotifications.a aVar2 = new com.dexterous.flutterlocalnotifications.a(b122, 1);
                                StringBuilder sb3 = new StringBuilder("plugins.flutter.io/firebase_auth/auth-state/");
                                Q4.i iVar2 = b122.f10922a;
                                iVar2.b();
                                sb3.append(iVar2.f5449b);
                                String sb4 = sb3.toString();
                                Z6.j jVar2 = new Z6.j(c0692d3.f11776a, sb4);
                                jVar2.a(aVar2);
                                c0692d3.f11779d.put(jVar2, aVar2);
                                arrayList4.add(0, sb4);
                                c3.h(arrayList4);
                                return;
                            } catch (Exception e10) {
                                c3.h(s8.k.x(e10));
                                return;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            S s5 = (S) arrayList6.get(1);
                            C0692d c0692d4 = c0692d;
                            c0692d4.getClass();
                            try {
                                String str3 = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID().toString();
                                Z6.j jVar3 = new Z6.j(c0692d4.f11776a, str3);
                                String str4 = s5.f11751f;
                                X4.z zVar = null;
                                C0333k c0333k = str4 != null ? (C0333k) C0700l.f11802b.get(str4) : null;
                                String str5 = s5.f11750e;
                                if (str5 != null) {
                                    Iterator it = C0700l.f11803c.keySet().iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = ((C0332j) C0700l.f11803c.get((String) it.next())).h().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                X4.t tVar = (X4.t) it2.next();
                                                if (tVar.a().equals(str5) && (tVar instanceof X4.z)) {
                                                    zVar = (X4.z) tVar;
                                                }
                                            }
                                        }
                                    }
                                }
                                V v9 = new V(c0692d4.f11778c, c0702n4, s5, c0333k, zVar, new f0(20));
                                jVar3.a(v9);
                                c0692d4.f11779d.put(jVar3, v9);
                                arrayList5.add(0, str3);
                                c3.h(arrayList5);
                                return;
                            } catch (Exception e11) {
                                c3.h(s8.k.x(e11));
                                return;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            c0692d.getClass();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p2 = new C0704p(arrayList9, c3, 8);
                            c0692d.getClass();
                            C0692d.b(c0702n5).c().addOnCompleteListener(new J5.M(c0704p2, 15));
                            return;
                        case 6:
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            C0702n c0702n6 = (C0702n) arrayList11.get(0);
                            boolean z8 = true;
                            String str6 = (String) arrayList11.get(1);
                            Number number = (Number) arrayList11.get(2);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0692d.getClass();
                            try {
                                FirebaseAuth b132 = C0692d.b(c0702n6);
                                int intValue = valueOf.intValue();
                                b132.getClass();
                                com.google.android.gms.common.internal.D.d(str6);
                                if (intValue < 0 || intValue > 65535) {
                                    z8 = false;
                                }
                                com.google.android.gms.common.internal.D.a("Port number must be in the range 0-65535", z8);
                                zzagd.zza(b132.f10922a, str6, intValue);
                                arrayList10.add(0, null);
                                c3.h(arrayList10);
                                return;
                            } catch (Exception e12) {
                                c3.h(s8.k.x(e12));
                                return;
                            }
                        case 7:
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            C0702n c0702n7 = (C0702n) arrayList13.get(0);
                            String str7 = (String) arrayList13.get(1);
                            C0704p c0704p3 = new C0704p(arrayList12, c3, 9);
                            c0692d.getClass();
                            FirebaseAuth b142 = C0692d.b(c0702n7);
                            b142.getClass();
                            com.google.android.gms.common.internal.D.d(str7);
                            b142.f10926e.zza(b142.f10922a, str7, b142.f10932k).addOnCompleteListener(new J5.M(c0704p3, 5));
                            return;
                        case 8:
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            C0702n c0702n8 = (C0702n) arrayList15.get(0);
                            String str8 = (String) arrayList15.get(1);
                            C0704p c0704p4 = new C0704p(arrayList14, c3, 10);
                            c0692d.getClass();
                            FirebaseAuth b152 = C0692d.b(c0702n8);
                            b152.getClass();
                            com.google.android.gms.common.internal.D.d(str8);
                            b152.f10926e.zzb(b152.f10922a, str8, b152.f10932k).addOnCompleteListener(new J5.M(c0704p4, 8));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            C0702n c0702n9 = (C0702n) arrayList17.get(0);
                            String str9 = (String) arrayList17.get(1);
                            String str10 = (String) arrayList17.get(2);
                            C0704p c0704p5 = new C0704p(arrayList16, c3, 11);
                            c0692d.getClass();
                            FirebaseAuth b162 = C0692d.b(c0702n9);
                            b162.getClass();
                            com.google.android.gms.common.internal.D.d(str9);
                            com.google.android.gms.common.internal.D.d(str10);
                            b162.f10926e.zza(b162.f10922a, str9, str10, b162.f10932k).addOnCompleteListener(new J5.M(c0704p5, 11));
                            return;
                        case 10:
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = (ArrayList) obj;
                            C0702n c0702n10 = (C0702n) arrayList19.get(0);
                            String str11 = (String) arrayList19.get(1);
                            String str12 = (String) arrayList19.get(2);
                            C0704p c0704p6 = new C0704p(arrayList18, c3, 12);
                            c0692d.getClass();
                            FirebaseAuth b172 = C0692d.b(c0702n10);
                            b172.getClass();
                            com.google.android.gms.common.internal.D.d(str11);
                            com.google.android.gms.common.internal.D.d(str12);
                            new X4.N(b172, str11, str12, 1).z(b172, b172.f10932k, b172.f10934o).addOnCompleteListener(new J5.M(c0704p6, 16));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList20 = new ArrayList();
                            ArrayList arrayList21 = (ArrayList) obj;
                            C0702n c0702n11 = (C0702n) arrayList21.get(0);
                            String str13 = (String) arrayList21.get(1);
                            String str14 = (String) arrayList21.get(2);
                            C0704p c0704p7 = new C0704p(arrayList20, c3, 1);
                            c0692d.getClass();
                            FirebaseAuth b182 = C0692d.b(c0702n11);
                            b182.getClass();
                            com.google.android.gms.common.internal.D.d(str13);
                            com.google.android.gms.common.internal.D.d(str14);
                            String str15 = b182.f10932k;
                            new X4.H(b182, str13, false, null, str14, str15).z(b182, str15, b182.f10933n).addOnCompleteListener(new J5.M(c0704p7, 4));
                            return;
                        case 12:
                            ArrayList arrayList22 = new ArrayList();
                            C0702n c0702n12 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p8 = new C0704p(arrayList22, c3, 13);
                            c0692d.getClass();
                            FirebaseAuth b192 = C0692d.b(c0702n12);
                            AbstractC0315o abstractC0315o = b192.f10927f;
                            if (abstractC0315o == null || !abstractC0315o.i()) {
                                zza = b192.f10926e.zza(b192.f10922a, new C0308h(b192), b192.f10932k);
                            } else {
                                C0329g c0329g = (C0329g) b192.f10927f;
                                c0329g.f7974w = false;
                                zza = Tasks.forResult(new W(c0329g));
                            }
                            zza.addOnCompleteListener(new J5.M(c0704p8, 13));
                            return;
                        case 13:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map2 = (Map) arrayList24.get(1);
                            C0704p c0704p9 = new C0704p(arrayList23, c3, 14);
                            c0692d.getClass();
                            FirebaseAuth b202 = C0692d.b(c0702n13);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (n2 == null) {
                                throw AbstractC1198l.k();
                            }
                            b202.g(n2).addOnCompleteListener(new J5.M(c0704p9, 9));
                            return;
                        case 14:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            String str16 = (String) arrayList26.get(1);
                            C0704p c0704p10 = new C0704p(arrayList25, c3, 0);
                            c0692d.getClass();
                            FirebaseAuth b212 = C0692d.b(c0702n14);
                            b212.getClass();
                            com.google.android.gms.common.internal.D.d(str16);
                            b212.f10926e.zza(b212.f10922a, str16, b212.f10932k, new C0308h(b212)).addOnCompleteListener(new J5.M(c0704p10, 7));
                            return;
                        case 15:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj;
                            C0702n c0702n15 = (C0702n) arrayList28.get(0);
                            String str17 = (String) arrayList28.get(1);
                            String str18 = (String) arrayList28.get(2);
                            C0704p c0704p11 = new C0704p(arrayList27, c3, 2);
                            c0692d.getClass();
                            FirebaseAuth b222 = C0692d.b(c0702n15);
                            b222.getClass();
                            b222.g(D3.c.H(str17, str18)).addOnCompleteListener(new J5.M(c0704p11, 3));
                            return;
                        case 16:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj;
                            C0702n c0702n16 = (C0702n) arrayList30.get(0);
                            L l = (L) arrayList30.get(1);
                            C0704p c0704p12 = new C0704p(arrayList29, c3, 3);
                            C0692d c0692d5 = c0692d;
                            c0692d5.getClass();
                            FirebaseAuth b232 = C0692d.b(c0702n16);
                            R2.C y8 = E2.e.y(l.f11718a, b232);
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0692d5.f11778c;
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (b232.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, b232, null)) {
                                Y4.z.b(abstractActivityC0918A.getApplicationContext(), b232);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 10));
                            return;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList31 = new ArrayList();
                            C0702n c0702n17 = (C0702n) ((ArrayList) obj).get(0);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b24 = C0692d.b(c0702n17);
                                if (b24.f10927f != null && (map = (Map) C0700l.f11801a.get(c0702n17.f11806a)) != null) {
                                    map.remove(((C0329g) b24.f10927f).f7966b.f7952a);
                                }
                                b24.q();
                                Y4.D d4 = b24.f10943x;
                                if (d4 != null) {
                                    C0334l c0334l = d4.f7898b;
                                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                                }
                                arrayList31.add(0, null);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(s8.k.x(e13));
                                return;
                            }
                        case 18:
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = (ArrayList) obj;
                            C0702n c0702n18 = (C0702n) arrayList33.get(0);
                            String str19 = (String) arrayList33.get(1);
                            C0704p c0704p13 = new C0704p(arrayList32, c3, 4);
                            c0692d.getClass();
                            FirebaseAuth b25 = C0692d.b(c0702n18);
                            b25.getClass();
                            com.google.android.gms.common.internal.D.d(str19);
                            b25.f10926e.zzc(b25.f10922a, str19, b25.f10932k).addOnCompleteListener(new J5.M(c0704p13, 14));
                            return;
                        case 19:
                            ArrayList arrayList34 = new ArrayList();
                            ArrayList arrayList35 = (ArrayList) obj;
                            C0702n c0702n19 = (C0702n) arrayList35.get(0);
                            String str20 = (String) arrayList35.get(1);
                            D d7 = (D) arrayList35.get(2);
                            final C0704p c0704p14 = new C0704p(arrayList34, c3, 5);
                            c0692d.getClass();
                            FirebaseAuth b26 = C0692d.b(c0702n19);
                            if (d7 != null) {
                                final int i102 = 1;
                                b26.d(str20, t2.c.l(d7)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i102) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            } else {
                                b26.getClass();
                                com.google.android.gms.common.internal.D.d(str20);
                                final int i112 = 0;
                                b26.d(str20, null).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i112) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ArrayList arrayList36 = new ArrayList();
                            ArrayList arrayList37 = (ArrayList) obj;
                            C0702n c0702n20 = (C0702n) arrayList37.get(0);
                            String str21 = (String) arrayList37.get(1);
                            D d9 = (D) arrayList37.get(2);
                            C0704p c0704p15 = new C0704p(arrayList36, c3, 6);
                            c0692d.getClass();
                            FirebaseAuth b27 = C0692d.b(c0702n20);
                            C0302b l8 = t2.c.l(d9);
                            b27.getClass();
                            com.google.android.gms.common.internal.D.d(str21);
                            if (!l8.f7540t) {
                                throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
                            }
                            String str22 = b27.f10930i;
                            if (str22 != null) {
                                l8.f7541u = str22;
                            }
                            new X4.P(b27, str21, l8, 1).z(b27, b27.f10932k, b27.m).addOnCompleteListener(new J5.M(c0704p15, 12));
                            return;
                        case 21:
                            C0692d c0692d6 = c0692d;
                            ArrayList arrayList38 = new ArrayList();
                            ArrayList arrayList39 = (ArrayList) obj;
                            C0702n c0702n21 = (C0702n) arrayList39.get(0);
                            String str23 = (String) arrayList39.get(1);
                            c0692d6.getClass();
                            try {
                                FirebaseAuth b28 = C0692d.b(c0702n21);
                                if (str23 == null) {
                                    synchronized (b28.f10929h) {
                                        b28.f10930i = zzaev.zza();
                                    }
                                    arrayList38.add(0, b28.a());
                                    c3.h(arrayList38);
                                    return;
                                }
                                b28.getClass();
                                com.google.android.gms.common.internal.D.d(str23);
                                synchronized (b28.f10929h) {
                                    b28.f10930i = str23;
                                }
                                arrayList38.add(0, b28.a());
                                c3.h(arrayList38);
                                return;
                            } catch (Exception e14) {
                                c3.h(s8.k.x(e14));
                                return;
                            }
                        default:
                            ArrayList arrayList40 = new ArrayList();
                            ArrayList arrayList41 = (ArrayList) obj;
                            C0702n c0702n22 = (C0702n) arrayList41.get(0);
                            G g2 = (G) arrayList41.get(1);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b29 = C0692d.b(c0702n22);
                                b29.f10928g.f7961a = g2.f11698a.booleanValue();
                                Boolean bool = g2.f11702e;
                                C0327e c0327e = b29.f10928g;
                                if (bool != null) {
                                    c0327e.f7962b = bool.booleanValue();
                                }
                                String str24 = g2.f11700c;
                                if (str24 != null && (str = g2.f11701d) != null) {
                                    c0327e.f7963c = str24;
                                    c0327e.f7964d = str;
                                }
                                arrayList40.add(0, null);
                                c3.h(arrayList40);
                                return;
                            } catch (Exception e15) {
                                c3.h(s8.k.x(e15));
                                return;
                            }
                    }
                }
            });
        } else {
            b23.F(null);
        }
        J5.B b24 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.sendPasswordResetEmail", (Object) rVar, (Object) null, 16);
        if (c0692d != null) {
            final int i24 = 19;
            b24.F(new Z6.b() { // from class: e7.o
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    Task<W> zza;
                    Task task;
                    Map map;
                    String str;
                    switch (i24) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d2 = c0692d;
                            c0692d2.getClass();
                            try {
                                FirebaseAuth b102 = C0692d.b(c0702n);
                                com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b102, 2);
                                StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_auth/id-token/");
                                Q4.i iVar = b102.f10922a;
                                iVar.b();
                                sb.append(iVar.f5449b);
                                String sb2 = sb.toString();
                                Z6.j jVar = new Z6.j(c0692d2.f11776a, sb2);
                                jVar.a(aVar);
                                c0692d2.f11779d.put(jVar, aVar);
                                arrayList.add(0, sb2);
                                c3.h(arrayList);
                                return;
                            } catch (Exception e9) {
                                c3.h(s8.k.x(e9));
                                return;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            C0702n c0702n2 = (C0702n) arrayList3.get(0);
                            String str2 = (String) arrayList3.get(1);
                            C0704p c0704p = new C0704p(arrayList2, c3, 7);
                            c0692d.getClass();
                            FirebaseAuth b112 = C0692d.b(c0702n2);
                            b112.getClass();
                            com.google.android.gms.common.internal.D.d(str2);
                            b112.f10926e.zzd(b112.f10922a, str2, b112.f10932k).addOnCompleteListener(new J5.M(c0704p, 6));
                            return;
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d3 = c0692d;
                            c0692d3.getClass();
                            try {
                                FirebaseAuth b122 = C0692d.b(c0702n3);
                                com.dexterous.flutterlocalnotifications.a aVar2 = new com.dexterous.flutterlocalnotifications.a(b122, 1);
                                StringBuilder sb3 = new StringBuilder("plugins.flutter.io/firebase_auth/auth-state/");
                                Q4.i iVar2 = b122.f10922a;
                                iVar2.b();
                                sb3.append(iVar2.f5449b);
                                String sb4 = sb3.toString();
                                Z6.j jVar2 = new Z6.j(c0692d3.f11776a, sb4);
                                jVar2.a(aVar2);
                                c0692d3.f11779d.put(jVar2, aVar2);
                                arrayList4.add(0, sb4);
                                c3.h(arrayList4);
                                return;
                            } catch (Exception e10) {
                                c3.h(s8.k.x(e10));
                                return;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            S s5 = (S) arrayList6.get(1);
                            C0692d c0692d4 = c0692d;
                            c0692d4.getClass();
                            try {
                                String str3 = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID().toString();
                                Z6.j jVar3 = new Z6.j(c0692d4.f11776a, str3);
                                String str4 = s5.f11751f;
                                X4.z zVar = null;
                                C0333k c0333k = str4 != null ? (C0333k) C0700l.f11802b.get(str4) : null;
                                String str5 = s5.f11750e;
                                if (str5 != null) {
                                    Iterator it = C0700l.f11803c.keySet().iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = ((C0332j) C0700l.f11803c.get((String) it.next())).h().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                X4.t tVar = (X4.t) it2.next();
                                                if (tVar.a().equals(str5) && (tVar instanceof X4.z)) {
                                                    zVar = (X4.z) tVar;
                                                }
                                            }
                                        }
                                    }
                                }
                                V v9 = new V(c0692d4.f11778c, c0702n4, s5, c0333k, zVar, new f0(20));
                                jVar3.a(v9);
                                c0692d4.f11779d.put(jVar3, v9);
                                arrayList5.add(0, str3);
                                c3.h(arrayList5);
                                return;
                            } catch (Exception e11) {
                                c3.h(s8.k.x(e11));
                                return;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            c0692d.getClass();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p2 = new C0704p(arrayList9, c3, 8);
                            c0692d.getClass();
                            C0692d.b(c0702n5).c().addOnCompleteListener(new J5.M(c0704p2, 15));
                            return;
                        case 6:
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            C0702n c0702n6 = (C0702n) arrayList11.get(0);
                            boolean z8 = true;
                            String str6 = (String) arrayList11.get(1);
                            Number number = (Number) arrayList11.get(2);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0692d.getClass();
                            try {
                                FirebaseAuth b132 = C0692d.b(c0702n6);
                                int intValue = valueOf.intValue();
                                b132.getClass();
                                com.google.android.gms.common.internal.D.d(str6);
                                if (intValue < 0 || intValue > 65535) {
                                    z8 = false;
                                }
                                com.google.android.gms.common.internal.D.a("Port number must be in the range 0-65535", z8);
                                zzagd.zza(b132.f10922a, str6, intValue);
                                arrayList10.add(0, null);
                                c3.h(arrayList10);
                                return;
                            } catch (Exception e12) {
                                c3.h(s8.k.x(e12));
                                return;
                            }
                        case 7:
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            C0702n c0702n7 = (C0702n) arrayList13.get(0);
                            String str7 = (String) arrayList13.get(1);
                            C0704p c0704p3 = new C0704p(arrayList12, c3, 9);
                            c0692d.getClass();
                            FirebaseAuth b142 = C0692d.b(c0702n7);
                            b142.getClass();
                            com.google.android.gms.common.internal.D.d(str7);
                            b142.f10926e.zza(b142.f10922a, str7, b142.f10932k).addOnCompleteListener(new J5.M(c0704p3, 5));
                            return;
                        case 8:
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            C0702n c0702n8 = (C0702n) arrayList15.get(0);
                            String str8 = (String) arrayList15.get(1);
                            C0704p c0704p4 = new C0704p(arrayList14, c3, 10);
                            c0692d.getClass();
                            FirebaseAuth b152 = C0692d.b(c0702n8);
                            b152.getClass();
                            com.google.android.gms.common.internal.D.d(str8);
                            b152.f10926e.zzb(b152.f10922a, str8, b152.f10932k).addOnCompleteListener(new J5.M(c0704p4, 8));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            C0702n c0702n9 = (C0702n) arrayList17.get(0);
                            String str9 = (String) arrayList17.get(1);
                            String str10 = (String) arrayList17.get(2);
                            C0704p c0704p5 = new C0704p(arrayList16, c3, 11);
                            c0692d.getClass();
                            FirebaseAuth b162 = C0692d.b(c0702n9);
                            b162.getClass();
                            com.google.android.gms.common.internal.D.d(str9);
                            com.google.android.gms.common.internal.D.d(str10);
                            b162.f10926e.zza(b162.f10922a, str9, str10, b162.f10932k).addOnCompleteListener(new J5.M(c0704p5, 11));
                            return;
                        case 10:
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = (ArrayList) obj;
                            C0702n c0702n10 = (C0702n) arrayList19.get(0);
                            String str11 = (String) arrayList19.get(1);
                            String str12 = (String) arrayList19.get(2);
                            C0704p c0704p6 = new C0704p(arrayList18, c3, 12);
                            c0692d.getClass();
                            FirebaseAuth b172 = C0692d.b(c0702n10);
                            b172.getClass();
                            com.google.android.gms.common.internal.D.d(str11);
                            com.google.android.gms.common.internal.D.d(str12);
                            new X4.N(b172, str11, str12, 1).z(b172, b172.f10932k, b172.f10934o).addOnCompleteListener(new J5.M(c0704p6, 16));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList20 = new ArrayList();
                            ArrayList arrayList21 = (ArrayList) obj;
                            C0702n c0702n11 = (C0702n) arrayList21.get(0);
                            String str13 = (String) arrayList21.get(1);
                            String str14 = (String) arrayList21.get(2);
                            C0704p c0704p7 = new C0704p(arrayList20, c3, 1);
                            c0692d.getClass();
                            FirebaseAuth b182 = C0692d.b(c0702n11);
                            b182.getClass();
                            com.google.android.gms.common.internal.D.d(str13);
                            com.google.android.gms.common.internal.D.d(str14);
                            String str15 = b182.f10932k;
                            new X4.H(b182, str13, false, null, str14, str15).z(b182, str15, b182.f10933n).addOnCompleteListener(new J5.M(c0704p7, 4));
                            return;
                        case 12:
                            ArrayList arrayList22 = new ArrayList();
                            C0702n c0702n12 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p8 = new C0704p(arrayList22, c3, 13);
                            c0692d.getClass();
                            FirebaseAuth b192 = C0692d.b(c0702n12);
                            AbstractC0315o abstractC0315o = b192.f10927f;
                            if (abstractC0315o == null || !abstractC0315o.i()) {
                                zza = b192.f10926e.zza(b192.f10922a, new C0308h(b192), b192.f10932k);
                            } else {
                                C0329g c0329g = (C0329g) b192.f10927f;
                                c0329g.f7974w = false;
                                zza = Tasks.forResult(new W(c0329g));
                            }
                            zza.addOnCompleteListener(new J5.M(c0704p8, 13));
                            return;
                        case 13:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map2 = (Map) arrayList24.get(1);
                            C0704p c0704p9 = new C0704p(arrayList23, c3, 14);
                            c0692d.getClass();
                            FirebaseAuth b202 = C0692d.b(c0702n13);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (n2 == null) {
                                throw AbstractC1198l.k();
                            }
                            b202.g(n2).addOnCompleteListener(new J5.M(c0704p9, 9));
                            return;
                        case 14:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            String str16 = (String) arrayList26.get(1);
                            C0704p c0704p10 = new C0704p(arrayList25, c3, 0);
                            c0692d.getClass();
                            FirebaseAuth b212 = C0692d.b(c0702n14);
                            b212.getClass();
                            com.google.android.gms.common.internal.D.d(str16);
                            b212.f10926e.zza(b212.f10922a, str16, b212.f10932k, new C0308h(b212)).addOnCompleteListener(new J5.M(c0704p10, 7));
                            return;
                        case 15:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj;
                            C0702n c0702n15 = (C0702n) arrayList28.get(0);
                            String str17 = (String) arrayList28.get(1);
                            String str18 = (String) arrayList28.get(2);
                            C0704p c0704p11 = new C0704p(arrayList27, c3, 2);
                            c0692d.getClass();
                            FirebaseAuth b222 = C0692d.b(c0702n15);
                            b222.getClass();
                            b222.g(D3.c.H(str17, str18)).addOnCompleteListener(new J5.M(c0704p11, 3));
                            return;
                        case 16:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj;
                            C0702n c0702n16 = (C0702n) arrayList30.get(0);
                            L l = (L) arrayList30.get(1);
                            C0704p c0704p12 = new C0704p(arrayList29, c3, 3);
                            C0692d c0692d5 = c0692d;
                            c0692d5.getClass();
                            FirebaseAuth b232 = C0692d.b(c0702n16);
                            R2.C y8 = E2.e.y(l.f11718a, b232);
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0692d5.f11778c;
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (b232.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, b232, null)) {
                                Y4.z.b(abstractActivityC0918A.getApplicationContext(), b232);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 10));
                            return;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList31 = new ArrayList();
                            C0702n c0702n17 = (C0702n) ((ArrayList) obj).get(0);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b242 = C0692d.b(c0702n17);
                                if (b242.f10927f != null && (map = (Map) C0700l.f11801a.get(c0702n17.f11806a)) != null) {
                                    map.remove(((C0329g) b242.f10927f).f7966b.f7952a);
                                }
                                b242.q();
                                Y4.D d4 = b242.f10943x;
                                if (d4 != null) {
                                    C0334l c0334l = d4.f7898b;
                                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                                }
                                arrayList31.add(0, null);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(s8.k.x(e13));
                                return;
                            }
                        case 18:
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = (ArrayList) obj;
                            C0702n c0702n18 = (C0702n) arrayList33.get(0);
                            String str19 = (String) arrayList33.get(1);
                            C0704p c0704p13 = new C0704p(arrayList32, c3, 4);
                            c0692d.getClass();
                            FirebaseAuth b25 = C0692d.b(c0702n18);
                            b25.getClass();
                            com.google.android.gms.common.internal.D.d(str19);
                            b25.f10926e.zzc(b25.f10922a, str19, b25.f10932k).addOnCompleteListener(new J5.M(c0704p13, 14));
                            return;
                        case 19:
                            ArrayList arrayList34 = new ArrayList();
                            ArrayList arrayList35 = (ArrayList) obj;
                            C0702n c0702n19 = (C0702n) arrayList35.get(0);
                            String str20 = (String) arrayList35.get(1);
                            D d7 = (D) arrayList35.get(2);
                            final C0704p c0704p14 = new C0704p(arrayList34, c3, 5);
                            c0692d.getClass();
                            FirebaseAuth b26 = C0692d.b(c0702n19);
                            if (d7 != null) {
                                final int i102 = 1;
                                b26.d(str20, t2.c.l(d7)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i102) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            } else {
                                b26.getClass();
                                com.google.android.gms.common.internal.D.d(str20);
                                final int i112 = 0;
                                b26.d(str20, null).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i112) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ArrayList arrayList36 = new ArrayList();
                            ArrayList arrayList37 = (ArrayList) obj;
                            C0702n c0702n20 = (C0702n) arrayList37.get(0);
                            String str21 = (String) arrayList37.get(1);
                            D d9 = (D) arrayList37.get(2);
                            C0704p c0704p15 = new C0704p(arrayList36, c3, 6);
                            c0692d.getClass();
                            FirebaseAuth b27 = C0692d.b(c0702n20);
                            C0302b l8 = t2.c.l(d9);
                            b27.getClass();
                            com.google.android.gms.common.internal.D.d(str21);
                            if (!l8.f7540t) {
                                throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
                            }
                            String str22 = b27.f10930i;
                            if (str22 != null) {
                                l8.f7541u = str22;
                            }
                            new X4.P(b27, str21, l8, 1).z(b27, b27.f10932k, b27.m).addOnCompleteListener(new J5.M(c0704p15, 12));
                            return;
                        case 21:
                            C0692d c0692d6 = c0692d;
                            ArrayList arrayList38 = new ArrayList();
                            ArrayList arrayList39 = (ArrayList) obj;
                            C0702n c0702n21 = (C0702n) arrayList39.get(0);
                            String str23 = (String) arrayList39.get(1);
                            c0692d6.getClass();
                            try {
                                FirebaseAuth b28 = C0692d.b(c0702n21);
                                if (str23 == null) {
                                    synchronized (b28.f10929h) {
                                        b28.f10930i = zzaev.zza();
                                    }
                                    arrayList38.add(0, b28.a());
                                    c3.h(arrayList38);
                                    return;
                                }
                                b28.getClass();
                                com.google.android.gms.common.internal.D.d(str23);
                                synchronized (b28.f10929h) {
                                    b28.f10930i = str23;
                                }
                                arrayList38.add(0, b28.a());
                                c3.h(arrayList38);
                                return;
                            } catch (Exception e14) {
                                c3.h(s8.k.x(e14));
                                return;
                            }
                        default:
                            ArrayList arrayList40 = new ArrayList();
                            ArrayList arrayList41 = (ArrayList) obj;
                            C0702n c0702n22 = (C0702n) arrayList41.get(0);
                            G g2 = (G) arrayList41.get(1);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b29 = C0692d.b(c0702n22);
                                b29.f10928g.f7961a = g2.f11698a.booleanValue();
                                Boolean bool = g2.f11702e;
                                C0327e c0327e = b29.f10928g;
                                if (bool != null) {
                                    c0327e.f7962b = bool.booleanValue();
                                }
                                String str24 = g2.f11700c;
                                if (str24 != null && (str = g2.f11701d) != null) {
                                    c0327e.f7963c = str24;
                                    c0327e.f7964d = str;
                                }
                                arrayList40.add(0, null);
                                c3.h(arrayList40);
                                return;
                            } catch (Exception e15) {
                                c3.h(s8.k.x(e15));
                                return;
                            }
                    }
                }
            });
        } else {
            b24.F(null);
        }
        J5.B b25 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.sendSignInLinkToEmail", (Object) rVar, (Object) null, 16);
        if (c0692d != null) {
            final int i25 = 20;
            b25.F(new Z6.b() { // from class: e7.o
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    Task<W> zza;
                    Task task;
                    Map map;
                    String str;
                    switch (i25) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d2 = c0692d;
                            c0692d2.getClass();
                            try {
                                FirebaseAuth b102 = C0692d.b(c0702n);
                                com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b102, 2);
                                StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_auth/id-token/");
                                Q4.i iVar = b102.f10922a;
                                iVar.b();
                                sb.append(iVar.f5449b);
                                String sb2 = sb.toString();
                                Z6.j jVar = new Z6.j(c0692d2.f11776a, sb2);
                                jVar.a(aVar);
                                c0692d2.f11779d.put(jVar, aVar);
                                arrayList.add(0, sb2);
                                c3.h(arrayList);
                                return;
                            } catch (Exception e9) {
                                c3.h(s8.k.x(e9));
                                return;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            C0702n c0702n2 = (C0702n) arrayList3.get(0);
                            String str2 = (String) arrayList3.get(1);
                            C0704p c0704p = new C0704p(arrayList2, c3, 7);
                            c0692d.getClass();
                            FirebaseAuth b112 = C0692d.b(c0702n2);
                            b112.getClass();
                            com.google.android.gms.common.internal.D.d(str2);
                            b112.f10926e.zzd(b112.f10922a, str2, b112.f10932k).addOnCompleteListener(new J5.M(c0704p, 6));
                            return;
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d3 = c0692d;
                            c0692d3.getClass();
                            try {
                                FirebaseAuth b122 = C0692d.b(c0702n3);
                                com.dexterous.flutterlocalnotifications.a aVar2 = new com.dexterous.flutterlocalnotifications.a(b122, 1);
                                StringBuilder sb3 = new StringBuilder("plugins.flutter.io/firebase_auth/auth-state/");
                                Q4.i iVar2 = b122.f10922a;
                                iVar2.b();
                                sb3.append(iVar2.f5449b);
                                String sb4 = sb3.toString();
                                Z6.j jVar2 = new Z6.j(c0692d3.f11776a, sb4);
                                jVar2.a(aVar2);
                                c0692d3.f11779d.put(jVar2, aVar2);
                                arrayList4.add(0, sb4);
                                c3.h(arrayList4);
                                return;
                            } catch (Exception e10) {
                                c3.h(s8.k.x(e10));
                                return;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            S s5 = (S) arrayList6.get(1);
                            C0692d c0692d4 = c0692d;
                            c0692d4.getClass();
                            try {
                                String str3 = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID().toString();
                                Z6.j jVar3 = new Z6.j(c0692d4.f11776a, str3);
                                String str4 = s5.f11751f;
                                X4.z zVar = null;
                                C0333k c0333k = str4 != null ? (C0333k) C0700l.f11802b.get(str4) : null;
                                String str5 = s5.f11750e;
                                if (str5 != null) {
                                    Iterator it = C0700l.f11803c.keySet().iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = ((C0332j) C0700l.f11803c.get((String) it.next())).h().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                X4.t tVar = (X4.t) it2.next();
                                                if (tVar.a().equals(str5) && (tVar instanceof X4.z)) {
                                                    zVar = (X4.z) tVar;
                                                }
                                            }
                                        }
                                    }
                                }
                                V v9 = new V(c0692d4.f11778c, c0702n4, s5, c0333k, zVar, new f0(20));
                                jVar3.a(v9);
                                c0692d4.f11779d.put(jVar3, v9);
                                arrayList5.add(0, str3);
                                c3.h(arrayList5);
                                return;
                            } catch (Exception e11) {
                                c3.h(s8.k.x(e11));
                                return;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            c0692d.getClass();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p2 = new C0704p(arrayList9, c3, 8);
                            c0692d.getClass();
                            C0692d.b(c0702n5).c().addOnCompleteListener(new J5.M(c0704p2, 15));
                            return;
                        case 6:
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            C0702n c0702n6 = (C0702n) arrayList11.get(0);
                            boolean z8 = true;
                            String str6 = (String) arrayList11.get(1);
                            Number number = (Number) arrayList11.get(2);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0692d.getClass();
                            try {
                                FirebaseAuth b132 = C0692d.b(c0702n6);
                                int intValue = valueOf.intValue();
                                b132.getClass();
                                com.google.android.gms.common.internal.D.d(str6);
                                if (intValue < 0 || intValue > 65535) {
                                    z8 = false;
                                }
                                com.google.android.gms.common.internal.D.a("Port number must be in the range 0-65535", z8);
                                zzagd.zza(b132.f10922a, str6, intValue);
                                arrayList10.add(0, null);
                                c3.h(arrayList10);
                                return;
                            } catch (Exception e12) {
                                c3.h(s8.k.x(e12));
                                return;
                            }
                        case 7:
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            C0702n c0702n7 = (C0702n) arrayList13.get(0);
                            String str7 = (String) arrayList13.get(1);
                            C0704p c0704p3 = new C0704p(arrayList12, c3, 9);
                            c0692d.getClass();
                            FirebaseAuth b142 = C0692d.b(c0702n7);
                            b142.getClass();
                            com.google.android.gms.common.internal.D.d(str7);
                            b142.f10926e.zza(b142.f10922a, str7, b142.f10932k).addOnCompleteListener(new J5.M(c0704p3, 5));
                            return;
                        case 8:
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            C0702n c0702n8 = (C0702n) arrayList15.get(0);
                            String str8 = (String) arrayList15.get(1);
                            C0704p c0704p4 = new C0704p(arrayList14, c3, 10);
                            c0692d.getClass();
                            FirebaseAuth b152 = C0692d.b(c0702n8);
                            b152.getClass();
                            com.google.android.gms.common.internal.D.d(str8);
                            b152.f10926e.zzb(b152.f10922a, str8, b152.f10932k).addOnCompleteListener(new J5.M(c0704p4, 8));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            C0702n c0702n9 = (C0702n) arrayList17.get(0);
                            String str9 = (String) arrayList17.get(1);
                            String str10 = (String) arrayList17.get(2);
                            C0704p c0704p5 = new C0704p(arrayList16, c3, 11);
                            c0692d.getClass();
                            FirebaseAuth b162 = C0692d.b(c0702n9);
                            b162.getClass();
                            com.google.android.gms.common.internal.D.d(str9);
                            com.google.android.gms.common.internal.D.d(str10);
                            b162.f10926e.zza(b162.f10922a, str9, str10, b162.f10932k).addOnCompleteListener(new J5.M(c0704p5, 11));
                            return;
                        case 10:
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = (ArrayList) obj;
                            C0702n c0702n10 = (C0702n) arrayList19.get(0);
                            String str11 = (String) arrayList19.get(1);
                            String str12 = (String) arrayList19.get(2);
                            C0704p c0704p6 = new C0704p(arrayList18, c3, 12);
                            c0692d.getClass();
                            FirebaseAuth b172 = C0692d.b(c0702n10);
                            b172.getClass();
                            com.google.android.gms.common.internal.D.d(str11);
                            com.google.android.gms.common.internal.D.d(str12);
                            new X4.N(b172, str11, str12, 1).z(b172, b172.f10932k, b172.f10934o).addOnCompleteListener(new J5.M(c0704p6, 16));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList20 = new ArrayList();
                            ArrayList arrayList21 = (ArrayList) obj;
                            C0702n c0702n11 = (C0702n) arrayList21.get(0);
                            String str13 = (String) arrayList21.get(1);
                            String str14 = (String) arrayList21.get(2);
                            C0704p c0704p7 = new C0704p(arrayList20, c3, 1);
                            c0692d.getClass();
                            FirebaseAuth b182 = C0692d.b(c0702n11);
                            b182.getClass();
                            com.google.android.gms.common.internal.D.d(str13);
                            com.google.android.gms.common.internal.D.d(str14);
                            String str15 = b182.f10932k;
                            new X4.H(b182, str13, false, null, str14, str15).z(b182, str15, b182.f10933n).addOnCompleteListener(new J5.M(c0704p7, 4));
                            return;
                        case 12:
                            ArrayList arrayList22 = new ArrayList();
                            C0702n c0702n12 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p8 = new C0704p(arrayList22, c3, 13);
                            c0692d.getClass();
                            FirebaseAuth b192 = C0692d.b(c0702n12);
                            AbstractC0315o abstractC0315o = b192.f10927f;
                            if (abstractC0315o == null || !abstractC0315o.i()) {
                                zza = b192.f10926e.zza(b192.f10922a, new C0308h(b192), b192.f10932k);
                            } else {
                                C0329g c0329g = (C0329g) b192.f10927f;
                                c0329g.f7974w = false;
                                zza = Tasks.forResult(new W(c0329g));
                            }
                            zza.addOnCompleteListener(new J5.M(c0704p8, 13));
                            return;
                        case 13:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map2 = (Map) arrayList24.get(1);
                            C0704p c0704p9 = new C0704p(arrayList23, c3, 14);
                            c0692d.getClass();
                            FirebaseAuth b202 = C0692d.b(c0702n13);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (n2 == null) {
                                throw AbstractC1198l.k();
                            }
                            b202.g(n2).addOnCompleteListener(new J5.M(c0704p9, 9));
                            return;
                        case 14:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            String str16 = (String) arrayList26.get(1);
                            C0704p c0704p10 = new C0704p(arrayList25, c3, 0);
                            c0692d.getClass();
                            FirebaseAuth b212 = C0692d.b(c0702n14);
                            b212.getClass();
                            com.google.android.gms.common.internal.D.d(str16);
                            b212.f10926e.zza(b212.f10922a, str16, b212.f10932k, new C0308h(b212)).addOnCompleteListener(new J5.M(c0704p10, 7));
                            return;
                        case 15:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj;
                            C0702n c0702n15 = (C0702n) arrayList28.get(0);
                            String str17 = (String) arrayList28.get(1);
                            String str18 = (String) arrayList28.get(2);
                            C0704p c0704p11 = new C0704p(arrayList27, c3, 2);
                            c0692d.getClass();
                            FirebaseAuth b222 = C0692d.b(c0702n15);
                            b222.getClass();
                            b222.g(D3.c.H(str17, str18)).addOnCompleteListener(new J5.M(c0704p11, 3));
                            return;
                        case 16:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj;
                            C0702n c0702n16 = (C0702n) arrayList30.get(0);
                            L l = (L) arrayList30.get(1);
                            C0704p c0704p12 = new C0704p(arrayList29, c3, 3);
                            C0692d c0692d5 = c0692d;
                            c0692d5.getClass();
                            FirebaseAuth b232 = C0692d.b(c0702n16);
                            R2.C y8 = E2.e.y(l.f11718a, b232);
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0692d5.f11778c;
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (b232.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, b232, null)) {
                                Y4.z.b(abstractActivityC0918A.getApplicationContext(), b232);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 10));
                            return;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList31 = new ArrayList();
                            C0702n c0702n17 = (C0702n) ((ArrayList) obj).get(0);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b242 = C0692d.b(c0702n17);
                                if (b242.f10927f != null && (map = (Map) C0700l.f11801a.get(c0702n17.f11806a)) != null) {
                                    map.remove(((C0329g) b242.f10927f).f7966b.f7952a);
                                }
                                b242.q();
                                Y4.D d4 = b242.f10943x;
                                if (d4 != null) {
                                    C0334l c0334l = d4.f7898b;
                                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                                }
                                arrayList31.add(0, null);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(s8.k.x(e13));
                                return;
                            }
                        case 18:
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = (ArrayList) obj;
                            C0702n c0702n18 = (C0702n) arrayList33.get(0);
                            String str19 = (String) arrayList33.get(1);
                            C0704p c0704p13 = new C0704p(arrayList32, c3, 4);
                            c0692d.getClass();
                            FirebaseAuth b252 = C0692d.b(c0702n18);
                            b252.getClass();
                            com.google.android.gms.common.internal.D.d(str19);
                            b252.f10926e.zzc(b252.f10922a, str19, b252.f10932k).addOnCompleteListener(new J5.M(c0704p13, 14));
                            return;
                        case 19:
                            ArrayList arrayList34 = new ArrayList();
                            ArrayList arrayList35 = (ArrayList) obj;
                            C0702n c0702n19 = (C0702n) arrayList35.get(0);
                            String str20 = (String) arrayList35.get(1);
                            D d7 = (D) arrayList35.get(2);
                            final C0704p c0704p14 = new C0704p(arrayList34, c3, 5);
                            c0692d.getClass();
                            FirebaseAuth b26 = C0692d.b(c0702n19);
                            if (d7 != null) {
                                final int i102 = 1;
                                b26.d(str20, t2.c.l(d7)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i102) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            } else {
                                b26.getClass();
                                com.google.android.gms.common.internal.D.d(str20);
                                final int i112 = 0;
                                b26.d(str20, null).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i112) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ArrayList arrayList36 = new ArrayList();
                            ArrayList arrayList37 = (ArrayList) obj;
                            C0702n c0702n20 = (C0702n) arrayList37.get(0);
                            String str21 = (String) arrayList37.get(1);
                            D d9 = (D) arrayList37.get(2);
                            C0704p c0704p15 = new C0704p(arrayList36, c3, 6);
                            c0692d.getClass();
                            FirebaseAuth b27 = C0692d.b(c0702n20);
                            C0302b l8 = t2.c.l(d9);
                            b27.getClass();
                            com.google.android.gms.common.internal.D.d(str21);
                            if (!l8.f7540t) {
                                throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
                            }
                            String str22 = b27.f10930i;
                            if (str22 != null) {
                                l8.f7541u = str22;
                            }
                            new X4.P(b27, str21, l8, 1).z(b27, b27.f10932k, b27.m).addOnCompleteListener(new J5.M(c0704p15, 12));
                            return;
                        case 21:
                            C0692d c0692d6 = c0692d;
                            ArrayList arrayList38 = new ArrayList();
                            ArrayList arrayList39 = (ArrayList) obj;
                            C0702n c0702n21 = (C0702n) arrayList39.get(0);
                            String str23 = (String) arrayList39.get(1);
                            c0692d6.getClass();
                            try {
                                FirebaseAuth b28 = C0692d.b(c0702n21);
                                if (str23 == null) {
                                    synchronized (b28.f10929h) {
                                        b28.f10930i = zzaev.zza();
                                    }
                                    arrayList38.add(0, b28.a());
                                    c3.h(arrayList38);
                                    return;
                                }
                                b28.getClass();
                                com.google.android.gms.common.internal.D.d(str23);
                                synchronized (b28.f10929h) {
                                    b28.f10930i = str23;
                                }
                                arrayList38.add(0, b28.a());
                                c3.h(arrayList38);
                                return;
                            } catch (Exception e14) {
                                c3.h(s8.k.x(e14));
                                return;
                            }
                        default:
                            ArrayList arrayList40 = new ArrayList();
                            ArrayList arrayList41 = (ArrayList) obj;
                            C0702n c0702n22 = (C0702n) arrayList41.get(0);
                            G g2 = (G) arrayList41.get(1);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b29 = C0692d.b(c0702n22);
                                b29.f10928g.f7961a = g2.f11698a.booleanValue();
                                Boolean bool = g2.f11702e;
                                C0327e c0327e = b29.f10928g;
                                if (bool != null) {
                                    c0327e.f7962b = bool.booleanValue();
                                }
                                String str24 = g2.f11700c;
                                if (str24 != null && (str = g2.f11701d) != null) {
                                    c0327e.f7963c = str24;
                                    c0327e.f7964d = str;
                                }
                                arrayList40.add(0, null);
                                c3.h(arrayList40);
                                return;
                            } catch (Exception e15) {
                                c3.h(s8.k.x(e15));
                                return;
                            }
                    }
                }
            });
        } else {
            b25.F(null);
        }
        J5.B b26 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.setLanguageCode", (Object) rVar, (Object) null, 16);
        if (c0692d != null) {
            final int i26 = 21;
            b26.F(new Z6.b() { // from class: e7.o
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    Task<W> zza;
                    Task task;
                    Map map;
                    String str;
                    switch (i26) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d2 = c0692d;
                            c0692d2.getClass();
                            try {
                                FirebaseAuth b102 = C0692d.b(c0702n);
                                com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b102, 2);
                                StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_auth/id-token/");
                                Q4.i iVar = b102.f10922a;
                                iVar.b();
                                sb.append(iVar.f5449b);
                                String sb2 = sb.toString();
                                Z6.j jVar = new Z6.j(c0692d2.f11776a, sb2);
                                jVar.a(aVar);
                                c0692d2.f11779d.put(jVar, aVar);
                                arrayList.add(0, sb2);
                                c3.h(arrayList);
                                return;
                            } catch (Exception e9) {
                                c3.h(s8.k.x(e9));
                                return;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            C0702n c0702n2 = (C0702n) arrayList3.get(0);
                            String str2 = (String) arrayList3.get(1);
                            C0704p c0704p = new C0704p(arrayList2, c3, 7);
                            c0692d.getClass();
                            FirebaseAuth b112 = C0692d.b(c0702n2);
                            b112.getClass();
                            com.google.android.gms.common.internal.D.d(str2);
                            b112.f10926e.zzd(b112.f10922a, str2, b112.f10932k).addOnCompleteListener(new J5.M(c0704p, 6));
                            return;
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d3 = c0692d;
                            c0692d3.getClass();
                            try {
                                FirebaseAuth b122 = C0692d.b(c0702n3);
                                com.dexterous.flutterlocalnotifications.a aVar2 = new com.dexterous.flutterlocalnotifications.a(b122, 1);
                                StringBuilder sb3 = new StringBuilder("plugins.flutter.io/firebase_auth/auth-state/");
                                Q4.i iVar2 = b122.f10922a;
                                iVar2.b();
                                sb3.append(iVar2.f5449b);
                                String sb4 = sb3.toString();
                                Z6.j jVar2 = new Z6.j(c0692d3.f11776a, sb4);
                                jVar2.a(aVar2);
                                c0692d3.f11779d.put(jVar2, aVar2);
                                arrayList4.add(0, sb4);
                                c3.h(arrayList4);
                                return;
                            } catch (Exception e10) {
                                c3.h(s8.k.x(e10));
                                return;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            S s5 = (S) arrayList6.get(1);
                            C0692d c0692d4 = c0692d;
                            c0692d4.getClass();
                            try {
                                String str3 = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID().toString();
                                Z6.j jVar3 = new Z6.j(c0692d4.f11776a, str3);
                                String str4 = s5.f11751f;
                                X4.z zVar = null;
                                C0333k c0333k = str4 != null ? (C0333k) C0700l.f11802b.get(str4) : null;
                                String str5 = s5.f11750e;
                                if (str5 != null) {
                                    Iterator it = C0700l.f11803c.keySet().iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = ((C0332j) C0700l.f11803c.get((String) it.next())).h().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                X4.t tVar = (X4.t) it2.next();
                                                if (tVar.a().equals(str5) && (tVar instanceof X4.z)) {
                                                    zVar = (X4.z) tVar;
                                                }
                                            }
                                        }
                                    }
                                }
                                V v9 = new V(c0692d4.f11778c, c0702n4, s5, c0333k, zVar, new f0(20));
                                jVar3.a(v9);
                                c0692d4.f11779d.put(jVar3, v9);
                                arrayList5.add(0, str3);
                                c3.h(arrayList5);
                                return;
                            } catch (Exception e11) {
                                c3.h(s8.k.x(e11));
                                return;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            c0692d.getClass();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p2 = new C0704p(arrayList9, c3, 8);
                            c0692d.getClass();
                            C0692d.b(c0702n5).c().addOnCompleteListener(new J5.M(c0704p2, 15));
                            return;
                        case 6:
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            C0702n c0702n6 = (C0702n) arrayList11.get(0);
                            boolean z8 = true;
                            String str6 = (String) arrayList11.get(1);
                            Number number = (Number) arrayList11.get(2);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0692d.getClass();
                            try {
                                FirebaseAuth b132 = C0692d.b(c0702n6);
                                int intValue = valueOf.intValue();
                                b132.getClass();
                                com.google.android.gms.common.internal.D.d(str6);
                                if (intValue < 0 || intValue > 65535) {
                                    z8 = false;
                                }
                                com.google.android.gms.common.internal.D.a("Port number must be in the range 0-65535", z8);
                                zzagd.zza(b132.f10922a, str6, intValue);
                                arrayList10.add(0, null);
                                c3.h(arrayList10);
                                return;
                            } catch (Exception e12) {
                                c3.h(s8.k.x(e12));
                                return;
                            }
                        case 7:
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            C0702n c0702n7 = (C0702n) arrayList13.get(0);
                            String str7 = (String) arrayList13.get(1);
                            C0704p c0704p3 = new C0704p(arrayList12, c3, 9);
                            c0692d.getClass();
                            FirebaseAuth b142 = C0692d.b(c0702n7);
                            b142.getClass();
                            com.google.android.gms.common.internal.D.d(str7);
                            b142.f10926e.zza(b142.f10922a, str7, b142.f10932k).addOnCompleteListener(new J5.M(c0704p3, 5));
                            return;
                        case 8:
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            C0702n c0702n8 = (C0702n) arrayList15.get(0);
                            String str8 = (String) arrayList15.get(1);
                            C0704p c0704p4 = new C0704p(arrayList14, c3, 10);
                            c0692d.getClass();
                            FirebaseAuth b152 = C0692d.b(c0702n8);
                            b152.getClass();
                            com.google.android.gms.common.internal.D.d(str8);
                            b152.f10926e.zzb(b152.f10922a, str8, b152.f10932k).addOnCompleteListener(new J5.M(c0704p4, 8));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            C0702n c0702n9 = (C0702n) arrayList17.get(0);
                            String str9 = (String) arrayList17.get(1);
                            String str10 = (String) arrayList17.get(2);
                            C0704p c0704p5 = new C0704p(arrayList16, c3, 11);
                            c0692d.getClass();
                            FirebaseAuth b162 = C0692d.b(c0702n9);
                            b162.getClass();
                            com.google.android.gms.common.internal.D.d(str9);
                            com.google.android.gms.common.internal.D.d(str10);
                            b162.f10926e.zza(b162.f10922a, str9, str10, b162.f10932k).addOnCompleteListener(new J5.M(c0704p5, 11));
                            return;
                        case 10:
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = (ArrayList) obj;
                            C0702n c0702n10 = (C0702n) arrayList19.get(0);
                            String str11 = (String) arrayList19.get(1);
                            String str12 = (String) arrayList19.get(2);
                            C0704p c0704p6 = new C0704p(arrayList18, c3, 12);
                            c0692d.getClass();
                            FirebaseAuth b172 = C0692d.b(c0702n10);
                            b172.getClass();
                            com.google.android.gms.common.internal.D.d(str11);
                            com.google.android.gms.common.internal.D.d(str12);
                            new X4.N(b172, str11, str12, 1).z(b172, b172.f10932k, b172.f10934o).addOnCompleteListener(new J5.M(c0704p6, 16));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList20 = new ArrayList();
                            ArrayList arrayList21 = (ArrayList) obj;
                            C0702n c0702n11 = (C0702n) arrayList21.get(0);
                            String str13 = (String) arrayList21.get(1);
                            String str14 = (String) arrayList21.get(2);
                            C0704p c0704p7 = new C0704p(arrayList20, c3, 1);
                            c0692d.getClass();
                            FirebaseAuth b182 = C0692d.b(c0702n11);
                            b182.getClass();
                            com.google.android.gms.common.internal.D.d(str13);
                            com.google.android.gms.common.internal.D.d(str14);
                            String str15 = b182.f10932k;
                            new X4.H(b182, str13, false, null, str14, str15).z(b182, str15, b182.f10933n).addOnCompleteListener(new J5.M(c0704p7, 4));
                            return;
                        case 12:
                            ArrayList arrayList22 = new ArrayList();
                            C0702n c0702n12 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p8 = new C0704p(arrayList22, c3, 13);
                            c0692d.getClass();
                            FirebaseAuth b192 = C0692d.b(c0702n12);
                            AbstractC0315o abstractC0315o = b192.f10927f;
                            if (abstractC0315o == null || !abstractC0315o.i()) {
                                zza = b192.f10926e.zza(b192.f10922a, new C0308h(b192), b192.f10932k);
                            } else {
                                C0329g c0329g = (C0329g) b192.f10927f;
                                c0329g.f7974w = false;
                                zza = Tasks.forResult(new W(c0329g));
                            }
                            zza.addOnCompleteListener(new J5.M(c0704p8, 13));
                            return;
                        case 13:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map2 = (Map) arrayList24.get(1);
                            C0704p c0704p9 = new C0704p(arrayList23, c3, 14);
                            c0692d.getClass();
                            FirebaseAuth b202 = C0692d.b(c0702n13);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (n2 == null) {
                                throw AbstractC1198l.k();
                            }
                            b202.g(n2).addOnCompleteListener(new J5.M(c0704p9, 9));
                            return;
                        case 14:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            String str16 = (String) arrayList26.get(1);
                            C0704p c0704p10 = new C0704p(arrayList25, c3, 0);
                            c0692d.getClass();
                            FirebaseAuth b212 = C0692d.b(c0702n14);
                            b212.getClass();
                            com.google.android.gms.common.internal.D.d(str16);
                            b212.f10926e.zza(b212.f10922a, str16, b212.f10932k, new C0308h(b212)).addOnCompleteListener(new J5.M(c0704p10, 7));
                            return;
                        case 15:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj;
                            C0702n c0702n15 = (C0702n) arrayList28.get(0);
                            String str17 = (String) arrayList28.get(1);
                            String str18 = (String) arrayList28.get(2);
                            C0704p c0704p11 = new C0704p(arrayList27, c3, 2);
                            c0692d.getClass();
                            FirebaseAuth b222 = C0692d.b(c0702n15);
                            b222.getClass();
                            b222.g(D3.c.H(str17, str18)).addOnCompleteListener(new J5.M(c0704p11, 3));
                            return;
                        case 16:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj;
                            C0702n c0702n16 = (C0702n) arrayList30.get(0);
                            L l = (L) arrayList30.get(1);
                            C0704p c0704p12 = new C0704p(arrayList29, c3, 3);
                            C0692d c0692d5 = c0692d;
                            c0692d5.getClass();
                            FirebaseAuth b232 = C0692d.b(c0702n16);
                            R2.C y8 = E2.e.y(l.f11718a, b232);
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0692d5.f11778c;
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (b232.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, b232, null)) {
                                Y4.z.b(abstractActivityC0918A.getApplicationContext(), b232);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 10));
                            return;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList31 = new ArrayList();
                            C0702n c0702n17 = (C0702n) ((ArrayList) obj).get(0);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b242 = C0692d.b(c0702n17);
                                if (b242.f10927f != null && (map = (Map) C0700l.f11801a.get(c0702n17.f11806a)) != null) {
                                    map.remove(((C0329g) b242.f10927f).f7966b.f7952a);
                                }
                                b242.q();
                                Y4.D d4 = b242.f10943x;
                                if (d4 != null) {
                                    C0334l c0334l = d4.f7898b;
                                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                                }
                                arrayList31.add(0, null);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(s8.k.x(e13));
                                return;
                            }
                        case 18:
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = (ArrayList) obj;
                            C0702n c0702n18 = (C0702n) arrayList33.get(0);
                            String str19 = (String) arrayList33.get(1);
                            C0704p c0704p13 = new C0704p(arrayList32, c3, 4);
                            c0692d.getClass();
                            FirebaseAuth b252 = C0692d.b(c0702n18);
                            b252.getClass();
                            com.google.android.gms.common.internal.D.d(str19);
                            b252.f10926e.zzc(b252.f10922a, str19, b252.f10932k).addOnCompleteListener(new J5.M(c0704p13, 14));
                            return;
                        case 19:
                            ArrayList arrayList34 = new ArrayList();
                            ArrayList arrayList35 = (ArrayList) obj;
                            C0702n c0702n19 = (C0702n) arrayList35.get(0);
                            String str20 = (String) arrayList35.get(1);
                            D d7 = (D) arrayList35.get(2);
                            final C0704p c0704p14 = new C0704p(arrayList34, c3, 5);
                            c0692d.getClass();
                            FirebaseAuth b262 = C0692d.b(c0702n19);
                            if (d7 != null) {
                                final int i102 = 1;
                                b262.d(str20, t2.c.l(d7)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i102) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            } else {
                                b262.getClass();
                                com.google.android.gms.common.internal.D.d(str20);
                                final int i112 = 0;
                                b262.d(str20, null).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i112) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ArrayList arrayList36 = new ArrayList();
                            ArrayList arrayList37 = (ArrayList) obj;
                            C0702n c0702n20 = (C0702n) arrayList37.get(0);
                            String str21 = (String) arrayList37.get(1);
                            D d9 = (D) arrayList37.get(2);
                            C0704p c0704p15 = new C0704p(arrayList36, c3, 6);
                            c0692d.getClass();
                            FirebaseAuth b27 = C0692d.b(c0702n20);
                            C0302b l8 = t2.c.l(d9);
                            b27.getClass();
                            com.google.android.gms.common.internal.D.d(str21);
                            if (!l8.f7540t) {
                                throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
                            }
                            String str22 = b27.f10930i;
                            if (str22 != null) {
                                l8.f7541u = str22;
                            }
                            new X4.P(b27, str21, l8, 1).z(b27, b27.f10932k, b27.m).addOnCompleteListener(new J5.M(c0704p15, 12));
                            return;
                        case 21:
                            C0692d c0692d6 = c0692d;
                            ArrayList arrayList38 = new ArrayList();
                            ArrayList arrayList39 = (ArrayList) obj;
                            C0702n c0702n21 = (C0702n) arrayList39.get(0);
                            String str23 = (String) arrayList39.get(1);
                            c0692d6.getClass();
                            try {
                                FirebaseAuth b28 = C0692d.b(c0702n21);
                                if (str23 == null) {
                                    synchronized (b28.f10929h) {
                                        b28.f10930i = zzaev.zza();
                                    }
                                    arrayList38.add(0, b28.a());
                                    c3.h(arrayList38);
                                    return;
                                }
                                b28.getClass();
                                com.google.android.gms.common.internal.D.d(str23);
                                synchronized (b28.f10929h) {
                                    b28.f10930i = str23;
                                }
                                arrayList38.add(0, b28.a());
                                c3.h(arrayList38);
                                return;
                            } catch (Exception e14) {
                                c3.h(s8.k.x(e14));
                                return;
                            }
                        default:
                            ArrayList arrayList40 = new ArrayList();
                            ArrayList arrayList41 = (ArrayList) obj;
                            C0702n c0702n22 = (C0702n) arrayList41.get(0);
                            G g2 = (G) arrayList41.get(1);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b29 = C0692d.b(c0702n22);
                                b29.f10928g.f7961a = g2.f11698a.booleanValue();
                                Boolean bool = g2.f11702e;
                                C0327e c0327e = b29.f10928g;
                                if (bool != null) {
                                    c0327e.f7962b = bool.booleanValue();
                                }
                                String str24 = g2.f11700c;
                                if (str24 != null && (str = g2.f11701d) != null) {
                                    c0327e.f7963c = str24;
                                    c0327e.f7964d = str;
                                }
                                arrayList40.add(0, null);
                                c3.h(arrayList40);
                                return;
                            } catch (Exception e15) {
                                c3.h(s8.k.x(e15));
                                return;
                            }
                    }
                }
            });
        } else {
            b26.F(null);
        }
        J5.B b27 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.setSettings", (Object) rVar, (Object) null, 16);
        if (c0692d != null) {
            final int i27 = 22;
            b27.F(new Z6.b() { // from class: e7.o
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    Task<W> zza;
                    Task task;
                    Map map;
                    String str;
                    switch (i27) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d2 = c0692d;
                            c0692d2.getClass();
                            try {
                                FirebaseAuth b102 = C0692d.b(c0702n);
                                com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b102, 2);
                                StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_auth/id-token/");
                                Q4.i iVar = b102.f10922a;
                                iVar.b();
                                sb.append(iVar.f5449b);
                                String sb2 = sb.toString();
                                Z6.j jVar = new Z6.j(c0692d2.f11776a, sb2);
                                jVar.a(aVar);
                                c0692d2.f11779d.put(jVar, aVar);
                                arrayList.add(0, sb2);
                                c3.h(arrayList);
                                return;
                            } catch (Exception e9) {
                                c3.h(s8.k.x(e9));
                                return;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            C0702n c0702n2 = (C0702n) arrayList3.get(0);
                            String str2 = (String) arrayList3.get(1);
                            C0704p c0704p = new C0704p(arrayList2, c3, 7);
                            c0692d.getClass();
                            FirebaseAuth b112 = C0692d.b(c0702n2);
                            b112.getClass();
                            com.google.android.gms.common.internal.D.d(str2);
                            b112.f10926e.zzd(b112.f10922a, str2, b112.f10932k).addOnCompleteListener(new J5.M(c0704p, 6));
                            return;
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d3 = c0692d;
                            c0692d3.getClass();
                            try {
                                FirebaseAuth b122 = C0692d.b(c0702n3);
                                com.dexterous.flutterlocalnotifications.a aVar2 = new com.dexterous.flutterlocalnotifications.a(b122, 1);
                                StringBuilder sb3 = new StringBuilder("plugins.flutter.io/firebase_auth/auth-state/");
                                Q4.i iVar2 = b122.f10922a;
                                iVar2.b();
                                sb3.append(iVar2.f5449b);
                                String sb4 = sb3.toString();
                                Z6.j jVar2 = new Z6.j(c0692d3.f11776a, sb4);
                                jVar2.a(aVar2);
                                c0692d3.f11779d.put(jVar2, aVar2);
                                arrayList4.add(0, sb4);
                                c3.h(arrayList4);
                                return;
                            } catch (Exception e10) {
                                c3.h(s8.k.x(e10));
                                return;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            S s5 = (S) arrayList6.get(1);
                            C0692d c0692d4 = c0692d;
                            c0692d4.getClass();
                            try {
                                String str3 = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID().toString();
                                Z6.j jVar3 = new Z6.j(c0692d4.f11776a, str3);
                                String str4 = s5.f11751f;
                                X4.z zVar = null;
                                C0333k c0333k = str4 != null ? (C0333k) C0700l.f11802b.get(str4) : null;
                                String str5 = s5.f11750e;
                                if (str5 != null) {
                                    Iterator it = C0700l.f11803c.keySet().iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = ((C0332j) C0700l.f11803c.get((String) it.next())).h().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                X4.t tVar = (X4.t) it2.next();
                                                if (tVar.a().equals(str5) && (tVar instanceof X4.z)) {
                                                    zVar = (X4.z) tVar;
                                                }
                                            }
                                        }
                                    }
                                }
                                V v9 = new V(c0692d4.f11778c, c0702n4, s5, c0333k, zVar, new f0(20));
                                jVar3.a(v9);
                                c0692d4.f11779d.put(jVar3, v9);
                                arrayList5.add(0, str3);
                                c3.h(arrayList5);
                                return;
                            } catch (Exception e11) {
                                c3.h(s8.k.x(e11));
                                return;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            c0692d.getClass();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p2 = new C0704p(arrayList9, c3, 8);
                            c0692d.getClass();
                            C0692d.b(c0702n5).c().addOnCompleteListener(new J5.M(c0704p2, 15));
                            return;
                        case 6:
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            C0702n c0702n6 = (C0702n) arrayList11.get(0);
                            boolean z8 = true;
                            String str6 = (String) arrayList11.get(1);
                            Number number = (Number) arrayList11.get(2);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0692d.getClass();
                            try {
                                FirebaseAuth b132 = C0692d.b(c0702n6);
                                int intValue = valueOf.intValue();
                                b132.getClass();
                                com.google.android.gms.common.internal.D.d(str6);
                                if (intValue < 0 || intValue > 65535) {
                                    z8 = false;
                                }
                                com.google.android.gms.common.internal.D.a("Port number must be in the range 0-65535", z8);
                                zzagd.zza(b132.f10922a, str6, intValue);
                                arrayList10.add(0, null);
                                c3.h(arrayList10);
                                return;
                            } catch (Exception e12) {
                                c3.h(s8.k.x(e12));
                                return;
                            }
                        case 7:
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            C0702n c0702n7 = (C0702n) arrayList13.get(0);
                            String str7 = (String) arrayList13.get(1);
                            C0704p c0704p3 = new C0704p(arrayList12, c3, 9);
                            c0692d.getClass();
                            FirebaseAuth b142 = C0692d.b(c0702n7);
                            b142.getClass();
                            com.google.android.gms.common.internal.D.d(str7);
                            b142.f10926e.zza(b142.f10922a, str7, b142.f10932k).addOnCompleteListener(new J5.M(c0704p3, 5));
                            return;
                        case 8:
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            C0702n c0702n8 = (C0702n) arrayList15.get(0);
                            String str8 = (String) arrayList15.get(1);
                            C0704p c0704p4 = new C0704p(arrayList14, c3, 10);
                            c0692d.getClass();
                            FirebaseAuth b152 = C0692d.b(c0702n8);
                            b152.getClass();
                            com.google.android.gms.common.internal.D.d(str8);
                            b152.f10926e.zzb(b152.f10922a, str8, b152.f10932k).addOnCompleteListener(new J5.M(c0704p4, 8));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            C0702n c0702n9 = (C0702n) arrayList17.get(0);
                            String str9 = (String) arrayList17.get(1);
                            String str10 = (String) arrayList17.get(2);
                            C0704p c0704p5 = new C0704p(arrayList16, c3, 11);
                            c0692d.getClass();
                            FirebaseAuth b162 = C0692d.b(c0702n9);
                            b162.getClass();
                            com.google.android.gms.common.internal.D.d(str9);
                            com.google.android.gms.common.internal.D.d(str10);
                            b162.f10926e.zza(b162.f10922a, str9, str10, b162.f10932k).addOnCompleteListener(new J5.M(c0704p5, 11));
                            return;
                        case 10:
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = (ArrayList) obj;
                            C0702n c0702n10 = (C0702n) arrayList19.get(0);
                            String str11 = (String) arrayList19.get(1);
                            String str12 = (String) arrayList19.get(2);
                            C0704p c0704p6 = new C0704p(arrayList18, c3, 12);
                            c0692d.getClass();
                            FirebaseAuth b172 = C0692d.b(c0702n10);
                            b172.getClass();
                            com.google.android.gms.common.internal.D.d(str11);
                            com.google.android.gms.common.internal.D.d(str12);
                            new X4.N(b172, str11, str12, 1).z(b172, b172.f10932k, b172.f10934o).addOnCompleteListener(new J5.M(c0704p6, 16));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList20 = new ArrayList();
                            ArrayList arrayList21 = (ArrayList) obj;
                            C0702n c0702n11 = (C0702n) arrayList21.get(0);
                            String str13 = (String) arrayList21.get(1);
                            String str14 = (String) arrayList21.get(2);
                            C0704p c0704p7 = new C0704p(arrayList20, c3, 1);
                            c0692d.getClass();
                            FirebaseAuth b182 = C0692d.b(c0702n11);
                            b182.getClass();
                            com.google.android.gms.common.internal.D.d(str13);
                            com.google.android.gms.common.internal.D.d(str14);
                            String str15 = b182.f10932k;
                            new X4.H(b182, str13, false, null, str14, str15).z(b182, str15, b182.f10933n).addOnCompleteListener(new J5.M(c0704p7, 4));
                            return;
                        case 12:
                            ArrayList arrayList22 = new ArrayList();
                            C0702n c0702n12 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p8 = new C0704p(arrayList22, c3, 13);
                            c0692d.getClass();
                            FirebaseAuth b192 = C0692d.b(c0702n12);
                            AbstractC0315o abstractC0315o = b192.f10927f;
                            if (abstractC0315o == null || !abstractC0315o.i()) {
                                zza = b192.f10926e.zza(b192.f10922a, new C0308h(b192), b192.f10932k);
                            } else {
                                C0329g c0329g = (C0329g) b192.f10927f;
                                c0329g.f7974w = false;
                                zza = Tasks.forResult(new W(c0329g));
                            }
                            zza.addOnCompleteListener(new J5.M(c0704p8, 13));
                            return;
                        case 13:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map2 = (Map) arrayList24.get(1);
                            C0704p c0704p9 = new C0704p(arrayList23, c3, 14);
                            c0692d.getClass();
                            FirebaseAuth b202 = C0692d.b(c0702n13);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (n2 == null) {
                                throw AbstractC1198l.k();
                            }
                            b202.g(n2).addOnCompleteListener(new J5.M(c0704p9, 9));
                            return;
                        case 14:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            String str16 = (String) arrayList26.get(1);
                            C0704p c0704p10 = new C0704p(arrayList25, c3, 0);
                            c0692d.getClass();
                            FirebaseAuth b212 = C0692d.b(c0702n14);
                            b212.getClass();
                            com.google.android.gms.common.internal.D.d(str16);
                            b212.f10926e.zza(b212.f10922a, str16, b212.f10932k, new C0308h(b212)).addOnCompleteListener(new J5.M(c0704p10, 7));
                            return;
                        case 15:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj;
                            C0702n c0702n15 = (C0702n) arrayList28.get(0);
                            String str17 = (String) arrayList28.get(1);
                            String str18 = (String) arrayList28.get(2);
                            C0704p c0704p11 = new C0704p(arrayList27, c3, 2);
                            c0692d.getClass();
                            FirebaseAuth b222 = C0692d.b(c0702n15);
                            b222.getClass();
                            b222.g(D3.c.H(str17, str18)).addOnCompleteListener(new J5.M(c0704p11, 3));
                            return;
                        case 16:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj;
                            C0702n c0702n16 = (C0702n) arrayList30.get(0);
                            L l = (L) arrayList30.get(1);
                            C0704p c0704p12 = new C0704p(arrayList29, c3, 3);
                            C0692d c0692d5 = c0692d;
                            c0692d5.getClass();
                            FirebaseAuth b232 = C0692d.b(c0702n16);
                            R2.C y8 = E2.e.y(l.f11718a, b232);
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0692d5.f11778c;
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (b232.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, b232, null)) {
                                Y4.z.b(abstractActivityC0918A.getApplicationContext(), b232);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 10));
                            return;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList31 = new ArrayList();
                            C0702n c0702n17 = (C0702n) ((ArrayList) obj).get(0);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b242 = C0692d.b(c0702n17);
                                if (b242.f10927f != null && (map = (Map) C0700l.f11801a.get(c0702n17.f11806a)) != null) {
                                    map.remove(((C0329g) b242.f10927f).f7966b.f7952a);
                                }
                                b242.q();
                                Y4.D d4 = b242.f10943x;
                                if (d4 != null) {
                                    C0334l c0334l = d4.f7898b;
                                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                                }
                                arrayList31.add(0, null);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(s8.k.x(e13));
                                return;
                            }
                        case 18:
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = (ArrayList) obj;
                            C0702n c0702n18 = (C0702n) arrayList33.get(0);
                            String str19 = (String) arrayList33.get(1);
                            C0704p c0704p13 = new C0704p(arrayList32, c3, 4);
                            c0692d.getClass();
                            FirebaseAuth b252 = C0692d.b(c0702n18);
                            b252.getClass();
                            com.google.android.gms.common.internal.D.d(str19);
                            b252.f10926e.zzc(b252.f10922a, str19, b252.f10932k).addOnCompleteListener(new J5.M(c0704p13, 14));
                            return;
                        case 19:
                            ArrayList arrayList34 = new ArrayList();
                            ArrayList arrayList35 = (ArrayList) obj;
                            C0702n c0702n19 = (C0702n) arrayList35.get(0);
                            String str20 = (String) arrayList35.get(1);
                            D d7 = (D) arrayList35.get(2);
                            final C0704p c0704p14 = new C0704p(arrayList34, c3, 5);
                            c0692d.getClass();
                            FirebaseAuth b262 = C0692d.b(c0702n19);
                            if (d7 != null) {
                                final int i102 = 1;
                                b262.d(str20, t2.c.l(d7)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i102) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            } else {
                                b262.getClass();
                                com.google.android.gms.common.internal.D.d(str20);
                                final int i112 = 0;
                                b262.d(str20, null).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i112) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ArrayList arrayList36 = new ArrayList();
                            ArrayList arrayList37 = (ArrayList) obj;
                            C0702n c0702n20 = (C0702n) arrayList37.get(0);
                            String str21 = (String) arrayList37.get(1);
                            D d9 = (D) arrayList37.get(2);
                            C0704p c0704p15 = new C0704p(arrayList36, c3, 6);
                            c0692d.getClass();
                            FirebaseAuth b272 = C0692d.b(c0702n20);
                            C0302b l8 = t2.c.l(d9);
                            b272.getClass();
                            com.google.android.gms.common.internal.D.d(str21);
                            if (!l8.f7540t) {
                                throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
                            }
                            String str22 = b272.f10930i;
                            if (str22 != null) {
                                l8.f7541u = str22;
                            }
                            new X4.P(b272, str21, l8, 1).z(b272, b272.f10932k, b272.m).addOnCompleteListener(new J5.M(c0704p15, 12));
                            return;
                        case 21:
                            C0692d c0692d6 = c0692d;
                            ArrayList arrayList38 = new ArrayList();
                            ArrayList arrayList39 = (ArrayList) obj;
                            C0702n c0702n21 = (C0702n) arrayList39.get(0);
                            String str23 = (String) arrayList39.get(1);
                            c0692d6.getClass();
                            try {
                                FirebaseAuth b28 = C0692d.b(c0702n21);
                                if (str23 == null) {
                                    synchronized (b28.f10929h) {
                                        b28.f10930i = zzaev.zza();
                                    }
                                    arrayList38.add(0, b28.a());
                                    c3.h(arrayList38);
                                    return;
                                }
                                b28.getClass();
                                com.google.android.gms.common.internal.D.d(str23);
                                synchronized (b28.f10929h) {
                                    b28.f10930i = str23;
                                }
                                arrayList38.add(0, b28.a());
                                c3.h(arrayList38);
                                return;
                            } catch (Exception e14) {
                                c3.h(s8.k.x(e14));
                                return;
                            }
                        default:
                            ArrayList arrayList40 = new ArrayList();
                            ArrayList arrayList41 = (ArrayList) obj;
                            C0702n c0702n22 = (C0702n) arrayList41.get(0);
                            G g2 = (G) arrayList41.get(1);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b29 = C0692d.b(c0702n22);
                                b29.f10928g.f7961a = g2.f11698a.booleanValue();
                                Boolean bool = g2.f11702e;
                                C0327e c0327e = b29.f10928g;
                                if (bool != null) {
                                    c0327e.f7962b = bool.booleanValue();
                                }
                                String str24 = g2.f11700c;
                                if (str24 != null && (str = g2.f11701d) != null) {
                                    c0327e.f7963c = str24;
                                    c0327e.f7964d = str;
                                }
                                arrayList40.add(0, null);
                                c3.h(arrayList40);
                                return;
                            } catch (Exception e15) {
                                c3.h(s8.k.x(e15));
                                return;
                            }
                    }
                }
            });
        } else {
            b27.F(null);
        }
        J5.B b28 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.verifyPasswordResetCode", (Object) rVar, (Object) null, 16);
        if (c0692d != null) {
            final int i28 = 1;
            b28.F(new Z6.b() { // from class: e7.o
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    Task<W> zza;
                    Task task;
                    Map map;
                    String str;
                    switch (i28) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d2 = c0692d;
                            c0692d2.getClass();
                            try {
                                FirebaseAuth b102 = C0692d.b(c0702n);
                                com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b102, 2);
                                StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_auth/id-token/");
                                Q4.i iVar = b102.f10922a;
                                iVar.b();
                                sb.append(iVar.f5449b);
                                String sb2 = sb.toString();
                                Z6.j jVar = new Z6.j(c0692d2.f11776a, sb2);
                                jVar.a(aVar);
                                c0692d2.f11779d.put(jVar, aVar);
                                arrayList.add(0, sb2);
                                c3.h(arrayList);
                                return;
                            } catch (Exception e9) {
                                c3.h(s8.k.x(e9));
                                return;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            C0702n c0702n2 = (C0702n) arrayList3.get(0);
                            String str2 = (String) arrayList3.get(1);
                            C0704p c0704p = new C0704p(arrayList2, c3, 7);
                            c0692d.getClass();
                            FirebaseAuth b112 = C0692d.b(c0702n2);
                            b112.getClass();
                            com.google.android.gms.common.internal.D.d(str2);
                            b112.f10926e.zzd(b112.f10922a, str2, b112.f10932k).addOnCompleteListener(new J5.M(c0704p, 6));
                            return;
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d3 = c0692d;
                            c0692d3.getClass();
                            try {
                                FirebaseAuth b122 = C0692d.b(c0702n3);
                                com.dexterous.flutterlocalnotifications.a aVar2 = new com.dexterous.flutterlocalnotifications.a(b122, 1);
                                StringBuilder sb3 = new StringBuilder("plugins.flutter.io/firebase_auth/auth-state/");
                                Q4.i iVar2 = b122.f10922a;
                                iVar2.b();
                                sb3.append(iVar2.f5449b);
                                String sb4 = sb3.toString();
                                Z6.j jVar2 = new Z6.j(c0692d3.f11776a, sb4);
                                jVar2.a(aVar2);
                                c0692d3.f11779d.put(jVar2, aVar2);
                                arrayList4.add(0, sb4);
                                c3.h(arrayList4);
                                return;
                            } catch (Exception e10) {
                                c3.h(s8.k.x(e10));
                                return;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            S s5 = (S) arrayList6.get(1);
                            C0692d c0692d4 = c0692d;
                            c0692d4.getClass();
                            try {
                                String str3 = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID().toString();
                                Z6.j jVar3 = new Z6.j(c0692d4.f11776a, str3);
                                String str4 = s5.f11751f;
                                X4.z zVar = null;
                                C0333k c0333k = str4 != null ? (C0333k) C0700l.f11802b.get(str4) : null;
                                String str5 = s5.f11750e;
                                if (str5 != null) {
                                    Iterator it = C0700l.f11803c.keySet().iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = ((C0332j) C0700l.f11803c.get((String) it.next())).h().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                X4.t tVar = (X4.t) it2.next();
                                                if (tVar.a().equals(str5) && (tVar instanceof X4.z)) {
                                                    zVar = (X4.z) tVar;
                                                }
                                            }
                                        }
                                    }
                                }
                                V v9 = new V(c0692d4.f11778c, c0702n4, s5, c0333k, zVar, new f0(20));
                                jVar3.a(v9);
                                c0692d4.f11779d.put(jVar3, v9);
                                arrayList5.add(0, str3);
                                c3.h(arrayList5);
                                return;
                            } catch (Exception e11) {
                                c3.h(s8.k.x(e11));
                                return;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            c0692d.getClass();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p2 = new C0704p(arrayList9, c3, 8);
                            c0692d.getClass();
                            C0692d.b(c0702n5).c().addOnCompleteListener(new J5.M(c0704p2, 15));
                            return;
                        case 6:
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            C0702n c0702n6 = (C0702n) arrayList11.get(0);
                            boolean z8 = true;
                            String str6 = (String) arrayList11.get(1);
                            Number number = (Number) arrayList11.get(2);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0692d.getClass();
                            try {
                                FirebaseAuth b132 = C0692d.b(c0702n6);
                                int intValue = valueOf.intValue();
                                b132.getClass();
                                com.google.android.gms.common.internal.D.d(str6);
                                if (intValue < 0 || intValue > 65535) {
                                    z8 = false;
                                }
                                com.google.android.gms.common.internal.D.a("Port number must be in the range 0-65535", z8);
                                zzagd.zza(b132.f10922a, str6, intValue);
                                arrayList10.add(0, null);
                                c3.h(arrayList10);
                                return;
                            } catch (Exception e12) {
                                c3.h(s8.k.x(e12));
                                return;
                            }
                        case 7:
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            C0702n c0702n7 = (C0702n) arrayList13.get(0);
                            String str7 = (String) arrayList13.get(1);
                            C0704p c0704p3 = new C0704p(arrayList12, c3, 9);
                            c0692d.getClass();
                            FirebaseAuth b142 = C0692d.b(c0702n7);
                            b142.getClass();
                            com.google.android.gms.common.internal.D.d(str7);
                            b142.f10926e.zza(b142.f10922a, str7, b142.f10932k).addOnCompleteListener(new J5.M(c0704p3, 5));
                            return;
                        case 8:
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            C0702n c0702n8 = (C0702n) arrayList15.get(0);
                            String str8 = (String) arrayList15.get(1);
                            C0704p c0704p4 = new C0704p(arrayList14, c3, 10);
                            c0692d.getClass();
                            FirebaseAuth b152 = C0692d.b(c0702n8);
                            b152.getClass();
                            com.google.android.gms.common.internal.D.d(str8);
                            b152.f10926e.zzb(b152.f10922a, str8, b152.f10932k).addOnCompleteListener(new J5.M(c0704p4, 8));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            C0702n c0702n9 = (C0702n) arrayList17.get(0);
                            String str9 = (String) arrayList17.get(1);
                            String str10 = (String) arrayList17.get(2);
                            C0704p c0704p5 = new C0704p(arrayList16, c3, 11);
                            c0692d.getClass();
                            FirebaseAuth b162 = C0692d.b(c0702n9);
                            b162.getClass();
                            com.google.android.gms.common.internal.D.d(str9);
                            com.google.android.gms.common.internal.D.d(str10);
                            b162.f10926e.zza(b162.f10922a, str9, str10, b162.f10932k).addOnCompleteListener(new J5.M(c0704p5, 11));
                            return;
                        case 10:
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = (ArrayList) obj;
                            C0702n c0702n10 = (C0702n) arrayList19.get(0);
                            String str11 = (String) arrayList19.get(1);
                            String str12 = (String) arrayList19.get(2);
                            C0704p c0704p6 = new C0704p(arrayList18, c3, 12);
                            c0692d.getClass();
                            FirebaseAuth b172 = C0692d.b(c0702n10);
                            b172.getClass();
                            com.google.android.gms.common.internal.D.d(str11);
                            com.google.android.gms.common.internal.D.d(str12);
                            new X4.N(b172, str11, str12, 1).z(b172, b172.f10932k, b172.f10934o).addOnCompleteListener(new J5.M(c0704p6, 16));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList20 = new ArrayList();
                            ArrayList arrayList21 = (ArrayList) obj;
                            C0702n c0702n11 = (C0702n) arrayList21.get(0);
                            String str13 = (String) arrayList21.get(1);
                            String str14 = (String) arrayList21.get(2);
                            C0704p c0704p7 = new C0704p(arrayList20, c3, 1);
                            c0692d.getClass();
                            FirebaseAuth b182 = C0692d.b(c0702n11);
                            b182.getClass();
                            com.google.android.gms.common.internal.D.d(str13);
                            com.google.android.gms.common.internal.D.d(str14);
                            String str15 = b182.f10932k;
                            new X4.H(b182, str13, false, null, str14, str15).z(b182, str15, b182.f10933n).addOnCompleteListener(new J5.M(c0704p7, 4));
                            return;
                        case 12:
                            ArrayList arrayList22 = new ArrayList();
                            C0702n c0702n12 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p8 = new C0704p(arrayList22, c3, 13);
                            c0692d.getClass();
                            FirebaseAuth b192 = C0692d.b(c0702n12);
                            AbstractC0315o abstractC0315o = b192.f10927f;
                            if (abstractC0315o == null || !abstractC0315o.i()) {
                                zza = b192.f10926e.zza(b192.f10922a, new C0308h(b192), b192.f10932k);
                            } else {
                                C0329g c0329g = (C0329g) b192.f10927f;
                                c0329g.f7974w = false;
                                zza = Tasks.forResult(new W(c0329g));
                            }
                            zza.addOnCompleteListener(new J5.M(c0704p8, 13));
                            return;
                        case 13:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map2 = (Map) arrayList24.get(1);
                            C0704p c0704p9 = new C0704p(arrayList23, c3, 14);
                            c0692d.getClass();
                            FirebaseAuth b202 = C0692d.b(c0702n13);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (n2 == null) {
                                throw AbstractC1198l.k();
                            }
                            b202.g(n2).addOnCompleteListener(new J5.M(c0704p9, 9));
                            return;
                        case 14:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            String str16 = (String) arrayList26.get(1);
                            C0704p c0704p10 = new C0704p(arrayList25, c3, 0);
                            c0692d.getClass();
                            FirebaseAuth b212 = C0692d.b(c0702n14);
                            b212.getClass();
                            com.google.android.gms.common.internal.D.d(str16);
                            b212.f10926e.zza(b212.f10922a, str16, b212.f10932k, new C0308h(b212)).addOnCompleteListener(new J5.M(c0704p10, 7));
                            return;
                        case 15:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj;
                            C0702n c0702n15 = (C0702n) arrayList28.get(0);
                            String str17 = (String) arrayList28.get(1);
                            String str18 = (String) arrayList28.get(2);
                            C0704p c0704p11 = new C0704p(arrayList27, c3, 2);
                            c0692d.getClass();
                            FirebaseAuth b222 = C0692d.b(c0702n15);
                            b222.getClass();
                            b222.g(D3.c.H(str17, str18)).addOnCompleteListener(new J5.M(c0704p11, 3));
                            return;
                        case 16:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj;
                            C0702n c0702n16 = (C0702n) arrayList30.get(0);
                            L l = (L) arrayList30.get(1);
                            C0704p c0704p12 = new C0704p(arrayList29, c3, 3);
                            C0692d c0692d5 = c0692d;
                            c0692d5.getClass();
                            FirebaseAuth b232 = C0692d.b(c0702n16);
                            R2.C y8 = E2.e.y(l.f11718a, b232);
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0692d5.f11778c;
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (b232.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, b232, null)) {
                                Y4.z.b(abstractActivityC0918A.getApplicationContext(), b232);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 10));
                            return;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList31 = new ArrayList();
                            C0702n c0702n17 = (C0702n) ((ArrayList) obj).get(0);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b242 = C0692d.b(c0702n17);
                                if (b242.f10927f != null && (map = (Map) C0700l.f11801a.get(c0702n17.f11806a)) != null) {
                                    map.remove(((C0329g) b242.f10927f).f7966b.f7952a);
                                }
                                b242.q();
                                Y4.D d4 = b242.f10943x;
                                if (d4 != null) {
                                    C0334l c0334l = d4.f7898b;
                                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                                }
                                arrayList31.add(0, null);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(s8.k.x(e13));
                                return;
                            }
                        case 18:
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = (ArrayList) obj;
                            C0702n c0702n18 = (C0702n) arrayList33.get(0);
                            String str19 = (String) arrayList33.get(1);
                            C0704p c0704p13 = new C0704p(arrayList32, c3, 4);
                            c0692d.getClass();
                            FirebaseAuth b252 = C0692d.b(c0702n18);
                            b252.getClass();
                            com.google.android.gms.common.internal.D.d(str19);
                            b252.f10926e.zzc(b252.f10922a, str19, b252.f10932k).addOnCompleteListener(new J5.M(c0704p13, 14));
                            return;
                        case 19:
                            ArrayList arrayList34 = new ArrayList();
                            ArrayList arrayList35 = (ArrayList) obj;
                            C0702n c0702n19 = (C0702n) arrayList35.get(0);
                            String str20 = (String) arrayList35.get(1);
                            D d7 = (D) arrayList35.get(2);
                            final C0704p c0704p14 = new C0704p(arrayList34, c3, 5);
                            c0692d.getClass();
                            FirebaseAuth b262 = C0692d.b(c0702n19);
                            if (d7 != null) {
                                final int i102 = 1;
                                b262.d(str20, t2.c.l(d7)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i102) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            } else {
                                b262.getClass();
                                com.google.android.gms.common.internal.D.d(str20);
                                final int i112 = 0;
                                b262.d(str20, null).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i112) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ArrayList arrayList36 = new ArrayList();
                            ArrayList arrayList37 = (ArrayList) obj;
                            C0702n c0702n20 = (C0702n) arrayList37.get(0);
                            String str21 = (String) arrayList37.get(1);
                            D d9 = (D) arrayList37.get(2);
                            C0704p c0704p15 = new C0704p(arrayList36, c3, 6);
                            c0692d.getClass();
                            FirebaseAuth b272 = C0692d.b(c0702n20);
                            C0302b l8 = t2.c.l(d9);
                            b272.getClass();
                            com.google.android.gms.common.internal.D.d(str21);
                            if (!l8.f7540t) {
                                throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
                            }
                            String str22 = b272.f10930i;
                            if (str22 != null) {
                                l8.f7541u = str22;
                            }
                            new X4.P(b272, str21, l8, 1).z(b272, b272.f10932k, b272.m).addOnCompleteListener(new J5.M(c0704p15, 12));
                            return;
                        case 21:
                            C0692d c0692d6 = c0692d;
                            ArrayList arrayList38 = new ArrayList();
                            ArrayList arrayList39 = (ArrayList) obj;
                            C0702n c0702n21 = (C0702n) arrayList39.get(0);
                            String str23 = (String) arrayList39.get(1);
                            c0692d6.getClass();
                            try {
                                FirebaseAuth b282 = C0692d.b(c0702n21);
                                if (str23 == null) {
                                    synchronized (b282.f10929h) {
                                        b282.f10930i = zzaev.zza();
                                    }
                                    arrayList38.add(0, b282.a());
                                    c3.h(arrayList38);
                                    return;
                                }
                                b282.getClass();
                                com.google.android.gms.common.internal.D.d(str23);
                                synchronized (b282.f10929h) {
                                    b282.f10930i = str23;
                                }
                                arrayList38.add(0, b282.a());
                                c3.h(arrayList38);
                                return;
                            } catch (Exception e14) {
                                c3.h(s8.k.x(e14));
                                return;
                            }
                        default:
                            ArrayList arrayList40 = new ArrayList();
                            ArrayList arrayList41 = (ArrayList) obj;
                            C0702n c0702n22 = (C0702n) arrayList41.get(0);
                            G g2 = (G) arrayList41.get(1);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b29 = C0692d.b(c0702n22);
                                b29.f10928g.f7961a = g2.f11698a.booleanValue();
                                Boolean bool = g2.f11702e;
                                C0327e c0327e = b29.f10928g;
                                if (bool != null) {
                                    c0327e.f7962b = bool.booleanValue();
                                }
                                String str24 = g2.f11700c;
                                if (str24 != null && (str = g2.f11701d) != null) {
                                    c0327e.f7963c = str24;
                                    c0327e.f7964d = str;
                                }
                                arrayList40.add(0, null);
                                c3.h(arrayList40);
                                return;
                            } catch (Exception e15) {
                                c3.h(s8.k.x(e15));
                                return;
                            }
                    }
                }
            });
        } else {
            b28.F(null);
        }
        r rVar2 = r.f11814e;
        J5.B b29 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.verifyPhoneNumber", (Object) rVar, (Object) null, 16);
        if (c0692d != null) {
            final int i29 = 3;
            b29.F(new Z6.b() { // from class: e7.o
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    Task<W> zza;
                    Task task;
                    Map map;
                    String str;
                    switch (i29) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d2 = c0692d;
                            c0692d2.getClass();
                            try {
                                FirebaseAuth b102 = C0692d.b(c0702n);
                                com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b102, 2);
                                StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_auth/id-token/");
                                Q4.i iVar = b102.f10922a;
                                iVar.b();
                                sb.append(iVar.f5449b);
                                String sb2 = sb.toString();
                                Z6.j jVar = new Z6.j(c0692d2.f11776a, sb2);
                                jVar.a(aVar);
                                c0692d2.f11779d.put(jVar, aVar);
                                arrayList.add(0, sb2);
                                c3.h(arrayList);
                                return;
                            } catch (Exception e9) {
                                c3.h(s8.k.x(e9));
                                return;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            C0702n c0702n2 = (C0702n) arrayList3.get(0);
                            String str2 = (String) arrayList3.get(1);
                            C0704p c0704p = new C0704p(arrayList2, c3, 7);
                            c0692d.getClass();
                            FirebaseAuth b112 = C0692d.b(c0702n2);
                            b112.getClass();
                            com.google.android.gms.common.internal.D.d(str2);
                            b112.f10926e.zzd(b112.f10922a, str2, b112.f10932k).addOnCompleteListener(new J5.M(c0704p, 6));
                            return;
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d3 = c0692d;
                            c0692d3.getClass();
                            try {
                                FirebaseAuth b122 = C0692d.b(c0702n3);
                                com.dexterous.flutterlocalnotifications.a aVar2 = new com.dexterous.flutterlocalnotifications.a(b122, 1);
                                StringBuilder sb3 = new StringBuilder("plugins.flutter.io/firebase_auth/auth-state/");
                                Q4.i iVar2 = b122.f10922a;
                                iVar2.b();
                                sb3.append(iVar2.f5449b);
                                String sb4 = sb3.toString();
                                Z6.j jVar2 = new Z6.j(c0692d3.f11776a, sb4);
                                jVar2.a(aVar2);
                                c0692d3.f11779d.put(jVar2, aVar2);
                                arrayList4.add(0, sb4);
                                c3.h(arrayList4);
                                return;
                            } catch (Exception e10) {
                                c3.h(s8.k.x(e10));
                                return;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            S s5 = (S) arrayList6.get(1);
                            C0692d c0692d4 = c0692d;
                            c0692d4.getClass();
                            try {
                                String str3 = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID().toString();
                                Z6.j jVar3 = new Z6.j(c0692d4.f11776a, str3);
                                String str4 = s5.f11751f;
                                X4.z zVar = null;
                                C0333k c0333k = str4 != null ? (C0333k) C0700l.f11802b.get(str4) : null;
                                String str5 = s5.f11750e;
                                if (str5 != null) {
                                    Iterator it = C0700l.f11803c.keySet().iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = ((C0332j) C0700l.f11803c.get((String) it.next())).h().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                X4.t tVar = (X4.t) it2.next();
                                                if (tVar.a().equals(str5) && (tVar instanceof X4.z)) {
                                                    zVar = (X4.z) tVar;
                                                }
                                            }
                                        }
                                    }
                                }
                                V v9 = new V(c0692d4.f11778c, c0702n4, s5, c0333k, zVar, new f0(20));
                                jVar3.a(v9);
                                c0692d4.f11779d.put(jVar3, v9);
                                arrayList5.add(0, str3);
                                c3.h(arrayList5);
                                return;
                            } catch (Exception e11) {
                                c3.h(s8.k.x(e11));
                                return;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            c0692d.getClass();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p2 = new C0704p(arrayList9, c3, 8);
                            c0692d.getClass();
                            C0692d.b(c0702n5).c().addOnCompleteListener(new J5.M(c0704p2, 15));
                            return;
                        case 6:
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            C0702n c0702n6 = (C0702n) arrayList11.get(0);
                            boolean z8 = true;
                            String str6 = (String) arrayList11.get(1);
                            Number number = (Number) arrayList11.get(2);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0692d.getClass();
                            try {
                                FirebaseAuth b132 = C0692d.b(c0702n6);
                                int intValue = valueOf.intValue();
                                b132.getClass();
                                com.google.android.gms.common.internal.D.d(str6);
                                if (intValue < 0 || intValue > 65535) {
                                    z8 = false;
                                }
                                com.google.android.gms.common.internal.D.a("Port number must be in the range 0-65535", z8);
                                zzagd.zza(b132.f10922a, str6, intValue);
                                arrayList10.add(0, null);
                                c3.h(arrayList10);
                                return;
                            } catch (Exception e12) {
                                c3.h(s8.k.x(e12));
                                return;
                            }
                        case 7:
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            C0702n c0702n7 = (C0702n) arrayList13.get(0);
                            String str7 = (String) arrayList13.get(1);
                            C0704p c0704p3 = new C0704p(arrayList12, c3, 9);
                            c0692d.getClass();
                            FirebaseAuth b142 = C0692d.b(c0702n7);
                            b142.getClass();
                            com.google.android.gms.common.internal.D.d(str7);
                            b142.f10926e.zza(b142.f10922a, str7, b142.f10932k).addOnCompleteListener(new J5.M(c0704p3, 5));
                            return;
                        case 8:
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            C0702n c0702n8 = (C0702n) arrayList15.get(0);
                            String str8 = (String) arrayList15.get(1);
                            C0704p c0704p4 = new C0704p(arrayList14, c3, 10);
                            c0692d.getClass();
                            FirebaseAuth b152 = C0692d.b(c0702n8);
                            b152.getClass();
                            com.google.android.gms.common.internal.D.d(str8);
                            b152.f10926e.zzb(b152.f10922a, str8, b152.f10932k).addOnCompleteListener(new J5.M(c0704p4, 8));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            C0702n c0702n9 = (C0702n) arrayList17.get(0);
                            String str9 = (String) arrayList17.get(1);
                            String str10 = (String) arrayList17.get(2);
                            C0704p c0704p5 = new C0704p(arrayList16, c3, 11);
                            c0692d.getClass();
                            FirebaseAuth b162 = C0692d.b(c0702n9);
                            b162.getClass();
                            com.google.android.gms.common.internal.D.d(str9);
                            com.google.android.gms.common.internal.D.d(str10);
                            b162.f10926e.zza(b162.f10922a, str9, str10, b162.f10932k).addOnCompleteListener(new J5.M(c0704p5, 11));
                            return;
                        case 10:
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = (ArrayList) obj;
                            C0702n c0702n10 = (C0702n) arrayList19.get(0);
                            String str11 = (String) arrayList19.get(1);
                            String str12 = (String) arrayList19.get(2);
                            C0704p c0704p6 = new C0704p(arrayList18, c3, 12);
                            c0692d.getClass();
                            FirebaseAuth b172 = C0692d.b(c0702n10);
                            b172.getClass();
                            com.google.android.gms.common.internal.D.d(str11);
                            com.google.android.gms.common.internal.D.d(str12);
                            new X4.N(b172, str11, str12, 1).z(b172, b172.f10932k, b172.f10934o).addOnCompleteListener(new J5.M(c0704p6, 16));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList20 = new ArrayList();
                            ArrayList arrayList21 = (ArrayList) obj;
                            C0702n c0702n11 = (C0702n) arrayList21.get(0);
                            String str13 = (String) arrayList21.get(1);
                            String str14 = (String) arrayList21.get(2);
                            C0704p c0704p7 = new C0704p(arrayList20, c3, 1);
                            c0692d.getClass();
                            FirebaseAuth b182 = C0692d.b(c0702n11);
                            b182.getClass();
                            com.google.android.gms.common.internal.D.d(str13);
                            com.google.android.gms.common.internal.D.d(str14);
                            String str15 = b182.f10932k;
                            new X4.H(b182, str13, false, null, str14, str15).z(b182, str15, b182.f10933n).addOnCompleteListener(new J5.M(c0704p7, 4));
                            return;
                        case 12:
                            ArrayList arrayList22 = new ArrayList();
                            C0702n c0702n12 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p8 = new C0704p(arrayList22, c3, 13);
                            c0692d.getClass();
                            FirebaseAuth b192 = C0692d.b(c0702n12);
                            AbstractC0315o abstractC0315o = b192.f10927f;
                            if (abstractC0315o == null || !abstractC0315o.i()) {
                                zza = b192.f10926e.zza(b192.f10922a, new C0308h(b192), b192.f10932k);
                            } else {
                                C0329g c0329g = (C0329g) b192.f10927f;
                                c0329g.f7974w = false;
                                zza = Tasks.forResult(new W(c0329g));
                            }
                            zza.addOnCompleteListener(new J5.M(c0704p8, 13));
                            return;
                        case 13:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map2 = (Map) arrayList24.get(1);
                            C0704p c0704p9 = new C0704p(arrayList23, c3, 14);
                            c0692d.getClass();
                            FirebaseAuth b202 = C0692d.b(c0702n13);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (n2 == null) {
                                throw AbstractC1198l.k();
                            }
                            b202.g(n2).addOnCompleteListener(new J5.M(c0704p9, 9));
                            return;
                        case 14:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            String str16 = (String) arrayList26.get(1);
                            C0704p c0704p10 = new C0704p(arrayList25, c3, 0);
                            c0692d.getClass();
                            FirebaseAuth b212 = C0692d.b(c0702n14);
                            b212.getClass();
                            com.google.android.gms.common.internal.D.d(str16);
                            b212.f10926e.zza(b212.f10922a, str16, b212.f10932k, new C0308h(b212)).addOnCompleteListener(new J5.M(c0704p10, 7));
                            return;
                        case 15:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj;
                            C0702n c0702n15 = (C0702n) arrayList28.get(0);
                            String str17 = (String) arrayList28.get(1);
                            String str18 = (String) arrayList28.get(2);
                            C0704p c0704p11 = new C0704p(arrayList27, c3, 2);
                            c0692d.getClass();
                            FirebaseAuth b222 = C0692d.b(c0702n15);
                            b222.getClass();
                            b222.g(D3.c.H(str17, str18)).addOnCompleteListener(new J5.M(c0704p11, 3));
                            return;
                        case 16:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj;
                            C0702n c0702n16 = (C0702n) arrayList30.get(0);
                            L l = (L) arrayList30.get(1);
                            C0704p c0704p12 = new C0704p(arrayList29, c3, 3);
                            C0692d c0692d5 = c0692d;
                            c0692d5.getClass();
                            FirebaseAuth b232 = C0692d.b(c0702n16);
                            R2.C y8 = E2.e.y(l.f11718a, b232);
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0692d5.f11778c;
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (b232.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, b232, null)) {
                                Y4.z.b(abstractActivityC0918A.getApplicationContext(), b232);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 10));
                            return;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList31 = new ArrayList();
                            C0702n c0702n17 = (C0702n) ((ArrayList) obj).get(0);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b242 = C0692d.b(c0702n17);
                                if (b242.f10927f != null && (map = (Map) C0700l.f11801a.get(c0702n17.f11806a)) != null) {
                                    map.remove(((C0329g) b242.f10927f).f7966b.f7952a);
                                }
                                b242.q();
                                Y4.D d4 = b242.f10943x;
                                if (d4 != null) {
                                    C0334l c0334l = d4.f7898b;
                                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                                }
                                arrayList31.add(0, null);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(s8.k.x(e13));
                                return;
                            }
                        case 18:
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = (ArrayList) obj;
                            C0702n c0702n18 = (C0702n) arrayList33.get(0);
                            String str19 = (String) arrayList33.get(1);
                            C0704p c0704p13 = new C0704p(arrayList32, c3, 4);
                            c0692d.getClass();
                            FirebaseAuth b252 = C0692d.b(c0702n18);
                            b252.getClass();
                            com.google.android.gms.common.internal.D.d(str19);
                            b252.f10926e.zzc(b252.f10922a, str19, b252.f10932k).addOnCompleteListener(new J5.M(c0704p13, 14));
                            return;
                        case 19:
                            ArrayList arrayList34 = new ArrayList();
                            ArrayList arrayList35 = (ArrayList) obj;
                            C0702n c0702n19 = (C0702n) arrayList35.get(0);
                            String str20 = (String) arrayList35.get(1);
                            D d7 = (D) arrayList35.get(2);
                            final C0704p c0704p14 = new C0704p(arrayList34, c3, 5);
                            c0692d.getClass();
                            FirebaseAuth b262 = C0692d.b(c0702n19);
                            if (d7 != null) {
                                final int i102 = 1;
                                b262.d(str20, t2.c.l(d7)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i102) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            } else {
                                b262.getClass();
                                com.google.android.gms.common.internal.D.d(str20);
                                final int i112 = 0;
                                b262.d(str20, null).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i112) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ArrayList arrayList36 = new ArrayList();
                            ArrayList arrayList37 = (ArrayList) obj;
                            C0702n c0702n20 = (C0702n) arrayList37.get(0);
                            String str21 = (String) arrayList37.get(1);
                            D d9 = (D) arrayList37.get(2);
                            C0704p c0704p15 = new C0704p(arrayList36, c3, 6);
                            c0692d.getClass();
                            FirebaseAuth b272 = C0692d.b(c0702n20);
                            C0302b l8 = t2.c.l(d9);
                            b272.getClass();
                            com.google.android.gms.common.internal.D.d(str21);
                            if (!l8.f7540t) {
                                throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
                            }
                            String str22 = b272.f10930i;
                            if (str22 != null) {
                                l8.f7541u = str22;
                            }
                            new X4.P(b272, str21, l8, 1).z(b272, b272.f10932k, b272.m).addOnCompleteListener(new J5.M(c0704p15, 12));
                            return;
                        case 21:
                            C0692d c0692d6 = c0692d;
                            ArrayList arrayList38 = new ArrayList();
                            ArrayList arrayList39 = (ArrayList) obj;
                            C0702n c0702n21 = (C0702n) arrayList39.get(0);
                            String str23 = (String) arrayList39.get(1);
                            c0692d6.getClass();
                            try {
                                FirebaseAuth b282 = C0692d.b(c0702n21);
                                if (str23 == null) {
                                    synchronized (b282.f10929h) {
                                        b282.f10930i = zzaev.zza();
                                    }
                                    arrayList38.add(0, b282.a());
                                    c3.h(arrayList38);
                                    return;
                                }
                                b282.getClass();
                                com.google.android.gms.common.internal.D.d(str23);
                                synchronized (b282.f10929h) {
                                    b282.f10930i = str23;
                                }
                                arrayList38.add(0, b282.a());
                                c3.h(arrayList38);
                                return;
                            } catch (Exception e14) {
                                c3.h(s8.k.x(e14));
                                return;
                            }
                        default:
                            ArrayList arrayList40 = new ArrayList();
                            ArrayList arrayList41 = (ArrayList) obj;
                            C0702n c0702n22 = (C0702n) arrayList41.get(0);
                            G g2 = (G) arrayList41.get(1);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b292 = C0692d.b(c0702n22);
                                b292.f10928g.f7961a = g2.f11698a.booleanValue();
                                Boolean bool = g2.f11702e;
                                C0327e c0327e = b292.f10928g;
                                if (bool != null) {
                                    c0327e.f7962b = bool.booleanValue();
                                }
                                String str24 = g2.f11700c;
                                if (str24 != null && (str = g2.f11701d) != null) {
                                    c0327e.f7963c = str24;
                                    c0327e.f7964d = str;
                                }
                                arrayList40.add(0, null);
                                c3.h(arrayList40);
                                return;
                            } catch (Exception e15) {
                                c3.h(s8.k.x(e15));
                                return;
                            }
                    }
                }
            });
        } else {
            b29.F(null);
        }
        r rVar3 = r.f11814e;
        J5.B b30 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.revokeTokenWithAuthorizationCode", (Object) rVar, (Object) null, 16);
        if (c0692d != null) {
            final int i30 = 4;
            b30.F(new Z6.b() { // from class: e7.o
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    Task<W> zza;
                    Task task;
                    Map map;
                    String str;
                    switch (i30) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d2 = c0692d;
                            c0692d2.getClass();
                            try {
                                FirebaseAuth b102 = C0692d.b(c0702n);
                                com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b102, 2);
                                StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_auth/id-token/");
                                Q4.i iVar = b102.f10922a;
                                iVar.b();
                                sb.append(iVar.f5449b);
                                String sb2 = sb.toString();
                                Z6.j jVar = new Z6.j(c0692d2.f11776a, sb2);
                                jVar.a(aVar);
                                c0692d2.f11779d.put(jVar, aVar);
                                arrayList.add(0, sb2);
                                c3.h(arrayList);
                                return;
                            } catch (Exception e9) {
                                c3.h(s8.k.x(e9));
                                return;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            C0702n c0702n2 = (C0702n) arrayList3.get(0);
                            String str2 = (String) arrayList3.get(1);
                            C0704p c0704p = new C0704p(arrayList2, c3, 7);
                            c0692d.getClass();
                            FirebaseAuth b112 = C0692d.b(c0702n2);
                            b112.getClass();
                            com.google.android.gms.common.internal.D.d(str2);
                            b112.f10926e.zzd(b112.f10922a, str2, b112.f10932k).addOnCompleteListener(new J5.M(c0704p, 6));
                            return;
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d3 = c0692d;
                            c0692d3.getClass();
                            try {
                                FirebaseAuth b122 = C0692d.b(c0702n3);
                                com.dexterous.flutterlocalnotifications.a aVar2 = new com.dexterous.flutterlocalnotifications.a(b122, 1);
                                StringBuilder sb3 = new StringBuilder("plugins.flutter.io/firebase_auth/auth-state/");
                                Q4.i iVar2 = b122.f10922a;
                                iVar2.b();
                                sb3.append(iVar2.f5449b);
                                String sb4 = sb3.toString();
                                Z6.j jVar2 = new Z6.j(c0692d3.f11776a, sb4);
                                jVar2.a(aVar2);
                                c0692d3.f11779d.put(jVar2, aVar2);
                                arrayList4.add(0, sb4);
                                c3.h(arrayList4);
                                return;
                            } catch (Exception e10) {
                                c3.h(s8.k.x(e10));
                                return;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            S s5 = (S) arrayList6.get(1);
                            C0692d c0692d4 = c0692d;
                            c0692d4.getClass();
                            try {
                                String str3 = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID().toString();
                                Z6.j jVar3 = new Z6.j(c0692d4.f11776a, str3);
                                String str4 = s5.f11751f;
                                X4.z zVar = null;
                                C0333k c0333k = str4 != null ? (C0333k) C0700l.f11802b.get(str4) : null;
                                String str5 = s5.f11750e;
                                if (str5 != null) {
                                    Iterator it = C0700l.f11803c.keySet().iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = ((C0332j) C0700l.f11803c.get((String) it.next())).h().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                X4.t tVar = (X4.t) it2.next();
                                                if (tVar.a().equals(str5) && (tVar instanceof X4.z)) {
                                                    zVar = (X4.z) tVar;
                                                }
                                            }
                                        }
                                    }
                                }
                                V v9 = new V(c0692d4.f11778c, c0702n4, s5, c0333k, zVar, new f0(20));
                                jVar3.a(v9);
                                c0692d4.f11779d.put(jVar3, v9);
                                arrayList5.add(0, str3);
                                c3.h(arrayList5);
                                return;
                            } catch (Exception e11) {
                                c3.h(s8.k.x(e11));
                                return;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            c0692d.getClass();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p2 = new C0704p(arrayList9, c3, 8);
                            c0692d.getClass();
                            C0692d.b(c0702n5).c().addOnCompleteListener(new J5.M(c0704p2, 15));
                            return;
                        case 6:
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            C0702n c0702n6 = (C0702n) arrayList11.get(0);
                            boolean z8 = true;
                            String str6 = (String) arrayList11.get(1);
                            Number number = (Number) arrayList11.get(2);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0692d.getClass();
                            try {
                                FirebaseAuth b132 = C0692d.b(c0702n6);
                                int intValue = valueOf.intValue();
                                b132.getClass();
                                com.google.android.gms.common.internal.D.d(str6);
                                if (intValue < 0 || intValue > 65535) {
                                    z8 = false;
                                }
                                com.google.android.gms.common.internal.D.a("Port number must be in the range 0-65535", z8);
                                zzagd.zza(b132.f10922a, str6, intValue);
                                arrayList10.add(0, null);
                                c3.h(arrayList10);
                                return;
                            } catch (Exception e12) {
                                c3.h(s8.k.x(e12));
                                return;
                            }
                        case 7:
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            C0702n c0702n7 = (C0702n) arrayList13.get(0);
                            String str7 = (String) arrayList13.get(1);
                            C0704p c0704p3 = new C0704p(arrayList12, c3, 9);
                            c0692d.getClass();
                            FirebaseAuth b142 = C0692d.b(c0702n7);
                            b142.getClass();
                            com.google.android.gms.common.internal.D.d(str7);
                            b142.f10926e.zza(b142.f10922a, str7, b142.f10932k).addOnCompleteListener(new J5.M(c0704p3, 5));
                            return;
                        case 8:
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            C0702n c0702n8 = (C0702n) arrayList15.get(0);
                            String str8 = (String) arrayList15.get(1);
                            C0704p c0704p4 = new C0704p(arrayList14, c3, 10);
                            c0692d.getClass();
                            FirebaseAuth b152 = C0692d.b(c0702n8);
                            b152.getClass();
                            com.google.android.gms.common.internal.D.d(str8);
                            b152.f10926e.zzb(b152.f10922a, str8, b152.f10932k).addOnCompleteListener(new J5.M(c0704p4, 8));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            C0702n c0702n9 = (C0702n) arrayList17.get(0);
                            String str9 = (String) arrayList17.get(1);
                            String str10 = (String) arrayList17.get(2);
                            C0704p c0704p5 = new C0704p(arrayList16, c3, 11);
                            c0692d.getClass();
                            FirebaseAuth b162 = C0692d.b(c0702n9);
                            b162.getClass();
                            com.google.android.gms.common.internal.D.d(str9);
                            com.google.android.gms.common.internal.D.d(str10);
                            b162.f10926e.zza(b162.f10922a, str9, str10, b162.f10932k).addOnCompleteListener(new J5.M(c0704p5, 11));
                            return;
                        case 10:
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = (ArrayList) obj;
                            C0702n c0702n10 = (C0702n) arrayList19.get(0);
                            String str11 = (String) arrayList19.get(1);
                            String str12 = (String) arrayList19.get(2);
                            C0704p c0704p6 = new C0704p(arrayList18, c3, 12);
                            c0692d.getClass();
                            FirebaseAuth b172 = C0692d.b(c0702n10);
                            b172.getClass();
                            com.google.android.gms.common.internal.D.d(str11);
                            com.google.android.gms.common.internal.D.d(str12);
                            new X4.N(b172, str11, str12, 1).z(b172, b172.f10932k, b172.f10934o).addOnCompleteListener(new J5.M(c0704p6, 16));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList20 = new ArrayList();
                            ArrayList arrayList21 = (ArrayList) obj;
                            C0702n c0702n11 = (C0702n) arrayList21.get(0);
                            String str13 = (String) arrayList21.get(1);
                            String str14 = (String) arrayList21.get(2);
                            C0704p c0704p7 = new C0704p(arrayList20, c3, 1);
                            c0692d.getClass();
                            FirebaseAuth b182 = C0692d.b(c0702n11);
                            b182.getClass();
                            com.google.android.gms.common.internal.D.d(str13);
                            com.google.android.gms.common.internal.D.d(str14);
                            String str15 = b182.f10932k;
                            new X4.H(b182, str13, false, null, str14, str15).z(b182, str15, b182.f10933n).addOnCompleteListener(new J5.M(c0704p7, 4));
                            return;
                        case 12:
                            ArrayList arrayList22 = new ArrayList();
                            C0702n c0702n12 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p8 = new C0704p(arrayList22, c3, 13);
                            c0692d.getClass();
                            FirebaseAuth b192 = C0692d.b(c0702n12);
                            AbstractC0315o abstractC0315o = b192.f10927f;
                            if (abstractC0315o == null || !abstractC0315o.i()) {
                                zza = b192.f10926e.zza(b192.f10922a, new C0308h(b192), b192.f10932k);
                            } else {
                                C0329g c0329g = (C0329g) b192.f10927f;
                                c0329g.f7974w = false;
                                zza = Tasks.forResult(new W(c0329g));
                            }
                            zza.addOnCompleteListener(new J5.M(c0704p8, 13));
                            return;
                        case 13:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map2 = (Map) arrayList24.get(1);
                            C0704p c0704p9 = new C0704p(arrayList23, c3, 14);
                            c0692d.getClass();
                            FirebaseAuth b202 = C0692d.b(c0702n13);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (n2 == null) {
                                throw AbstractC1198l.k();
                            }
                            b202.g(n2).addOnCompleteListener(new J5.M(c0704p9, 9));
                            return;
                        case 14:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            String str16 = (String) arrayList26.get(1);
                            C0704p c0704p10 = new C0704p(arrayList25, c3, 0);
                            c0692d.getClass();
                            FirebaseAuth b212 = C0692d.b(c0702n14);
                            b212.getClass();
                            com.google.android.gms.common.internal.D.d(str16);
                            b212.f10926e.zza(b212.f10922a, str16, b212.f10932k, new C0308h(b212)).addOnCompleteListener(new J5.M(c0704p10, 7));
                            return;
                        case 15:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj;
                            C0702n c0702n15 = (C0702n) arrayList28.get(0);
                            String str17 = (String) arrayList28.get(1);
                            String str18 = (String) arrayList28.get(2);
                            C0704p c0704p11 = new C0704p(arrayList27, c3, 2);
                            c0692d.getClass();
                            FirebaseAuth b222 = C0692d.b(c0702n15);
                            b222.getClass();
                            b222.g(D3.c.H(str17, str18)).addOnCompleteListener(new J5.M(c0704p11, 3));
                            return;
                        case 16:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj;
                            C0702n c0702n16 = (C0702n) arrayList30.get(0);
                            L l = (L) arrayList30.get(1);
                            C0704p c0704p12 = new C0704p(arrayList29, c3, 3);
                            C0692d c0692d5 = c0692d;
                            c0692d5.getClass();
                            FirebaseAuth b232 = C0692d.b(c0702n16);
                            R2.C y8 = E2.e.y(l.f11718a, b232);
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0692d5.f11778c;
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (b232.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, b232, null)) {
                                Y4.z.b(abstractActivityC0918A.getApplicationContext(), b232);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 10));
                            return;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList31 = new ArrayList();
                            C0702n c0702n17 = (C0702n) ((ArrayList) obj).get(0);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b242 = C0692d.b(c0702n17);
                                if (b242.f10927f != null && (map = (Map) C0700l.f11801a.get(c0702n17.f11806a)) != null) {
                                    map.remove(((C0329g) b242.f10927f).f7966b.f7952a);
                                }
                                b242.q();
                                Y4.D d4 = b242.f10943x;
                                if (d4 != null) {
                                    C0334l c0334l = d4.f7898b;
                                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                                }
                                arrayList31.add(0, null);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(s8.k.x(e13));
                                return;
                            }
                        case 18:
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = (ArrayList) obj;
                            C0702n c0702n18 = (C0702n) arrayList33.get(0);
                            String str19 = (String) arrayList33.get(1);
                            C0704p c0704p13 = new C0704p(arrayList32, c3, 4);
                            c0692d.getClass();
                            FirebaseAuth b252 = C0692d.b(c0702n18);
                            b252.getClass();
                            com.google.android.gms.common.internal.D.d(str19);
                            b252.f10926e.zzc(b252.f10922a, str19, b252.f10932k).addOnCompleteListener(new J5.M(c0704p13, 14));
                            return;
                        case 19:
                            ArrayList arrayList34 = new ArrayList();
                            ArrayList arrayList35 = (ArrayList) obj;
                            C0702n c0702n19 = (C0702n) arrayList35.get(0);
                            String str20 = (String) arrayList35.get(1);
                            D d7 = (D) arrayList35.get(2);
                            final C0704p c0704p14 = new C0704p(arrayList34, c3, 5);
                            c0692d.getClass();
                            FirebaseAuth b262 = C0692d.b(c0702n19);
                            if (d7 != null) {
                                final int i102 = 1;
                                b262.d(str20, t2.c.l(d7)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i102) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            } else {
                                b262.getClass();
                                com.google.android.gms.common.internal.D.d(str20);
                                final int i112 = 0;
                                b262.d(str20, null).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i112) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ArrayList arrayList36 = new ArrayList();
                            ArrayList arrayList37 = (ArrayList) obj;
                            C0702n c0702n20 = (C0702n) arrayList37.get(0);
                            String str21 = (String) arrayList37.get(1);
                            D d9 = (D) arrayList37.get(2);
                            C0704p c0704p15 = new C0704p(arrayList36, c3, 6);
                            c0692d.getClass();
                            FirebaseAuth b272 = C0692d.b(c0702n20);
                            C0302b l8 = t2.c.l(d9);
                            b272.getClass();
                            com.google.android.gms.common.internal.D.d(str21);
                            if (!l8.f7540t) {
                                throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
                            }
                            String str22 = b272.f10930i;
                            if (str22 != null) {
                                l8.f7541u = str22;
                            }
                            new X4.P(b272, str21, l8, 1).z(b272, b272.f10932k, b272.m).addOnCompleteListener(new J5.M(c0704p15, 12));
                            return;
                        case 21:
                            C0692d c0692d6 = c0692d;
                            ArrayList arrayList38 = new ArrayList();
                            ArrayList arrayList39 = (ArrayList) obj;
                            C0702n c0702n21 = (C0702n) arrayList39.get(0);
                            String str23 = (String) arrayList39.get(1);
                            c0692d6.getClass();
                            try {
                                FirebaseAuth b282 = C0692d.b(c0702n21);
                                if (str23 == null) {
                                    synchronized (b282.f10929h) {
                                        b282.f10930i = zzaev.zza();
                                    }
                                    arrayList38.add(0, b282.a());
                                    c3.h(arrayList38);
                                    return;
                                }
                                b282.getClass();
                                com.google.android.gms.common.internal.D.d(str23);
                                synchronized (b282.f10929h) {
                                    b282.f10930i = str23;
                                }
                                arrayList38.add(0, b282.a());
                                c3.h(arrayList38);
                                return;
                            } catch (Exception e14) {
                                c3.h(s8.k.x(e14));
                                return;
                            }
                        default:
                            ArrayList arrayList40 = new ArrayList();
                            ArrayList arrayList41 = (ArrayList) obj;
                            C0702n c0702n22 = (C0702n) arrayList41.get(0);
                            G g2 = (G) arrayList41.get(1);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b292 = C0692d.b(c0702n22);
                                b292.f10928g.f7961a = g2.f11698a.booleanValue();
                                Boolean bool = g2.f11702e;
                                C0327e c0327e = b292.f10928g;
                                if (bool != null) {
                                    c0327e.f7962b = bool.booleanValue();
                                }
                                String str24 = g2.f11700c;
                                if (str24 != null && (str = g2.f11701d) != null) {
                                    c0327e.f7963c = str24;
                                    c0327e.f7964d = str;
                                }
                                arrayList40.add(0, null);
                                c3.h(arrayList40);
                                return;
                            } catch (Exception e15) {
                                c3.h(s8.k.x(e15));
                                return;
                            }
                    }
                }
            });
        } else {
            b30.F(null);
        }
        r rVar4 = r.f11814e;
        J5.B b31 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthHostApi.initializeRecaptchaConfig", (Object) rVar, (Object) null, 16);
        if (c0692d == null) {
            b31.F(null);
        } else {
            final int i31 = 5;
            b31.F(new Z6.b() { // from class: e7.o
                @Override // Z6.b
                public final void t(Object obj, R2.C c3) {
                    Task<W> zza;
                    Task task;
                    Map map;
                    String str;
                    switch (i31) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d2 = c0692d;
                            c0692d2.getClass();
                            try {
                                FirebaseAuth b102 = C0692d.b(c0702n);
                                com.dexterous.flutterlocalnotifications.a aVar = new com.dexterous.flutterlocalnotifications.a(b102, 2);
                                StringBuilder sb = new StringBuilder("plugins.flutter.io/firebase_auth/id-token/");
                                Q4.i iVar = b102.f10922a;
                                iVar.b();
                                sb.append(iVar.f5449b);
                                String sb2 = sb.toString();
                                Z6.j jVar = new Z6.j(c0692d2.f11776a, sb2);
                                jVar.a(aVar);
                                c0692d2.f11779d.put(jVar, aVar);
                                arrayList.add(0, sb2);
                                c3.h(arrayList);
                                return;
                            } catch (Exception e9) {
                                c3.h(s8.k.x(e9));
                                return;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = (ArrayList) obj;
                            C0702n c0702n2 = (C0702n) arrayList3.get(0);
                            String str2 = (String) arrayList3.get(1);
                            C0704p c0704p = new C0704p(arrayList2, c3, 7);
                            c0692d.getClass();
                            FirebaseAuth b112 = C0692d.b(c0702n2);
                            b112.getClass();
                            com.google.android.gms.common.internal.D.d(str2);
                            b112.f10926e.zzd(b112.f10922a, str2, b112.f10932k).addOnCompleteListener(new J5.M(c0704p, 6));
                            return;
                        case 2:
                            ArrayList arrayList4 = new ArrayList();
                            C0702n c0702n3 = (C0702n) ((ArrayList) obj).get(0);
                            C0692d c0692d3 = c0692d;
                            c0692d3.getClass();
                            try {
                                FirebaseAuth b122 = C0692d.b(c0702n3);
                                com.dexterous.flutterlocalnotifications.a aVar2 = new com.dexterous.flutterlocalnotifications.a(b122, 1);
                                StringBuilder sb3 = new StringBuilder("plugins.flutter.io/firebase_auth/auth-state/");
                                Q4.i iVar2 = b122.f10922a;
                                iVar2.b();
                                sb3.append(iVar2.f5449b);
                                String sb4 = sb3.toString();
                                Z6.j jVar2 = new Z6.j(c0692d3.f11776a, sb4);
                                jVar2.a(aVar2);
                                c0692d3.f11779d.put(jVar2, aVar2);
                                arrayList4.add(0, sb4);
                                c3.h(arrayList4);
                                return;
                            } catch (Exception e10) {
                                c3.h(s8.k.x(e10));
                                return;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            S s5 = (S) arrayList6.get(1);
                            C0692d c0692d4 = c0692d;
                            c0692d4.getClass();
                            try {
                                String str3 = "plugins.flutter.io/firebase_auth/phone/" + UUID.randomUUID().toString();
                                Z6.j jVar3 = new Z6.j(c0692d4.f11776a, str3);
                                String str4 = s5.f11751f;
                                X4.z zVar = null;
                                C0333k c0333k = str4 != null ? (C0333k) C0700l.f11802b.get(str4) : null;
                                String str5 = s5.f11750e;
                                if (str5 != null) {
                                    Iterator it = C0700l.f11803c.keySet().iterator();
                                    while (it.hasNext()) {
                                        Iterator it2 = ((C0332j) C0700l.f11803c.get((String) it.next())).h().iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                X4.t tVar = (X4.t) it2.next();
                                                if (tVar.a().equals(str5) && (tVar instanceof X4.z)) {
                                                    zVar = (X4.z) tVar;
                                                }
                                            }
                                        }
                                    }
                                }
                                V v9 = new V(c0692d4.f11778c, c0702n4, s5, c0333k, zVar, new f0(20));
                                jVar3.a(v9);
                                c0692d4.f11779d.put(jVar3, v9);
                                arrayList5.add(0, str3);
                                c3.h(arrayList5);
                                return;
                            } catch (Exception e11) {
                                c3.h(s8.k.x(e11));
                                return;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj;
                            c0692d.getClass();
                            arrayList7.add(0, null);
                            c3.h(arrayList7);
                            return;
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            C0702n c0702n5 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p2 = new C0704p(arrayList9, c3, 8);
                            c0692d.getClass();
                            C0692d.b(c0702n5).c().addOnCompleteListener(new J5.M(c0704p2, 15));
                            return;
                        case 6:
                            ArrayList arrayList10 = new ArrayList();
                            ArrayList arrayList11 = (ArrayList) obj;
                            C0702n c0702n6 = (C0702n) arrayList11.get(0);
                            boolean z8 = true;
                            String str6 = (String) arrayList11.get(1);
                            Number number = (Number) arrayList11.get(2);
                            Long valueOf = number == null ? null : Long.valueOf(number.longValue());
                            c0692d.getClass();
                            try {
                                FirebaseAuth b132 = C0692d.b(c0702n6);
                                int intValue = valueOf.intValue();
                                b132.getClass();
                                com.google.android.gms.common.internal.D.d(str6);
                                if (intValue < 0 || intValue > 65535) {
                                    z8 = false;
                                }
                                com.google.android.gms.common.internal.D.a("Port number must be in the range 0-65535", z8);
                                zzagd.zza(b132.f10922a, str6, intValue);
                                arrayList10.add(0, null);
                                c3.h(arrayList10);
                                return;
                            } catch (Exception e12) {
                                c3.h(s8.k.x(e12));
                                return;
                            }
                        case 7:
                            ArrayList arrayList12 = new ArrayList();
                            ArrayList arrayList13 = (ArrayList) obj;
                            C0702n c0702n7 = (C0702n) arrayList13.get(0);
                            String str7 = (String) arrayList13.get(1);
                            C0704p c0704p3 = new C0704p(arrayList12, c3, 9);
                            c0692d.getClass();
                            FirebaseAuth b142 = C0692d.b(c0702n7);
                            b142.getClass();
                            com.google.android.gms.common.internal.D.d(str7);
                            b142.f10926e.zza(b142.f10922a, str7, b142.f10932k).addOnCompleteListener(new J5.M(c0704p3, 5));
                            return;
                        case 8:
                            ArrayList arrayList14 = new ArrayList();
                            ArrayList arrayList15 = (ArrayList) obj;
                            C0702n c0702n8 = (C0702n) arrayList15.get(0);
                            String str8 = (String) arrayList15.get(1);
                            C0704p c0704p4 = new C0704p(arrayList14, c3, 10);
                            c0692d.getClass();
                            FirebaseAuth b152 = C0692d.b(c0702n8);
                            b152.getClass();
                            com.google.android.gms.common.internal.D.d(str8);
                            b152.f10926e.zzb(b152.f10922a, str8, b152.f10932k).addOnCompleteListener(new J5.M(c0704p4, 8));
                            return;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList16 = new ArrayList();
                            ArrayList arrayList17 = (ArrayList) obj;
                            C0702n c0702n9 = (C0702n) arrayList17.get(0);
                            String str9 = (String) arrayList17.get(1);
                            String str10 = (String) arrayList17.get(2);
                            C0704p c0704p5 = new C0704p(arrayList16, c3, 11);
                            c0692d.getClass();
                            FirebaseAuth b162 = C0692d.b(c0702n9);
                            b162.getClass();
                            com.google.android.gms.common.internal.D.d(str9);
                            com.google.android.gms.common.internal.D.d(str10);
                            b162.f10926e.zza(b162.f10922a, str9, str10, b162.f10932k).addOnCompleteListener(new J5.M(c0704p5, 11));
                            return;
                        case 10:
                            ArrayList arrayList18 = new ArrayList();
                            ArrayList arrayList19 = (ArrayList) obj;
                            C0702n c0702n10 = (C0702n) arrayList19.get(0);
                            String str11 = (String) arrayList19.get(1);
                            String str12 = (String) arrayList19.get(2);
                            C0704p c0704p6 = new C0704p(arrayList18, c3, 12);
                            c0692d.getClass();
                            FirebaseAuth b172 = C0692d.b(c0702n10);
                            b172.getClass();
                            com.google.android.gms.common.internal.D.d(str11);
                            com.google.android.gms.common.internal.D.d(str12);
                            new X4.N(b172, str11, str12, 1).z(b172, b172.f10932k, b172.f10934o).addOnCompleteListener(new J5.M(c0704p6, 16));
                            return;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList20 = new ArrayList();
                            ArrayList arrayList21 = (ArrayList) obj;
                            C0702n c0702n11 = (C0702n) arrayList21.get(0);
                            String str13 = (String) arrayList21.get(1);
                            String str14 = (String) arrayList21.get(2);
                            C0704p c0704p7 = new C0704p(arrayList20, c3, 1);
                            c0692d.getClass();
                            FirebaseAuth b182 = C0692d.b(c0702n11);
                            b182.getClass();
                            com.google.android.gms.common.internal.D.d(str13);
                            com.google.android.gms.common.internal.D.d(str14);
                            String str15 = b182.f10932k;
                            new X4.H(b182, str13, false, null, str14, str15).z(b182, str15, b182.f10933n).addOnCompleteListener(new J5.M(c0704p7, 4));
                            return;
                        case 12:
                            ArrayList arrayList22 = new ArrayList();
                            C0702n c0702n12 = (C0702n) ((ArrayList) obj).get(0);
                            C0704p c0704p8 = new C0704p(arrayList22, c3, 13);
                            c0692d.getClass();
                            FirebaseAuth b192 = C0692d.b(c0702n12);
                            AbstractC0315o abstractC0315o = b192.f10927f;
                            if (abstractC0315o == null || !abstractC0315o.i()) {
                                zza = b192.f10926e.zza(b192.f10922a, new C0308h(b192), b192.f10932k);
                            } else {
                                C0329g c0329g = (C0329g) b192.f10927f;
                                c0329g.f7974w = false;
                                zza = Tasks.forResult(new W(c0329g));
                            }
                            zza.addOnCompleteListener(new J5.M(c0704p8, 13));
                            return;
                        case 13:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map2 = (Map) arrayList24.get(1);
                            C0704p c0704p9 = new C0704p(arrayList23, c3, 14);
                            c0692d.getClass();
                            FirebaseAuth b202 = C0692d.b(c0702n13);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (n2 == null) {
                                throw AbstractC1198l.k();
                            }
                            b202.g(n2).addOnCompleteListener(new J5.M(c0704p9, 9));
                            return;
                        case 14:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            String str16 = (String) arrayList26.get(1);
                            C0704p c0704p10 = new C0704p(arrayList25, c3, 0);
                            c0692d.getClass();
                            FirebaseAuth b212 = C0692d.b(c0702n14);
                            b212.getClass();
                            com.google.android.gms.common.internal.D.d(str16);
                            b212.f10926e.zza(b212.f10922a, str16, b212.f10932k, new C0308h(b212)).addOnCompleteListener(new J5.M(c0704p10, 7));
                            return;
                        case 15:
                            ArrayList arrayList27 = new ArrayList();
                            ArrayList arrayList28 = (ArrayList) obj;
                            C0702n c0702n15 = (C0702n) arrayList28.get(0);
                            String str17 = (String) arrayList28.get(1);
                            String str18 = (String) arrayList28.get(2);
                            C0704p c0704p11 = new C0704p(arrayList27, c3, 2);
                            c0692d.getClass();
                            FirebaseAuth b222 = C0692d.b(c0702n15);
                            b222.getClass();
                            b222.g(D3.c.H(str17, str18)).addOnCompleteListener(new J5.M(c0704p11, 3));
                            return;
                        case 16:
                            ArrayList arrayList29 = new ArrayList();
                            ArrayList arrayList30 = (ArrayList) obj;
                            C0702n c0702n16 = (C0702n) arrayList30.get(0);
                            L l = (L) arrayList30.get(1);
                            C0704p c0704p12 = new C0704p(arrayList29, c3, 3);
                            C0692d c0692d5 = c0692d;
                            c0692d5.getClass();
                            FirebaseAuth b232 = C0692d.b(c0702n16);
                            R2.C y8 = E2.e.y(l.f11718a, b232);
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0692d5.f11778c;
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (b232.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, b232, null)) {
                                Y4.z.b(abstractActivityC0918A.getApplicationContext(), b232);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 10));
                            return;
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            ArrayList arrayList31 = new ArrayList();
                            C0702n c0702n17 = (C0702n) ((ArrayList) obj).get(0);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b242 = C0692d.b(c0702n17);
                                if (b242.f10927f != null && (map = (Map) C0700l.f11801a.get(c0702n17.f11806a)) != null) {
                                    map.remove(((C0329g) b242.f10927f).f7966b.f7952a);
                                }
                                b242.q();
                                Y4.D d4 = b242.f10943x;
                                if (d4 != null) {
                                    C0334l c0334l = d4.f7898b;
                                    c0334l.f7996d.removeCallbacks(c0334l.f7997e);
                                }
                                arrayList31.add(0, null);
                                c3.h(arrayList31);
                                return;
                            } catch (Exception e13) {
                                c3.h(s8.k.x(e13));
                                return;
                            }
                        case 18:
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = (ArrayList) obj;
                            C0702n c0702n18 = (C0702n) arrayList33.get(0);
                            String str19 = (String) arrayList33.get(1);
                            C0704p c0704p13 = new C0704p(arrayList32, c3, 4);
                            c0692d.getClass();
                            FirebaseAuth b252 = C0692d.b(c0702n18);
                            b252.getClass();
                            com.google.android.gms.common.internal.D.d(str19);
                            b252.f10926e.zzc(b252.f10922a, str19, b252.f10932k).addOnCompleteListener(new J5.M(c0704p13, 14));
                            return;
                        case 19:
                            ArrayList arrayList34 = new ArrayList();
                            ArrayList arrayList35 = (ArrayList) obj;
                            C0702n c0702n19 = (C0702n) arrayList35.get(0);
                            String str20 = (String) arrayList35.get(1);
                            D d7 = (D) arrayList35.get(2);
                            final C0704p c0704p14 = new C0704p(arrayList34, c3, 5);
                            c0692d.getClass();
                            FirebaseAuth b262 = C0692d.b(c0702n19);
                            if (d7 != null) {
                                final int i102 = 1;
                                b262.d(str20, t2.c.l(d7)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i102) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            } else {
                                b262.getClass();
                                com.google.android.gms.common.internal.D.d(str20);
                                final int i112 = 0;
                                b262.d(str20, null).addOnCompleteListener(new OnCompleteListener() { // from class: e7.b
                                    @Override // com.google.android.gms.tasks.OnCompleteListener
                                    public final void onComplete(Task task2) {
                                        C0704p c0704p15 = c0704p14;
                                        switch (i112) {
                                            case 0:
                                                HashMap hashMap = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                            default:
                                                HashMap hashMap2 = C0692d.f11775v;
                                                if (!task2.isSuccessful()) {
                                                    c0704p15.a(AbstractC1198l.v(task2.getException()));
                                                    break;
                                                } else {
                                                    c0704p15.b();
                                                    break;
                                                }
                                        }
                                    }
                                });
                                return;
                            }
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ArrayList arrayList36 = new ArrayList();
                            ArrayList arrayList37 = (ArrayList) obj;
                            C0702n c0702n20 = (C0702n) arrayList37.get(0);
                            String str21 = (String) arrayList37.get(1);
                            D d9 = (D) arrayList37.get(2);
                            C0704p c0704p15 = new C0704p(arrayList36, c3, 6);
                            c0692d.getClass();
                            FirebaseAuth b272 = C0692d.b(c0702n20);
                            C0302b l8 = t2.c.l(d9);
                            b272.getClass();
                            com.google.android.gms.common.internal.D.d(str21);
                            if (!l8.f7540t) {
                                throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
                            }
                            String str22 = b272.f10930i;
                            if (str22 != null) {
                                l8.f7541u = str22;
                            }
                            new X4.P(b272, str21, l8, 1).z(b272, b272.f10932k, b272.m).addOnCompleteListener(new J5.M(c0704p15, 12));
                            return;
                        case 21:
                            C0692d c0692d6 = c0692d;
                            ArrayList arrayList38 = new ArrayList();
                            ArrayList arrayList39 = (ArrayList) obj;
                            C0702n c0702n21 = (C0702n) arrayList39.get(0);
                            String str23 = (String) arrayList39.get(1);
                            c0692d6.getClass();
                            try {
                                FirebaseAuth b282 = C0692d.b(c0702n21);
                                if (str23 == null) {
                                    synchronized (b282.f10929h) {
                                        b282.f10930i = zzaev.zza();
                                    }
                                    arrayList38.add(0, b282.a());
                                    c3.h(arrayList38);
                                    return;
                                }
                                b282.getClass();
                                com.google.android.gms.common.internal.D.d(str23);
                                synchronized (b282.f10929h) {
                                    b282.f10930i = str23;
                                }
                                arrayList38.add(0, b282.a());
                                c3.h(arrayList38);
                                return;
                            } catch (Exception e14) {
                                c3.h(s8.k.x(e14));
                                return;
                            }
                        default:
                            ArrayList arrayList40 = new ArrayList();
                            ArrayList arrayList41 = (ArrayList) obj;
                            C0702n c0702n22 = (C0702n) arrayList41.get(0);
                            G g2 = (G) arrayList41.get(1);
                            c0692d.getClass();
                            try {
                                FirebaseAuth b292 = C0692d.b(c0702n22);
                                b292.f10928g.f7961a = g2.f11698a.booleanValue();
                                Boolean bool = g2.f11702e;
                                C0327e c0327e = b292.f10928g;
                                if (bool != null) {
                                    c0327e.f7962b = bool.booleanValue();
                                }
                                String str24 = g2.f11700c;
                                if (str24 != null && (str = g2.f11701d) != null) {
                                    c0327e.f7963c = str24;
                                    c0327e.f7964d = str;
                                }
                                arrayList40.add(0, null);
                                c3.h(arrayList40);
                                return;
                            } catch (Exception e15) {
                                c3.h(s8.k.x(e15));
                                return;
                            }
                    }
                }
            });
        }
    }
}
