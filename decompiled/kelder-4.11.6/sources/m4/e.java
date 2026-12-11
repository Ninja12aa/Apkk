package m4;

import H1.C0145b;
import H1.RunnableC0146c;
import Y2.N;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.lifecycle.C0697w;
import androidx.lifecycle.K;
import com.facebook.appevents.internal.Constants;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import l4.C1561c;
import org.json.JSONException;
import org.json.JSONObject;
import r3.I;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: i, reason: collision with root package name */
    public static int f10961i = 0;
    public static boolean j = true;

    /* renamed from: k, reason: collision with root package name */
    public static final ScheduledExecutorService f10962k = Executors.newSingleThreadScheduledExecutor(new t());

    /* renamed from: l, reason: collision with root package name */
    public static final ScheduledExecutorService f10963l = Executors.newSingleThreadScheduledExecutor(new t());

    /* renamed from: m, reason: collision with root package name */
    public static final boolean f10964m = true;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f10965a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f10966b;

    /* renamed from: d, reason: collision with root package name */
    public final C0697w f10968d;

    /* renamed from: h, reason: collision with root package name */
    public final i f10972h;

    /* renamed from: e, reason: collision with root package name */
    public int f10969e = 0;

    /* renamed from: f, reason: collision with root package name */
    public ScheduledFuture f10970f = null;

    /* renamed from: g, reason: collision with root package name */
    public final d f10971g = new d(this, 0);

    /* renamed from: c, reason: collision with root package name */
    public final c4.a f10967c = new c4.a("m4.e", C1561c.f10729h, 4);

    /* JADX WARN: Multi-variable type inference failed */
    public e(boolean z2, ArrayList arrayList, int i5) {
        Object[] objArr = 0;
        this.f10965a = z2;
        this.f10966b = arrayList;
        f10961i = i5;
        C0697w c0697w = K.f6124a0.f6130X;
        this.f10968d = c0697w;
        C1582a c1582a = new C1582a(this);
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                c0697w.a(c1582a);
            } else {
                new Handler(Looper.getMainLooper()).post(new I(20, this, c1582a, objArr == true ? 1 : 0));
            }
        } catch (Throwable unused) {
        }
        this.f10972h = new i(this);
    }

    public static void b(Runnable runnable) {
        try {
            f10962k.execute(runnable);
        } catch (Exception e6) {
            l.a(2, "m4.e", e6);
        }
    }

    public static void c() {
        h.a();
        c4.a aVar = g.f10974a;
        synchronized (g.class) {
            o4.d.a("m4.g");
            File file = new File(C1561c.c().getFilesDir(), "events_cache");
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public static void f(JSONObject jSONObject, String str) {
        if (f10964m) {
            b(new e.c(8, str, jSONObject));
        }
    }

    public final void a() {
        i iVar = this.f10972h;
        C0145b c0145b = iVar.f10979b;
        String string = c0145b.f1906a.getString("com.tiktok.sdk.firstInstall", null);
        SimpleDateFormat simpleDateFormat = i.f10977d;
        SharedPreferences sharedPreferences = c0145b.f1906a;
        e eVar = iVar.f10978a;
        if (string == null) {
            Date date = new Date();
            HashMap hashMap = new HashMap();
            hashMap.put("com.tiktok.sdk.firstInstall", simpleDateFormat.format(date));
            if (iVar.a(o4.c.f11436S).booleanValue()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt(Constants.GP_IAP_TYPE, "auto");
                    eVar.g(jSONObject, "InstallApp");
                } catch (JSONException e6) {
                    e6.printStackTrace();
                }
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            for (Map.Entry entry : hashMap.entrySet()) {
                edit.putString((String) entry.getKey(), entry.getValue().toString());
            }
            edit.apply();
        }
        iVar.b();
        if (iVar.a(o4.c.f11438U).booleanValue()) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt(Constants.GP_IAP_TYPE, "auto");
                eVar.g(jSONObject2, "LaunchAPP");
            } catch (JSONException e7) {
                e7.printStackTrace();
            }
            sharedPreferences.edit().putString("com.tiktok.sdk.lastLaunch", simpleDateFormat.format(new Date()).toString()).apply();
        }
        int i5 = f10961i;
        if (i5 != 0) {
            d(i5, false);
        }
        e(3);
    }

    public final void d(int i5, boolean z2) {
        if (this.f10970f == null) {
            this.f10970f = f10962k.scheduleAtFixedRate(this.f10971g, z2 ? 0L : i5, i5, TimeUnit.SECONDS);
        }
        C1561c c1561c = C1561c.f10722a;
    }

    public final void e(int i5) {
        long currentTimeMillis = System.currentTimeMillis();
        o4.d.a("m4.e");
        boolean z2 = C1561c.f10725d.get();
        c4.a aVar = this.f10967c;
        int i6 = 0;
        if (!z2) {
            aVar.d("Skip flushing because global config is not fetched", new Object[0]);
            return;
        }
        if (!C1561c.d()) {
            aVar.d("Skip flushing because global switch is turned off", new Object[0]);
            return;
        }
        try {
            if (C1561c.f10730i.get()) {
                aVar.a("Start flush, version %d reason is %s", Integer.valueOf(this.f10969e), android.support.v4.media.session.a.x(i5));
                f b2 = g.b();
                b2.a(h.b());
                i6 = b2.f10973S.size();
                ArrayList b4 = p.b(N.c(), b2.f10973S);
                if (!b4.isEmpty()) {
                    aVar.a("Failed to send %d events, will save to disk", Integer.valueOf(b4.size()));
                    g.a(b4);
                }
                aVar.a("END flush, version %d reason is %s", Integer.valueOf(this.f10969e), android.support.v4.media.session.a.x(i5));
                this.f10969e++;
            } else {
                aVar.d("SDK can't send tracking events to server, it will be cached locally, and will be sent in batches only after startTracking", new Object[0]);
                g.a(null);
            }
        } catch (Exception e6) {
            l.a(2, "m4.e", e6);
        }
        if (i6 != 0) {
            try {
                f(o4.d.c(Long.valueOf(currentTimeMillis)).put("latency", System.currentTimeMillis() - currentTimeMillis).put(Constants.GP_IAP_TYPE, android.support.v4.media.session.a.x(i5)).put("interval", f10961i).put("size", i6), "flush");
            } catch (Exception unused) {
            }
        }
        b(new RunnableC0146c(22));
    }

    public final void g(JSONObject jSONObject, String str) {
        if (!C1561c.d() || TextUtils.isEmpty(C1561c.b())) {
            return;
        }
        b(new io.flutter.plugins.firebase.crashlytics.c(this, str, jSONObject, 6));
    }
}
