package p195m5;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ReentrantLock f33382c = new ReentrantLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static a f33383d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantLock f33384a = new ReentrantLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f33385b;

    public a(Context context) {
        this.f33385b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public final String a(@NonNull String str) {
        ReentrantLock reentrantLock = this.f33384a;
        reentrantLock.lock();
        try {
            return this.f33385b.getString(str, null);
        } finally {
            reentrantLock.unlock();
        }
    }
}
