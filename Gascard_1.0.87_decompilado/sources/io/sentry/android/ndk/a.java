package io.sentry.android.ndk;

import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.IDebugImagesLoader;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.ndk.NativeModuleListLoader;
import io.sentry.protocol.DebugImage;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements IDebugImagesLoader {

    /* renamed from: M, reason: collision with root package name */
    public static volatile ArrayList f9465M;

    /* renamed from: Q, reason: collision with root package name */
    public static final AutoClosableReentrantLock f9466Q = new Object();

    /* renamed from: H, reason: collision with root package name */
    public final SentryOptions f9467H;

    /* renamed from: L, reason: collision with root package name */
    public final NativeModuleListLoader f9468L;

    public a(SentryAndroidOptions sentryAndroidOptions, NativeModuleListLoader nativeModuleListLoader) {
        this.f9467H = sentryAndroidOptions;
        this.f9468L = nativeModuleListLoader;
    }

    public static HashSet a(List list, Set set) {
        DebugImage debugImage;
        long j;
        HashSet hashSet = new HashSet();
        int i6 = 0;
        while (i6 < list.size()) {
            DebugImage debugImage2 = (DebugImage) list.get(i6);
            i6++;
            String str = null;
            if (i6 < list.size()) {
                debugImage = (DebugImage) list.get(i6);
            } else {
                debugImage = null;
            }
            if (debugImage != null) {
                str = debugImage.getImageAddr();
            }
            Iterator it = set.iterator();
            while (true) {
                if (it.hasNext()) {
                    try {
                        long parseLong = Long.parseLong(((String) it.next()).replace("0x", ""), 16);
                        String imageAddr = debugImage2.getImageAddr();
                        if (imageAddr != null) {
                            long parseLong2 = Long.parseLong(imageAddr.replace("0x", ""), 16);
                            Long imageSize = debugImage2.getImageSize();
                            if (imageSize != null) {
                                j = imageSize.longValue() + parseLong2;
                            } else if (str != null) {
                                j = Long.parseLong(str.replace("0x", ""), 16);
                            } else {
                                j = Long.MAX_VALUE;
                            }
                            if (parseLong >= parseLong2 && parseLong < j) {
                                hashSet.add(debugImage2);
                                break;
                            }
                        } else {
                            continue;
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        return hashSet;
    }

    @Override // io.sentry.android.core.IDebugImagesLoader
    public final Set c(Set set) {
        AutoClosableReentrantLock autoClosableReentrantLock = f9466Q;
        autoClosableReentrantLock.a();
        try {
            List d6 = d();
            if (d6 == null) {
                autoClosableReentrantLock.close();
                return null;
            }
            if (set.isEmpty()) {
                autoClosableReentrantLock.close();
                return null;
            }
            HashSet a6 = a(d6, set);
            if (a6.isEmpty()) {
                this.f9467H.getLogger().r(SentryLevel.WARNING, "No debug images found for any of the %d addresses.", Integer.valueOf(set.size()));
                autoClosableReentrantLock.close();
                return null;
            }
            autoClosableReentrantLock.close();
            return a6;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.android.core.IDebugImagesLoader
    public final List d() {
        AutoClosableReentrantLock autoClosableReentrantLock = f9466Q;
        autoClosableReentrantLock.a();
        try {
            if (f9465M == null) {
                try {
                    this.f9468L.getClass();
                    io.sentry.ndk.DebugImage[] nativeLoadModuleList = NativeModuleListLoader.nativeLoadModuleList();
                    if (nativeLoadModuleList != null) {
                        f9465M = new ArrayList(nativeLoadModuleList.length);
                        for (io.sentry.ndk.DebugImage debugImage : nativeLoadModuleList) {
                            DebugImage debugImage2 = new DebugImage();
                            debugImage2.setCodeFile(debugImage.getCodeFile());
                            debugImage2.setDebugFile(debugImage.getDebugFile());
                            debugImage2.setUuid(debugImage.getUuid());
                            debugImage2.setType(debugImage.getType());
                            debugImage2.setDebugId(debugImage.getDebugId());
                            debugImage2.setCodeId(debugImage.getCodeId());
                            debugImage2.setImageAddr(debugImage.getImageAddr());
                            debugImage2.setImageSize(debugImage.getImageSize());
                            debugImage2.setArch(debugImage.getArch());
                            f9465M.add(debugImage2);
                        }
                        this.f9467H.getLogger().r(SentryLevel.DEBUG, "Debug images loaded: %d", Integer.valueOf(f9465M.size()));
                    }
                } catch (Throwable th) {
                    this.f9467H.getLogger().C(SentryLevel.ERROR, th, "Failed to load debug images.", new Object[0]);
                }
            }
            autoClosableReentrantLock.close();
            return f9465M;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}
