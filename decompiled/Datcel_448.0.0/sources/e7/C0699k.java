package e7;

import J5.C0129g;
import X4.AbstractC0304d;
import X4.AbstractC0315o;
import X4.C0302b;
import X4.C0307g;
import Y4.C0329g;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.internal.p002firebaseauthapi.zzaei;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.internal.GenericIdpActivity;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import l0.AbstractActivityC0918A;
import org.apache.tika.fork.ContentHandlerProxy;
import r2.AbstractC1198l;

/* renamed from: e7.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0699k {

    /* renamed from: a, reason: collision with root package name */
    public AbstractActivityC0918A f11800a;

    public static AbstractC0315o a(C0702n c0702n) {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(c0702n.f11806a));
        String str = c0702n.f11807b;
        if (str != null) {
            firebaseAuth.f(str);
        }
        return firebaseAuth.f10927f;
    }

    public static void b(Z6.f fVar, final C0699k c0699k) {
        r rVar = r.f11815f;
        Object obj = null;
        J5.B b9 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.delete", (Object) rVar, obj, 16);
        if (c0699k != null) {
            final int i9 = 0;
            b9.F(new Z6.b(c0699k) { // from class: e7.s

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C0699k f11821b;

                {
                    this.f11821b = c0699k;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v53, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v10, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v14, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v18, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v22, types: [X4.g, Y4.H] */
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    boolean z8;
                    String str;
                    Uri uri;
                    Task task;
                    Task task2;
                    switch (i9) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p = new C0704p(arrayList, c3, 20);
                            this.f11821b.getClass();
                            AbstractC0315o a2 = C0699k.a(c0702n);
                            if (a2 != null) {
                                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a2).f7967c));
                                firebaseAuth.getClass();
                                firebaseAuth.f10926e.zza(a2, new X4.Q(firebaseAuth, a2)).addOnCompleteListener(new J5.M(c0704p, 21));
                                break;
                            } else {
                                c0704p.a(AbstractC1198l.p());
                                break;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            C0702n c0702n2 = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p2 = new C0704p(arrayList2, c3, 26);
                            this.f11821b.getClass();
                            AbstractC0315o a4 = C0699k.a(c0702n2);
                            if (a4 != null) {
                                a4.j().addOnCompleteListener(new C0129g(1, c0704p2, a4));
                                break;
                            } else {
                                c0704p2.a(AbstractC1198l.p());
                                break;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            C0702n c0702n3 = (C0702n) arrayList4.get(0);
                            D d4 = (D) arrayList4.get(1);
                            final C0704p c0704p3 = new C0704p(arrayList3, c3, 27);
                            this.f11821b.getClass();
                            AbstractC0315o a6 = C0699k.a(c0702n3);
                            if (a6 != null) {
                                if (d4 != null) {
                                    final int i10 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new R2.C(10, a6, t2.c.l(d4), false)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i10) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i11 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new E0.x(a6, 21)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i11) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p3.a(AbstractC1198l.p());
                                break;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            String str2 = (String) arrayList6.get(1);
                            C0704p c0704p4 = new C0704p(arrayList5, c3, 28);
                            this.f11821b.getClass();
                            AbstractC0315o a9 = C0699k.a(c0702n4);
                            if (a9 != null) {
                                com.google.android.gms.common.internal.D.d(str2);
                                FirebaseAuth firebaseAuth2 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a9).f7967c));
                                firebaseAuth2.getClass();
                                com.google.android.gms.common.internal.D.d(str2);
                                firebaseAuth2.f10926e.zzb(firebaseAuth2.f10922a, a9, str2, new C0307g(firebaseAuth2, 0)).addOnCompleteListener(new J5.M(c0704p4, 20));
                                break;
                            } else {
                                c0704p4.a(AbstractC1198l.p());
                                break;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            C0702n c0702n5 = (C0702n) arrayList8.get(0);
                            String str3 = (String) arrayList8.get(1);
                            C0704p c0704p5 = new C0704p(arrayList7, c3, 15);
                            this.f11821b.getClass();
                            AbstractC0315o a10 = C0699k.a(c0702n5);
                            if (a10 != null) {
                                com.google.android.gms.common.internal.D.d(str3);
                                FirebaseAuth firebaseAuth3 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a10).f7967c));
                                firebaseAuth3.getClass();
                                com.google.android.gms.common.internal.D.d(str3);
                                firebaseAuth3.f10926e.zzc(firebaseAuth3.f10922a, a10, str3, new C0307g(firebaseAuth3, 0)).addOnCompleteListener(new C0695g(a10, c0704p5));
                                break;
                            } else {
                                c0704p5.a(AbstractC1198l.p());
                                break;
                            }
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            C0702n c0702n6 = (C0702n) arrayList10.get(0);
                            String str4 = (String) arrayList10.get(1);
                            C0704p c0704p6 = new C0704p(arrayList9, c3, 16);
                            this.f11821b.getClass();
                            AbstractC0315o a11 = C0699k.a(c0702n6);
                            if (a11 != null) {
                                com.google.android.gms.common.internal.D.d(str4);
                                FirebaseAuth firebaseAuth4 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a11).f7967c));
                                firebaseAuth4.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                firebaseAuth4.f10926e.zzd(firebaseAuth4.f10922a, a11, str4, new C0307g(firebaseAuth4, 0)).addOnCompleteListener(new C0694f(a11, c0704p6));
                                break;
                            } else {
                                c0704p6.a(AbstractC1198l.p());
                                break;
                            }
                        case 6:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            C0702n c0702n7 = (C0702n) arrayList12.get(0);
                            Map map = (Map) arrayList12.get(1);
                            C0704p c0704p7 = new C0704p(arrayList11, c3, 17);
                            this.f11821b.getClass();
                            AbstractC0315o a12 = C0699k.a(c0702n7);
                            if (a12 != null) {
                                X4.u uVar = (X4.u) t2.c.n(map);
                                if (uVar != null) {
                                    FirebaseAuth firebaseAuth5 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a12).f7967c));
                                    firebaseAuth5.getClass();
                                    firebaseAuth5.f10926e.zza(firebaseAuth5.f10922a, a12, (X4.u) uVar.clone(), (Y4.H) new C0307g(firebaseAuth5, 0)).addOnCompleteListener(new C0693e(a12, c0704p7));
                                    break;
                                } else {
                                    c0704p7.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p7.a(AbstractC1198l.p());
                                break;
                            }
                        case 7:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            boolean z9 = false;
                            C0702n c0702n8 = (C0702n) arrayList14.get(0);
                            Q q4 = (Q) arrayList14.get(1);
                            C0704p c0704p8 = new C0704p(arrayList13, c3, 18);
                            this.f11821b.getClass();
                            AbstractC0315o a13 = C0699k.a(c0702n8);
                            if (a13 != null) {
                                if (q4.f11744c.booleanValue()) {
                                    str = q4.f11742a;
                                    if (str == null) {
                                        str = null;
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                } else {
                                    z8 = false;
                                    str = null;
                                }
                                if (q4.f11745d.booleanValue()) {
                                    String str5 = q4.f11743b;
                                    if (str5 == null || (uri = Uri.parse(str5)) == null) {
                                        uri = null;
                                        z9 = true;
                                    }
                                } else {
                                    uri = null;
                                }
                                X4.F f9 = new X4.F(str, uri != null ? uri.toString() : null, z8, z9);
                                FirebaseAuth firebaseAuth6 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a13).f7967c));
                                firebaseAuth6.getClass();
                                firebaseAuth6.f10926e.zza(firebaseAuth6.f10922a, a13, f9, (Y4.H) new C0307g(firebaseAuth6, 0)).addOnCompleteListener(new C0696h(a13, c0704p8));
                                break;
                            } else {
                                c0704p8.a(AbstractC1198l.p());
                                break;
                            }
                        case 8:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            C0702n c0702n9 = (C0702n) arrayList16.get(0);
                            String str6 = (String) arrayList16.get(1);
                            D d7 = (D) arrayList16.get(2);
                            final C0704p c0704p9 = new C0704p(arrayList15, c3, 19);
                            this.f11821b.getClass();
                            AbstractC0315o a14 = C0699k.a(c0702n9);
                            if (a14 != null) {
                                if (d7 != null) {
                                    final int i12 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, t2.c.l(d7))).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i12) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i13 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, (C0302b) null)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i13) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p9.a(AbstractC1198l.p());
                                break;
                            }
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            C0702n c0702n10 = (C0702n) arrayList18.get(0);
                            Boolean bool = (Boolean) arrayList18.get(1);
                            C0704p c0704p10 = new C0704p(arrayList17, c3, 21);
                            this.f11821b.getClass();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new B2.j(c0702n10, c0704p10, bool, 8));
                            break;
                        case 10:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            C0702n c0702n11 = (C0702n) arrayList20.get(0);
                            Map map2 = (Map) arrayList20.get(1);
                            C0704p c0704p11 = new C0704p(arrayList19, c3, 22);
                            this.f11821b.getClass();
                            AbstractC0315o a15 = C0699k.a(c0702n11);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (a15 != null) {
                                if (n2 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a15).f7967c)).h(a15, n2).addOnCompleteListener(new J5.M(c0704p11, 19));
                                    break;
                                } else {
                                    c0704p11.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p11.a(AbstractC1198l.p());
                                break;
                            }
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = (ArrayList) obj2;
                            C0702n c0702n12 = (C0702n) arrayList22.get(0);
                            L l = (L) arrayList22.get(1);
                            C0704p c0704p12 = new C0704p(arrayList21, c3, 23);
                            C0699k c0699k2 = this.f11821b;
                            c0699k2.getClass();
                            AbstractC0315o a16 = C0699k.a(c0702n12);
                            R2.C y8 = E2.e.y(l.f11718a, FirebaseAuth.getInstance());
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0699k2.f11800a;
                            a16.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            FirebaseAuth firebaseAuth7 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a16).f7967c));
                            firebaseAuth7.getClass();
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (firebaseAuth7.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, firebaseAuth7, a16)) {
                                Y4.z.c(abstractActivityC0918A.getApplicationContext(), firebaseAuth7, a16);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_LINK");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 17));
                            break;
                        case 12:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map4 = (Map) arrayList24.get(1);
                            C0704p c0704p13 = new C0704p(arrayList23, c3, 24);
                            this.f11821b.getClass();
                            AbstractC0315o a17 = C0699k.a(c0702n13);
                            AbstractC0304d n5 = t2.c.n(map4);
                            if (a17 != null) {
                                if (n5 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a17).f7967c)).p(a17, n5).addOnCompleteListener(new J5.M(c0704p13, 18));
                                    break;
                                } else {
                                    c0704p13.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p13.a(AbstractC1198l.p());
                                break;
                            }
                        default:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            L l8 = (L) arrayList26.get(1);
                            C0704p c0704p14 = new C0704p(arrayList25, c3, 25);
                            C0699k c0699k3 = this.f11821b;
                            c0699k3.getClass();
                            AbstractC0315o a18 = C0699k.a(c0702n14);
                            R2.C y9 = E2.e.y(l8.f11718a, FirebaseAuth.getInstance());
                            List list2 = l8.f11719b;
                            Bundle bundle2 = (Bundle) y9.f5717b;
                            if (list2 != null) {
                                bundle2.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list2));
                            }
                            Map map5 = l8.f11720c;
                            if (map5 != null) {
                                y9.f(map5);
                            }
                            AbstractActivityC0918A abstractActivityC0918A2 = c0699k3.f11800a;
                            a18.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A2);
                            FirebaseAuth firebaseAuth8 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a18).f7967c));
                            firebaseAuth8.getClass();
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            if (firebaseAuth8.f10939t.f7911b.o(abstractActivityC0918A2, taskCompletionSource2, firebaseAuth8, a18)) {
                                Y4.z.c(abstractActivityC0918A2.getApplicationContext(), firebaseAuth8, a18);
                                Intent intent2 = new Intent("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE");
                                intent2.setClass(abstractActivityC0918A2, GenericIdpActivity.class);
                                intent2.setPackage(abstractActivityC0918A2.getPackageName());
                                intent2.putExtras(bundle2);
                                abstractActivityC0918A2.startActivity(intent2);
                                task2 = taskCompletionSource2.getTask();
                            } else {
                                task2 = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task2.addOnCompleteListener(new J5.M(c0704p14, 22));
                            break;
                    }
                }
            });
        } else {
            b9.F(null);
        }
        J5.B b10 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.getIdToken", (Object) rVar, obj, 16);
        if (c0699k != null) {
            final int i10 = 9;
            b10.F(new Z6.b(c0699k) { // from class: e7.s

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C0699k f11821b;

                {
                    this.f11821b = c0699k;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v53, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v10, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v14, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v18, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v22, types: [X4.g, Y4.H] */
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    boolean z8;
                    String str;
                    Uri uri;
                    Task task;
                    Task task2;
                    switch (i10) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p = new C0704p(arrayList, c3, 20);
                            this.f11821b.getClass();
                            AbstractC0315o a2 = C0699k.a(c0702n);
                            if (a2 != null) {
                                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a2).f7967c));
                                firebaseAuth.getClass();
                                firebaseAuth.f10926e.zza(a2, new X4.Q(firebaseAuth, a2)).addOnCompleteListener(new J5.M(c0704p, 21));
                                break;
                            } else {
                                c0704p.a(AbstractC1198l.p());
                                break;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            C0702n c0702n2 = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p2 = new C0704p(arrayList2, c3, 26);
                            this.f11821b.getClass();
                            AbstractC0315o a4 = C0699k.a(c0702n2);
                            if (a4 != null) {
                                a4.j().addOnCompleteListener(new C0129g(1, c0704p2, a4));
                                break;
                            } else {
                                c0704p2.a(AbstractC1198l.p());
                                break;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            C0702n c0702n3 = (C0702n) arrayList4.get(0);
                            D d4 = (D) arrayList4.get(1);
                            final C0704p c0704p3 = new C0704p(arrayList3, c3, 27);
                            this.f11821b.getClass();
                            AbstractC0315o a6 = C0699k.a(c0702n3);
                            if (a6 != null) {
                                if (d4 != null) {
                                    final int i102 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new R2.C(10, a6, t2.c.l(d4), false)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i102) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i11 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new E0.x(a6, 21)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i11) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p3.a(AbstractC1198l.p());
                                break;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            String str2 = (String) arrayList6.get(1);
                            C0704p c0704p4 = new C0704p(arrayList5, c3, 28);
                            this.f11821b.getClass();
                            AbstractC0315o a9 = C0699k.a(c0702n4);
                            if (a9 != null) {
                                com.google.android.gms.common.internal.D.d(str2);
                                FirebaseAuth firebaseAuth2 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a9).f7967c));
                                firebaseAuth2.getClass();
                                com.google.android.gms.common.internal.D.d(str2);
                                firebaseAuth2.f10926e.zzb(firebaseAuth2.f10922a, a9, str2, new C0307g(firebaseAuth2, 0)).addOnCompleteListener(new J5.M(c0704p4, 20));
                                break;
                            } else {
                                c0704p4.a(AbstractC1198l.p());
                                break;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            C0702n c0702n5 = (C0702n) arrayList8.get(0);
                            String str3 = (String) arrayList8.get(1);
                            C0704p c0704p5 = new C0704p(arrayList7, c3, 15);
                            this.f11821b.getClass();
                            AbstractC0315o a10 = C0699k.a(c0702n5);
                            if (a10 != null) {
                                com.google.android.gms.common.internal.D.d(str3);
                                FirebaseAuth firebaseAuth3 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a10).f7967c));
                                firebaseAuth3.getClass();
                                com.google.android.gms.common.internal.D.d(str3);
                                firebaseAuth3.f10926e.zzc(firebaseAuth3.f10922a, a10, str3, new C0307g(firebaseAuth3, 0)).addOnCompleteListener(new C0695g(a10, c0704p5));
                                break;
                            } else {
                                c0704p5.a(AbstractC1198l.p());
                                break;
                            }
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            C0702n c0702n6 = (C0702n) arrayList10.get(0);
                            String str4 = (String) arrayList10.get(1);
                            C0704p c0704p6 = new C0704p(arrayList9, c3, 16);
                            this.f11821b.getClass();
                            AbstractC0315o a11 = C0699k.a(c0702n6);
                            if (a11 != null) {
                                com.google.android.gms.common.internal.D.d(str4);
                                FirebaseAuth firebaseAuth4 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a11).f7967c));
                                firebaseAuth4.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                firebaseAuth4.f10926e.zzd(firebaseAuth4.f10922a, a11, str4, new C0307g(firebaseAuth4, 0)).addOnCompleteListener(new C0694f(a11, c0704p6));
                                break;
                            } else {
                                c0704p6.a(AbstractC1198l.p());
                                break;
                            }
                        case 6:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            C0702n c0702n7 = (C0702n) arrayList12.get(0);
                            Map map = (Map) arrayList12.get(1);
                            C0704p c0704p7 = new C0704p(arrayList11, c3, 17);
                            this.f11821b.getClass();
                            AbstractC0315o a12 = C0699k.a(c0702n7);
                            if (a12 != null) {
                                X4.u uVar = (X4.u) t2.c.n(map);
                                if (uVar != null) {
                                    FirebaseAuth firebaseAuth5 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a12).f7967c));
                                    firebaseAuth5.getClass();
                                    firebaseAuth5.f10926e.zza(firebaseAuth5.f10922a, a12, (X4.u) uVar.clone(), (Y4.H) new C0307g(firebaseAuth5, 0)).addOnCompleteListener(new C0693e(a12, c0704p7));
                                    break;
                                } else {
                                    c0704p7.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p7.a(AbstractC1198l.p());
                                break;
                            }
                        case 7:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            boolean z9 = false;
                            C0702n c0702n8 = (C0702n) arrayList14.get(0);
                            Q q4 = (Q) arrayList14.get(1);
                            C0704p c0704p8 = new C0704p(arrayList13, c3, 18);
                            this.f11821b.getClass();
                            AbstractC0315o a13 = C0699k.a(c0702n8);
                            if (a13 != null) {
                                if (q4.f11744c.booleanValue()) {
                                    str = q4.f11742a;
                                    if (str == null) {
                                        str = null;
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                } else {
                                    z8 = false;
                                    str = null;
                                }
                                if (q4.f11745d.booleanValue()) {
                                    String str5 = q4.f11743b;
                                    if (str5 == null || (uri = Uri.parse(str5)) == null) {
                                        uri = null;
                                        z9 = true;
                                    }
                                } else {
                                    uri = null;
                                }
                                X4.F f9 = new X4.F(str, uri != null ? uri.toString() : null, z8, z9);
                                FirebaseAuth firebaseAuth6 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a13).f7967c));
                                firebaseAuth6.getClass();
                                firebaseAuth6.f10926e.zza(firebaseAuth6.f10922a, a13, f9, (Y4.H) new C0307g(firebaseAuth6, 0)).addOnCompleteListener(new C0696h(a13, c0704p8));
                                break;
                            } else {
                                c0704p8.a(AbstractC1198l.p());
                                break;
                            }
                        case 8:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            C0702n c0702n9 = (C0702n) arrayList16.get(0);
                            String str6 = (String) arrayList16.get(1);
                            D d7 = (D) arrayList16.get(2);
                            final C0704p c0704p9 = new C0704p(arrayList15, c3, 19);
                            this.f11821b.getClass();
                            AbstractC0315o a14 = C0699k.a(c0702n9);
                            if (a14 != null) {
                                if (d7 != null) {
                                    final int i12 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, t2.c.l(d7))).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i12) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i13 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, (C0302b) null)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i13) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p9.a(AbstractC1198l.p());
                                break;
                            }
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            C0702n c0702n10 = (C0702n) arrayList18.get(0);
                            Boolean bool = (Boolean) arrayList18.get(1);
                            C0704p c0704p10 = new C0704p(arrayList17, c3, 21);
                            this.f11821b.getClass();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new B2.j(c0702n10, c0704p10, bool, 8));
                            break;
                        case 10:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            C0702n c0702n11 = (C0702n) arrayList20.get(0);
                            Map map2 = (Map) arrayList20.get(1);
                            C0704p c0704p11 = new C0704p(arrayList19, c3, 22);
                            this.f11821b.getClass();
                            AbstractC0315o a15 = C0699k.a(c0702n11);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (a15 != null) {
                                if (n2 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a15).f7967c)).h(a15, n2).addOnCompleteListener(new J5.M(c0704p11, 19));
                                    break;
                                } else {
                                    c0704p11.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p11.a(AbstractC1198l.p());
                                break;
                            }
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = (ArrayList) obj2;
                            C0702n c0702n12 = (C0702n) arrayList22.get(0);
                            L l = (L) arrayList22.get(1);
                            C0704p c0704p12 = new C0704p(arrayList21, c3, 23);
                            C0699k c0699k2 = this.f11821b;
                            c0699k2.getClass();
                            AbstractC0315o a16 = C0699k.a(c0702n12);
                            R2.C y8 = E2.e.y(l.f11718a, FirebaseAuth.getInstance());
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0699k2.f11800a;
                            a16.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            FirebaseAuth firebaseAuth7 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a16).f7967c));
                            firebaseAuth7.getClass();
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (firebaseAuth7.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, firebaseAuth7, a16)) {
                                Y4.z.c(abstractActivityC0918A.getApplicationContext(), firebaseAuth7, a16);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_LINK");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 17));
                            break;
                        case 12:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map4 = (Map) arrayList24.get(1);
                            C0704p c0704p13 = new C0704p(arrayList23, c3, 24);
                            this.f11821b.getClass();
                            AbstractC0315o a17 = C0699k.a(c0702n13);
                            AbstractC0304d n5 = t2.c.n(map4);
                            if (a17 != null) {
                                if (n5 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a17).f7967c)).p(a17, n5).addOnCompleteListener(new J5.M(c0704p13, 18));
                                    break;
                                } else {
                                    c0704p13.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p13.a(AbstractC1198l.p());
                                break;
                            }
                        default:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            L l8 = (L) arrayList26.get(1);
                            C0704p c0704p14 = new C0704p(arrayList25, c3, 25);
                            C0699k c0699k3 = this.f11821b;
                            c0699k3.getClass();
                            AbstractC0315o a18 = C0699k.a(c0702n14);
                            R2.C y9 = E2.e.y(l8.f11718a, FirebaseAuth.getInstance());
                            List list2 = l8.f11719b;
                            Bundle bundle2 = (Bundle) y9.f5717b;
                            if (list2 != null) {
                                bundle2.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list2));
                            }
                            Map map5 = l8.f11720c;
                            if (map5 != null) {
                                y9.f(map5);
                            }
                            AbstractActivityC0918A abstractActivityC0918A2 = c0699k3.f11800a;
                            a18.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A2);
                            FirebaseAuth firebaseAuth8 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a18).f7967c));
                            firebaseAuth8.getClass();
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            if (firebaseAuth8.f10939t.f7911b.o(abstractActivityC0918A2, taskCompletionSource2, firebaseAuth8, a18)) {
                                Y4.z.c(abstractActivityC0918A2.getApplicationContext(), firebaseAuth8, a18);
                                Intent intent2 = new Intent("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE");
                                intent2.setClass(abstractActivityC0918A2, GenericIdpActivity.class);
                                intent2.setPackage(abstractActivityC0918A2.getPackageName());
                                intent2.putExtras(bundle2);
                                abstractActivityC0918A2.startActivity(intent2);
                                task2 = taskCompletionSource2.getTask();
                            } else {
                                task2 = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task2.addOnCompleteListener(new J5.M(c0704p14, 22));
                            break;
                    }
                }
            });
        } else {
            b10.F(null);
        }
        J5.B b11 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.linkWithCredential", (Object) rVar, obj, 16);
        if (c0699k != null) {
            final int i11 = 10;
            b11.F(new Z6.b(c0699k) { // from class: e7.s

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C0699k f11821b;

                {
                    this.f11821b = c0699k;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v53, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v10, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v14, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v18, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v22, types: [X4.g, Y4.H] */
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    boolean z8;
                    String str;
                    Uri uri;
                    Task task;
                    Task task2;
                    switch (i11) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p = new C0704p(arrayList, c3, 20);
                            this.f11821b.getClass();
                            AbstractC0315o a2 = C0699k.a(c0702n);
                            if (a2 != null) {
                                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a2).f7967c));
                                firebaseAuth.getClass();
                                firebaseAuth.f10926e.zza(a2, new X4.Q(firebaseAuth, a2)).addOnCompleteListener(new J5.M(c0704p, 21));
                                break;
                            } else {
                                c0704p.a(AbstractC1198l.p());
                                break;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            C0702n c0702n2 = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p2 = new C0704p(arrayList2, c3, 26);
                            this.f11821b.getClass();
                            AbstractC0315o a4 = C0699k.a(c0702n2);
                            if (a4 != null) {
                                a4.j().addOnCompleteListener(new C0129g(1, c0704p2, a4));
                                break;
                            } else {
                                c0704p2.a(AbstractC1198l.p());
                                break;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            C0702n c0702n3 = (C0702n) arrayList4.get(0);
                            D d4 = (D) arrayList4.get(1);
                            final C0704p c0704p3 = new C0704p(arrayList3, c3, 27);
                            this.f11821b.getClass();
                            AbstractC0315o a6 = C0699k.a(c0702n3);
                            if (a6 != null) {
                                if (d4 != null) {
                                    final int i102 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new R2.C(10, a6, t2.c.l(d4), false)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i102) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i112 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new E0.x(a6, 21)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i112) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p3.a(AbstractC1198l.p());
                                break;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            String str2 = (String) arrayList6.get(1);
                            C0704p c0704p4 = new C0704p(arrayList5, c3, 28);
                            this.f11821b.getClass();
                            AbstractC0315o a9 = C0699k.a(c0702n4);
                            if (a9 != null) {
                                com.google.android.gms.common.internal.D.d(str2);
                                FirebaseAuth firebaseAuth2 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a9).f7967c));
                                firebaseAuth2.getClass();
                                com.google.android.gms.common.internal.D.d(str2);
                                firebaseAuth2.f10926e.zzb(firebaseAuth2.f10922a, a9, str2, new C0307g(firebaseAuth2, 0)).addOnCompleteListener(new J5.M(c0704p4, 20));
                                break;
                            } else {
                                c0704p4.a(AbstractC1198l.p());
                                break;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            C0702n c0702n5 = (C0702n) arrayList8.get(0);
                            String str3 = (String) arrayList8.get(1);
                            C0704p c0704p5 = new C0704p(arrayList7, c3, 15);
                            this.f11821b.getClass();
                            AbstractC0315o a10 = C0699k.a(c0702n5);
                            if (a10 != null) {
                                com.google.android.gms.common.internal.D.d(str3);
                                FirebaseAuth firebaseAuth3 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a10).f7967c));
                                firebaseAuth3.getClass();
                                com.google.android.gms.common.internal.D.d(str3);
                                firebaseAuth3.f10926e.zzc(firebaseAuth3.f10922a, a10, str3, new C0307g(firebaseAuth3, 0)).addOnCompleteListener(new C0695g(a10, c0704p5));
                                break;
                            } else {
                                c0704p5.a(AbstractC1198l.p());
                                break;
                            }
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            C0702n c0702n6 = (C0702n) arrayList10.get(0);
                            String str4 = (String) arrayList10.get(1);
                            C0704p c0704p6 = new C0704p(arrayList9, c3, 16);
                            this.f11821b.getClass();
                            AbstractC0315o a11 = C0699k.a(c0702n6);
                            if (a11 != null) {
                                com.google.android.gms.common.internal.D.d(str4);
                                FirebaseAuth firebaseAuth4 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a11).f7967c));
                                firebaseAuth4.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                firebaseAuth4.f10926e.zzd(firebaseAuth4.f10922a, a11, str4, new C0307g(firebaseAuth4, 0)).addOnCompleteListener(new C0694f(a11, c0704p6));
                                break;
                            } else {
                                c0704p6.a(AbstractC1198l.p());
                                break;
                            }
                        case 6:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            C0702n c0702n7 = (C0702n) arrayList12.get(0);
                            Map map = (Map) arrayList12.get(1);
                            C0704p c0704p7 = new C0704p(arrayList11, c3, 17);
                            this.f11821b.getClass();
                            AbstractC0315o a12 = C0699k.a(c0702n7);
                            if (a12 != null) {
                                X4.u uVar = (X4.u) t2.c.n(map);
                                if (uVar != null) {
                                    FirebaseAuth firebaseAuth5 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a12).f7967c));
                                    firebaseAuth5.getClass();
                                    firebaseAuth5.f10926e.zza(firebaseAuth5.f10922a, a12, (X4.u) uVar.clone(), (Y4.H) new C0307g(firebaseAuth5, 0)).addOnCompleteListener(new C0693e(a12, c0704p7));
                                    break;
                                } else {
                                    c0704p7.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p7.a(AbstractC1198l.p());
                                break;
                            }
                        case 7:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            boolean z9 = false;
                            C0702n c0702n8 = (C0702n) arrayList14.get(0);
                            Q q4 = (Q) arrayList14.get(1);
                            C0704p c0704p8 = new C0704p(arrayList13, c3, 18);
                            this.f11821b.getClass();
                            AbstractC0315o a13 = C0699k.a(c0702n8);
                            if (a13 != null) {
                                if (q4.f11744c.booleanValue()) {
                                    str = q4.f11742a;
                                    if (str == null) {
                                        str = null;
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                } else {
                                    z8 = false;
                                    str = null;
                                }
                                if (q4.f11745d.booleanValue()) {
                                    String str5 = q4.f11743b;
                                    if (str5 == null || (uri = Uri.parse(str5)) == null) {
                                        uri = null;
                                        z9 = true;
                                    }
                                } else {
                                    uri = null;
                                }
                                X4.F f9 = new X4.F(str, uri != null ? uri.toString() : null, z8, z9);
                                FirebaseAuth firebaseAuth6 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a13).f7967c));
                                firebaseAuth6.getClass();
                                firebaseAuth6.f10926e.zza(firebaseAuth6.f10922a, a13, f9, (Y4.H) new C0307g(firebaseAuth6, 0)).addOnCompleteListener(new C0696h(a13, c0704p8));
                                break;
                            } else {
                                c0704p8.a(AbstractC1198l.p());
                                break;
                            }
                        case 8:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            C0702n c0702n9 = (C0702n) arrayList16.get(0);
                            String str6 = (String) arrayList16.get(1);
                            D d7 = (D) arrayList16.get(2);
                            final C0704p c0704p9 = new C0704p(arrayList15, c3, 19);
                            this.f11821b.getClass();
                            AbstractC0315o a14 = C0699k.a(c0702n9);
                            if (a14 != null) {
                                if (d7 != null) {
                                    final int i12 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, t2.c.l(d7))).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i12) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i13 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, (C0302b) null)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i13) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p9.a(AbstractC1198l.p());
                                break;
                            }
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            C0702n c0702n10 = (C0702n) arrayList18.get(0);
                            Boolean bool = (Boolean) arrayList18.get(1);
                            C0704p c0704p10 = new C0704p(arrayList17, c3, 21);
                            this.f11821b.getClass();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new B2.j(c0702n10, c0704p10, bool, 8));
                            break;
                        case 10:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            C0702n c0702n11 = (C0702n) arrayList20.get(0);
                            Map map2 = (Map) arrayList20.get(1);
                            C0704p c0704p11 = new C0704p(arrayList19, c3, 22);
                            this.f11821b.getClass();
                            AbstractC0315o a15 = C0699k.a(c0702n11);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (a15 != null) {
                                if (n2 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a15).f7967c)).h(a15, n2).addOnCompleteListener(new J5.M(c0704p11, 19));
                                    break;
                                } else {
                                    c0704p11.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p11.a(AbstractC1198l.p());
                                break;
                            }
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = (ArrayList) obj2;
                            C0702n c0702n12 = (C0702n) arrayList22.get(0);
                            L l = (L) arrayList22.get(1);
                            C0704p c0704p12 = new C0704p(arrayList21, c3, 23);
                            C0699k c0699k2 = this.f11821b;
                            c0699k2.getClass();
                            AbstractC0315o a16 = C0699k.a(c0702n12);
                            R2.C y8 = E2.e.y(l.f11718a, FirebaseAuth.getInstance());
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0699k2.f11800a;
                            a16.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            FirebaseAuth firebaseAuth7 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a16).f7967c));
                            firebaseAuth7.getClass();
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (firebaseAuth7.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, firebaseAuth7, a16)) {
                                Y4.z.c(abstractActivityC0918A.getApplicationContext(), firebaseAuth7, a16);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_LINK");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 17));
                            break;
                        case 12:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map4 = (Map) arrayList24.get(1);
                            C0704p c0704p13 = new C0704p(arrayList23, c3, 24);
                            this.f11821b.getClass();
                            AbstractC0315o a17 = C0699k.a(c0702n13);
                            AbstractC0304d n5 = t2.c.n(map4);
                            if (a17 != null) {
                                if (n5 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a17).f7967c)).p(a17, n5).addOnCompleteListener(new J5.M(c0704p13, 18));
                                    break;
                                } else {
                                    c0704p13.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p13.a(AbstractC1198l.p());
                                break;
                            }
                        default:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            L l8 = (L) arrayList26.get(1);
                            C0704p c0704p14 = new C0704p(arrayList25, c3, 25);
                            C0699k c0699k3 = this.f11821b;
                            c0699k3.getClass();
                            AbstractC0315o a18 = C0699k.a(c0702n14);
                            R2.C y9 = E2.e.y(l8.f11718a, FirebaseAuth.getInstance());
                            List list2 = l8.f11719b;
                            Bundle bundle2 = (Bundle) y9.f5717b;
                            if (list2 != null) {
                                bundle2.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list2));
                            }
                            Map map5 = l8.f11720c;
                            if (map5 != null) {
                                y9.f(map5);
                            }
                            AbstractActivityC0918A abstractActivityC0918A2 = c0699k3.f11800a;
                            a18.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A2);
                            FirebaseAuth firebaseAuth8 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a18).f7967c));
                            firebaseAuth8.getClass();
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            if (firebaseAuth8.f10939t.f7911b.o(abstractActivityC0918A2, taskCompletionSource2, firebaseAuth8, a18)) {
                                Y4.z.c(abstractActivityC0918A2.getApplicationContext(), firebaseAuth8, a18);
                                Intent intent2 = new Intent("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE");
                                intent2.setClass(abstractActivityC0918A2, GenericIdpActivity.class);
                                intent2.setPackage(abstractActivityC0918A2.getPackageName());
                                intent2.putExtras(bundle2);
                                abstractActivityC0918A2.startActivity(intent2);
                                task2 = taskCompletionSource2.getTask();
                            } else {
                                task2 = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task2.addOnCompleteListener(new J5.M(c0704p14, 22));
                            break;
                    }
                }
            });
        } else {
            b11.F(null);
        }
        J5.B b12 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.linkWithProvider", (Object) rVar, obj, 16);
        if (c0699k != null) {
            final int i12 = 11;
            b12.F(new Z6.b(c0699k) { // from class: e7.s

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C0699k f11821b;

                {
                    this.f11821b = c0699k;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v53, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v10, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v14, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v18, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v22, types: [X4.g, Y4.H] */
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    boolean z8;
                    String str;
                    Uri uri;
                    Task task;
                    Task task2;
                    switch (i12) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p = new C0704p(arrayList, c3, 20);
                            this.f11821b.getClass();
                            AbstractC0315o a2 = C0699k.a(c0702n);
                            if (a2 != null) {
                                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a2).f7967c));
                                firebaseAuth.getClass();
                                firebaseAuth.f10926e.zza(a2, new X4.Q(firebaseAuth, a2)).addOnCompleteListener(new J5.M(c0704p, 21));
                                break;
                            } else {
                                c0704p.a(AbstractC1198l.p());
                                break;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            C0702n c0702n2 = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p2 = new C0704p(arrayList2, c3, 26);
                            this.f11821b.getClass();
                            AbstractC0315o a4 = C0699k.a(c0702n2);
                            if (a4 != null) {
                                a4.j().addOnCompleteListener(new C0129g(1, c0704p2, a4));
                                break;
                            } else {
                                c0704p2.a(AbstractC1198l.p());
                                break;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            C0702n c0702n3 = (C0702n) arrayList4.get(0);
                            D d4 = (D) arrayList4.get(1);
                            final C0704p c0704p3 = new C0704p(arrayList3, c3, 27);
                            this.f11821b.getClass();
                            AbstractC0315o a6 = C0699k.a(c0702n3);
                            if (a6 != null) {
                                if (d4 != null) {
                                    final int i102 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new R2.C(10, a6, t2.c.l(d4), false)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i102) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i112 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new E0.x(a6, 21)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i112) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p3.a(AbstractC1198l.p());
                                break;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            String str2 = (String) arrayList6.get(1);
                            C0704p c0704p4 = new C0704p(arrayList5, c3, 28);
                            this.f11821b.getClass();
                            AbstractC0315o a9 = C0699k.a(c0702n4);
                            if (a9 != null) {
                                com.google.android.gms.common.internal.D.d(str2);
                                FirebaseAuth firebaseAuth2 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a9).f7967c));
                                firebaseAuth2.getClass();
                                com.google.android.gms.common.internal.D.d(str2);
                                firebaseAuth2.f10926e.zzb(firebaseAuth2.f10922a, a9, str2, new C0307g(firebaseAuth2, 0)).addOnCompleteListener(new J5.M(c0704p4, 20));
                                break;
                            } else {
                                c0704p4.a(AbstractC1198l.p());
                                break;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            C0702n c0702n5 = (C0702n) arrayList8.get(0);
                            String str3 = (String) arrayList8.get(1);
                            C0704p c0704p5 = new C0704p(arrayList7, c3, 15);
                            this.f11821b.getClass();
                            AbstractC0315o a10 = C0699k.a(c0702n5);
                            if (a10 != null) {
                                com.google.android.gms.common.internal.D.d(str3);
                                FirebaseAuth firebaseAuth3 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a10).f7967c));
                                firebaseAuth3.getClass();
                                com.google.android.gms.common.internal.D.d(str3);
                                firebaseAuth3.f10926e.zzc(firebaseAuth3.f10922a, a10, str3, new C0307g(firebaseAuth3, 0)).addOnCompleteListener(new C0695g(a10, c0704p5));
                                break;
                            } else {
                                c0704p5.a(AbstractC1198l.p());
                                break;
                            }
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            C0702n c0702n6 = (C0702n) arrayList10.get(0);
                            String str4 = (String) arrayList10.get(1);
                            C0704p c0704p6 = new C0704p(arrayList9, c3, 16);
                            this.f11821b.getClass();
                            AbstractC0315o a11 = C0699k.a(c0702n6);
                            if (a11 != null) {
                                com.google.android.gms.common.internal.D.d(str4);
                                FirebaseAuth firebaseAuth4 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a11).f7967c));
                                firebaseAuth4.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                firebaseAuth4.f10926e.zzd(firebaseAuth4.f10922a, a11, str4, new C0307g(firebaseAuth4, 0)).addOnCompleteListener(new C0694f(a11, c0704p6));
                                break;
                            } else {
                                c0704p6.a(AbstractC1198l.p());
                                break;
                            }
                        case 6:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            C0702n c0702n7 = (C0702n) arrayList12.get(0);
                            Map map = (Map) arrayList12.get(1);
                            C0704p c0704p7 = new C0704p(arrayList11, c3, 17);
                            this.f11821b.getClass();
                            AbstractC0315o a12 = C0699k.a(c0702n7);
                            if (a12 != null) {
                                X4.u uVar = (X4.u) t2.c.n(map);
                                if (uVar != null) {
                                    FirebaseAuth firebaseAuth5 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a12).f7967c));
                                    firebaseAuth5.getClass();
                                    firebaseAuth5.f10926e.zza(firebaseAuth5.f10922a, a12, (X4.u) uVar.clone(), (Y4.H) new C0307g(firebaseAuth5, 0)).addOnCompleteListener(new C0693e(a12, c0704p7));
                                    break;
                                } else {
                                    c0704p7.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p7.a(AbstractC1198l.p());
                                break;
                            }
                        case 7:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            boolean z9 = false;
                            C0702n c0702n8 = (C0702n) arrayList14.get(0);
                            Q q4 = (Q) arrayList14.get(1);
                            C0704p c0704p8 = new C0704p(arrayList13, c3, 18);
                            this.f11821b.getClass();
                            AbstractC0315o a13 = C0699k.a(c0702n8);
                            if (a13 != null) {
                                if (q4.f11744c.booleanValue()) {
                                    str = q4.f11742a;
                                    if (str == null) {
                                        str = null;
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                } else {
                                    z8 = false;
                                    str = null;
                                }
                                if (q4.f11745d.booleanValue()) {
                                    String str5 = q4.f11743b;
                                    if (str5 == null || (uri = Uri.parse(str5)) == null) {
                                        uri = null;
                                        z9 = true;
                                    }
                                } else {
                                    uri = null;
                                }
                                X4.F f9 = new X4.F(str, uri != null ? uri.toString() : null, z8, z9);
                                FirebaseAuth firebaseAuth6 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a13).f7967c));
                                firebaseAuth6.getClass();
                                firebaseAuth6.f10926e.zza(firebaseAuth6.f10922a, a13, f9, (Y4.H) new C0307g(firebaseAuth6, 0)).addOnCompleteListener(new C0696h(a13, c0704p8));
                                break;
                            } else {
                                c0704p8.a(AbstractC1198l.p());
                                break;
                            }
                        case 8:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            C0702n c0702n9 = (C0702n) arrayList16.get(0);
                            String str6 = (String) arrayList16.get(1);
                            D d7 = (D) arrayList16.get(2);
                            final C0704p c0704p9 = new C0704p(arrayList15, c3, 19);
                            this.f11821b.getClass();
                            AbstractC0315o a14 = C0699k.a(c0702n9);
                            if (a14 != null) {
                                if (d7 != null) {
                                    final int i122 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, t2.c.l(d7))).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i122) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i13 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, (C0302b) null)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i13) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p9.a(AbstractC1198l.p());
                                break;
                            }
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            C0702n c0702n10 = (C0702n) arrayList18.get(0);
                            Boolean bool = (Boolean) arrayList18.get(1);
                            C0704p c0704p10 = new C0704p(arrayList17, c3, 21);
                            this.f11821b.getClass();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new B2.j(c0702n10, c0704p10, bool, 8));
                            break;
                        case 10:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            C0702n c0702n11 = (C0702n) arrayList20.get(0);
                            Map map2 = (Map) arrayList20.get(1);
                            C0704p c0704p11 = new C0704p(arrayList19, c3, 22);
                            this.f11821b.getClass();
                            AbstractC0315o a15 = C0699k.a(c0702n11);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (a15 != null) {
                                if (n2 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a15).f7967c)).h(a15, n2).addOnCompleteListener(new J5.M(c0704p11, 19));
                                    break;
                                } else {
                                    c0704p11.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p11.a(AbstractC1198l.p());
                                break;
                            }
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = (ArrayList) obj2;
                            C0702n c0702n12 = (C0702n) arrayList22.get(0);
                            L l = (L) arrayList22.get(1);
                            C0704p c0704p12 = new C0704p(arrayList21, c3, 23);
                            C0699k c0699k2 = this.f11821b;
                            c0699k2.getClass();
                            AbstractC0315o a16 = C0699k.a(c0702n12);
                            R2.C y8 = E2.e.y(l.f11718a, FirebaseAuth.getInstance());
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0699k2.f11800a;
                            a16.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            FirebaseAuth firebaseAuth7 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a16).f7967c));
                            firebaseAuth7.getClass();
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (firebaseAuth7.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, firebaseAuth7, a16)) {
                                Y4.z.c(abstractActivityC0918A.getApplicationContext(), firebaseAuth7, a16);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_LINK");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 17));
                            break;
                        case 12:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map4 = (Map) arrayList24.get(1);
                            C0704p c0704p13 = new C0704p(arrayList23, c3, 24);
                            this.f11821b.getClass();
                            AbstractC0315o a17 = C0699k.a(c0702n13);
                            AbstractC0304d n5 = t2.c.n(map4);
                            if (a17 != null) {
                                if (n5 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a17).f7967c)).p(a17, n5).addOnCompleteListener(new J5.M(c0704p13, 18));
                                    break;
                                } else {
                                    c0704p13.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p13.a(AbstractC1198l.p());
                                break;
                            }
                        default:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            L l8 = (L) arrayList26.get(1);
                            C0704p c0704p14 = new C0704p(arrayList25, c3, 25);
                            C0699k c0699k3 = this.f11821b;
                            c0699k3.getClass();
                            AbstractC0315o a18 = C0699k.a(c0702n14);
                            R2.C y9 = E2.e.y(l8.f11718a, FirebaseAuth.getInstance());
                            List list2 = l8.f11719b;
                            Bundle bundle2 = (Bundle) y9.f5717b;
                            if (list2 != null) {
                                bundle2.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list2));
                            }
                            Map map5 = l8.f11720c;
                            if (map5 != null) {
                                y9.f(map5);
                            }
                            AbstractActivityC0918A abstractActivityC0918A2 = c0699k3.f11800a;
                            a18.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A2);
                            FirebaseAuth firebaseAuth8 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a18).f7967c));
                            firebaseAuth8.getClass();
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            if (firebaseAuth8.f10939t.f7911b.o(abstractActivityC0918A2, taskCompletionSource2, firebaseAuth8, a18)) {
                                Y4.z.c(abstractActivityC0918A2.getApplicationContext(), firebaseAuth8, a18);
                                Intent intent2 = new Intent("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE");
                                intent2.setClass(abstractActivityC0918A2, GenericIdpActivity.class);
                                intent2.setPackage(abstractActivityC0918A2.getPackageName());
                                intent2.putExtras(bundle2);
                                abstractActivityC0918A2.startActivity(intent2);
                                task2 = taskCompletionSource2.getTask();
                            } else {
                                task2 = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task2.addOnCompleteListener(new J5.M(c0704p14, 22));
                            break;
                    }
                }
            });
        } else {
            b12.F(null);
        }
        J5.B b13 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.reauthenticateWithCredential", (Object) rVar, obj, 16);
        if (c0699k != null) {
            final int i13 = 12;
            b13.F(new Z6.b(c0699k) { // from class: e7.s

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C0699k f11821b;

                {
                    this.f11821b = c0699k;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v53, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v10, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v14, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v18, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v22, types: [X4.g, Y4.H] */
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    boolean z8;
                    String str;
                    Uri uri;
                    Task task;
                    Task task2;
                    switch (i13) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p = new C0704p(arrayList, c3, 20);
                            this.f11821b.getClass();
                            AbstractC0315o a2 = C0699k.a(c0702n);
                            if (a2 != null) {
                                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a2).f7967c));
                                firebaseAuth.getClass();
                                firebaseAuth.f10926e.zza(a2, new X4.Q(firebaseAuth, a2)).addOnCompleteListener(new J5.M(c0704p, 21));
                                break;
                            } else {
                                c0704p.a(AbstractC1198l.p());
                                break;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            C0702n c0702n2 = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p2 = new C0704p(arrayList2, c3, 26);
                            this.f11821b.getClass();
                            AbstractC0315o a4 = C0699k.a(c0702n2);
                            if (a4 != null) {
                                a4.j().addOnCompleteListener(new C0129g(1, c0704p2, a4));
                                break;
                            } else {
                                c0704p2.a(AbstractC1198l.p());
                                break;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            C0702n c0702n3 = (C0702n) arrayList4.get(0);
                            D d4 = (D) arrayList4.get(1);
                            final C0704p c0704p3 = new C0704p(arrayList3, c3, 27);
                            this.f11821b.getClass();
                            AbstractC0315o a6 = C0699k.a(c0702n3);
                            if (a6 != null) {
                                if (d4 != null) {
                                    final int i102 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new R2.C(10, a6, t2.c.l(d4), false)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i102) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i112 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new E0.x(a6, 21)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i112) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p3.a(AbstractC1198l.p());
                                break;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            String str2 = (String) arrayList6.get(1);
                            C0704p c0704p4 = new C0704p(arrayList5, c3, 28);
                            this.f11821b.getClass();
                            AbstractC0315o a9 = C0699k.a(c0702n4);
                            if (a9 != null) {
                                com.google.android.gms.common.internal.D.d(str2);
                                FirebaseAuth firebaseAuth2 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a9).f7967c));
                                firebaseAuth2.getClass();
                                com.google.android.gms.common.internal.D.d(str2);
                                firebaseAuth2.f10926e.zzb(firebaseAuth2.f10922a, a9, str2, new C0307g(firebaseAuth2, 0)).addOnCompleteListener(new J5.M(c0704p4, 20));
                                break;
                            } else {
                                c0704p4.a(AbstractC1198l.p());
                                break;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            C0702n c0702n5 = (C0702n) arrayList8.get(0);
                            String str3 = (String) arrayList8.get(1);
                            C0704p c0704p5 = new C0704p(arrayList7, c3, 15);
                            this.f11821b.getClass();
                            AbstractC0315o a10 = C0699k.a(c0702n5);
                            if (a10 != null) {
                                com.google.android.gms.common.internal.D.d(str3);
                                FirebaseAuth firebaseAuth3 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a10).f7967c));
                                firebaseAuth3.getClass();
                                com.google.android.gms.common.internal.D.d(str3);
                                firebaseAuth3.f10926e.zzc(firebaseAuth3.f10922a, a10, str3, new C0307g(firebaseAuth3, 0)).addOnCompleteListener(new C0695g(a10, c0704p5));
                                break;
                            } else {
                                c0704p5.a(AbstractC1198l.p());
                                break;
                            }
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            C0702n c0702n6 = (C0702n) arrayList10.get(0);
                            String str4 = (String) arrayList10.get(1);
                            C0704p c0704p6 = new C0704p(arrayList9, c3, 16);
                            this.f11821b.getClass();
                            AbstractC0315o a11 = C0699k.a(c0702n6);
                            if (a11 != null) {
                                com.google.android.gms.common.internal.D.d(str4);
                                FirebaseAuth firebaseAuth4 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a11).f7967c));
                                firebaseAuth4.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                firebaseAuth4.f10926e.zzd(firebaseAuth4.f10922a, a11, str4, new C0307g(firebaseAuth4, 0)).addOnCompleteListener(new C0694f(a11, c0704p6));
                                break;
                            } else {
                                c0704p6.a(AbstractC1198l.p());
                                break;
                            }
                        case 6:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            C0702n c0702n7 = (C0702n) arrayList12.get(0);
                            Map map = (Map) arrayList12.get(1);
                            C0704p c0704p7 = new C0704p(arrayList11, c3, 17);
                            this.f11821b.getClass();
                            AbstractC0315o a12 = C0699k.a(c0702n7);
                            if (a12 != null) {
                                X4.u uVar = (X4.u) t2.c.n(map);
                                if (uVar != null) {
                                    FirebaseAuth firebaseAuth5 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a12).f7967c));
                                    firebaseAuth5.getClass();
                                    firebaseAuth5.f10926e.zza(firebaseAuth5.f10922a, a12, (X4.u) uVar.clone(), (Y4.H) new C0307g(firebaseAuth5, 0)).addOnCompleteListener(new C0693e(a12, c0704p7));
                                    break;
                                } else {
                                    c0704p7.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p7.a(AbstractC1198l.p());
                                break;
                            }
                        case 7:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            boolean z9 = false;
                            C0702n c0702n8 = (C0702n) arrayList14.get(0);
                            Q q4 = (Q) arrayList14.get(1);
                            C0704p c0704p8 = new C0704p(arrayList13, c3, 18);
                            this.f11821b.getClass();
                            AbstractC0315o a13 = C0699k.a(c0702n8);
                            if (a13 != null) {
                                if (q4.f11744c.booleanValue()) {
                                    str = q4.f11742a;
                                    if (str == null) {
                                        str = null;
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                } else {
                                    z8 = false;
                                    str = null;
                                }
                                if (q4.f11745d.booleanValue()) {
                                    String str5 = q4.f11743b;
                                    if (str5 == null || (uri = Uri.parse(str5)) == null) {
                                        uri = null;
                                        z9 = true;
                                    }
                                } else {
                                    uri = null;
                                }
                                X4.F f9 = new X4.F(str, uri != null ? uri.toString() : null, z8, z9);
                                FirebaseAuth firebaseAuth6 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a13).f7967c));
                                firebaseAuth6.getClass();
                                firebaseAuth6.f10926e.zza(firebaseAuth6.f10922a, a13, f9, (Y4.H) new C0307g(firebaseAuth6, 0)).addOnCompleteListener(new C0696h(a13, c0704p8));
                                break;
                            } else {
                                c0704p8.a(AbstractC1198l.p());
                                break;
                            }
                        case 8:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            C0702n c0702n9 = (C0702n) arrayList16.get(0);
                            String str6 = (String) arrayList16.get(1);
                            D d7 = (D) arrayList16.get(2);
                            final C0704p c0704p9 = new C0704p(arrayList15, c3, 19);
                            this.f11821b.getClass();
                            AbstractC0315o a14 = C0699k.a(c0702n9);
                            if (a14 != null) {
                                if (d7 != null) {
                                    final int i122 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, t2.c.l(d7))).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i122) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i132 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, (C0302b) null)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i132) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p9.a(AbstractC1198l.p());
                                break;
                            }
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            C0702n c0702n10 = (C0702n) arrayList18.get(0);
                            Boolean bool = (Boolean) arrayList18.get(1);
                            C0704p c0704p10 = new C0704p(arrayList17, c3, 21);
                            this.f11821b.getClass();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new B2.j(c0702n10, c0704p10, bool, 8));
                            break;
                        case 10:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            C0702n c0702n11 = (C0702n) arrayList20.get(0);
                            Map map2 = (Map) arrayList20.get(1);
                            C0704p c0704p11 = new C0704p(arrayList19, c3, 22);
                            this.f11821b.getClass();
                            AbstractC0315o a15 = C0699k.a(c0702n11);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (a15 != null) {
                                if (n2 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a15).f7967c)).h(a15, n2).addOnCompleteListener(new J5.M(c0704p11, 19));
                                    break;
                                } else {
                                    c0704p11.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p11.a(AbstractC1198l.p());
                                break;
                            }
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = (ArrayList) obj2;
                            C0702n c0702n12 = (C0702n) arrayList22.get(0);
                            L l = (L) arrayList22.get(1);
                            C0704p c0704p12 = new C0704p(arrayList21, c3, 23);
                            C0699k c0699k2 = this.f11821b;
                            c0699k2.getClass();
                            AbstractC0315o a16 = C0699k.a(c0702n12);
                            R2.C y8 = E2.e.y(l.f11718a, FirebaseAuth.getInstance());
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0699k2.f11800a;
                            a16.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            FirebaseAuth firebaseAuth7 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a16).f7967c));
                            firebaseAuth7.getClass();
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (firebaseAuth7.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, firebaseAuth7, a16)) {
                                Y4.z.c(abstractActivityC0918A.getApplicationContext(), firebaseAuth7, a16);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_LINK");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 17));
                            break;
                        case 12:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map4 = (Map) arrayList24.get(1);
                            C0704p c0704p13 = new C0704p(arrayList23, c3, 24);
                            this.f11821b.getClass();
                            AbstractC0315o a17 = C0699k.a(c0702n13);
                            AbstractC0304d n5 = t2.c.n(map4);
                            if (a17 != null) {
                                if (n5 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a17).f7967c)).p(a17, n5).addOnCompleteListener(new J5.M(c0704p13, 18));
                                    break;
                                } else {
                                    c0704p13.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p13.a(AbstractC1198l.p());
                                break;
                            }
                        default:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            L l8 = (L) arrayList26.get(1);
                            C0704p c0704p14 = new C0704p(arrayList25, c3, 25);
                            C0699k c0699k3 = this.f11821b;
                            c0699k3.getClass();
                            AbstractC0315o a18 = C0699k.a(c0702n14);
                            R2.C y9 = E2.e.y(l8.f11718a, FirebaseAuth.getInstance());
                            List list2 = l8.f11719b;
                            Bundle bundle2 = (Bundle) y9.f5717b;
                            if (list2 != null) {
                                bundle2.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list2));
                            }
                            Map map5 = l8.f11720c;
                            if (map5 != null) {
                                y9.f(map5);
                            }
                            AbstractActivityC0918A abstractActivityC0918A2 = c0699k3.f11800a;
                            a18.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A2);
                            FirebaseAuth firebaseAuth8 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a18).f7967c));
                            firebaseAuth8.getClass();
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            if (firebaseAuth8.f10939t.f7911b.o(abstractActivityC0918A2, taskCompletionSource2, firebaseAuth8, a18)) {
                                Y4.z.c(abstractActivityC0918A2.getApplicationContext(), firebaseAuth8, a18);
                                Intent intent2 = new Intent("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE");
                                intent2.setClass(abstractActivityC0918A2, GenericIdpActivity.class);
                                intent2.setPackage(abstractActivityC0918A2.getPackageName());
                                intent2.putExtras(bundle2);
                                abstractActivityC0918A2.startActivity(intent2);
                                task2 = taskCompletionSource2.getTask();
                            } else {
                                task2 = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task2.addOnCompleteListener(new J5.M(c0704p14, 22));
                            break;
                    }
                }
            });
        } else {
            b13.F(null);
        }
        J5.B b14 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.reauthenticateWithProvider", (Object) rVar, obj, 16);
        if (c0699k != null) {
            final int i14 = 13;
            b14.F(new Z6.b(c0699k) { // from class: e7.s

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C0699k f11821b;

                {
                    this.f11821b = c0699k;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v53, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v10, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v14, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v18, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v22, types: [X4.g, Y4.H] */
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    boolean z8;
                    String str;
                    Uri uri;
                    Task task;
                    Task task2;
                    switch (i14) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p = new C0704p(arrayList, c3, 20);
                            this.f11821b.getClass();
                            AbstractC0315o a2 = C0699k.a(c0702n);
                            if (a2 != null) {
                                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a2).f7967c));
                                firebaseAuth.getClass();
                                firebaseAuth.f10926e.zza(a2, new X4.Q(firebaseAuth, a2)).addOnCompleteListener(new J5.M(c0704p, 21));
                                break;
                            } else {
                                c0704p.a(AbstractC1198l.p());
                                break;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            C0702n c0702n2 = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p2 = new C0704p(arrayList2, c3, 26);
                            this.f11821b.getClass();
                            AbstractC0315o a4 = C0699k.a(c0702n2);
                            if (a4 != null) {
                                a4.j().addOnCompleteListener(new C0129g(1, c0704p2, a4));
                                break;
                            } else {
                                c0704p2.a(AbstractC1198l.p());
                                break;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            C0702n c0702n3 = (C0702n) arrayList4.get(0);
                            D d4 = (D) arrayList4.get(1);
                            final C0704p c0704p3 = new C0704p(arrayList3, c3, 27);
                            this.f11821b.getClass();
                            AbstractC0315o a6 = C0699k.a(c0702n3);
                            if (a6 != null) {
                                if (d4 != null) {
                                    final int i102 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new R2.C(10, a6, t2.c.l(d4), false)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i102) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i112 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new E0.x(a6, 21)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i112) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p3.a(AbstractC1198l.p());
                                break;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            String str2 = (String) arrayList6.get(1);
                            C0704p c0704p4 = new C0704p(arrayList5, c3, 28);
                            this.f11821b.getClass();
                            AbstractC0315o a9 = C0699k.a(c0702n4);
                            if (a9 != null) {
                                com.google.android.gms.common.internal.D.d(str2);
                                FirebaseAuth firebaseAuth2 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a9).f7967c));
                                firebaseAuth2.getClass();
                                com.google.android.gms.common.internal.D.d(str2);
                                firebaseAuth2.f10926e.zzb(firebaseAuth2.f10922a, a9, str2, new C0307g(firebaseAuth2, 0)).addOnCompleteListener(new J5.M(c0704p4, 20));
                                break;
                            } else {
                                c0704p4.a(AbstractC1198l.p());
                                break;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            C0702n c0702n5 = (C0702n) arrayList8.get(0);
                            String str3 = (String) arrayList8.get(1);
                            C0704p c0704p5 = new C0704p(arrayList7, c3, 15);
                            this.f11821b.getClass();
                            AbstractC0315o a10 = C0699k.a(c0702n5);
                            if (a10 != null) {
                                com.google.android.gms.common.internal.D.d(str3);
                                FirebaseAuth firebaseAuth3 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a10).f7967c));
                                firebaseAuth3.getClass();
                                com.google.android.gms.common.internal.D.d(str3);
                                firebaseAuth3.f10926e.zzc(firebaseAuth3.f10922a, a10, str3, new C0307g(firebaseAuth3, 0)).addOnCompleteListener(new C0695g(a10, c0704p5));
                                break;
                            } else {
                                c0704p5.a(AbstractC1198l.p());
                                break;
                            }
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            C0702n c0702n6 = (C0702n) arrayList10.get(0);
                            String str4 = (String) arrayList10.get(1);
                            C0704p c0704p6 = new C0704p(arrayList9, c3, 16);
                            this.f11821b.getClass();
                            AbstractC0315o a11 = C0699k.a(c0702n6);
                            if (a11 != null) {
                                com.google.android.gms.common.internal.D.d(str4);
                                FirebaseAuth firebaseAuth4 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a11).f7967c));
                                firebaseAuth4.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                firebaseAuth4.f10926e.zzd(firebaseAuth4.f10922a, a11, str4, new C0307g(firebaseAuth4, 0)).addOnCompleteListener(new C0694f(a11, c0704p6));
                                break;
                            } else {
                                c0704p6.a(AbstractC1198l.p());
                                break;
                            }
                        case 6:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            C0702n c0702n7 = (C0702n) arrayList12.get(0);
                            Map map = (Map) arrayList12.get(1);
                            C0704p c0704p7 = new C0704p(arrayList11, c3, 17);
                            this.f11821b.getClass();
                            AbstractC0315o a12 = C0699k.a(c0702n7);
                            if (a12 != null) {
                                X4.u uVar = (X4.u) t2.c.n(map);
                                if (uVar != null) {
                                    FirebaseAuth firebaseAuth5 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a12).f7967c));
                                    firebaseAuth5.getClass();
                                    firebaseAuth5.f10926e.zza(firebaseAuth5.f10922a, a12, (X4.u) uVar.clone(), (Y4.H) new C0307g(firebaseAuth5, 0)).addOnCompleteListener(new C0693e(a12, c0704p7));
                                    break;
                                } else {
                                    c0704p7.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p7.a(AbstractC1198l.p());
                                break;
                            }
                        case 7:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            boolean z9 = false;
                            C0702n c0702n8 = (C0702n) arrayList14.get(0);
                            Q q4 = (Q) arrayList14.get(1);
                            C0704p c0704p8 = new C0704p(arrayList13, c3, 18);
                            this.f11821b.getClass();
                            AbstractC0315o a13 = C0699k.a(c0702n8);
                            if (a13 != null) {
                                if (q4.f11744c.booleanValue()) {
                                    str = q4.f11742a;
                                    if (str == null) {
                                        str = null;
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                } else {
                                    z8 = false;
                                    str = null;
                                }
                                if (q4.f11745d.booleanValue()) {
                                    String str5 = q4.f11743b;
                                    if (str5 == null || (uri = Uri.parse(str5)) == null) {
                                        uri = null;
                                        z9 = true;
                                    }
                                } else {
                                    uri = null;
                                }
                                X4.F f9 = new X4.F(str, uri != null ? uri.toString() : null, z8, z9);
                                FirebaseAuth firebaseAuth6 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a13).f7967c));
                                firebaseAuth6.getClass();
                                firebaseAuth6.f10926e.zza(firebaseAuth6.f10922a, a13, f9, (Y4.H) new C0307g(firebaseAuth6, 0)).addOnCompleteListener(new C0696h(a13, c0704p8));
                                break;
                            } else {
                                c0704p8.a(AbstractC1198l.p());
                                break;
                            }
                        case 8:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            C0702n c0702n9 = (C0702n) arrayList16.get(0);
                            String str6 = (String) arrayList16.get(1);
                            D d7 = (D) arrayList16.get(2);
                            final C0704p c0704p9 = new C0704p(arrayList15, c3, 19);
                            this.f11821b.getClass();
                            AbstractC0315o a14 = C0699k.a(c0702n9);
                            if (a14 != null) {
                                if (d7 != null) {
                                    final int i122 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, t2.c.l(d7))).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i122) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i132 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, (C0302b) null)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i132) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p9.a(AbstractC1198l.p());
                                break;
                            }
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            C0702n c0702n10 = (C0702n) arrayList18.get(0);
                            Boolean bool = (Boolean) arrayList18.get(1);
                            C0704p c0704p10 = new C0704p(arrayList17, c3, 21);
                            this.f11821b.getClass();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new B2.j(c0702n10, c0704p10, bool, 8));
                            break;
                        case 10:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            C0702n c0702n11 = (C0702n) arrayList20.get(0);
                            Map map2 = (Map) arrayList20.get(1);
                            C0704p c0704p11 = new C0704p(arrayList19, c3, 22);
                            this.f11821b.getClass();
                            AbstractC0315o a15 = C0699k.a(c0702n11);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (a15 != null) {
                                if (n2 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a15).f7967c)).h(a15, n2).addOnCompleteListener(new J5.M(c0704p11, 19));
                                    break;
                                } else {
                                    c0704p11.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p11.a(AbstractC1198l.p());
                                break;
                            }
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = (ArrayList) obj2;
                            C0702n c0702n12 = (C0702n) arrayList22.get(0);
                            L l = (L) arrayList22.get(1);
                            C0704p c0704p12 = new C0704p(arrayList21, c3, 23);
                            C0699k c0699k2 = this.f11821b;
                            c0699k2.getClass();
                            AbstractC0315o a16 = C0699k.a(c0702n12);
                            R2.C y8 = E2.e.y(l.f11718a, FirebaseAuth.getInstance());
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0699k2.f11800a;
                            a16.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            FirebaseAuth firebaseAuth7 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a16).f7967c));
                            firebaseAuth7.getClass();
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (firebaseAuth7.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, firebaseAuth7, a16)) {
                                Y4.z.c(abstractActivityC0918A.getApplicationContext(), firebaseAuth7, a16);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_LINK");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 17));
                            break;
                        case 12:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map4 = (Map) arrayList24.get(1);
                            C0704p c0704p13 = new C0704p(arrayList23, c3, 24);
                            this.f11821b.getClass();
                            AbstractC0315o a17 = C0699k.a(c0702n13);
                            AbstractC0304d n5 = t2.c.n(map4);
                            if (a17 != null) {
                                if (n5 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a17).f7967c)).p(a17, n5).addOnCompleteListener(new J5.M(c0704p13, 18));
                                    break;
                                } else {
                                    c0704p13.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p13.a(AbstractC1198l.p());
                                break;
                            }
                        default:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            L l8 = (L) arrayList26.get(1);
                            C0704p c0704p14 = new C0704p(arrayList25, c3, 25);
                            C0699k c0699k3 = this.f11821b;
                            c0699k3.getClass();
                            AbstractC0315o a18 = C0699k.a(c0702n14);
                            R2.C y9 = E2.e.y(l8.f11718a, FirebaseAuth.getInstance());
                            List list2 = l8.f11719b;
                            Bundle bundle2 = (Bundle) y9.f5717b;
                            if (list2 != null) {
                                bundle2.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list2));
                            }
                            Map map5 = l8.f11720c;
                            if (map5 != null) {
                                y9.f(map5);
                            }
                            AbstractActivityC0918A abstractActivityC0918A2 = c0699k3.f11800a;
                            a18.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A2);
                            FirebaseAuth firebaseAuth8 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a18).f7967c));
                            firebaseAuth8.getClass();
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            if (firebaseAuth8.f10939t.f7911b.o(abstractActivityC0918A2, taskCompletionSource2, firebaseAuth8, a18)) {
                                Y4.z.c(abstractActivityC0918A2.getApplicationContext(), firebaseAuth8, a18);
                                Intent intent2 = new Intent("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE");
                                intent2.setClass(abstractActivityC0918A2, GenericIdpActivity.class);
                                intent2.setPackage(abstractActivityC0918A2.getPackageName());
                                intent2.putExtras(bundle2);
                                abstractActivityC0918A2.startActivity(intent2);
                                task2 = taskCompletionSource2.getTask();
                            } else {
                                task2 = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task2.addOnCompleteListener(new J5.M(c0704p14, 22));
                            break;
                    }
                }
            });
        } else {
            b14.F(null);
        }
        J5.B b15 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.reload", (Object) rVar, obj, 16);
        if (c0699k != null) {
            final int i15 = 1;
            b15.F(new Z6.b(c0699k) { // from class: e7.s

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C0699k f11821b;

                {
                    this.f11821b = c0699k;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v53, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v10, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v14, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v18, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v22, types: [X4.g, Y4.H] */
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    boolean z8;
                    String str;
                    Uri uri;
                    Task task;
                    Task task2;
                    switch (i15) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p = new C0704p(arrayList, c3, 20);
                            this.f11821b.getClass();
                            AbstractC0315o a2 = C0699k.a(c0702n);
                            if (a2 != null) {
                                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a2).f7967c));
                                firebaseAuth.getClass();
                                firebaseAuth.f10926e.zza(a2, new X4.Q(firebaseAuth, a2)).addOnCompleteListener(new J5.M(c0704p, 21));
                                break;
                            } else {
                                c0704p.a(AbstractC1198l.p());
                                break;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            C0702n c0702n2 = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p2 = new C0704p(arrayList2, c3, 26);
                            this.f11821b.getClass();
                            AbstractC0315o a4 = C0699k.a(c0702n2);
                            if (a4 != null) {
                                a4.j().addOnCompleteListener(new C0129g(1, c0704p2, a4));
                                break;
                            } else {
                                c0704p2.a(AbstractC1198l.p());
                                break;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            C0702n c0702n3 = (C0702n) arrayList4.get(0);
                            D d4 = (D) arrayList4.get(1);
                            final C0704p c0704p3 = new C0704p(arrayList3, c3, 27);
                            this.f11821b.getClass();
                            AbstractC0315o a6 = C0699k.a(c0702n3);
                            if (a6 != null) {
                                if (d4 != null) {
                                    final int i102 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new R2.C(10, a6, t2.c.l(d4), false)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i102) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i112 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new E0.x(a6, 21)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i112) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p3.a(AbstractC1198l.p());
                                break;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            String str2 = (String) arrayList6.get(1);
                            C0704p c0704p4 = new C0704p(arrayList5, c3, 28);
                            this.f11821b.getClass();
                            AbstractC0315o a9 = C0699k.a(c0702n4);
                            if (a9 != null) {
                                com.google.android.gms.common.internal.D.d(str2);
                                FirebaseAuth firebaseAuth2 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a9).f7967c));
                                firebaseAuth2.getClass();
                                com.google.android.gms.common.internal.D.d(str2);
                                firebaseAuth2.f10926e.zzb(firebaseAuth2.f10922a, a9, str2, new C0307g(firebaseAuth2, 0)).addOnCompleteListener(new J5.M(c0704p4, 20));
                                break;
                            } else {
                                c0704p4.a(AbstractC1198l.p());
                                break;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            C0702n c0702n5 = (C0702n) arrayList8.get(0);
                            String str3 = (String) arrayList8.get(1);
                            C0704p c0704p5 = new C0704p(arrayList7, c3, 15);
                            this.f11821b.getClass();
                            AbstractC0315o a10 = C0699k.a(c0702n5);
                            if (a10 != null) {
                                com.google.android.gms.common.internal.D.d(str3);
                                FirebaseAuth firebaseAuth3 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a10).f7967c));
                                firebaseAuth3.getClass();
                                com.google.android.gms.common.internal.D.d(str3);
                                firebaseAuth3.f10926e.zzc(firebaseAuth3.f10922a, a10, str3, new C0307g(firebaseAuth3, 0)).addOnCompleteListener(new C0695g(a10, c0704p5));
                                break;
                            } else {
                                c0704p5.a(AbstractC1198l.p());
                                break;
                            }
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            C0702n c0702n6 = (C0702n) arrayList10.get(0);
                            String str4 = (String) arrayList10.get(1);
                            C0704p c0704p6 = new C0704p(arrayList9, c3, 16);
                            this.f11821b.getClass();
                            AbstractC0315o a11 = C0699k.a(c0702n6);
                            if (a11 != null) {
                                com.google.android.gms.common.internal.D.d(str4);
                                FirebaseAuth firebaseAuth4 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a11).f7967c));
                                firebaseAuth4.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                firebaseAuth4.f10926e.zzd(firebaseAuth4.f10922a, a11, str4, new C0307g(firebaseAuth4, 0)).addOnCompleteListener(new C0694f(a11, c0704p6));
                                break;
                            } else {
                                c0704p6.a(AbstractC1198l.p());
                                break;
                            }
                        case 6:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            C0702n c0702n7 = (C0702n) arrayList12.get(0);
                            Map map = (Map) arrayList12.get(1);
                            C0704p c0704p7 = new C0704p(arrayList11, c3, 17);
                            this.f11821b.getClass();
                            AbstractC0315o a12 = C0699k.a(c0702n7);
                            if (a12 != null) {
                                X4.u uVar = (X4.u) t2.c.n(map);
                                if (uVar != null) {
                                    FirebaseAuth firebaseAuth5 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a12).f7967c));
                                    firebaseAuth5.getClass();
                                    firebaseAuth5.f10926e.zza(firebaseAuth5.f10922a, a12, (X4.u) uVar.clone(), (Y4.H) new C0307g(firebaseAuth5, 0)).addOnCompleteListener(new C0693e(a12, c0704p7));
                                    break;
                                } else {
                                    c0704p7.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p7.a(AbstractC1198l.p());
                                break;
                            }
                        case 7:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            boolean z9 = false;
                            C0702n c0702n8 = (C0702n) arrayList14.get(0);
                            Q q4 = (Q) arrayList14.get(1);
                            C0704p c0704p8 = new C0704p(arrayList13, c3, 18);
                            this.f11821b.getClass();
                            AbstractC0315o a13 = C0699k.a(c0702n8);
                            if (a13 != null) {
                                if (q4.f11744c.booleanValue()) {
                                    str = q4.f11742a;
                                    if (str == null) {
                                        str = null;
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                } else {
                                    z8 = false;
                                    str = null;
                                }
                                if (q4.f11745d.booleanValue()) {
                                    String str5 = q4.f11743b;
                                    if (str5 == null || (uri = Uri.parse(str5)) == null) {
                                        uri = null;
                                        z9 = true;
                                    }
                                } else {
                                    uri = null;
                                }
                                X4.F f9 = new X4.F(str, uri != null ? uri.toString() : null, z8, z9);
                                FirebaseAuth firebaseAuth6 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a13).f7967c));
                                firebaseAuth6.getClass();
                                firebaseAuth6.f10926e.zza(firebaseAuth6.f10922a, a13, f9, (Y4.H) new C0307g(firebaseAuth6, 0)).addOnCompleteListener(new C0696h(a13, c0704p8));
                                break;
                            } else {
                                c0704p8.a(AbstractC1198l.p());
                                break;
                            }
                        case 8:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            C0702n c0702n9 = (C0702n) arrayList16.get(0);
                            String str6 = (String) arrayList16.get(1);
                            D d7 = (D) arrayList16.get(2);
                            final C0704p c0704p9 = new C0704p(arrayList15, c3, 19);
                            this.f11821b.getClass();
                            AbstractC0315o a14 = C0699k.a(c0702n9);
                            if (a14 != null) {
                                if (d7 != null) {
                                    final int i122 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, t2.c.l(d7))).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i122) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i132 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, (C0302b) null)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i132) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p9.a(AbstractC1198l.p());
                                break;
                            }
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            C0702n c0702n10 = (C0702n) arrayList18.get(0);
                            Boolean bool = (Boolean) arrayList18.get(1);
                            C0704p c0704p10 = new C0704p(arrayList17, c3, 21);
                            this.f11821b.getClass();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new B2.j(c0702n10, c0704p10, bool, 8));
                            break;
                        case 10:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            C0702n c0702n11 = (C0702n) arrayList20.get(0);
                            Map map2 = (Map) arrayList20.get(1);
                            C0704p c0704p11 = new C0704p(arrayList19, c3, 22);
                            this.f11821b.getClass();
                            AbstractC0315o a15 = C0699k.a(c0702n11);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (a15 != null) {
                                if (n2 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a15).f7967c)).h(a15, n2).addOnCompleteListener(new J5.M(c0704p11, 19));
                                    break;
                                } else {
                                    c0704p11.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p11.a(AbstractC1198l.p());
                                break;
                            }
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = (ArrayList) obj2;
                            C0702n c0702n12 = (C0702n) arrayList22.get(0);
                            L l = (L) arrayList22.get(1);
                            C0704p c0704p12 = new C0704p(arrayList21, c3, 23);
                            C0699k c0699k2 = this.f11821b;
                            c0699k2.getClass();
                            AbstractC0315o a16 = C0699k.a(c0702n12);
                            R2.C y8 = E2.e.y(l.f11718a, FirebaseAuth.getInstance());
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0699k2.f11800a;
                            a16.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            FirebaseAuth firebaseAuth7 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a16).f7967c));
                            firebaseAuth7.getClass();
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (firebaseAuth7.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, firebaseAuth7, a16)) {
                                Y4.z.c(abstractActivityC0918A.getApplicationContext(), firebaseAuth7, a16);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_LINK");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 17));
                            break;
                        case 12:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map4 = (Map) arrayList24.get(1);
                            C0704p c0704p13 = new C0704p(arrayList23, c3, 24);
                            this.f11821b.getClass();
                            AbstractC0315o a17 = C0699k.a(c0702n13);
                            AbstractC0304d n5 = t2.c.n(map4);
                            if (a17 != null) {
                                if (n5 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a17).f7967c)).p(a17, n5).addOnCompleteListener(new J5.M(c0704p13, 18));
                                    break;
                                } else {
                                    c0704p13.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p13.a(AbstractC1198l.p());
                                break;
                            }
                        default:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            L l8 = (L) arrayList26.get(1);
                            C0704p c0704p14 = new C0704p(arrayList25, c3, 25);
                            C0699k c0699k3 = this.f11821b;
                            c0699k3.getClass();
                            AbstractC0315o a18 = C0699k.a(c0702n14);
                            R2.C y9 = E2.e.y(l8.f11718a, FirebaseAuth.getInstance());
                            List list2 = l8.f11719b;
                            Bundle bundle2 = (Bundle) y9.f5717b;
                            if (list2 != null) {
                                bundle2.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list2));
                            }
                            Map map5 = l8.f11720c;
                            if (map5 != null) {
                                y9.f(map5);
                            }
                            AbstractActivityC0918A abstractActivityC0918A2 = c0699k3.f11800a;
                            a18.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A2);
                            FirebaseAuth firebaseAuth8 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a18).f7967c));
                            firebaseAuth8.getClass();
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            if (firebaseAuth8.f10939t.f7911b.o(abstractActivityC0918A2, taskCompletionSource2, firebaseAuth8, a18)) {
                                Y4.z.c(abstractActivityC0918A2.getApplicationContext(), firebaseAuth8, a18);
                                Intent intent2 = new Intent("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE");
                                intent2.setClass(abstractActivityC0918A2, GenericIdpActivity.class);
                                intent2.setPackage(abstractActivityC0918A2.getPackageName());
                                intent2.putExtras(bundle2);
                                abstractActivityC0918A2.startActivity(intent2);
                                task2 = taskCompletionSource2.getTask();
                            } else {
                                task2 = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task2.addOnCompleteListener(new J5.M(c0704p14, 22));
                            break;
                    }
                }
            });
        } else {
            b15.F(null);
        }
        J5.B b16 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.sendEmailVerification", (Object) rVar, obj, 16);
        if (c0699k != null) {
            final int i16 = 2;
            b16.F(new Z6.b(c0699k) { // from class: e7.s

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C0699k f11821b;

                {
                    this.f11821b = c0699k;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v53, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v10, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v14, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v18, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v22, types: [X4.g, Y4.H] */
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    boolean z8;
                    String str;
                    Uri uri;
                    Task task;
                    Task task2;
                    switch (i16) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p = new C0704p(arrayList, c3, 20);
                            this.f11821b.getClass();
                            AbstractC0315o a2 = C0699k.a(c0702n);
                            if (a2 != null) {
                                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a2).f7967c));
                                firebaseAuth.getClass();
                                firebaseAuth.f10926e.zza(a2, new X4.Q(firebaseAuth, a2)).addOnCompleteListener(new J5.M(c0704p, 21));
                                break;
                            } else {
                                c0704p.a(AbstractC1198l.p());
                                break;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            C0702n c0702n2 = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p2 = new C0704p(arrayList2, c3, 26);
                            this.f11821b.getClass();
                            AbstractC0315o a4 = C0699k.a(c0702n2);
                            if (a4 != null) {
                                a4.j().addOnCompleteListener(new C0129g(1, c0704p2, a4));
                                break;
                            } else {
                                c0704p2.a(AbstractC1198l.p());
                                break;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            C0702n c0702n3 = (C0702n) arrayList4.get(0);
                            D d4 = (D) arrayList4.get(1);
                            final C0704p c0704p3 = new C0704p(arrayList3, c3, 27);
                            this.f11821b.getClass();
                            AbstractC0315o a6 = C0699k.a(c0702n3);
                            if (a6 != null) {
                                if (d4 != null) {
                                    final int i102 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new R2.C(10, a6, t2.c.l(d4), false)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i102) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i112 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new E0.x(a6, 21)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i112) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p3.a(AbstractC1198l.p());
                                break;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            String str2 = (String) arrayList6.get(1);
                            C0704p c0704p4 = new C0704p(arrayList5, c3, 28);
                            this.f11821b.getClass();
                            AbstractC0315o a9 = C0699k.a(c0702n4);
                            if (a9 != null) {
                                com.google.android.gms.common.internal.D.d(str2);
                                FirebaseAuth firebaseAuth2 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a9).f7967c));
                                firebaseAuth2.getClass();
                                com.google.android.gms.common.internal.D.d(str2);
                                firebaseAuth2.f10926e.zzb(firebaseAuth2.f10922a, a9, str2, new C0307g(firebaseAuth2, 0)).addOnCompleteListener(new J5.M(c0704p4, 20));
                                break;
                            } else {
                                c0704p4.a(AbstractC1198l.p());
                                break;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            C0702n c0702n5 = (C0702n) arrayList8.get(0);
                            String str3 = (String) arrayList8.get(1);
                            C0704p c0704p5 = new C0704p(arrayList7, c3, 15);
                            this.f11821b.getClass();
                            AbstractC0315o a10 = C0699k.a(c0702n5);
                            if (a10 != null) {
                                com.google.android.gms.common.internal.D.d(str3);
                                FirebaseAuth firebaseAuth3 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a10).f7967c));
                                firebaseAuth3.getClass();
                                com.google.android.gms.common.internal.D.d(str3);
                                firebaseAuth3.f10926e.zzc(firebaseAuth3.f10922a, a10, str3, new C0307g(firebaseAuth3, 0)).addOnCompleteListener(new C0695g(a10, c0704p5));
                                break;
                            } else {
                                c0704p5.a(AbstractC1198l.p());
                                break;
                            }
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            C0702n c0702n6 = (C0702n) arrayList10.get(0);
                            String str4 = (String) arrayList10.get(1);
                            C0704p c0704p6 = new C0704p(arrayList9, c3, 16);
                            this.f11821b.getClass();
                            AbstractC0315o a11 = C0699k.a(c0702n6);
                            if (a11 != null) {
                                com.google.android.gms.common.internal.D.d(str4);
                                FirebaseAuth firebaseAuth4 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a11).f7967c));
                                firebaseAuth4.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                firebaseAuth4.f10926e.zzd(firebaseAuth4.f10922a, a11, str4, new C0307g(firebaseAuth4, 0)).addOnCompleteListener(new C0694f(a11, c0704p6));
                                break;
                            } else {
                                c0704p6.a(AbstractC1198l.p());
                                break;
                            }
                        case 6:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            C0702n c0702n7 = (C0702n) arrayList12.get(0);
                            Map map = (Map) arrayList12.get(1);
                            C0704p c0704p7 = new C0704p(arrayList11, c3, 17);
                            this.f11821b.getClass();
                            AbstractC0315o a12 = C0699k.a(c0702n7);
                            if (a12 != null) {
                                X4.u uVar = (X4.u) t2.c.n(map);
                                if (uVar != null) {
                                    FirebaseAuth firebaseAuth5 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a12).f7967c));
                                    firebaseAuth5.getClass();
                                    firebaseAuth5.f10926e.zza(firebaseAuth5.f10922a, a12, (X4.u) uVar.clone(), (Y4.H) new C0307g(firebaseAuth5, 0)).addOnCompleteListener(new C0693e(a12, c0704p7));
                                    break;
                                } else {
                                    c0704p7.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p7.a(AbstractC1198l.p());
                                break;
                            }
                        case 7:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            boolean z9 = false;
                            C0702n c0702n8 = (C0702n) arrayList14.get(0);
                            Q q4 = (Q) arrayList14.get(1);
                            C0704p c0704p8 = new C0704p(arrayList13, c3, 18);
                            this.f11821b.getClass();
                            AbstractC0315o a13 = C0699k.a(c0702n8);
                            if (a13 != null) {
                                if (q4.f11744c.booleanValue()) {
                                    str = q4.f11742a;
                                    if (str == null) {
                                        str = null;
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                } else {
                                    z8 = false;
                                    str = null;
                                }
                                if (q4.f11745d.booleanValue()) {
                                    String str5 = q4.f11743b;
                                    if (str5 == null || (uri = Uri.parse(str5)) == null) {
                                        uri = null;
                                        z9 = true;
                                    }
                                } else {
                                    uri = null;
                                }
                                X4.F f9 = new X4.F(str, uri != null ? uri.toString() : null, z8, z9);
                                FirebaseAuth firebaseAuth6 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a13).f7967c));
                                firebaseAuth6.getClass();
                                firebaseAuth6.f10926e.zza(firebaseAuth6.f10922a, a13, f9, (Y4.H) new C0307g(firebaseAuth6, 0)).addOnCompleteListener(new C0696h(a13, c0704p8));
                                break;
                            } else {
                                c0704p8.a(AbstractC1198l.p());
                                break;
                            }
                        case 8:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            C0702n c0702n9 = (C0702n) arrayList16.get(0);
                            String str6 = (String) arrayList16.get(1);
                            D d7 = (D) arrayList16.get(2);
                            final C0704p c0704p9 = new C0704p(arrayList15, c3, 19);
                            this.f11821b.getClass();
                            AbstractC0315o a14 = C0699k.a(c0702n9);
                            if (a14 != null) {
                                if (d7 != null) {
                                    final int i122 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, t2.c.l(d7))).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i122) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i132 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, (C0302b) null)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i132) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p9.a(AbstractC1198l.p());
                                break;
                            }
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            C0702n c0702n10 = (C0702n) arrayList18.get(0);
                            Boolean bool = (Boolean) arrayList18.get(1);
                            C0704p c0704p10 = new C0704p(arrayList17, c3, 21);
                            this.f11821b.getClass();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new B2.j(c0702n10, c0704p10, bool, 8));
                            break;
                        case 10:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            C0702n c0702n11 = (C0702n) arrayList20.get(0);
                            Map map2 = (Map) arrayList20.get(1);
                            C0704p c0704p11 = new C0704p(arrayList19, c3, 22);
                            this.f11821b.getClass();
                            AbstractC0315o a15 = C0699k.a(c0702n11);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (a15 != null) {
                                if (n2 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a15).f7967c)).h(a15, n2).addOnCompleteListener(new J5.M(c0704p11, 19));
                                    break;
                                } else {
                                    c0704p11.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p11.a(AbstractC1198l.p());
                                break;
                            }
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = (ArrayList) obj2;
                            C0702n c0702n12 = (C0702n) arrayList22.get(0);
                            L l = (L) arrayList22.get(1);
                            C0704p c0704p12 = new C0704p(arrayList21, c3, 23);
                            C0699k c0699k2 = this.f11821b;
                            c0699k2.getClass();
                            AbstractC0315o a16 = C0699k.a(c0702n12);
                            R2.C y8 = E2.e.y(l.f11718a, FirebaseAuth.getInstance());
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0699k2.f11800a;
                            a16.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            FirebaseAuth firebaseAuth7 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a16).f7967c));
                            firebaseAuth7.getClass();
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (firebaseAuth7.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, firebaseAuth7, a16)) {
                                Y4.z.c(abstractActivityC0918A.getApplicationContext(), firebaseAuth7, a16);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_LINK");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 17));
                            break;
                        case 12:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map4 = (Map) arrayList24.get(1);
                            C0704p c0704p13 = new C0704p(arrayList23, c3, 24);
                            this.f11821b.getClass();
                            AbstractC0315o a17 = C0699k.a(c0702n13);
                            AbstractC0304d n5 = t2.c.n(map4);
                            if (a17 != null) {
                                if (n5 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a17).f7967c)).p(a17, n5).addOnCompleteListener(new J5.M(c0704p13, 18));
                                    break;
                                } else {
                                    c0704p13.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p13.a(AbstractC1198l.p());
                                break;
                            }
                        default:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            L l8 = (L) arrayList26.get(1);
                            C0704p c0704p14 = new C0704p(arrayList25, c3, 25);
                            C0699k c0699k3 = this.f11821b;
                            c0699k3.getClass();
                            AbstractC0315o a18 = C0699k.a(c0702n14);
                            R2.C y9 = E2.e.y(l8.f11718a, FirebaseAuth.getInstance());
                            List list2 = l8.f11719b;
                            Bundle bundle2 = (Bundle) y9.f5717b;
                            if (list2 != null) {
                                bundle2.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list2));
                            }
                            Map map5 = l8.f11720c;
                            if (map5 != null) {
                                y9.f(map5);
                            }
                            AbstractActivityC0918A abstractActivityC0918A2 = c0699k3.f11800a;
                            a18.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A2);
                            FirebaseAuth firebaseAuth8 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a18).f7967c));
                            firebaseAuth8.getClass();
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            if (firebaseAuth8.f10939t.f7911b.o(abstractActivityC0918A2, taskCompletionSource2, firebaseAuth8, a18)) {
                                Y4.z.c(abstractActivityC0918A2.getApplicationContext(), firebaseAuth8, a18);
                                Intent intent2 = new Intent("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE");
                                intent2.setClass(abstractActivityC0918A2, GenericIdpActivity.class);
                                intent2.setPackage(abstractActivityC0918A2.getPackageName());
                                intent2.putExtras(bundle2);
                                abstractActivityC0918A2.startActivity(intent2);
                                task2 = taskCompletionSource2.getTask();
                            } else {
                                task2 = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task2.addOnCompleteListener(new J5.M(c0704p14, 22));
                            break;
                    }
                }
            });
        } else {
            b16.F(null);
        }
        J5.B b17 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.unlink", (Object) rVar, obj, 16);
        if (c0699k != null) {
            final int i17 = 3;
            b17.F(new Z6.b(c0699k) { // from class: e7.s

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C0699k f11821b;

                {
                    this.f11821b = c0699k;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v53, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v10, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v14, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v18, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v22, types: [X4.g, Y4.H] */
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    boolean z8;
                    String str;
                    Uri uri;
                    Task task;
                    Task task2;
                    switch (i17) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p = new C0704p(arrayList, c3, 20);
                            this.f11821b.getClass();
                            AbstractC0315o a2 = C0699k.a(c0702n);
                            if (a2 != null) {
                                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a2).f7967c));
                                firebaseAuth.getClass();
                                firebaseAuth.f10926e.zza(a2, new X4.Q(firebaseAuth, a2)).addOnCompleteListener(new J5.M(c0704p, 21));
                                break;
                            } else {
                                c0704p.a(AbstractC1198l.p());
                                break;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            C0702n c0702n2 = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p2 = new C0704p(arrayList2, c3, 26);
                            this.f11821b.getClass();
                            AbstractC0315o a4 = C0699k.a(c0702n2);
                            if (a4 != null) {
                                a4.j().addOnCompleteListener(new C0129g(1, c0704p2, a4));
                                break;
                            } else {
                                c0704p2.a(AbstractC1198l.p());
                                break;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            C0702n c0702n3 = (C0702n) arrayList4.get(0);
                            D d4 = (D) arrayList4.get(1);
                            final C0704p c0704p3 = new C0704p(arrayList3, c3, 27);
                            this.f11821b.getClass();
                            AbstractC0315o a6 = C0699k.a(c0702n3);
                            if (a6 != null) {
                                if (d4 != null) {
                                    final int i102 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new R2.C(10, a6, t2.c.l(d4), false)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i102) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i112 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new E0.x(a6, 21)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i112) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p3.a(AbstractC1198l.p());
                                break;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            String str2 = (String) arrayList6.get(1);
                            C0704p c0704p4 = new C0704p(arrayList5, c3, 28);
                            this.f11821b.getClass();
                            AbstractC0315o a9 = C0699k.a(c0702n4);
                            if (a9 != null) {
                                com.google.android.gms.common.internal.D.d(str2);
                                FirebaseAuth firebaseAuth2 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a9).f7967c));
                                firebaseAuth2.getClass();
                                com.google.android.gms.common.internal.D.d(str2);
                                firebaseAuth2.f10926e.zzb(firebaseAuth2.f10922a, a9, str2, new C0307g(firebaseAuth2, 0)).addOnCompleteListener(new J5.M(c0704p4, 20));
                                break;
                            } else {
                                c0704p4.a(AbstractC1198l.p());
                                break;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            C0702n c0702n5 = (C0702n) arrayList8.get(0);
                            String str3 = (String) arrayList8.get(1);
                            C0704p c0704p5 = new C0704p(arrayList7, c3, 15);
                            this.f11821b.getClass();
                            AbstractC0315o a10 = C0699k.a(c0702n5);
                            if (a10 != null) {
                                com.google.android.gms.common.internal.D.d(str3);
                                FirebaseAuth firebaseAuth3 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a10).f7967c));
                                firebaseAuth3.getClass();
                                com.google.android.gms.common.internal.D.d(str3);
                                firebaseAuth3.f10926e.zzc(firebaseAuth3.f10922a, a10, str3, new C0307g(firebaseAuth3, 0)).addOnCompleteListener(new C0695g(a10, c0704p5));
                                break;
                            } else {
                                c0704p5.a(AbstractC1198l.p());
                                break;
                            }
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            C0702n c0702n6 = (C0702n) arrayList10.get(0);
                            String str4 = (String) arrayList10.get(1);
                            C0704p c0704p6 = new C0704p(arrayList9, c3, 16);
                            this.f11821b.getClass();
                            AbstractC0315o a11 = C0699k.a(c0702n6);
                            if (a11 != null) {
                                com.google.android.gms.common.internal.D.d(str4);
                                FirebaseAuth firebaseAuth4 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a11).f7967c));
                                firebaseAuth4.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                firebaseAuth4.f10926e.zzd(firebaseAuth4.f10922a, a11, str4, new C0307g(firebaseAuth4, 0)).addOnCompleteListener(new C0694f(a11, c0704p6));
                                break;
                            } else {
                                c0704p6.a(AbstractC1198l.p());
                                break;
                            }
                        case 6:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            C0702n c0702n7 = (C0702n) arrayList12.get(0);
                            Map map = (Map) arrayList12.get(1);
                            C0704p c0704p7 = new C0704p(arrayList11, c3, 17);
                            this.f11821b.getClass();
                            AbstractC0315o a12 = C0699k.a(c0702n7);
                            if (a12 != null) {
                                X4.u uVar = (X4.u) t2.c.n(map);
                                if (uVar != null) {
                                    FirebaseAuth firebaseAuth5 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a12).f7967c));
                                    firebaseAuth5.getClass();
                                    firebaseAuth5.f10926e.zza(firebaseAuth5.f10922a, a12, (X4.u) uVar.clone(), (Y4.H) new C0307g(firebaseAuth5, 0)).addOnCompleteListener(new C0693e(a12, c0704p7));
                                    break;
                                } else {
                                    c0704p7.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p7.a(AbstractC1198l.p());
                                break;
                            }
                        case 7:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            boolean z9 = false;
                            C0702n c0702n8 = (C0702n) arrayList14.get(0);
                            Q q4 = (Q) arrayList14.get(1);
                            C0704p c0704p8 = new C0704p(arrayList13, c3, 18);
                            this.f11821b.getClass();
                            AbstractC0315o a13 = C0699k.a(c0702n8);
                            if (a13 != null) {
                                if (q4.f11744c.booleanValue()) {
                                    str = q4.f11742a;
                                    if (str == null) {
                                        str = null;
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                } else {
                                    z8 = false;
                                    str = null;
                                }
                                if (q4.f11745d.booleanValue()) {
                                    String str5 = q4.f11743b;
                                    if (str5 == null || (uri = Uri.parse(str5)) == null) {
                                        uri = null;
                                        z9 = true;
                                    }
                                } else {
                                    uri = null;
                                }
                                X4.F f9 = new X4.F(str, uri != null ? uri.toString() : null, z8, z9);
                                FirebaseAuth firebaseAuth6 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a13).f7967c));
                                firebaseAuth6.getClass();
                                firebaseAuth6.f10926e.zza(firebaseAuth6.f10922a, a13, f9, (Y4.H) new C0307g(firebaseAuth6, 0)).addOnCompleteListener(new C0696h(a13, c0704p8));
                                break;
                            } else {
                                c0704p8.a(AbstractC1198l.p());
                                break;
                            }
                        case 8:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            C0702n c0702n9 = (C0702n) arrayList16.get(0);
                            String str6 = (String) arrayList16.get(1);
                            D d7 = (D) arrayList16.get(2);
                            final C0704p c0704p9 = new C0704p(arrayList15, c3, 19);
                            this.f11821b.getClass();
                            AbstractC0315o a14 = C0699k.a(c0702n9);
                            if (a14 != null) {
                                if (d7 != null) {
                                    final int i122 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, t2.c.l(d7))).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i122) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i132 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, (C0302b) null)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i132) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p9.a(AbstractC1198l.p());
                                break;
                            }
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            C0702n c0702n10 = (C0702n) arrayList18.get(0);
                            Boolean bool = (Boolean) arrayList18.get(1);
                            C0704p c0704p10 = new C0704p(arrayList17, c3, 21);
                            this.f11821b.getClass();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new B2.j(c0702n10, c0704p10, bool, 8));
                            break;
                        case 10:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            C0702n c0702n11 = (C0702n) arrayList20.get(0);
                            Map map2 = (Map) arrayList20.get(1);
                            C0704p c0704p11 = new C0704p(arrayList19, c3, 22);
                            this.f11821b.getClass();
                            AbstractC0315o a15 = C0699k.a(c0702n11);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (a15 != null) {
                                if (n2 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a15).f7967c)).h(a15, n2).addOnCompleteListener(new J5.M(c0704p11, 19));
                                    break;
                                } else {
                                    c0704p11.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p11.a(AbstractC1198l.p());
                                break;
                            }
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = (ArrayList) obj2;
                            C0702n c0702n12 = (C0702n) arrayList22.get(0);
                            L l = (L) arrayList22.get(1);
                            C0704p c0704p12 = new C0704p(arrayList21, c3, 23);
                            C0699k c0699k2 = this.f11821b;
                            c0699k2.getClass();
                            AbstractC0315o a16 = C0699k.a(c0702n12);
                            R2.C y8 = E2.e.y(l.f11718a, FirebaseAuth.getInstance());
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0699k2.f11800a;
                            a16.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            FirebaseAuth firebaseAuth7 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a16).f7967c));
                            firebaseAuth7.getClass();
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (firebaseAuth7.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, firebaseAuth7, a16)) {
                                Y4.z.c(abstractActivityC0918A.getApplicationContext(), firebaseAuth7, a16);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_LINK");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 17));
                            break;
                        case 12:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map4 = (Map) arrayList24.get(1);
                            C0704p c0704p13 = new C0704p(arrayList23, c3, 24);
                            this.f11821b.getClass();
                            AbstractC0315o a17 = C0699k.a(c0702n13);
                            AbstractC0304d n5 = t2.c.n(map4);
                            if (a17 != null) {
                                if (n5 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a17).f7967c)).p(a17, n5).addOnCompleteListener(new J5.M(c0704p13, 18));
                                    break;
                                } else {
                                    c0704p13.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p13.a(AbstractC1198l.p());
                                break;
                            }
                        default:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            L l8 = (L) arrayList26.get(1);
                            C0704p c0704p14 = new C0704p(arrayList25, c3, 25);
                            C0699k c0699k3 = this.f11821b;
                            c0699k3.getClass();
                            AbstractC0315o a18 = C0699k.a(c0702n14);
                            R2.C y9 = E2.e.y(l8.f11718a, FirebaseAuth.getInstance());
                            List list2 = l8.f11719b;
                            Bundle bundle2 = (Bundle) y9.f5717b;
                            if (list2 != null) {
                                bundle2.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list2));
                            }
                            Map map5 = l8.f11720c;
                            if (map5 != null) {
                                y9.f(map5);
                            }
                            AbstractActivityC0918A abstractActivityC0918A2 = c0699k3.f11800a;
                            a18.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A2);
                            FirebaseAuth firebaseAuth8 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a18).f7967c));
                            firebaseAuth8.getClass();
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            if (firebaseAuth8.f10939t.f7911b.o(abstractActivityC0918A2, taskCompletionSource2, firebaseAuth8, a18)) {
                                Y4.z.c(abstractActivityC0918A2.getApplicationContext(), firebaseAuth8, a18);
                                Intent intent2 = new Intent("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE");
                                intent2.setClass(abstractActivityC0918A2, GenericIdpActivity.class);
                                intent2.setPackage(abstractActivityC0918A2.getPackageName());
                                intent2.putExtras(bundle2);
                                abstractActivityC0918A2.startActivity(intent2);
                                task2 = taskCompletionSource2.getTask();
                            } else {
                                task2 = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task2.addOnCompleteListener(new J5.M(c0704p14, 22));
                            break;
                    }
                }
            });
        } else {
            b17.F(null);
        }
        J5.B b18 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.updateEmail", (Object) rVar, obj, 16);
        if (c0699k != null) {
            final int i18 = 4;
            b18.F(new Z6.b(c0699k) { // from class: e7.s

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C0699k f11821b;

                {
                    this.f11821b = c0699k;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v53, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v10, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v14, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v18, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v22, types: [X4.g, Y4.H] */
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    boolean z8;
                    String str;
                    Uri uri;
                    Task task;
                    Task task2;
                    switch (i18) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p = new C0704p(arrayList, c3, 20);
                            this.f11821b.getClass();
                            AbstractC0315o a2 = C0699k.a(c0702n);
                            if (a2 != null) {
                                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a2).f7967c));
                                firebaseAuth.getClass();
                                firebaseAuth.f10926e.zza(a2, new X4.Q(firebaseAuth, a2)).addOnCompleteListener(new J5.M(c0704p, 21));
                                break;
                            } else {
                                c0704p.a(AbstractC1198l.p());
                                break;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            C0702n c0702n2 = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p2 = new C0704p(arrayList2, c3, 26);
                            this.f11821b.getClass();
                            AbstractC0315o a4 = C0699k.a(c0702n2);
                            if (a4 != null) {
                                a4.j().addOnCompleteListener(new C0129g(1, c0704p2, a4));
                                break;
                            } else {
                                c0704p2.a(AbstractC1198l.p());
                                break;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            C0702n c0702n3 = (C0702n) arrayList4.get(0);
                            D d4 = (D) arrayList4.get(1);
                            final C0704p c0704p3 = new C0704p(arrayList3, c3, 27);
                            this.f11821b.getClass();
                            AbstractC0315o a6 = C0699k.a(c0702n3);
                            if (a6 != null) {
                                if (d4 != null) {
                                    final int i102 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new R2.C(10, a6, t2.c.l(d4), false)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i102) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i112 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new E0.x(a6, 21)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i112) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p3.a(AbstractC1198l.p());
                                break;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            String str2 = (String) arrayList6.get(1);
                            C0704p c0704p4 = new C0704p(arrayList5, c3, 28);
                            this.f11821b.getClass();
                            AbstractC0315o a9 = C0699k.a(c0702n4);
                            if (a9 != null) {
                                com.google.android.gms.common.internal.D.d(str2);
                                FirebaseAuth firebaseAuth2 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a9).f7967c));
                                firebaseAuth2.getClass();
                                com.google.android.gms.common.internal.D.d(str2);
                                firebaseAuth2.f10926e.zzb(firebaseAuth2.f10922a, a9, str2, new C0307g(firebaseAuth2, 0)).addOnCompleteListener(new J5.M(c0704p4, 20));
                                break;
                            } else {
                                c0704p4.a(AbstractC1198l.p());
                                break;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            C0702n c0702n5 = (C0702n) arrayList8.get(0);
                            String str3 = (String) arrayList8.get(1);
                            C0704p c0704p5 = new C0704p(arrayList7, c3, 15);
                            this.f11821b.getClass();
                            AbstractC0315o a10 = C0699k.a(c0702n5);
                            if (a10 != null) {
                                com.google.android.gms.common.internal.D.d(str3);
                                FirebaseAuth firebaseAuth3 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a10).f7967c));
                                firebaseAuth3.getClass();
                                com.google.android.gms.common.internal.D.d(str3);
                                firebaseAuth3.f10926e.zzc(firebaseAuth3.f10922a, a10, str3, new C0307g(firebaseAuth3, 0)).addOnCompleteListener(new C0695g(a10, c0704p5));
                                break;
                            } else {
                                c0704p5.a(AbstractC1198l.p());
                                break;
                            }
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            C0702n c0702n6 = (C0702n) arrayList10.get(0);
                            String str4 = (String) arrayList10.get(1);
                            C0704p c0704p6 = new C0704p(arrayList9, c3, 16);
                            this.f11821b.getClass();
                            AbstractC0315o a11 = C0699k.a(c0702n6);
                            if (a11 != null) {
                                com.google.android.gms.common.internal.D.d(str4);
                                FirebaseAuth firebaseAuth4 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a11).f7967c));
                                firebaseAuth4.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                firebaseAuth4.f10926e.zzd(firebaseAuth4.f10922a, a11, str4, new C0307g(firebaseAuth4, 0)).addOnCompleteListener(new C0694f(a11, c0704p6));
                                break;
                            } else {
                                c0704p6.a(AbstractC1198l.p());
                                break;
                            }
                        case 6:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            C0702n c0702n7 = (C0702n) arrayList12.get(0);
                            Map map = (Map) arrayList12.get(1);
                            C0704p c0704p7 = new C0704p(arrayList11, c3, 17);
                            this.f11821b.getClass();
                            AbstractC0315o a12 = C0699k.a(c0702n7);
                            if (a12 != null) {
                                X4.u uVar = (X4.u) t2.c.n(map);
                                if (uVar != null) {
                                    FirebaseAuth firebaseAuth5 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a12).f7967c));
                                    firebaseAuth5.getClass();
                                    firebaseAuth5.f10926e.zza(firebaseAuth5.f10922a, a12, (X4.u) uVar.clone(), (Y4.H) new C0307g(firebaseAuth5, 0)).addOnCompleteListener(new C0693e(a12, c0704p7));
                                    break;
                                } else {
                                    c0704p7.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p7.a(AbstractC1198l.p());
                                break;
                            }
                        case 7:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            boolean z9 = false;
                            C0702n c0702n8 = (C0702n) arrayList14.get(0);
                            Q q4 = (Q) arrayList14.get(1);
                            C0704p c0704p8 = new C0704p(arrayList13, c3, 18);
                            this.f11821b.getClass();
                            AbstractC0315o a13 = C0699k.a(c0702n8);
                            if (a13 != null) {
                                if (q4.f11744c.booleanValue()) {
                                    str = q4.f11742a;
                                    if (str == null) {
                                        str = null;
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                } else {
                                    z8 = false;
                                    str = null;
                                }
                                if (q4.f11745d.booleanValue()) {
                                    String str5 = q4.f11743b;
                                    if (str5 == null || (uri = Uri.parse(str5)) == null) {
                                        uri = null;
                                        z9 = true;
                                    }
                                } else {
                                    uri = null;
                                }
                                X4.F f9 = new X4.F(str, uri != null ? uri.toString() : null, z8, z9);
                                FirebaseAuth firebaseAuth6 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a13).f7967c));
                                firebaseAuth6.getClass();
                                firebaseAuth6.f10926e.zza(firebaseAuth6.f10922a, a13, f9, (Y4.H) new C0307g(firebaseAuth6, 0)).addOnCompleteListener(new C0696h(a13, c0704p8));
                                break;
                            } else {
                                c0704p8.a(AbstractC1198l.p());
                                break;
                            }
                        case 8:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            C0702n c0702n9 = (C0702n) arrayList16.get(0);
                            String str6 = (String) arrayList16.get(1);
                            D d7 = (D) arrayList16.get(2);
                            final C0704p c0704p9 = new C0704p(arrayList15, c3, 19);
                            this.f11821b.getClass();
                            AbstractC0315o a14 = C0699k.a(c0702n9);
                            if (a14 != null) {
                                if (d7 != null) {
                                    final int i122 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, t2.c.l(d7))).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i122) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i132 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, (C0302b) null)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i132) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p9.a(AbstractC1198l.p());
                                break;
                            }
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            C0702n c0702n10 = (C0702n) arrayList18.get(0);
                            Boolean bool = (Boolean) arrayList18.get(1);
                            C0704p c0704p10 = new C0704p(arrayList17, c3, 21);
                            this.f11821b.getClass();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new B2.j(c0702n10, c0704p10, bool, 8));
                            break;
                        case 10:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            C0702n c0702n11 = (C0702n) arrayList20.get(0);
                            Map map2 = (Map) arrayList20.get(1);
                            C0704p c0704p11 = new C0704p(arrayList19, c3, 22);
                            this.f11821b.getClass();
                            AbstractC0315o a15 = C0699k.a(c0702n11);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (a15 != null) {
                                if (n2 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a15).f7967c)).h(a15, n2).addOnCompleteListener(new J5.M(c0704p11, 19));
                                    break;
                                } else {
                                    c0704p11.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p11.a(AbstractC1198l.p());
                                break;
                            }
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = (ArrayList) obj2;
                            C0702n c0702n12 = (C0702n) arrayList22.get(0);
                            L l = (L) arrayList22.get(1);
                            C0704p c0704p12 = new C0704p(arrayList21, c3, 23);
                            C0699k c0699k2 = this.f11821b;
                            c0699k2.getClass();
                            AbstractC0315o a16 = C0699k.a(c0702n12);
                            R2.C y8 = E2.e.y(l.f11718a, FirebaseAuth.getInstance());
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0699k2.f11800a;
                            a16.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            FirebaseAuth firebaseAuth7 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a16).f7967c));
                            firebaseAuth7.getClass();
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (firebaseAuth7.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, firebaseAuth7, a16)) {
                                Y4.z.c(abstractActivityC0918A.getApplicationContext(), firebaseAuth7, a16);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_LINK");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 17));
                            break;
                        case 12:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map4 = (Map) arrayList24.get(1);
                            C0704p c0704p13 = new C0704p(arrayList23, c3, 24);
                            this.f11821b.getClass();
                            AbstractC0315o a17 = C0699k.a(c0702n13);
                            AbstractC0304d n5 = t2.c.n(map4);
                            if (a17 != null) {
                                if (n5 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a17).f7967c)).p(a17, n5).addOnCompleteListener(new J5.M(c0704p13, 18));
                                    break;
                                } else {
                                    c0704p13.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p13.a(AbstractC1198l.p());
                                break;
                            }
                        default:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            L l8 = (L) arrayList26.get(1);
                            C0704p c0704p14 = new C0704p(arrayList25, c3, 25);
                            C0699k c0699k3 = this.f11821b;
                            c0699k3.getClass();
                            AbstractC0315o a18 = C0699k.a(c0702n14);
                            R2.C y9 = E2.e.y(l8.f11718a, FirebaseAuth.getInstance());
                            List list2 = l8.f11719b;
                            Bundle bundle2 = (Bundle) y9.f5717b;
                            if (list2 != null) {
                                bundle2.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list2));
                            }
                            Map map5 = l8.f11720c;
                            if (map5 != null) {
                                y9.f(map5);
                            }
                            AbstractActivityC0918A abstractActivityC0918A2 = c0699k3.f11800a;
                            a18.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A2);
                            FirebaseAuth firebaseAuth8 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a18).f7967c));
                            firebaseAuth8.getClass();
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            if (firebaseAuth8.f10939t.f7911b.o(abstractActivityC0918A2, taskCompletionSource2, firebaseAuth8, a18)) {
                                Y4.z.c(abstractActivityC0918A2.getApplicationContext(), firebaseAuth8, a18);
                                Intent intent2 = new Intent("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE");
                                intent2.setClass(abstractActivityC0918A2, GenericIdpActivity.class);
                                intent2.setPackage(abstractActivityC0918A2.getPackageName());
                                intent2.putExtras(bundle2);
                                abstractActivityC0918A2.startActivity(intent2);
                                task2 = taskCompletionSource2.getTask();
                            } else {
                                task2 = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task2.addOnCompleteListener(new J5.M(c0704p14, 22));
                            break;
                    }
                }
            });
        } else {
            b18.F(null);
        }
        J5.B b19 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.updatePassword", (Object) rVar, obj, 16);
        if (c0699k != null) {
            final int i19 = 5;
            b19.F(new Z6.b(c0699k) { // from class: e7.s

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C0699k f11821b;

                {
                    this.f11821b = c0699k;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v53, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v10, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v14, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v18, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v22, types: [X4.g, Y4.H] */
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    boolean z8;
                    String str;
                    Uri uri;
                    Task task;
                    Task task2;
                    switch (i19) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p = new C0704p(arrayList, c3, 20);
                            this.f11821b.getClass();
                            AbstractC0315o a2 = C0699k.a(c0702n);
                            if (a2 != null) {
                                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a2).f7967c));
                                firebaseAuth.getClass();
                                firebaseAuth.f10926e.zza(a2, new X4.Q(firebaseAuth, a2)).addOnCompleteListener(new J5.M(c0704p, 21));
                                break;
                            } else {
                                c0704p.a(AbstractC1198l.p());
                                break;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            C0702n c0702n2 = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p2 = new C0704p(arrayList2, c3, 26);
                            this.f11821b.getClass();
                            AbstractC0315o a4 = C0699k.a(c0702n2);
                            if (a4 != null) {
                                a4.j().addOnCompleteListener(new C0129g(1, c0704p2, a4));
                                break;
                            } else {
                                c0704p2.a(AbstractC1198l.p());
                                break;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            C0702n c0702n3 = (C0702n) arrayList4.get(0);
                            D d4 = (D) arrayList4.get(1);
                            final C0704p c0704p3 = new C0704p(arrayList3, c3, 27);
                            this.f11821b.getClass();
                            AbstractC0315o a6 = C0699k.a(c0702n3);
                            if (a6 != null) {
                                if (d4 != null) {
                                    final int i102 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new R2.C(10, a6, t2.c.l(d4), false)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i102) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i112 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new E0.x(a6, 21)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i112) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p3.a(AbstractC1198l.p());
                                break;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            String str2 = (String) arrayList6.get(1);
                            C0704p c0704p4 = new C0704p(arrayList5, c3, 28);
                            this.f11821b.getClass();
                            AbstractC0315o a9 = C0699k.a(c0702n4);
                            if (a9 != null) {
                                com.google.android.gms.common.internal.D.d(str2);
                                FirebaseAuth firebaseAuth2 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a9).f7967c));
                                firebaseAuth2.getClass();
                                com.google.android.gms.common.internal.D.d(str2);
                                firebaseAuth2.f10926e.zzb(firebaseAuth2.f10922a, a9, str2, new C0307g(firebaseAuth2, 0)).addOnCompleteListener(new J5.M(c0704p4, 20));
                                break;
                            } else {
                                c0704p4.a(AbstractC1198l.p());
                                break;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            C0702n c0702n5 = (C0702n) arrayList8.get(0);
                            String str3 = (String) arrayList8.get(1);
                            C0704p c0704p5 = new C0704p(arrayList7, c3, 15);
                            this.f11821b.getClass();
                            AbstractC0315o a10 = C0699k.a(c0702n5);
                            if (a10 != null) {
                                com.google.android.gms.common.internal.D.d(str3);
                                FirebaseAuth firebaseAuth3 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a10).f7967c));
                                firebaseAuth3.getClass();
                                com.google.android.gms.common.internal.D.d(str3);
                                firebaseAuth3.f10926e.zzc(firebaseAuth3.f10922a, a10, str3, new C0307g(firebaseAuth3, 0)).addOnCompleteListener(new C0695g(a10, c0704p5));
                                break;
                            } else {
                                c0704p5.a(AbstractC1198l.p());
                                break;
                            }
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            C0702n c0702n6 = (C0702n) arrayList10.get(0);
                            String str4 = (String) arrayList10.get(1);
                            C0704p c0704p6 = new C0704p(arrayList9, c3, 16);
                            this.f11821b.getClass();
                            AbstractC0315o a11 = C0699k.a(c0702n6);
                            if (a11 != null) {
                                com.google.android.gms.common.internal.D.d(str4);
                                FirebaseAuth firebaseAuth4 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a11).f7967c));
                                firebaseAuth4.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                firebaseAuth4.f10926e.zzd(firebaseAuth4.f10922a, a11, str4, new C0307g(firebaseAuth4, 0)).addOnCompleteListener(new C0694f(a11, c0704p6));
                                break;
                            } else {
                                c0704p6.a(AbstractC1198l.p());
                                break;
                            }
                        case 6:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            C0702n c0702n7 = (C0702n) arrayList12.get(0);
                            Map map = (Map) arrayList12.get(1);
                            C0704p c0704p7 = new C0704p(arrayList11, c3, 17);
                            this.f11821b.getClass();
                            AbstractC0315o a12 = C0699k.a(c0702n7);
                            if (a12 != null) {
                                X4.u uVar = (X4.u) t2.c.n(map);
                                if (uVar != null) {
                                    FirebaseAuth firebaseAuth5 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a12).f7967c));
                                    firebaseAuth5.getClass();
                                    firebaseAuth5.f10926e.zza(firebaseAuth5.f10922a, a12, (X4.u) uVar.clone(), (Y4.H) new C0307g(firebaseAuth5, 0)).addOnCompleteListener(new C0693e(a12, c0704p7));
                                    break;
                                } else {
                                    c0704p7.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p7.a(AbstractC1198l.p());
                                break;
                            }
                        case 7:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            boolean z9 = false;
                            C0702n c0702n8 = (C0702n) arrayList14.get(0);
                            Q q4 = (Q) arrayList14.get(1);
                            C0704p c0704p8 = new C0704p(arrayList13, c3, 18);
                            this.f11821b.getClass();
                            AbstractC0315o a13 = C0699k.a(c0702n8);
                            if (a13 != null) {
                                if (q4.f11744c.booleanValue()) {
                                    str = q4.f11742a;
                                    if (str == null) {
                                        str = null;
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                } else {
                                    z8 = false;
                                    str = null;
                                }
                                if (q4.f11745d.booleanValue()) {
                                    String str5 = q4.f11743b;
                                    if (str5 == null || (uri = Uri.parse(str5)) == null) {
                                        uri = null;
                                        z9 = true;
                                    }
                                } else {
                                    uri = null;
                                }
                                X4.F f9 = new X4.F(str, uri != null ? uri.toString() : null, z8, z9);
                                FirebaseAuth firebaseAuth6 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a13).f7967c));
                                firebaseAuth6.getClass();
                                firebaseAuth6.f10926e.zza(firebaseAuth6.f10922a, a13, f9, (Y4.H) new C0307g(firebaseAuth6, 0)).addOnCompleteListener(new C0696h(a13, c0704p8));
                                break;
                            } else {
                                c0704p8.a(AbstractC1198l.p());
                                break;
                            }
                        case 8:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            C0702n c0702n9 = (C0702n) arrayList16.get(0);
                            String str6 = (String) arrayList16.get(1);
                            D d7 = (D) arrayList16.get(2);
                            final C0704p c0704p9 = new C0704p(arrayList15, c3, 19);
                            this.f11821b.getClass();
                            AbstractC0315o a14 = C0699k.a(c0702n9);
                            if (a14 != null) {
                                if (d7 != null) {
                                    final int i122 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, t2.c.l(d7))).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i122) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i132 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, (C0302b) null)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i132) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p9.a(AbstractC1198l.p());
                                break;
                            }
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            C0702n c0702n10 = (C0702n) arrayList18.get(0);
                            Boolean bool = (Boolean) arrayList18.get(1);
                            C0704p c0704p10 = new C0704p(arrayList17, c3, 21);
                            this.f11821b.getClass();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new B2.j(c0702n10, c0704p10, bool, 8));
                            break;
                        case 10:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            C0702n c0702n11 = (C0702n) arrayList20.get(0);
                            Map map2 = (Map) arrayList20.get(1);
                            C0704p c0704p11 = new C0704p(arrayList19, c3, 22);
                            this.f11821b.getClass();
                            AbstractC0315o a15 = C0699k.a(c0702n11);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (a15 != null) {
                                if (n2 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a15).f7967c)).h(a15, n2).addOnCompleteListener(new J5.M(c0704p11, 19));
                                    break;
                                } else {
                                    c0704p11.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p11.a(AbstractC1198l.p());
                                break;
                            }
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = (ArrayList) obj2;
                            C0702n c0702n12 = (C0702n) arrayList22.get(0);
                            L l = (L) arrayList22.get(1);
                            C0704p c0704p12 = new C0704p(arrayList21, c3, 23);
                            C0699k c0699k2 = this.f11821b;
                            c0699k2.getClass();
                            AbstractC0315o a16 = C0699k.a(c0702n12);
                            R2.C y8 = E2.e.y(l.f11718a, FirebaseAuth.getInstance());
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0699k2.f11800a;
                            a16.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            FirebaseAuth firebaseAuth7 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a16).f7967c));
                            firebaseAuth7.getClass();
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (firebaseAuth7.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, firebaseAuth7, a16)) {
                                Y4.z.c(abstractActivityC0918A.getApplicationContext(), firebaseAuth7, a16);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_LINK");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 17));
                            break;
                        case 12:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map4 = (Map) arrayList24.get(1);
                            C0704p c0704p13 = new C0704p(arrayList23, c3, 24);
                            this.f11821b.getClass();
                            AbstractC0315o a17 = C0699k.a(c0702n13);
                            AbstractC0304d n5 = t2.c.n(map4);
                            if (a17 != null) {
                                if (n5 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a17).f7967c)).p(a17, n5).addOnCompleteListener(new J5.M(c0704p13, 18));
                                    break;
                                } else {
                                    c0704p13.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p13.a(AbstractC1198l.p());
                                break;
                            }
                        default:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            L l8 = (L) arrayList26.get(1);
                            C0704p c0704p14 = new C0704p(arrayList25, c3, 25);
                            C0699k c0699k3 = this.f11821b;
                            c0699k3.getClass();
                            AbstractC0315o a18 = C0699k.a(c0702n14);
                            R2.C y9 = E2.e.y(l8.f11718a, FirebaseAuth.getInstance());
                            List list2 = l8.f11719b;
                            Bundle bundle2 = (Bundle) y9.f5717b;
                            if (list2 != null) {
                                bundle2.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list2));
                            }
                            Map map5 = l8.f11720c;
                            if (map5 != null) {
                                y9.f(map5);
                            }
                            AbstractActivityC0918A abstractActivityC0918A2 = c0699k3.f11800a;
                            a18.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A2);
                            FirebaseAuth firebaseAuth8 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a18).f7967c));
                            firebaseAuth8.getClass();
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            if (firebaseAuth8.f10939t.f7911b.o(abstractActivityC0918A2, taskCompletionSource2, firebaseAuth8, a18)) {
                                Y4.z.c(abstractActivityC0918A2.getApplicationContext(), firebaseAuth8, a18);
                                Intent intent2 = new Intent("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE");
                                intent2.setClass(abstractActivityC0918A2, GenericIdpActivity.class);
                                intent2.setPackage(abstractActivityC0918A2.getPackageName());
                                intent2.putExtras(bundle2);
                                abstractActivityC0918A2.startActivity(intent2);
                                task2 = taskCompletionSource2.getTask();
                            } else {
                                task2 = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task2.addOnCompleteListener(new J5.M(c0704p14, 22));
                            break;
                    }
                }
            });
        } else {
            b19.F(null);
        }
        J5.B b20 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.updatePhoneNumber", (Object) rVar, obj, 16);
        if (c0699k != null) {
            final int i20 = 6;
            b20.F(new Z6.b(c0699k) { // from class: e7.s

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C0699k f11821b;

                {
                    this.f11821b = c0699k;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v53, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v10, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v14, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v18, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v22, types: [X4.g, Y4.H] */
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    boolean z8;
                    String str;
                    Uri uri;
                    Task task;
                    Task task2;
                    switch (i20) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p = new C0704p(arrayList, c3, 20);
                            this.f11821b.getClass();
                            AbstractC0315o a2 = C0699k.a(c0702n);
                            if (a2 != null) {
                                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a2).f7967c));
                                firebaseAuth.getClass();
                                firebaseAuth.f10926e.zza(a2, new X4.Q(firebaseAuth, a2)).addOnCompleteListener(new J5.M(c0704p, 21));
                                break;
                            } else {
                                c0704p.a(AbstractC1198l.p());
                                break;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            C0702n c0702n2 = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p2 = new C0704p(arrayList2, c3, 26);
                            this.f11821b.getClass();
                            AbstractC0315o a4 = C0699k.a(c0702n2);
                            if (a4 != null) {
                                a4.j().addOnCompleteListener(new C0129g(1, c0704p2, a4));
                                break;
                            } else {
                                c0704p2.a(AbstractC1198l.p());
                                break;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            C0702n c0702n3 = (C0702n) arrayList4.get(0);
                            D d4 = (D) arrayList4.get(1);
                            final C0704p c0704p3 = new C0704p(arrayList3, c3, 27);
                            this.f11821b.getClass();
                            AbstractC0315o a6 = C0699k.a(c0702n3);
                            if (a6 != null) {
                                if (d4 != null) {
                                    final int i102 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new R2.C(10, a6, t2.c.l(d4), false)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i102) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i112 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new E0.x(a6, 21)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i112) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p3.a(AbstractC1198l.p());
                                break;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            String str2 = (String) arrayList6.get(1);
                            C0704p c0704p4 = new C0704p(arrayList5, c3, 28);
                            this.f11821b.getClass();
                            AbstractC0315o a9 = C0699k.a(c0702n4);
                            if (a9 != null) {
                                com.google.android.gms.common.internal.D.d(str2);
                                FirebaseAuth firebaseAuth2 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a9).f7967c));
                                firebaseAuth2.getClass();
                                com.google.android.gms.common.internal.D.d(str2);
                                firebaseAuth2.f10926e.zzb(firebaseAuth2.f10922a, a9, str2, new C0307g(firebaseAuth2, 0)).addOnCompleteListener(new J5.M(c0704p4, 20));
                                break;
                            } else {
                                c0704p4.a(AbstractC1198l.p());
                                break;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            C0702n c0702n5 = (C0702n) arrayList8.get(0);
                            String str3 = (String) arrayList8.get(1);
                            C0704p c0704p5 = new C0704p(arrayList7, c3, 15);
                            this.f11821b.getClass();
                            AbstractC0315o a10 = C0699k.a(c0702n5);
                            if (a10 != null) {
                                com.google.android.gms.common.internal.D.d(str3);
                                FirebaseAuth firebaseAuth3 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a10).f7967c));
                                firebaseAuth3.getClass();
                                com.google.android.gms.common.internal.D.d(str3);
                                firebaseAuth3.f10926e.zzc(firebaseAuth3.f10922a, a10, str3, new C0307g(firebaseAuth3, 0)).addOnCompleteListener(new C0695g(a10, c0704p5));
                                break;
                            } else {
                                c0704p5.a(AbstractC1198l.p());
                                break;
                            }
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            C0702n c0702n6 = (C0702n) arrayList10.get(0);
                            String str4 = (String) arrayList10.get(1);
                            C0704p c0704p6 = new C0704p(arrayList9, c3, 16);
                            this.f11821b.getClass();
                            AbstractC0315o a11 = C0699k.a(c0702n6);
                            if (a11 != null) {
                                com.google.android.gms.common.internal.D.d(str4);
                                FirebaseAuth firebaseAuth4 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a11).f7967c));
                                firebaseAuth4.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                firebaseAuth4.f10926e.zzd(firebaseAuth4.f10922a, a11, str4, new C0307g(firebaseAuth4, 0)).addOnCompleteListener(new C0694f(a11, c0704p6));
                                break;
                            } else {
                                c0704p6.a(AbstractC1198l.p());
                                break;
                            }
                        case 6:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            C0702n c0702n7 = (C0702n) arrayList12.get(0);
                            Map map = (Map) arrayList12.get(1);
                            C0704p c0704p7 = new C0704p(arrayList11, c3, 17);
                            this.f11821b.getClass();
                            AbstractC0315o a12 = C0699k.a(c0702n7);
                            if (a12 != null) {
                                X4.u uVar = (X4.u) t2.c.n(map);
                                if (uVar != null) {
                                    FirebaseAuth firebaseAuth5 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a12).f7967c));
                                    firebaseAuth5.getClass();
                                    firebaseAuth5.f10926e.zza(firebaseAuth5.f10922a, a12, (X4.u) uVar.clone(), (Y4.H) new C0307g(firebaseAuth5, 0)).addOnCompleteListener(new C0693e(a12, c0704p7));
                                    break;
                                } else {
                                    c0704p7.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p7.a(AbstractC1198l.p());
                                break;
                            }
                        case 7:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            boolean z9 = false;
                            C0702n c0702n8 = (C0702n) arrayList14.get(0);
                            Q q4 = (Q) arrayList14.get(1);
                            C0704p c0704p8 = new C0704p(arrayList13, c3, 18);
                            this.f11821b.getClass();
                            AbstractC0315o a13 = C0699k.a(c0702n8);
                            if (a13 != null) {
                                if (q4.f11744c.booleanValue()) {
                                    str = q4.f11742a;
                                    if (str == null) {
                                        str = null;
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                } else {
                                    z8 = false;
                                    str = null;
                                }
                                if (q4.f11745d.booleanValue()) {
                                    String str5 = q4.f11743b;
                                    if (str5 == null || (uri = Uri.parse(str5)) == null) {
                                        uri = null;
                                        z9 = true;
                                    }
                                } else {
                                    uri = null;
                                }
                                X4.F f9 = new X4.F(str, uri != null ? uri.toString() : null, z8, z9);
                                FirebaseAuth firebaseAuth6 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a13).f7967c));
                                firebaseAuth6.getClass();
                                firebaseAuth6.f10926e.zza(firebaseAuth6.f10922a, a13, f9, (Y4.H) new C0307g(firebaseAuth6, 0)).addOnCompleteListener(new C0696h(a13, c0704p8));
                                break;
                            } else {
                                c0704p8.a(AbstractC1198l.p());
                                break;
                            }
                        case 8:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            C0702n c0702n9 = (C0702n) arrayList16.get(0);
                            String str6 = (String) arrayList16.get(1);
                            D d7 = (D) arrayList16.get(2);
                            final C0704p c0704p9 = new C0704p(arrayList15, c3, 19);
                            this.f11821b.getClass();
                            AbstractC0315o a14 = C0699k.a(c0702n9);
                            if (a14 != null) {
                                if (d7 != null) {
                                    final int i122 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, t2.c.l(d7))).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i122) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i132 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, (C0302b) null)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i132) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p9.a(AbstractC1198l.p());
                                break;
                            }
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            C0702n c0702n10 = (C0702n) arrayList18.get(0);
                            Boolean bool = (Boolean) arrayList18.get(1);
                            C0704p c0704p10 = new C0704p(arrayList17, c3, 21);
                            this.f11821b.getClass();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new B2.j(c0702n10, c0704p10, bool, 8));
                            break;
                        case 10:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            C0702n c0702n11 = (C0702n) arrayList20.get(0);
                            Map map2 = (Map) arrayList20.get(1);
                            C0704p c0704p11 = new C0704p(arrayList19, c3, 22);
                            this.f11821b.getClass();
                            AbstractC0315o a15 = C0699k.a(c0702n11);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (a15 != null) {
                                if (n2 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a15).f7967c)).h(a15, n2).addOnCompleteListener(new J5.M(c0704p11, 19));
                                    break;
                                } else {
                                    c0704p11.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p11.a(AbstractC1198l.p());
                                break;
                            }
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = (ArrayList) obj2;
                            C0702n c0702n12 = (C0702n) arrayList22.get(0);
                            L l = (L) arrayList22.get(1);
                            C0704p c0704p12 = new C0704p(arrayList21, c3, 23);
                            C0699k c0699k2 = this.f11821b;
                            c0699k2.getClass();
                            AbstractC0315o a16 = C0699k.a(c0702n12);
                            R2.C y8 = E2.e.y(l.f11718a, FirebaseAuth.getInstance());
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0699k2.f11800a;
                            a16.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            FirebaseAuth firebaseAuth7 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a16).f7967c));
                            firebaseAuth7.getClass();
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (firebaseAuth7.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, firebaseAuth7, a16)) {
                                Y4.z.c(abstractActivityC0918A.getApplicationContext(), firebaseAuth7, a16);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_LINK");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 17));
                            break;
                        case 12:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map4 = (Map) arrayList24.get(1);
                            C0704p c0704p13 = new C0704p(arrayList23, c3, 24);
                            this.f11821b.getClass();
                            AbstractC0315o a17 = C0699k.a(c0702n13);
                            AbstractC0304d n5 = t2.c.n(map4);
                            if (a17 != null) {
                                if (n5 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a17).f7967c)).p(a17, n5).addOnCompleteListener(new J5.M(c0704p13, 18));
                                    break;
                                } else {
                                    c0704p13.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p13.a(AbstractC1198l.p());
                                break;
                            }
                        default:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            L l8 = (L) arrayList26.get(1);
                            C0704p c0704p14 = new C0704p(arrayList25, c3, 25);
                            C0699k c0699k3 = this.f11821b;
                            c0699k3.getClass();
                            AbstractC0315o a18 = C0699k.a(c0702n14);
                            R2.C y9 = E2.e.y(l8.f11718a, FirebaseAuth.getInstance());
                            List list2 = l8.f11719b;
                            Bundle bundle2 = (Bundle) y9.f5717b;
                            if (list2 != null) {
                                bundle2.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list2));
                            }
                            Map map5 = l8.f11720c;
                            if (map5 != null) {
                                y9.f(map5);
                            }
                            AbstractActivityC0918A abstractActivityC0918A2 = c0699k3.f11800a;
                            a18.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A2);
                            FirebaseAuth firebaseAuth8 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a18).f7967c));
                            firebaseAuth8.getClass();
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            if (firebaseAuth8.f10939t.f7911b.o(abstractActivityC0918A2, taskCompletionSource2, firebaseAuth8, a18)) {
                                Y4.z.c(abstractActivityC0918A2.getApplicationContext(), firebaseAuth8, a18);
                                Intent intent2 = new Intent("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE");
                                intent2.setClass(abstractActivityC0918A2, GenericIdpActivity.class);
                                intent2.setPackage(abstractActivityC0918A2.getPackageName());
                                intent2.putExtras(bundle2);
                                abstractActivityC0918A2.startActivity(intent2);
                                task2 = taskCompletionSource2.getTask();
                            } else {
                                task2 = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task2.addOnCompleteListener(new J5.M(c0704p14, 22));
                            break;
                    }
                }
            });
        } else {
            b20.F(null);
        }
        J5.B b21 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.updateProfile", (Object) rVar, obj, 16);
        if (c0699k != null) {
            final int i21 = 7;
            b21.F(new Z6.b(c0699k) { // from class: e7.s

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C0699k f11821b;

                {
                    this.f11821b = c0699k;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v53, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v10, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v14, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v18, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v22, types: [X4.g, Y4.H] */
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    boolean z8;
                    String str;
                    Uri uri;
                    Task task;
                    Task task2;
                    switch (i21) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p = new C0704p(arrayList, c3, 20);
                            this.f11821b.getClass();
                            AbstractC0315o a2 = C0699k.a(c0702n);
                            if (a2 != null) {
                                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a2).f7967c));
                                firebaseAuth.getClass();
                                firebaseAuth.f10926e.zza(a2, new X4.Q(firebaseAuth, a2)).addOnCompleteListener(new J5.M(c0704p, 21));
                                break;
                            } else {
                                c0704p.a(AbstractC1198l.p());
                                break;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            C0702n c0702n2 = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p2 = new C0704p(arrayList2, c3, 26);
                            this.f11821b.getClass();
                            AbstractC0315o a4 = C0699k.a(c0702n2);
                            if (a4 != null) {
                                a4.j().addOnCompleteListener(new C0129g(1, c0704p2, a4));
                                break;
                            } else {
                                c0704p2.a(AbstractC1198l.p());
                                break;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            C0702n c0702n3 = (C0702n) arrayList4.get(0);
                            D d4 = (D) arrayList4.get(1);
                            final C0704p c0704p3 = new C0704p(arrayList3, c3, 27);
                            this.f11821b.getClass();
                            AbstractC0315o a6 = C0699k.a(c0702n3);
                            if (a6 != null) {
                                if (d4 != null) {
                                    final int i102 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new R2.C(10, a6, t2.c.l(d4), false)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i102) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i112 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new E0.x(a6, 21)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i112) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p3.a(AbstractC1198l.p());
                                break;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            String str2 = (String) arrayList6.get(1);
                            C0704p c0704p4 = new C0704p(arrayList5, c3, 28);
                            this.f11821b.getClass();
                            AbstractC0315o a9 = C0699k.a(c0702n4);
                            if (a9 != null) {
                                com.google.android.gms.common.internal.D.d(str2);
                                FirebaseAuth firebaseAuth2 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a9).f7967c));
                                firebaseAuth2.getClass();
                                com.google.android.gms.common.internal.D.d(str2);
                                firebaseAuth2.f10926e.zzb(firebaseAuth2.f10922a, a9, str2, new C0307g(firebaseAuth2, 0)).addOnCompleteListener(new J5.M(c0704p4, 20));
                                break;
                            } else {
                                c0704p4.a(AbstractC1198l.p());
                                break;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            C0702n c0702n5 = (C0702n) arrayList8.get(0);
                            String str3 = (String) arrayList8.get(1);
                            C0704p c0704p5 = new C0704p(arrayList7, c3, 15);
                            this.f11821b.getClass();
                            AbstractC0315o a10 = C0699k.a(c0702n5);
                            if (a10 != null) {
                                com.google.android.gms.common.internal.D.d(str3);
                                FirebaseAuth firebaseAuth3 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a10).f7967c));
                                firebaseAuth3.getClass();
                                com.google.android.gms.common.internal.D.d(str3);
                                firebaseAuth3.f10926e.zzc(firebaseAuth3.f10922a, a10, str3, new C0307g(firebaseAuth3, 0)).addOnCompleteListener(new C0695g(a10, c0704p5));
                                break;
                            } else {
                                c0704p5.a(AbstractC1198l.p());
                                break;
                            }
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            C0702n c0702n6 = (C0702n) arrayList10.get(0);
                            String str4 = (String) arrayList10.get(1);
                            C0704p c0704p6 = new C0704p(arrayList9, c3, 16);
                            this.f11821b.getClass();
                            AbstractC0315o a11 = C0699k.a(c0702n6);
                            if (a11 != null) {
                                com.google.android.gms.common.internal.D.d(str4);
                                FirebaseAuth firebaseAuth4 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a11).f7967c));
                                firebaseAuth4.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                firebaseAuth4.f10926e.zzd(firebaseAuth4.f10922a, a11, str4, new C0307g(firebaseAuth4, 0)).addOnCompleteListener(new C0694f(a11, c0704p6));
                                break;
                            } else {
                                c0704p6.a(AbstractC1198l.p());
                                break;
                            }
                        case 6:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            C0702n c0702n7 = (C0702n) arrayList12.get(0);
                            Map map = (Map) arrayList12.get(1);
                            C0704p c0704p7 = new C0704p(arrayList11, c3, 17);
                            this.f11821b.getClass();
                            AbstractC0315o a12 = C0699k.a(c0702n7);
                            if (a12 != null) {
                                X4.u uVar = (X4.u) t2.c.n(map);
                                if (uVar != null) {
                                    FirebaseAuth firebaseAuth5 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a12).f7967c));
                                    firebaseAuth5.getClass();
                                    firebaseAuth5.f10926e.zza(firebaseAuth5.f10922a, a12, (X4.u) uVar.clone(), (Y4.H) new C0307g(firebaseAuth5, 0)).addOnCompleteListener(new C0693e(a12, c0704p7));
                                    break;
                                } else {
                                    c0704p7.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p7.a(AbstractC1198l.p());
                                break;
                            }
                        case 7:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            boolean z9 = false;
                            C0702n c0702n8 = (C0702n) arrayList14.get(0);
                            Q q4 = (Q) arrayList14.get(1);
                            C0704p c0704p8 = new C0704p(arrayList13, c3, 18);
                            this.f11821b.getClass();
                            AbstractC0315o a13 = C0699k.a(c0702n8);
                            if (a13 != null) {
                                if (q4.f11744c.booleanValue()) {
                                    str = q4.f11742a;
                                    if (str == null) {
                                        str = null;
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                } else {
                                    z8 = false;
                                    str = null;
                                }
                                if (q4.f11745d.booleanValue()) {
                                    String str5 = q4.f11743b;
                                    if (str5 == null || (uri = Uri.parse(str5)) == null) {
                                        uri = null;
                                        z9 = true;
                                    }
                                } else {
                                    uri = null;
                                }
                                X4.F f9 = new X4.F(str, uri != null ? uri.toString() : null, z8, z9);
                                FirebaseAuth firebaseAuth6 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a13).f7967c));
                                firebaseAuth6.getClass();
                                firebaseAuth6.f10926e.zza(firebaseAuth6.f10922a, a13, f9, (Y4.H) new C0307g(firebaseAuth6, 0)).addOnCompleteListener(new C0696h(a13, c0704p8));
                                break;
                            } else {
                                c0704p8.a(AbstractC1198l.p());
                                break;
                            }
                        case 8:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            C0702n c0702n9 = (C0702n) arrayList16.get(0);
                            String str6 = (String) arrayList16.get(1);
                            D d7 = (D) arrayList16.get(2);
                            final C0704p c0704p9 = new C0704p(arrayList15, c3, 19);
                            this.f11821b.getClass();
                            AbstractC0315o a14 = C0699k.a(c0702n9);
                            if (a14 != null) {
                                if (d7 != null) {
                                    final int i122 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, t2.c.l(d7))).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i122) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i132 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, (C0302b) null)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i132) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p9.a(AbstractC1198l.p());
                                break;
                            }
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            C0702n c0702n10 = (C0702n) arrayList18.get(0);
                            Boolean bool = (Boolean) arrayList18.get(1);
                            C0704p c0704p10 = new C0704p(arrayList17, c3, 21);
                            this.f11821b.getClass();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new B2.j(c0702n10, c0704p10, bool, 8));
                            break;
                        case 10:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            C0702n c0702n11 = (C0702n) arrayList20.get(0);
                            Map map2 = (Map) arrayList20.get(1);
                            C0704p c0704p11 = new C0704p(arrayList19, c3, 22);
                            this.f11821b.getClass();
                            AbstractC0315o a15 = C0699k.a(c0702n11);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (a15 != null) {
                                if (n2 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a15).f7967c)).h(a15, n2).addOnCompleteListener(new J5.M(c0704p11, 19));
                                    break;
                                } else {
                                    c0704p11.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p11.a(AbstractC1198l.p());
                                break;
                            }
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = (ArrayList) obj2;
                            C0702n c0702n12 = (C0702n) arrayList22.get(0);
                            L l = (L) arrayList22.get(1);
                            C0704p c0704p12 = new C0704p(arrayList21, c3, 23);
                            C0699k c0699k2 = this.f11821b;
                            c0699k2.getClass();
                            AbstractC0315o a16 = C0699k.a(c0702n12);
                            R2.C y8 = E2.e.y(l.f11718a, FirebaseAuth.getInstance());
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0699k2.f11800a;
                            a16.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            FirebaseAuth firebaseAuth7 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a16).f7967c));
                            firebaseAuth7.getClass();
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (firebaseAuth7.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, firebaseAuth7, a16)) {
                                Y4.z.c(abstractActivityC0918A.getApplicationContext(), firebaseAuth7, a16);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_LINK");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 17));
                            break;
                        case 12:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map4 = (Map) arrayList24.get(1);
                            C0704p c0704p13 = new C0704p(arrayList23, c3, 24);
                            this.f11821b.getClass();
                            AbstractC0315o a17 = C0699k.a(c0702n13);
                            AbstractC0304d n5 = t2.c.n(map4);
                            if (a17 != null) {
                                if (n5 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a17).f7967c)).p(a17, n5).addOnCompleteListener(new J5.M(c0704p13, 18));
                                    break;
                                } else {
                                    c0704p13.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p13.a(AbstractC1198l.p());
                                break;
                            }
                        default:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            L l8 = (L) arrayList26.get(1);
                            C0704p c0704p14 = new C0704p(arrayList25, c3, 25);
                            C0699k c0699k3 = this.f11821b;
                            c0699k3.getClass();
                            AbstractC0315o a18 = C0699k.a(c0702n14);
                            R2.C y9 = E2.e.y(l8.f11718a, FirebaseAuth.getInstance());
                            List list2 = l8.f11719b;
                            Bundle bundle2 = (Bundle) y9.f5717b;
                            if (list2 != null) {
                                bundle2.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list2));
                            }
                            Map map5 = l8.f11720c;
                            if (map5 != null) {
                                y9.f(map5);
                            }
                            AbstractActivityC0918A abstractActivityC0918A2 = c0699k3.f11800a;
                            a18.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A2);
                            FirebaseAuth firebaseAuth8 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a18).f7967c));
                            firebaseAuth8.getClass();
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            if (firebaseAuth8.f10939t.f7911b.o(abstractActivityC0918A2, taskCompletionSource2, firebaseAuth8, a18)) {
                                Y4.z.c(abstractActivityC0918A2.getApplicationContext(), firebaseAuth8, a18);
                                Intent intent2 = new Intent("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE");
                                intent2.setClass(abstractActivityC0918A2, GenericIdpActivity.class);
                                intent2.setPackage(abstractActivityC0918A2.getPackageName());
                                intent2.putExtras(bundle2);
                                abstractActivityC0918A2.startActivity(intent2);
                                task2 = taskCompletionSource2.getTask();
                            } else {
                                task2 = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task2.addOnCompleteListener(new J5.M(c0704p14, 22));
                            break;
                    }
                }
            });
        } else {
            b21.F(null);
        }
        J5.B b22 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.FirebaseAuthUserHostApi.verifyBeforeUpdateEmail", (Object) rVar, obj, 16);
        if (c0699k == null) {
            b22.F(null);
        } else {
            final int i22 = 8;
            b22.F(new Z6.b(c0699k) { // from class: e7.s

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C0699k f11821b;

                {
                    this.f11821b = c0699k;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v53, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v10, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v14, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v18, types: [X4.g, Y4.H] */
                /* JADX WARN: Type inference failed for: r1v22, types: [X4.g, Y4.H] */
                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    boolean z8;
                    String str;
                    Uri uri;
                    Task task;
                    Task task2;
                    switch (i22) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            C0702n c0702n = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p = new C0704p(arrayList, c3, 20);
                            this.f11821b.getClass();
                            AbstractC0315o a2 = C0699k.a(c0702n);
                            if (a2 != null) {
                                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a2).f7967c));
                                firebaseAuth.getClass();
                                firebaseAuth.f10926e.zza(a2, new X4.Q(firebaseAuth, a2)).addOnCompleteListener(new J5.M(c0704p, 21));
                                break;
                            } else {
                                c0704p.a(AbstractC1198l.p());
                                break;
                            }
                        case 1:
                            ArrayList arrayList2 = new ArrayList();
                            C0702n c0702n2 = (C0702n) ((ArrayList) obj2).get(0);
                            C0704p c0704p2 = new C0704p(arrayList2, c3, 26);
                            this.f11821b.getClass();
                            AbstractC0315o a4 = C0699k.a(c0702n2);
                            if (a4 != null) {
                                a4.j().addOnCompleteListener(new C0129g(1, c0704p2, a4));
                                break;
                            } else {
                                c0704p2.a(AbstractC1198l.p());
                                break;
                            }
                        case 2:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            C0702n c0702n3 = (C0702n) arrayList4.get(0);
                            D d4 = (D) arrayList4.get(1);
                            final C0704p c0704p3 = new C0704p(arrayList3, c3, 27);
                            this.f11821b.getClass();
                            AbstractC0315o a6 = C0699k.a(c0702n3);
                            if (a6 != null) {
                                if (d4 != null) {
                                    final int i102 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new R2.C(10, a6, t2.c.l(d4), false)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i102) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i112 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a6).f7967c)).i(a6, false).continueWithTask(new E0.x(a6, 21)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.i
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i112) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p4 = c0704p3;
                                                    if (!isSuccessful) {
                                                        c0704p4.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p4.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p5 = c0704p3;
                                                    if (!isSuccessful2) {
                                                        c0704p5.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p5.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p3.a(AbstractC1198l.p());
                                break;
                            }
                        case 3:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj2;
                            C0702n c0702n4 = (C0702n) arrayList6.get(0);
                            String str2 = (String) arrayList6.get(1);
                            C0704p c0704p4 = new C0704p(arrayList5, c3, 28);
                            this.f11821b.getClass();
                            AbstractC0315o a9 = C0699k.a(c0702n4);
                            if (a9 != null) {
                                com.google.android.gms.common.internal.D.d(str2);
                                FirebaseAuth firebaseAuth2 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a9).f7967c));
                                firebaseAuth2.getClass();
                                com.google.android.gms.common.internal.D.d(str2);
                                firebaseAuth2.f10926e.zzb(firebaseAuth2.f10922a, a9, str2, new C0307g(firebaseAuth2, 0)).addOnCompleteListener(new J5.M(c0704p4, 20));
                                break;
                            } else {
                                c0704p4.a(AbstractC1198l.p());
                                break;
                            }
                        case 4:
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = (ArrayList) obj2;
                            C0702n c0702n5 = (C0702n) arrayList8.get(0);
                            String str3 = (String) arrayList8.get(1);
                            C0704p c0704p5 = new C0704p(arrayList7, c3, 15);
                            this.f11821b.getClass();
                            AbstractC0315o a10 = C0699k.a(c0702n5);
                            if (a10 != null) {
                                com.google.android.gms.common.internal.D.d(str3);
                                FirebaseAuth firebaseAuth3 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a10).f7967c));
                                firebaseAuth3.getClass();
                                com.google.android.gms.common.internal.D.d(str3);
                                firebaseAuth3.f10926e.zzc(firebaseAuth3.f10922a, a10, str3, new C0307g(firebaseAuth3, 0)).addOnCompleteListener(new C0695g(a10, c0704p5));
                                break;
                            } else {
                                c0704p5.a(AbstractC1198l.p());
                                break;
                            }
                        case 5:
                            ArrayList arrayList9 = new ArrayList();
                            ArrayList arrayList10 = (ArrayList) obj2;
                            C0702n c0702n6 = (C0702n) arrayList10.get(0);
                            String str4 = (String) arrayList10.get(1);
                            C0704p c0704p6 = new C0704p(arrayList9, c3, 16);
                            this.f11821b.getClass();
                            AbstractC0315o a11 = C0699k.a(c0702n6);
                            if (a11 != null) {
                                com.google.android.gms.common.internal.D.d(str4);
                                FirebaseAuth firebaseAuth4 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a11).f7967c));
                                firebaseAuth4.getClass();
                                com.google.android.gms.common.internal.D.d(str4);
                                firebaseAuth4.f10926e.zzd(firebaseAuth4.f10922a, a11, str4, new C0307g(firebaseAuth4, 0)).addOnCompleteListener(new C0694f(a11, c0704p6));
                                break;
                            } else {
                                c0704p6.a(AbstractC1198l.p());
                                break;
                            }
                        case 6:
                            ArrayList arrayList11 = new ArrayList();
                            ArrayList arrayList12 = (ArrayList) obj2;
                            C0702n c0702n7 = (C0702n) arrayList12.get(0);
                            Map map = (Map) arrayList12.get(1);
                            C0704p c0704p7 = new C0704p(arrayList11, c3, 17);
                            this.f11821b.getClass();
                            AbstractC0315o a12 = C0699k.a(c0702n7);
                            if (a12 != null) {
                                X4.u uVar = (X4.u) t2.c.n(map);
                                if (uVar != null) {
                                    FirebaseAuth firebaseAuth5 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a12).f7967c));
                                    firebaseAuth5.getClass();
                                    firebaseAuth5.f10926e.zza(firebaseAuth5.f10922a, a12, (X4.u) uVar.clone(), (Y4.H) new C0307g(firebaseAuth5, 0)).addOnCompleteListener(new C0693e(a12, c0704p7));
                                    break;
                                } else {
                                    c0704p7.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p7.a(AbstractC1198l.p());
                                break;
                            }
                        case 7:
                            ArrayList arrayList13 = new ArrayList();
                            ArrayList arrayList14 = (ArrayList) obj2;
                            boolean z9 = false;
                            C0702n c0702n8 = (C0702n) arrayList14.get(0);
                            Q q4 = (Q) arrayList14.get(1);
                            C0704p c0704p8 = new C0704p(arrayList13, c3, 18);
                            this.f11821b.getClass();
                            AbstractC0315o a13 = C0699k.a(c0702n8);
                            if (a13 != null) {
                                if (q4.f11744c.booleanValue()) {
                                    str = q4.f11742a;
                                    if (str == null) {
                                        str = null;
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                } else {
                                    z8 = false;
                                    str = null;
                                }
                                if (q4.f11745d.booleanValue()) {
                                    String str5 = q4.f11743b;
                                    if (str5 == null || (uri = Uri.parse(str5)) == null) {
                                        uri = null;
                                        z9 = true;
                                    }
                                } else {
                                    uri = null;
                                }
                                X4.F f9 = new X4.F(str, uri != null ? uri.toString() : null, z8, z9);
                                FirebaseAuth firebaseAuth6 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a13).f7967c));
                                firebaseAuth6.getClass();
                                firebaseAuth6.f10926e.zza(firebaseAuth6.f10922a, a13, f9, (Y4.H) new C0307g(firebaseAuth6, 0)).addOnCompleteListener(new C0696h(a13, c0704p8));
                                break;
                            } else {
                                c0704p8.a(AbstractC1198l.p());
                                break;
                            }
                        case 8:
                            ArrayList arrayList15 = new ArrayList();
                            ArrayList arrayList16 = (ArrayList) obj2;
                            C0702n c0702n9 = (C0702n) arrayList16.get(0);
                            String str6 = (String) arrayList16.get(1);
                            D d7 = (D) arrayList16.get(2);
                            final C0704p c0704p9 = new C0704p(arrayList15, c3, 19);
                            this.f11821b.getClass();
                            AbstractC0315o a14 = C0699k.a(c0702n9);
                            if (a14 != null) {
                                if (d7 != null) {
                                    final int i122 = 1;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, t2.c.l(d7))).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i122) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                } else {
                                    final int i132 = 0;
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a14).f7967c)).i(a14, false).continueWithTask(new s3.k(a14, str6, (C0302b) null)).addOnCompleteListener(new OnCompleteListener() { // from class: e7.j
                                        @Override // com.google.android.gms.tasks.OnCompleteListener
                                        public final void onComplete(Task task3) {
                                            switch (i132) {
                                                case 0:
                                                    boolean isSuccessful = task3.isSuccessful();
                                                    C0704p c0704p10 = c0704p9;
                                                    if (!isSuccessful) {
                                                        c0704p10.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p10.b();
                                                        break;
                                                    }
                                                default:
                                                    boolean isSuccessful2 = task3.isSuccessful();
                                                    C0704p c0704p11 = c0704p9;
                                                    if (!isSuccessful2) {
                                                        c0704p11.a(AbstractC1198l.v(task3.getException()));
                                                        break;
                                                    } else {
                                                        c0704p11.b();
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                    break;
                                }
                            } else {
                                c0704p9.a(AbstractC1198l.p());
                                break;
                            }
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            ArrayList arrayList17 = new ArrayList();
                            ArrayList arrayList18 = (ArrayList) obj2;
                            C0702n c0702n10 = (C0702n) arrayList18.get(0);
                            Boolean bool = (Boolean) arrayList18.get(1);
                            C0704p c0704p10 = new C0704p(arrayList17, c3, 21);
                            this.f11821b.getClass();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new B2.j(c0702n10, c0704p10, bool, 8));
                            break;
                        case 10:
                            ArrayList arrayList19 = new ArrayList();
                            ArrayList arrayList20 = (ArrayList) obj2;
                            C0702n c0702n11 = (C0702n) arrayList20.get(0);
                            Map map2 = (Map) arrayList20.get(1);
                            C0704p c0704p11 = new C0704p(arrayList19, c3, 22);
                            this.f11821b.getClass();
                            AbstractC0315o a15 = C0699k.a(c0702n11);
                            AbstractC0304d n2 = t2.c.n(map2);
                            if (a15 != null) {
                                if (n2 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a15).f7967c)).h(a15, n2).addOnCompleteListener(new J5.M(c0704p11, 19));
                                    break;
                                } else {
                                    c0704p11.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p11.a(AbstractC1198l.p());
                                break;
                            }
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ArrayList arrayList21 = new ArrayList();
                            ArrayList arrayList22 = (ArrayList) obj2;
                            C0702n c0702n12 = (C0702n) arrayList22.get(0);
                            L l = (L) arrayList22.get(1);
                            C0704p c0704p12 = new C0704p(arrayList21, c3, 23);
                            C0699k c0699k2 = this.f11821b;
                            c0699k2.getClass();
                            AbstractC0315o a16 = C0699k.a(c0702n12);
                            R2.C y8 = E2.e.y(l.f11718a, FirebaseAuth.getInstance());
                            List list = l.f11719b;
                            Bundle bundle = (Bundle) y8.f5717b;
                            if (list != null) {
                                bundle.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list));
                            }
                            Map map3 = l.f11720c;
                            if (map3 != null) {
                                y8.f(map3);
                            }
                            AbstractActivityC0918A abstractActivityC0918A = c0699k2.f11800a;
                            a16.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A);
                            FirebaseAuth firebaseAuth7 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a16).f7967c));
                            firebaseAuth7.getClass();
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            if (firebaseAuth7.f10939t.f7911b.o(abstractActivityC0918A, taskCompletionSource, firebaseAuth7, a16)) {
                                Y4.z.c(abstractActivityC0918A.getApplicationContext(), firebaseAuth7, a16);
                                Intent intent = new Intent("com.google.firebase.auth.internal.NONGMSCORE_LINK");
                                intent.setClass(abstractActivityC0918A, GenericIdpActivity.class);
                                intent.setPackage(abstractActivityC0918A.getPackageName());
                                intent.putExtras(bundle);
                                abstractActivityC0918A.startActivity(intent);
                                task = taskCompletionSource.getTask();
                            } else {
                                task = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task.addOnCompleteListener(new J5.M(c0704p12, 17));
                            break;
                        case 12:
                            ArrayList arrayList23 = new ArrayList();
                            ArrayList arrayList24 = (ArrayList) obj2;
                            C0702n c0702n13 = (C0702n) arrayList24.get(0);
                            Map map4 = (Map) arrayList24.get(1);
                            C0704p c0704p13 = new C0704p(arrayList23, c3, 24);
                            this.f11821b.getClass();
                            AbstractC0315o a17 = C0699k.a(c0702n13);
                            AbstractC0304d n5 = t2.c.n(map4);
                            if (a17 != null) {
                                if (n5 != null) {
                                    FirebaseAuth.getInstance(Q4.i.g(((C0329g) a17).f7967c)).p(a17, n5).addOnCompleteListener(new J5.M(c0704p13, 18));
                                    break;
                                } else {
                                    c0704p13.a(AbstractC1198l.k());
                                    break;
                                }
                            } else {
                                c0704p13.a(AbstractC1198l.p());
                                break;
                            }
                        default:
                            ArrayList arrayList25 = new ArrayList();
                            ArrayList arrayList26 = (ArrayList) obj2;
                            C0702n c0702n14 = (C0702n) arrayList26.get(0);
                            L l8 = (L) arrayList26.get(1);
                            C0704p c0704p14 = new C0704p(arrayList25, c3, 25);
                            C0699k c0699k3 = this.f11821b;
                            c0699k3.getClass();
                            AbstractC0315o a18 = C0699k.a(c0702n14);
                            R2.C y9 = E2.e.y(l8.f11718a, FirebaseAuth.getInstance());
                            List list2 = l8.f11719b;
                            Bundle bundle2 = (Bundle) y9.f5717b;
                            if (list2 != null) {
                                bundle2.putStringArrayList("com.google.firebase.auth.KEY_PROVIDER_SCOPES", new ArrayList<>(list2));
                            }
                            Map map5 = l8.f11720c;
                            if (map5 != null) {
                                y9.f(map5);
                            }
                            AbstractActivityC0918A abstractActivityC0918A2 = c0699k3.f11800a;
                            a18.getClass();
                            com.google.android.gms.common.internal.D.g(abstractActivityC0918A2);
                            FirebaseAuth firebaseAuth8 = FirebaseAuth.getInstance(Q4.i.g(((C0329g) a18).f7967c));
                            firebaseAuth8.getClass();
                            TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                            if (firebaseAuth8.f10939t.f7911b.o(abstractActivityC0918A2, taskCompletionSource2, firebaseAuth8, a18)) {
                                Y4.z.c(abstractActivityC0918A2.getApplicationContext(), firebaseAuth8, a18);
                                Intent intent2 = new Intent("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE");
                                intent2.setClass(abstractActivityC0918A2, GenericIdpActivity.class);
                                intent2.setPackage(abstractActivityC0918A2.getPackageName());
                                intent2.putExtras(bundle2);
                                abstractActivityC0918A2.startActivity(intent2);
                                task2 = taskCompletionSource2.getTask();
                            } else {
                                task2 = Tasks.forException(zzaei.zza(new Status(17057, null, null, null)));
                            }
                            task2.addOnCompleteListener(new J5.M(c0704p14, 22));
                            break;
                    }
                }
            });
        }
    }
}
