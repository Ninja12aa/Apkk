package n1;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import t1.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b {

    /* renamed from: c, reason: collision with root package name */
    private static final Lock f13893c = new ReentrantLock();

    /* renamed from: d, reason: collision with root package name */
    private static b f13894d;

    /* renamed from: a, reason: collision with root package name */
    private final Lock f13895a = new ReentrantLock();

    /* renamed from: b, reason: collision with root package name */
    private final SharedPreferences f13896b;

    b(Context context) {
        this.f13896b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public static b a(Context context) {
        e.m(context);
        Lock lock = f13893c;
        lock.lock();
        try {
            if (f13894d == null) {
                f13894d = new b(context.getApplicationContext());
            }
            b bVar = f13894d;
            lock.unlock();
            return bVar;
        } catch (Throwable th) {
            f13893c.unlock();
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
        this.f13895a.lock();
        try {
            return this.f13896b.getString(str, null);
        } finally {
            this.f13895a.unlock();
        }
    }
}
