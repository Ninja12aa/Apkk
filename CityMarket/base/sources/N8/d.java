package N8;

import android.content.Context;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtils;
import java.util.Map;

/* JADX INFO: compiled from: HiAnalyticsUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f5097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f5098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f5099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5100d;

    public d(HiAnalyticsUtils hiAnalyticsUtils, Context context, String str, Map map, int i10) {
        this.f5097a = context;
        this.f5098b = str;
        this.f5099c = map;
        this.f5100d = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HiAnalyticsUtils.getInstance().onNewEvent(this.f5097a, this.f5098b, this.f5099c, this.f5100d);
    }
}
