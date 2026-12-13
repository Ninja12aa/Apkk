package q2;

import J2.AbstractC0082i;
import J2.N;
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
import org.json.JSONException;
import p7.C1073K;
import q.C1124m;
import s0.C1227b;

/* renamed from: q2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1159d {

    /* renamed from: f, reason: collision with root package name */
    public static final C1124m f15497f = new C1124m();

    /* renamed from: g, reason: collision with root package name */
    public static C1159d f15498g;

    /* renamed from: a, reason: collision with root package name */
    public final C1227b f15499a;

    /* renamed from: b, reason: collision with root package name */
    public final J5.D f15500b;

    /* renamed from: c, reason: collision with root package name */
    public C1156a f15501c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f15502d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    public Date f15503e = new Date(0);

    public C1159d(C1227b c1227b, J5.D d4) {
        this.f15499a = c1227b;
        this.f15500b = d4;
    }

    public final void a() {
        C1156a c1156a = this.f15501c;
        if (c1156a != null && this.f15502d.compareAndSet(false, true)) {
            this.f15503e = new Date();
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            J5.v vVar = new J5.v();
            R2.e eVar = new R2.e(atomicBoolean, hashSet, hashSet2, hashSet3, 1);
            D d4 = D.f15447a;
            Bundle bundle = new Bundle();
            bundle.putString("fields", "permission,status");
            String str = z.f15587j;
            z u6 = C1073K.u(c1156a, "me/permissions", eVar);
            u6.f15592d = bundle;
            u6.f15596h = d4;
            L2.a aVar = new L2.a(vVar, 2);
            String str2 = c1156a.f15489x;
            if (str2 == null) {
                str2 = "facebook";
            }
            InterfaceC1158c c1124m = str2.equals("instagram") ? new C1124m() : new C1073K();
            Bundle bundle2 = new Bundle();
            bundle2.putString("grant_type", c1124m.k());
            bundle2.putString("client_id", c1156a.f15486u);
            bundle2.putString("fields", "access_token,expires_at,expires_in,data_access_expiration_time,graph_domain");
            z u9 = C1073K.u(c1156a, c1124m.d(), aVar);
            u9.f15592d = bundle2;
            u9.f15596h = d4;
            B b9 = new B(u6, u9);
            C1157b c1157b = new C1157b(vVar, c1156a, atomicBoolean, hashSet, hashSet2, hashSet3, this);
            ArrayList arrayList = b9.f15441d;
            if (!arrayList.contains(c1157b)) {
                arrayList.add(c1157b);
            }
            AbstractC0082i.i(b9);
            new AsyncTaskC1155A(b9).executeOnExecutor(s.c(), new Void[0]);
        }
    }

    public final void b(C1156a c1156a, C1156a c1156a2) {
        Intent intent = new Intent(s.a(), (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN", c1156a);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN", c1156a2);
        this.f15499a.c(intent);
    }

    public final void c(C1156a c1156a, boolean z8) {
        C1156a c1156a2 = this.f15501c;
        this.f15501c = c1156a;
        this.f15502d.set(false);
        this.f15503e = new Date(0L);
        if (z8) {
            SharedPreferences sharedPreferences = this.f15500b.f3838a;
            if (c1156a != null) {
                try {
                    sharedPreferences.edit().putString("com.facebook.AccessTokenManager.CachedAccessToken", c1156a.b().toString()).apply();
                } catch (JSONException unused) {
                }
            } else {
                sharedPreferences.edit().remove("com.facebook.AccessTokenManager.CachedAccessToken").apply();
                N.c(s.a());
            }
        }
        if (c1156a2 == null ? c1156a == null : c1156a2.equals(c1156a)) {
            return;
        }
        b(c1156a2, c1156a);
        Context a2 = s.a();
        Date date = C1156a.f15477y;
        C1156a o8 = E2.e.o();
        AlarmManager alarmManager = (AlarmManager) a2.getSystemService("alarm");
        if (E2.e.r()) {
            if ((o8 != null ? o8.f15479a : null) == null || alarmManager == null) {
                return;
            }
            Intent intent = new Intent(a2, (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
            intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
            try {
                alarmManager.set(1, o8.f15479a.getTime(), PendingIntent.getBroadcast(a2, 0, intent, 67108864));
            } catch (Exception unused2) {
            }
        }
    }
}
