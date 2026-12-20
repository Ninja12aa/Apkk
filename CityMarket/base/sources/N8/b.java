package N8;

import android.content.Context;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtils;

/* JADX INFO: compiled from: HiAnalyticsUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f5091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f5092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f5093c;

    public b(HiAnalyticsUtils hiAnalyticsUtils, Context context, String str, String str2) {
        this.f5091a = context;
        this.f5092b = str;
        this.f5093c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HiAnalyticsUtils.getInstance().onEvent2(this.f5091a, this.f5092b, this.f5093c);
    }
}
