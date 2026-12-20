package E8;

import com.huawei.hms.framework.common.Logger;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f1671a = new ConcurrentHashMap(16);

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f1672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f1673b;

        public a(long j10, long j11) {
            this.f1672a = j10;
            this.f1673b = j11;
        }
    }

    public static a a(String str) {
        StringBuilder sb2 = new StringBuilder("map size of get is before: ");
        ConcurrentHashMap concurrentHashMap = f1671a;
        sb2.append(concurrentHashMap.size());
        Logger.v("RequestUtil", sb2.toString());
        a aVar = (a) concurrentHashMap.get(str);
        Logger.v("RequestUtil", "map size of get is after: " + concurrentHashMap.size());
        return aVar;
    }

    public static void b(String str, a aVar) {
        StringBuilder sb2 = new StringBuilder("map size of put is before: ");
        ConcurrentHashMap concurrentHashMap = f1671a;
        sb2.append(concurrentHashMap.size());
        Logger.v("RequestUtil", sb2.toString());
        concurrentHashMap.put(str, aVar);
        Logger.v("RequestUtil", "map size of put is after: " + concurrentHashMap.size());
    }
}
