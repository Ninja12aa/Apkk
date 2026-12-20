package N8;

import android.content.Context;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtils;
import java.util.Map;

/* JADX INFO: compiled from: HiAnalyticsUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f5104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f5105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f5106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5107d;

    public f(HiAnalyticsUtils hiAnalyticsUtils, Context context, String str, Map map, int i10) {
        this.f5104a = context;
        this.f5105b = str;
        this.f5106c = map;
        this.f5107d = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HiAnalyticsUtils.getInstance().onReport(this.f5104a, this.f5105b, this.f5106c, this.f5107d);
    }
}
