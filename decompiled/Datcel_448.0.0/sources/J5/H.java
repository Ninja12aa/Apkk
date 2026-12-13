package J5;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class H {

    /* renamed from: c, reason: collision with root package name */
    public static WeakReference f3850c;

    /* renamed from: a, reason: collision with root package name */
    public C4.k f3851a;

    /* renamed from: b, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f3852b;

    public H(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f3852b = scheduledThreadPoolExecutor;
    }

    public final synchronized G a() {
        String str;
        G g2;
        C4.k kVar = this.f3851a;
        synchronized (((ArrayDeque) kVar.f1099d)) {
            str = (String) ((ArrayDeque) kVar.f1099d).peek();
        }
        Pattern pattern = G.f3846d;
        g2 = null;
        if (!TextUtils.isEmpty(str)) {
            String[] split = str.split("!", -1);
            if (split.length == 2) {
                g2 = new G(split[0], split[1]);
            }
        }
        return g2;
    }
}
