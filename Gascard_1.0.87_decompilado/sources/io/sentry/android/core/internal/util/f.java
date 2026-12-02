package io.sentry.android.core.internal.util;

import io.sentry.util.AutoClosableReentrantLock;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: c, reason: collision with root package name */
    public static final f f9266c = new f();

    /* renamed from: a, reason: collision with root package name */
    public final AutoClosableReentrantLock f9267a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f9268b = new ArrayList();

    public final ArrayList a() {
        ArrayList arrayList = this.f9268b;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9267a;
        autoClosableReentrantLock.a();
        try {
            if (!arrayList.isEmpty()) {
                autoClosableReentrantLock.close();
                return arrayList;
            }
            File[] listFiles = new File("/sys/devices/system/cpu").listFiles();
            if (listFiles == null) {
                ArrayList arrayList2 = new ArrayList();
                autoClosableReentrantLock.close();
                return arrayList2;
            }
            for (File file : listFiles) {
                if (file.getName().matches("cpu[0-9]+")) {
                    try {
                        String r6 = io.sentry.util.a.r(new File(file, "cpufreq/cpuinfo_max_freq"));
                        if (r6 != null) {
                            arrayList.add(Integer.valueOf((int) (Long.parseLong(r6.trim()) / 1000)));
                        }
                    } catch (IOException | NumberFormatException unused) {
                    }
                }
            }
            autoClosableReentrantLock.close();
            return arrayList;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
