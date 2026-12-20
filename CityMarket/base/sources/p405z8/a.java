package p405z8;

import B8.d;
import B8.g;
import D8.c;
import android.content.Context;
import android.text.TextUtils;
import androidx.camera.camera2.pipe.internal.j;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f38278e = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f38279a = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f38280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f38281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f38282d;

    public a(c cVar, c cVar2, g gVar) {
        this.f38281c = cVar2;
        this.f38280b = cVar;
        this.f38282d = gVar;
        gVar.f549a = this;
    }

    public final void a(GrsBaseInfo grsBaseInfo, d dVar, Context context, c cVar) {
        String strA;
        if (dVar.f536h == 2) {
            Logger.w("a", "update cache from server failed");
            return;
        }
        int size = cVar.f1181c.size();
        ConcurrentHashMap concurrentHashMap = f38278e;
        c cVar2 = this.f38280b;
        if (size == 0) {
            String grsParasKey = grsBaseInfo.getGrsParasKey(true, true, context);
            if (dVar.b()) {
                strA = cVar2.a(grsParasKey, "");
            } else {
                cVar2.c(grsParasKey, dVar.f535g);
                strA = dVar.f535g;
            }
            concurrentHashMap.put(grsParasKey, p389y8.a.d(strA));
            if (!TextUtils.isEmpty(dVar.f540l)) {
                cVar2.c(j.l(grsParasKey, "ETag"), dVar.f540l);
            }
            cVar2.c(j.l(grsParasKey, CrashHianalyticsData.TIME), dVar.f538j);
            this.f38279a.put(grsParasKey, Long.valueOf(Long.parseLong(dVar.f538j)));
        } else {
            cVar2.c("geoipCountryCode", dVar.f535g);
            cVar2.c("geoipCountryCodetime", dVar.f538j);
        }
        Logger.d("a", "Cache size is: " + concurrentHashMap.size());
    }
}
