package n1;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import t1.e;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class b {

    /* renamed from: c, reason: collision with root package name */
    private static final Lock f13890c = new ReentrantLock();

    /* renamed from: d, reason: collision with root package name */
    private static b f13891d;

    /* renamed from: a, reason: collision with root package name */
    private final Lock f13892a = new ReentrantLock();

    /* renamed from: b, reason: collision with root package name */
    private final SharedPreferences f13893b;

    b(Context context) {
        this.f13893b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public static b a(Context context) {
        e.m(context);
        Lock lock = f13890c;
        lock.lock();
        try {
            if (f13891d == null) {
                f13891d = new b(context.getApplicationContext());
            }
            b bVar = f13891d;
            lock.unlock();
            return bVar;
        } catch (Throwable th) {
            f13890c.unlock();
            throw th;
        }
    }

    private static final String d(String str, String str2) {
        return str + ":" + str2;
    }

    public GoogleSignInAccount b() {
        String c7;
        String c8 = c("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(c8) && (c7 = c(d("googleSignInAccount", c8))) != null) {
            try {
                return GoogleSignInAccount.D0(c7);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    protected final String c(String str) {
        this.f13892a.lock();
        try {
            return this.f13893b.getString(str, null);
        } finally {
            this.f13892a.unlock();
        }
    }
}
