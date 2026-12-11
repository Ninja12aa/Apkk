package H1;

import B.S;
import N1.AbstractC0166g;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.facebook.CurrentAccessTokenExpirationBroadcastReceiver;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;

/* renamed from: H1.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0153j {

    /* renamed from: f, reason: collision with root package name */
    public static final E1.g f1925f = new E1.g(5);

    /* renamed from: g, reason: collision with root package name */
    public static C0153j f1926g;

    /* renamed from: a, reason: collision with root package name */
    public final R0.b f1927a;

    /* renamed from: b, reason: collision with root package name */
    public final C0145b f1928b;

    /* renamed from: c, reason: collision with root package name */
    public C0144a f1929c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f1930d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    public Date f1931e = new Date(0);

    public C0153j(R0.b bVar, C0145b c0145b) {
        this.f1927a = bVar;
        this.f1928b = c0145b;
    }

    public final void a() {
        int i5 = 5;
        final int i6 = 1;
        final int i7 = 0;
        C0144a c0144a = this.f1929c;
        if (c0144a != null && this.f1930d.compareAndSet(false, true)) {
            this.f1931e = new Date();
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            C0151h c0151h = new C0151h();
            final C0147d c0147d = new C0147d(atomicBoolean, hashSet, hashSet2, hashSet3, 0);
            final C0148e c0148e = new C0148e(0, c0151h);
            final S s6 = new S(c0151h, c0144a, atomicBoolean, hashSet, hashSet2, hashSet3, this);
            J j = J.f1858S;
            Bundle bundle = new Bundle();
            bundle.putString("fields", "permission,status");
            String str = F.j;
            F p6 = W2.u.p(c0144a, "me/permissions", c0147d);
            p6.f1840d = bundle;
            p6.f1844h = j;
            String str2 = c0144a.f1905c0;
            InterfaceC0152i bVar = (str2 == null ? "facebook" : str2).equals("instagram") ? new K3.b(5) : new I3.a(i5);
            Bundle bundle2 = new Bundle();
            bundle2.putString("grant_type", bVar.q());
            bundle2.putString("client_id", c0144a.f1902Z);
            bundle2.putString("fields", "access_token,expires_at,expires_in,data_access_expiration_time,graph_domain");
            F p7 = W2.u.p(c0144a, bVar.h(), c0148e);
            p7.f1840d = bundle2;
            p7.f1844h = j;
            if (kotlin.jvm.internal.l.a(str2, "gaming")) {
                final AtomicInteger atomicInteger = new AtomicInteger(0);
                A a3 = new A() { // from class: H1.f
                    @Override // H1.A
                    public final void a(I i8) {
                        switch (i7) {
                            case 0:
                                C0147d c0147d2 = (C0147d) c0147d;
                                AtomicInteger atomicInteger2 = atomicInteger;
                                S s7 = s6;
                                c0147d2.a(i8);
                                if (atomicInteger2.incrementAndGet() == 2) {
                                    s7.run();
                                    break;
                                }
                                break;
                            default:
                                C0148e c0148e2 = (C0148e) c0147d;
                                AtomicInteger atomicInteger3 = atomicInteger;
                                S s8 = s6;
                                c0148e2.a(i8);
                                if (atomicInteger3.incrementAndGet() == 2) {
                                    s8.run();
                                    break;
                                }
                                break;
                        }
                    }
                };
                A a6 = new A() { // from class: H1.f
                    @Override // H1.A
                    public final void a(I i8) {
                        switch (i6) {
                            case 0:
                                C0147d c0147d2 = (C0147d) c0148e;
                                AtomicInteger atomicInteger2 = atomicInteger;
                                S s7 = s6;
                                c0147d2.a(i8);
                                if (atomicInteger2.incrementAndGet() == 2) {
                                    s7.run();
                                    break;
                                }
                                break;
                            default:
                                C0148e c0148e2 = (C0148e) c0148e;
                                AtomicInteger atomicInteger3 = atomicInteger;
                                S s8 = s6;
                                c0148e2.a(i8);
                                if (atomicInteger3.incrementAndGet() == 2) {
                                    s8.run();
                                    break;
                                }
                                break;
                        }
                    }
                };
                p6.j(a3);
                p7.j(a6);
                p6.d();
                p7.d();
                return;
            }
            H h6 = new H(p6, p7);
            C0150g c0150g = new C0150g(s6);
            ArrayList arrayList = h6.f1852V;
            if (!arrayList.contains(c0150g)) {
                arrayList.add(c0150g);
            }
            AbstractC0166g.m(h6);
            new G(h6).executeOnExecutor(w.c(), new Void[0]);
        }
    }

    public final void b(C0144a c0144a, C0144a c0144a2) {
        Intent intent = new Intent(w.a(), (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN", c0144a);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN", c0144a2);
        this.f1927a.c(intent);
    }

    public final void c(C0144a c0144a, boolean z2) {
        C0144a c0144a2 = this.f1929c;
        String str = c0144a2 != null ? c0144a2.f1903a0 : null;
        String str2 = c0144a != null ? c0144a.f1903a0 : null;
        if (str != null && !str.equals(str2)) {
            w.c().execute(new RunnableC0146c(0));
        }
        this.f1929c = c0144a;
        this.f1930d.set(false);
        this.f1931e = new Date(0L);
        if (z2) {
            SharedPreferences sharedPreferences = this.f1928b.f1906a;
            if (c0144a != null) {
                try {
                    sharedPreferences.edit().putString("com.facebook.AccessTokenManager.CachedAccessToken", c0144a.a().toString()).apply();
                } catch (JSONException unused) {
                }
            } else {
                sharedPreferences.edit().remove("com.facebook.AccessTokenManager.CachedAccessToken").apply();
                N1.K.c(w.a());
            }
        }
        if (c0144a2 == null ? c0144a == null : c0144a2.equals(c0144a)) {
            return;
        }
        b(c0144a2, c0144a);
        Context a3 = w.a();
        Date date = C0144a.f1892d0;
        C0144a b2 = X2.H.b();
        AlarmManager alarmManager = (AlarmManager) a3.getSystemService("alarm");
        if (X2.H.c()) {
            if ((b2 != null ? b2.f1895S : null) == null || alarmManager == null) {
                return;
            }
            Intent intent = new Intent(a3, (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
            intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
            try {
                alarmManager.set(1, b2.f1895S.getTime(), PendingIntent.getBroadcast(a3, 0, intent, 67108864));
            } catch (Exception unused2) {
            }
        }
    }
}
