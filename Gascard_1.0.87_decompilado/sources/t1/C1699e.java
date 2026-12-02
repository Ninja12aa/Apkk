package t1;

import M1.AbstractC0138j;
import M1.T;
import O2.K7;
import U1.C0617g;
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
import o4.C1501b;
import org.json.JSONException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: t1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1699e {

    /* renamed from: f, reason: collision with root package name */
    public static final N2.u f12940f = new Object();

    /* renamed from: g, reason: collision with root package name */
    public static C1699e f12941g;

    /* renamed from: a, reason: collision with root package name */
    public final G0.c f12942a;

    /* renamed from: b, reason: collision with root package name */
    public final O3.A f12943b;

    /* renamed from: c, reason: collision with root package name */
    public C1696b f12944c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f12945d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    public Date f12946e = new Date(0);

    public C1699e(G0.c cVar, O3.A a6) {
        this.f12942a = cVar;
        this.f12943b = a6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, O3.s] */
    public final void a() {
        io.sentry.hints.j jVar;
        C1696b c1696b = this.f12944c;
        if (c1696b == null || !this.f12945d.compareAndSet(false, true)) {
            return;
        }
        this.f12946e = new Date();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        ?? obj = new Object();
        C0617g c0617g = new C0617g(atomicBoolean, hashSet, hashSet2, hashSet3, 1);
        Bundle bundle = new Bundle();
        bundle.putString("fields", "permission,status");
        String str = C1693A.j;
        C1693A v6 = C1501b.v(c1696b, "me/permissions", c0617g);
        v6.f12879d = bundle;
        E e5 = E.GET;
        v6.k(e5);
        O1.a aVar = new O1.a(2, obj);
        String str2 = c1696b.f12932d0;
        if (str2 == null) {
            str2 = "facebook";
        }
        if (str2.equals("instagram")) {
            jVar = new Object();
        } else {
            jVar = new io.sentry.hints.j(16);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("grant_type", jVar.g());
        bundle2.putString("client_id", c1696b.f12929a0);
        bundle2.putString("fields", "access_token,expires_at,expires_in,data_access_expiration_time,graph_domain");
        C1693A v7 = C1501b.v(c1696b, jVar.a(), aVar);
        v7.f12879d = bundle2;
        v7.k(e5);
        C c6 = new C(v6, v7);
        C1697c c1697c = new C1697c(obj, c1696b, atomicBoolean, hashSet, hashSet2, hashSet3, this);
        ArrayList arrayList = c6.f12891Q;
        if (!arrayList.contains(c1697c)) {
            arrayList.add(c1697c);
        }
        AbstractC0138j.k(c6);
        new AsyncTaskC1694B(c6).executeOnExecutor(s.c(), new Void[0]);
    }

    public final void b(C1696b c1696b, C1696b c1696b2) {
        Intent intent = new Intent(s.a(), (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN", c1696b);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN", c1696b2);
        this.f12942a.c(intent);
    }

    public final void c(C1696b c1696b, boolean z3) {
        boolean equals;
        Date date;
        SharedPreferences sharedPreferences = this.f12943b.f3153a;
        C1696b c1696b2 = this.f12944c;
        this.f12944c = c1696b;
        this.f12945d.set(false);
        this.f12946e = new Date(0L);
        if (z3) {
            if (c1696b != null) {
                try {
                    sharedPreferences.edit().putString("com.facebook.AccessTokenManager.CachedAccessToken", c1696b.b().toString()).apply();
                } catch (JSONException unused) {
                }
            } else {
                sharedPreferences.edit().remove("com.facebook.AccessTokenManager.CachedAccessToken").apply();
                T.c(s.a());
            }
        }
        if (c1696b2 == null) {
            if (c1696b == null) {
                equals = true;
            } else {
                equals = false;
            }
        } else {
            equals = c1696b2.equals(c1696b);
        }
        if (!equals) {
            b(c1696b2, c1696b);
            Context a6 = s.a();
            Date date2 = C1696b.f12919e0;
            C1696b b6 = K7.b();
            AlarmManager alarmManager = (AlarmManager) a6.getSystemService("alarm");
            if (K7.c()) {
                if (b6 != null) {
                    date = b6.f12922H;
                } else {
                    date = null;
                }
                if (date != null && alarmManager != null) {
                    Intent intent = new Intent(a6, (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
                    intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
                    try {
                        alarmManager.set(1, b6.f12922H.getTime(), PendingIntent.getBroadcast(a6, 0, intent, 67108864));
                    } catch (Exception unused2) {
                    }
                }
            }
        }
    }
}
