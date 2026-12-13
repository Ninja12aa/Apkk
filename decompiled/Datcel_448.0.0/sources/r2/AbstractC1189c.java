package r2;

import android.preference.PreferenceManager;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: r2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1189c {

    /* renamed from: a, reason: collision with root package name */
    public static final ReentrantReadWriteLock f15672a = new ReentrantReadWriteLock();

    /* renamed from: b, reason: collision with root package name */
    public static String f15673b;

    /* renamed from: c, reason: collision with root package name */
    public static volatile boolean f15674c;

    public static void a() {
        if (f15674c) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f15672a;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (!f15674c) {
                f15673b = PreferenceManager.getDefaultSharedPreferences(q2.s.a()).getString("com.facebook.appevents.AnalyticsUserIDStore.userID", null);
                f15674c = true;
            }
            reentrantReadWriteLock.writeLock().unlock();
        } catch (Throwable th) {
            f15672a.writeLock().unlock();
            throw th;
        }
    }
}
