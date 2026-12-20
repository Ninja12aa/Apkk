package p050d2;

import androidx.annotation.NonNull;
import java.util.Map;

/* JADX INFO: compiled from: ForegroundNotificationOptions.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f26386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final String f26387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final String f26388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final a f26389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f26390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f26391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f26392g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f26393h;

    private d(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull a aVar, boolean z10, boolean z11, boolean z12, Integer num) {
        this.f26386a = str;
        this.f26387b = str2;
        this.f26388c = str3;
        this.f26389d = aVar;
        this.f26390e = z10;
        this.f26391f = z11;
        this.f26392g = z12;
        this.f26393h = num;
    }

    public static d a(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        a aVarA = a.a((Map) map.get("notificationIcon"));
        String str = (String) map.get("notificationTitle");
        String str2 = (String) map.get("notificationChannelName");
        String str3 = (String) map.get("notificationText");
        Boolean bool = (Boolean) map.get("enableWifiLock");
        Boolean bool2 = (Boolean) map.get("enableWakeLock");
        Boolean bool3 = (Boolean) map.get("setOngoing");
        Object obj = map.get("color");
        return new d(str, str3, str2, aVarA, bool.booleanValue(), bool2.booleanValue(), bool3.booleanValue(), obj != null ? Integer.valueOf(((Number) obj).intValue()) : null);
    }
}
