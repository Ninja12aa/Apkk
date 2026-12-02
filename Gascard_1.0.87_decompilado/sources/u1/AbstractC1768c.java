package u1;

import android.preference.PreferenceManager;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1768c {

    /* renamed from: a, reason: collision with root package name */
    public static final ReentrantReadWriteLock f13435a = new ReentrantReadWriteLock();

    /* renamed from: b, reason: collision with root package name */
    public static String f13436b;

    /* renamed from: c, reason: collision with root package name */
    public static volatile boolean f13437c;

    public static void a() {
        if (f13437c) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f13435a;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (!f13437c) {
                f13436b = PreferenceManager.getDefaultSharedPreferences(t1.s.a()).getString("com.facebook.appevents.AnalyticsUserIDStore.userID", null);
                f13437c = true;
            }
            reentrantReadWriteLock.writeLock().unlock();
        } catch (Throwable th) {
            f13435a.writeLock().unlock();
            throw th;
        }
    }
}
