package I3;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: b, reason: collision with root package name */
    public static final long f1501b = TimeUnit.HOURS.toSeconds(1);

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f1502c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* renamed from: d, reason: collision with root package name */
    public static l f1503d;

    /* renamed from: a, reason: collision with root package name */
    public final io.sentry.util.g f1504a;

    public l(io.sentry.util.g gVar) {
        this.f1504a = gVar;
    }

    public final boolean a(J3.a aVar) {
        if (!TextUtils.isEmpty(aVar.f1571c)) {
            long j = aVar.f1574f + aVar.f1573e;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.f1504a.getClass();
            if (j < timeUnit.toSeconds(System.currentTimeMillis()) + f1501b) {
                return true;
            }
            return false;
        }
        return true;
    }
}
