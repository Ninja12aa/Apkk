package C5;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: b, reason: collision with root package name */
    public static final long f1141b = TimeUnit.HOURS.toSeconds(1);

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f1142c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* renamed from: d, reason: collision with root package name */
    public static l f1143d;

    /* renamed from: a, reason: collision with root package name */
    public final i4.e f1144a;

    public l(i4.e eVar) {
        this.f1144a = eVar;
    }

    public final boolean a(D5.b bVar) {
        if (TextUtils.isEmpty(bVar.f1520c)) {
            return true;
        }
        long j9 = bVar.f1523f + bVar.f1522e;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f1144a.getClass();
        return j9 < timeUnit.toSeconds(System.currentTimeMillis()) + f1141b;
    }
}
