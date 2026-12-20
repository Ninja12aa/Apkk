package N8;

import android.content.Context;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtils;
import java.util.Map;

/* JADX INFO: compiled from: HiAnalyticsUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f5088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f5089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f5090c;

    public a(HiAnalyticsUtils hiAnalyticsUtils, Context context, String str, Map map) {
        this.f5088a = context;
        this.f5089b = str;
        this.f5090c = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HiAnalyticsUtils.getInstance().onEvent(this.f5088a, this.f5089b, this.f5090c);
    }
}
