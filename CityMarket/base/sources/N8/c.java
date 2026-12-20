package N8;

import android.content.Context;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtils;
import java.util.Map;

/* JADX INFO: compiled from: HiAnalyticsUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f5094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f5095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f5096c;

    public c(HiAnalyticsUtils hiAnalyticsUtils, Context context, String str, Map map) {
        this.f5094a = context;
        this.f5095b = str;
        this.f5096c = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HiAnalyticsUtils.getInstance().onNewEvent(this.f5094a, this.f5095b, this.f5096c);
    }
}
