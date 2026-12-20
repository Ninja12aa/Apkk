package p389y8;

import A8.b;
import B8.g;
import B8.h;
import J5.w5;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.camera.camera2.pipe.internal.j;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.PLSharedPreferences;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p405z8.c;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ExecutorService f37873i = ExecutorsUtils.newSingleThreadExecutor("GrsInit");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static long f37874j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GrsBaseInfo f37875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f37876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f37877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p405z8.a f37878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f37879e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f37880f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p389y8.a f37881g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final FutureTask<Boolean> f37882h;

    public class a implements Callable<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f37883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ GrsBaseInfo f37884b;

        public a(Context context, GrsBaseInfo grsBaseInfo) {
            this.f37883a = context;
            this.f37884b = grsBaseInfo;
        }

        /* JADX WARN: Code duplicated, block: B:29:0x017a  */
        @Override // java.util.concurrent.Callable
        public final Boolean call() throws JSONException {
            Map<String, ?> all;
            long j10;
            String str;
            boolean z10;
            d.this.f37877c = new g();
            d.this.f37879e = new c(this.f37883a, GrsApp.getInstance().getBrand(BundleUtil.UNDERLINE_TAG) + "share_pre_grs_conf_");
            d.this.f37880f = new c(this.f37883a, GrsApp.getInstance().getBrand(BundleUtil.UNDERLINE_TAG) + "share_pre_grs_services_");
            d dVar = d.this;
            c cVar = dVar.f37879e;
            d dVar2 = d.this;
            dVar.f37878d = new p405z8.a(cVar, dVar2.f37880f, dVar2.f37877c);
            d dVar3 = d.this;
            dVar3.f37881g = new p389y8.a(dVar3.f37875a, dVar3.f37878d, dVar3.f37877c, dVar3.f37880f);
            if (b.a(this.f37883a.getPackageName()) == null) {
                c cVar2 = new c(this.f37883a, GrsApp.getInstance().getBrand(BundleUtil.UNDERLINE_TAG) + "share_pre_grs_local_conf_");
                String strA = cVar2.a(this.f37883a.getPackageName() + "#localConfig", "");
                if (TextUtils.isEmpty(strA)) {
                    d.f37873i.execute(new c(this, new b(this.f37883a, true), cVar2));
                } else {
                    b bVar = new b();
                    Context context = this.f37883a;
                    A8.a aVar = bVar.f176a;
                    aVar.getClass();
                    try {
                        aVar.f169a = new H8.a();
                        JSONObject jSONObject = new JSONObject(strA);
                        if (jSONObject.has(Constants.NAME)) {
                            aVar.f169a.f2827a = jSONObject.getString(Constants.NAME);
                        }
                        if (jSONObject.has("cacheControl")) {
                            aVar.f169a.f2828b = jSONObject.getLong("cacheControl");
                        }
                        if (jSONObject.has("services")) {
                            aVar.f(jSONObject.getJSONArray("services"));
                        }
                        if (jSONObject.has("countryGroups")) {
                            JSONArray jSONArray = jSONObject.getJSONArray("countryGroups");
                            ArrayList arrayList = new ArrayList(16);
                            aVar.f170b = arrayList;
                            arrayList.addAll(A8.a.b(jSONArray));
                        }
                        Logger.i("AbstractLocalManager", "parse from sp services size : %d, countryGroups size: %d:", Integer.valueOf(aVar.f173e.size()), Integer.valueOf(aVar.f170b.size()));
                        z10 = true;
                    } catch (JSONException unused) {
                        str = "Parse local config from sp failed, JSONException";
                        Logger.w("AbstractLocalManager", str);
                        z10 = false;
                    } catch (Throwable th) {
                        str = "Parse local config from sp failed, Throwable:" + StringUtils.anonymizeMessage(th.getMessage());
                        Logger.w("AbstractLocalManager", str);
                        z10 = false;
                    }
                    b.f174b.put(context.getPackageName(), bVar);
                    if (!z10) {
                        d.f37873i.execute(new c(this, new b(this.f37883a, true), cVar2));
                    }
                }
            }
            String strA2 = new D8.c(this.f37884b, this.f37883a).a();
            ExecutorService executorService = d.f37873i;
            Logger.v("c", "scan serviceSet is: " + strA2);
            String strA3 = d.this.f37880f.a("services", "");
            String strC = h.c(strA3, strA2);
            if (!TextUtils.isEmpty(strC)) {
                d.this.f37880f.c("services", strC);
                Logger.i("c", "postList is:" + StringUtils.anonymizeMessage(strC));
                Logger.d("c", "currentServices:" + StringUtils.anonymizeMessage(strA3));
                if (!strC.equals(strA3)) {
                    String grsParasKey = d.this.f37875a.getGrsParasKey(true, true, this.f37883a);
                    d.this.f37877c.getClass();
                    g.c(grsParasKey);
                    g gVar = d.this.f37877c;
                    D8.c cVar3 = new D8.c(this.f37884b, this.f37883a);
                    d dVar4 = d.this;
                    gVar.b(cVar3, null, null, dVar4.f37880f, dVar4.f37875a.getQueryTimeout());
                }
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j11 = d.f37874j;
            long j12 = jElapsedRealtime - j11;
            long j13 = 0;
            if (j11 == 0 || TimeUnit.MILLISECONDS.toHours(j12) > 24) {
                Logger.i("c", "Try to clear unUsed sp data.");
                d.f37874j = SystemClock.elapsedRealtime();
                d dVar5 = d.this;
                c cVar4 = dVar5.f37879e;
                PLSharedPreferences pLSharedPreferences = cVar4.f38285a;
                if (pLSharedPreferences == null) {
                    all = new HashMap<>();
                } else {
                    synchronized (pLSharedPreferences) {
                        all = cVar4.f38285a.getAll();
                    }
                }
                if (all == null || all.isEmpty()) {
                    Logger.v("c", "sp's content is empty.");
                } else {
                    Set<String> setKeySet = all.keySet();
                    for (String str2 : setKeySet) {
                        if (str2.endsWith(dVar5.f37876b.getPackageName() + CrashHianalyticsData.TIME)) {
                            String strA4 = dVar5.f37879e.a(str2, "");
                            if (TextUtils.isEmpty(strA4) || !strA4.matches("\\d+")) {
                                j10 = 0;
                            } else {
                                try {
                                    j10 = Long.parseLong(strA4);
                                } catch (NumberFormatException e10) {
                                    Logger.w("c", "convert expire time from String to Long catch NumberFormatException.", e10);
                                    j10 = 0;
                                }
                            }
                            String strSubstring = str2.substring(0, str2.length() - 4);
                            String strL = j.l(strSubstring, "ETag");
                            if (System.currentTimeMillis() - j10 > 604800000 || !setKeySet.contains(strSubstring) || !setKeySet.contains(strL)) {
                                Logger.i("c", "init interface auto clear some invalid sp's data: ".concat(str2));
                                dVar5.f37879e.b(strSubstring);
                                dVar5.f37879e.b(str2);
                                dVar5.f37879e.b(strL);
                            }
                        }
                    }
                }
            }
            p405z8.a aVar2 = d.this.f37878d;
            GrsBaseInfo grsBaseInfo = this.f37884b;
            Context context2 = this.f37883a;
            aVar2.getClass();
            String grsParasKey2 = grsBaseInfo.getGrsParasKey(true, true, context2);
            c cVar5 = aVar2.f38280b;
            String strA5 = cVar5.a(grsParasKey2, "");
            String strA6 = cVar5.a(grsParasKey2 + CrashHianalyticsData.TIME, "0");
            if (!TextUtils.isEmpty(strA6) && strA6.matches("\\d+")) {
                try {
                    j13 = Long.parseLong(strA6);
                } catch (NumberFormatException e11) {
                    Logger.w("a", "convert urlParamKey from String to Long catch NumberFormatException.", e11);
                }
            }
            ConcurrentHashMap concurrentHashMap = p405z8.a.f38278e;
            concurrentHashMap.put(grsParasKey2, p389y8.a.d(strA5));
            Logger.d("a", "Cache size is: " + concurrentHashMap.size());
            ConcurrentHashMap concurrentHashMap2 = aVar2.f38279a;
            concurrentHashMap2.put(grsParasKey2, Long.valueOf(j13));
            if (w5.c((Long) concurrentHashMap2.get(grsParasKey2))) {
                aVar2.f38282d.b(new D8.c(grsBaseInfo, context2), null, null, aVar2.f38281c, -1);
            }
            return Boolean.TRUE;
        }
    }

    public d(Context context, GrsBaseInfo grsBaseInfo) {
        this.f37882h = null;
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f37876b = context;
        try {
            this.f37875a = grsBaseInfo.m1clone();
        } catch (CloneNotSupportedException e10) {
            Logger.w("c", "GrsClient catch CloneNotSupportedException", e10);
            this.f37875a = grsBaseInfo.copy();
        }
        GrsBaseInfo grsBaseInfo2 = this.f37875a;
        FutureTask<Boolean> futureTask = new FutureTask<>(new a(context, grsBaseInfo2));
        this.f37882h = futureTask;
        f37873i.execute(futureTask);
        Logger.i("c", "GrsClient Instance is init, GRS SDK version: %s, GrsBaseInfoParam: app_name=%s, reg_country=%s, ser_country=%s, issue_country=%s ,queryTimeout=%d", "8.0.1.304", grsBaseInfo2.getAppName(), grsBaseInfo.getRegCountry(), grsBaseInfo.getSerCountry(), grsBaseInfo.getIssueCountry(), Integer.valueOf(grsBaseInfo.getQueryTimeout()));
    }

    public d(GrsBaseInfo grsBaseInfo) {
        this.f37882h = null;
        try {
            this.f37875a = grsBaseInfo.m1clone();
        } catch (CloneNotSupportedException e10) {
            Logger.w("c", "GrsClient catch CloneNotSupportedException", e10);
            this.f37875a = grsBaseInfo.copy();
        }
    }

    public final boolean a() {
        String str;
        FutureTask<Boolean> futureTask = this.f37882h;
        if (futureTask == null) {
            return false;
        }
        try {
            return futureTask.get(8L, TimeUnit.SECONDS).booleanValue();
        } catch (InterruptedException e10) {
            e = e10;
            str = "init compute task interrupted.";
            Logger.w("c", str, e);
            return false;
        } catch (CancellationException unused) {
            Logger.i("c", "init compute task canceled.");
            return false;
        } catch (ExecutionException e11) {
            e = e11;
            str = "init compute task failed.";
            Logger.w("c", str, e);
            return false;
        } catch (TimeoutException unused2) {
            Logger.w("c", "init compute task timed out");
            return false;
        } catch (Exception e12) {
            e = e12;
            str = "init compute task occur unknown Exception";
            Logger.w("c", str, e);
            return false;
        }
    }
}
