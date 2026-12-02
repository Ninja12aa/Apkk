package io.sentry.android.core.anr;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f9078a = new AtomicBoolean(true);

    /* renamed from: b, reason: collision with root package name */
    public static final Object f9079b = new Object();

    public static boolean a(File file) {
        File file2 = new File(file, "anr_profile_old");
        if (!file2.exists()) {
            return true;
        }
        return file2.delete();
    }

    public static void b(File file) {
        AtomicBoolean atomicBoolean = f9078a;
        if (atomicBoolean.get()) {
            synchronized (f9079b) {
                try {
                    if (!atomicBoolean.get()) {
                        return;
                    }
                    File file2 = new File(file, "anr_profile");
                    File file3 = new File(file, "anr_profile_old");
                    try {
                        file3.delete();
                    } catch (Throwable unused) {
                    }
                    try {
                        file2.renameTo(file3);
                    } catch (Throwable unused2) {
                    }
                    f9078a.set(false);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
