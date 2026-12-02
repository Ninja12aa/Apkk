package l5;

import O2.AbstractC0291n6;
import android.content.SharedPreferences;
import android.os.Bundle;
import b3.o;
import com.google.firebase.messaging.FirebaseMessaging;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.HashMap;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: l5.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1387e implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f11553H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ b3.j f11554L;

    public /* synthetic */ RunnableC1387e(int i6, b3.j jVar) {
        this.f11553H = i6;
        this.f11554L = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar;
        switch (this.f11553H) {
            case 0:
                FlutterFirebasePluginRegistry.lambda$didReinitializeFirebaseCore$1(this.f11554L);
                return;
            case 1:
                this.f11554L.b(null);
                return;
            case 2:
                b3.j jVar = this.f11554L;
                try {
                    final FirebaseMessaging c6 = FirebaseMessaging.c();
                    c6.getClass();
                    final b3.j jVar2 = new b3.j();
                    final int i6 = 0;
                    c6.f7094f.execute(new Runnable() { // from class: O3.o
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i6) {
                                case 0:
                                    FirebaseMessaging firebaseMessaging = c6;
                                    b3.j jVar3 = jVar2;
                                    A a6 = FirebaseMessaging.f7086l;
                                    try {
                                        jVar3.b(firebaseMessaging.a());
                                        return;
                                    } catch (Exception e5) {
                                        jVar3.a(e5);
                                        return;
                                    }
                                default:
                                    FirebaseMessaging firebaseMessaging2 = c6;
                                    b3.j jVar4 = jVar2;
                                    A a7 = FirebaseMessaging.f7086l;
                                    try {
                                        l3.q qVar = firebaseMessaging2.f7091c;
                                        qVar.getClass();
                                        Bundle bundle = new Bundle();
                                        bundle.putString("delete", "1");
                                        AbstractC0291n6.a(qVar.k(qVar.s(s.b((t3.f) qVar.f11524H), "*", bundle)));
                                        A d6 = FirebaseMessaging.d(firebaseMessaging2.f7090b);
                                        String e6 = firebaseMessaging2.e();
                                        String b6 = s.b(firebaseMessaging2.f7089a);
                                        synchronized (d6) {
                                            String a8 = A.a(e6, b6);
                                            SharedPreferences.Editor edit = d6.f3153a.edit();
                                            edit.remove(a8);
                                            edit.commit();
                                        }
                                        jVar4.b(null);
                                        return;
                                    } catch (Exception e7) {
                                        jVar4.a(e7);
                                        return;
                                    }
                            }
                        }
                    });
                    String str = (String) AbstractC0291n6.a(jVar2.f6233a);
                    HashMap hashMap = new HashMap();
                    hashMap.put("token", str);
                    jVar.b(hashMap);
                    return;
                } catch (Exception e5) {
                    jVar.a(e5);
                    return;
                }
            default:
                b3.j jVar3 = this.f11554L;
                try {
                    final FirebaseMessaging c7 = FirebaseMessaging.c();
                    if (c7.f() == null) {
                        oVar = AbstractC0291n6.e(null);
                    } else {
                        final b3.j jVar4 = new b3.j();
                        final int i7 = 1;
                        Executors.newSingleThreadExecutor(new D2.a("Firebase-Messaging-Network-Io")).execute(new Runnable() { // from class: O3.o
                            @Override // java.lang.Runnable
                            public final void run() {
                                switch (i7) {
                                    case 0:
                                        FirebaseMessaging firebaseMessaging = c7;
                                        b3.j jVar32 = jVar4;
                                        A a6 = FirebaseMessaging.f7086l;
                                        try {
                                            jVar32.b(firebaseMessaging.a());
                                            return;
                                        } catch (Exception e52) {
                                            jVar32.a(e52);
                                            return;
                                        }
                                    default:
                                        FirebaseMessaging firebaseMessaging2 = c7;
                                        b3.j jVar42 = jVar4;
                                        A a7 = FirebaseMessaging.f7086l;
                                        try {
                                            l3.q qVar = firebaseMessaging2.f7091c;
                                            qVar.getClass();
                                            Bundle bundle = new Bundle();
                                            bundle.putString("delete", "1");
                                            AbstractC0291n6.a(qVar.k(qVar.s(s.b((t3.f) qVar.f11524H), "*", bundle)));
                                            A d6 = FirebaseMessaging.d(firebaseMessaging2.f7090b);
                                            String e6 = firebaseMessaging2.e();
                                            String b6 = s.b(firebaseMessaging2.f7089a);
                                            synchronized (d6) {
                                                String a8 = A.a(e6, b6);
                                                SharedPreferences.Editor edit = d6.f3153a.edit();
                                                edit.remove(a8);
                                                edit.commit();
                                            }
                                            jVar42.b(null);
                                            return;
                                        } catch (Exception e7) {
                                            jVar42.a(e7);
                                            return;
                                        }
                                }
                            }
                        });
                        oVar = jVar4.f6233a;
                    }
                    AbstractC0291n6.a(oVar);
                    jVar3.b(null);
                    return;
                } catch (Exception e6) {
                    jVar3.a(e6);
                    return;
                }
        }
    }

    public /* synthetic */ RunnableC1387e(m5.f fVar, b3.j jVar) {
        this.f11553H = 2;
        this.f11554L = jVar;
    }
}
