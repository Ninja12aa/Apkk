package O7;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f5532b = TimeUnit.HOURS.toSeconds(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f5533c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static k f5534d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S7.a f5535a;

    private k(S7.a aVar) {
        this.f5535a = aVar;
    }

    public static k a() {
        S7.b bVarA = S7.b.a();
        if (f5534d == null) {
            f5534d = new k(bVarA);
        }
        return f5534d;
    }

    public final boolean b(@NonNull com.google.firebase.installations.local.b bVar) {
        if (TextUtils.isEmpty(bVar.a())) {
            return true;
        }
        long jB = bVar.b() + bVar.g();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ((S7.b) this.f5535a).getClass();
        return jB < timeUnit.toSeconds(System.currentTimeMillis()) + f5532b;
    }
}
