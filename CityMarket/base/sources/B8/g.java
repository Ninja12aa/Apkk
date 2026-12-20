package B8;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ExecutorService f546b = ExecutorsUtils.newCachedThreadPool("GrsReqPool");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f547c = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f548d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p405z8.a f549a;

    public class a implements Callable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ D8.c f550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f551b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p405z8.c f552c;

        public a(D8.c cVar, String str, p405z8.c cVar2) {
            this.f550a = cVar;
            this.f551b = str;
            this.f552c = cVar2;
        }

        /* JADX WARN: Code duplicated, block: B:40:0x00ed A[LOOP:0: B:6:0x0021->B:40:0x00ed, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:85:0x00e7 A[SYNTHETIC] */
        @Override // java.util.concurrent.Callable
        public final d call() {
            String str;
            long j10;
            boolean z10;
            ConcurrentHashMap concurrentHashMap;
            String str2;
            int i10;
            CopyOnWriteArrayList copyOnWriteArrayList;
            boolean z11;
            a aVar = this;
            c cVar = new c(aVar.f550a, g.this.f549a);
            ExecutorService executorService = g.f546b;
            CopyOnWriteArrayList copyOnWriteArrayList2 = cVar.f525h;
            d dVar = null;
            if (!copyOnWriteArrayList2.isEmpty()) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                d dVar2 = null;
                int i11 = 0;
                while (true) {
                    int size = copyOnWriteArrayList2.size();
                    ConcurrentHashMap concurrentHashMap2 = cVar.f522e;
                    if (i11 >= size) {
                        str = "c";
                        j10 = jElapsedRealtime;
                        z10 = true;
                        concurrentHashMap = concurrentHashMap2;
                        break;
                    }
                    String str3 = (String) copyOnWriteArrayList2.get(i11);
                    if (TextUtils.isEmpty(str3)) {
                        i10 = i11;
                        copyOnWriteArrayList = copyOnWriteArrayList2;
                        j10 = jElapsedRealtime;
                        str = "c";
                        z10 = true;
                        concurrentHashMap = concurrentHashMap2;
                    } else {
                        copyOnWriteArrayList = copyOnWriteArrayList2;
                        str = "c";
                        j10 = jElapsedRealtime;
                        z10 = true;
                        concurrentHashMap = concurrentHashMap2;
                        i10 = i11;
                        B8.a aVar2 = new B8.a(str3, i11, cVar, cVar.f519b, aVar.f551b, cVar.f518a, aVar.f552c);
                        Future futureSubmit = executorService.submit(new f(aVar2.f508b, aVar2.f510d, aVar2.f509c, aVar2.f511e, aVar2.f512f, aVar2.f513g, aVar2.f514h));
                        concurrentHashMap.put(str3, futureSubmit);
                        try {
                            d dVar3 = (d) futureSubmit.get(cVar.f528k, TimeUnit.SECONDS);
                            if (dVar3 != null) {
                                try {
                                    if (!dVar3.c()) {
                                        if (dVar3.b()) {
                                        }
                                    }
                                    Logger.i(str, "grs request return body is not null and is OK.");
                                    dVar2 = dVar3;
                                } catch (InterruptedException e10) {
                                    e = e10;
                                    dVar2 = dVar3;
                                    Logger.w(str, "the current thread was interrupted while waiting", e);
                                } catch (CancellationException unused) {
                                    dVar2 = dVar3;
                                    Logger.i(str, "{requestServer} the computation was cancelled");
                                } catch (ExecutionException e11) {
                                    e = e11;
                                    dVar2 = dVar3;
                                    Logger.w(str, "the computation threw an ExecutionException", e);
                                } catch (TimeoutException unused2) {
                                    dVar2 = dVar3;
                                    Logger.w(str, "the wait timed out");
                                }
                                z11 = true;
                                if (z11) {
                                    Logger.v(str, "needBreak is true so need break current circulation");
                                    break;
                                }
                                i11 = i10 + 1;
                                aVar = this;
                                copyOnWriteArrayList2 = copyOnWriteArrayList;
                                jElapsedRealtime = j10;
                            }
                            dVar2 = dVar3;
                        } catch (InterruptedException e12) {
                            e = e12;
                        } catch (CancellationException unused3) {
                        } catch (ExecutionException e13) {
                            e = e13;
                        } catch (TimeoutException unused4) {
                        }
                    }
                    z11 = false;
                    if (z11) {
                        Logger.v(str, "needBreak is true so need break current circulation");
                        break;
                    }
                    i11 = i10 + 1;
                    aVar = this;
                    copyOnWriteArrayList2 = copyOnWriteArrayList;
                    jElapsedRealtime = j10;
                }
                dVar = dVar2;
                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                    if (dVar != null && (dVar.c() || dVar.b())) {
                        break;
                    }
                    try {
                        dVar = (d) ((Future) entry.getValue()).get(40000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException e14) {
                        e = e14;
                        str2 = "{checkResponse} when check result, find InterruptedException, check others";
                        Logger.w(str, str2, e);
                    } catch (CancellationException unused5) {
                        Logger.i(str, "{checkResponse} when check result, find CancellationException, check others");
                    } catch (ExecutionException e15) {
                        e = e15;
                        str2 = "{checkResponse} when check result, find ExecutionException, check others";
                        Logger.w(str, str2, e);
                    } catch (TimeoutException unused6) {
                        Logger.w(str, "{checkResponse} when check result, find TimeoutException, cancel current request task");
                        if (!((Future) entry.getValue()).isCancelled()) {
                            ((Future) entry.getValue()).cancel(z10);
                        }
                    }
                }
                Logger.i(str, "use 2.0 interface return http's code is：{%d}", Integer.valueOf(dVar == null ? 0 : dVar.f531c));
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - j10;
                CopyOnWriteArrayList copyOnWriteArrayList3 = cVar.f523f;
                ArrayList arrayList = new ArrayList(copyOnWriteArrayList3);
                JSONArray jSONArray = cVar.f524g;
                Context context = cVar.f519b;
                if (context != null && arrayList.size() > 0 && HianalyticsHelper.getInstance().isEnableReport(context)) {
                    HianalyticsHelper.getInstance().getReportExecutor().submit(new e(jElapsedRealtime2, arrayList, jSONArray));
                }
                copyOnWriteArrayList3.clear();
            }
            return dVar;
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ D8.c f554a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f555b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p405z8.c f556c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f557d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p389y8.b f558e;

        public b(D8.c cVar, String str, p405z8.c cVar2, int i10, p389y8.b bVar) {
            this.f554a = cVar;
            this.f555b = str;
            this.f556c = cVar2;
            this.f557d = i10;
            this.f558e = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            d dVarA = g.this.a(this.f554a, this.f555b, this.f556c, this.f557d);
            p389y8.b bVar = this.f558e;
            if (bVar != null) {
                if (dVarA == null) {
                    Logger.v("RequestController", "GrsResponse is null");
                    bVar.a();
                } else {
                    Logger.v("RequestController", "GrsResponse is not null");
                    bVar.a(dVarA);
                }
            }
        }
    }

    public static void c(String str) {
        synchronized (f548d) {
            f547c.remove(str);
        }
    }

    public final d a(D8.c cVar, String str, p405z8.c cVar2, int i10) {
        Future<d> futureSubmit;
        String str2;
        String str3;
        Logger.d("RequestController", "request to server with service name is: " + str);
        String grsParasKey = cVar.f1179a.getGrsParasKey(true, true, cVar.f1180b);
        Logger.v("RequestController", "request spUrlKey: " + grsParasKey);
        synchronized (f548d) {
            try {
                if (!NetworkUtil.isNetworkAvailable(cVar.f1180b)) {
                    return null;
                }
                E8.b.a aVarA = E8.b.a(grsParasKey);
                ConcurrentHashMap concurrentHashMap = f547c;
                D8.b bVar = (D8.b) concurrentHashMap.get(grsParasKey);
                if (bVar != null && SystemClock.elapsedRealtime() - bVar.f1178b <= 300000) {
                    futureSubmit = bVar.f1177a;
                } else {
                    if (aVarA != null && SystemClock.elapsedRealtime() - aVarA.f1673b <= aVarA.f1672a) {
                        return null;
                    }
                    Logger.d("RequestController", "hitGrsRequestBean == null or request block is released.");
                    futureSubmit = f546b.submit(new a(cVar, str, cVar2));
                    concurrentHashMap.put(grsParasKey, new D8.b(futureSubmit));
                }
                if (i10 == -1) {
                    D8.d dVarA = C8.a.a(cVar.f1180b);
                    i10 = dVarA != null ? dVarA.f1184c : 10;
                }
                Logger.i("RequestController", "use grsQueryTimeout %d", Integer.valueOf(i10));
                try {
                    return futureSubmit.get(i10, TimeUnit.SECONDS);
                } catch (InterruptedException e10) {
                    e = e10;
                    str2 = "RequestController";
                    str3 = "when check result, find InterruptedException, check others";
                    Logger.w(str2, str3, e);
                    return null;
                } catch (CancellationException e11) {
                    e = e11;
                    str2 = "RequestController";
                    str3 = "when check result, find CancellationException, check others";
                    Logger.w(str2, str3, e);
                    return null;
                } catch (ExecutionException e12) {
                    e = e12;
                    str2 = "RequestController";
                    str3 = "when check result, find ExecutionException, check others";
                    Logger.w(str2, str3, e);
                    return null;
                } catch (TimeoutException e13) {
                    e = e13;
                    str2 = "RequestController";
                    str3 = "when check result, find TimeoutException, check others";
                    Logger.w(str2, str3, e);
                    return null;
                } catch (Exception e14) {
                    e = e14;
                    str2 = "RequestController";
                    str3 = "when check result, find Other Exception, check others";
                    Logger.w(str2, str3, e);
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(D8.c cVar, p389y8.b bVar, String str, p405z8.c cVar2, int i10) {
        f546b.execute(new b(cVar, str, cVar2, i10, bVar));
    }
}
