package io.sentry.internal.modules;

import android.content.Context;
import androidx.lifecycle.G;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.android.core.SentryAndroidOptions;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e extends c {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9951e = 1;

    /* renamed from: f, reason: collision with root package name */
    public final Object f9952f;

    public e(List list, ILogger iLogger) {
        super(iLogger);
        this.f9952f = list;
    }

    @Override // io.sentry.internal.modules.c
    public final Map b() {
        switch (this.f9951e) {
            case 0:
                ILogger iLogger = this.f9947a;
                TreeMap treeMap = new TreeMap();
                try {
                    InputStream resourceAsStream = ((ClassLoader) this.f9952f).getResourceAsStream("sentry-external-modules.txt");
                    try {
                        if (resourceAsStream == null) {
                            iLogger.r(SentryLevel.INFO, "%s file was not found.", "sentry-external-modules.txt");
                            if (resourceAsStream != null) {
                                resourceAsStream.close();
                            }
                        } else {
                            TreeMap c6 = c(resourceAsStream);
                            resourceAsStream.close();
                            treeMap = c6;
                        }
                    } catch (Throwable th) {
                        if (resourceAsStream != null) {
                            try {
                                resourceAsStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (IOException e5) {
                    iLogger.E(SentryLevel.INFO, "Access to resources failed.", e5);
                } catch (SecurityException e6) {
                    iLogger.E(SentryLevel.INFO, "Access to resources denied.", e6);
                }
                return treeMap;
            case 1:
                ILogger iLogger2 = this.f9947a;
                TreeMap treeMap2 = new TreeMap();
                try {
                    InputStream open = ((Context) this.f9952f).getAssets().open("sentry-external-modules.txt");
                    try {
                        TreeMap c7 = c(open);
                        if (open != null) {
                            open.close();
                        }
                        return c7;
                    } finally {
                    }
                } catch (FileNotFoundException unused) {
                    iLogger2.r(SentryLevel.INFO, "%s file was not found.", "sentry-external-modules.txt");
                    return treeMap2;
                } catch (IOException e7) {
                    iLogger2.E(SentryLevel.ERROR, "Error extracting modules.", e7);
                    return treeMap2;
                }
            default:
                TreeMap treeMap3 = new TreeMap();
                Iterator it = ((List) this.f9952f).iterator();
                while (it.hasNext()) {
                    Map a6 = ((IModulesLoader) it.next()).a();
                    if (a6 != null) {
                        treeMap3.putAll(a6);
                    }
                }
                return treeMap3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ILogger iLogger) {
        super(iLogger);
        ClassLoader classLoader = e.class.getClassLoader();
        this.f9952f = io.sentry.util.a.d(classLoader);
    }

    public e(Context context, SentryAndroidOptions sentryAndroidOptions) {
        super(sentryAndroidOptions.getLogger());
        Context applicationContext = context.getApplicationContext();
        this.f9952f = applicationContext != null ? applicationContext : context;
        try {
            sentryAndroidOptions.getExecutorService().submit(new G(19, this));
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "AssetsModulesLoader submit failed", th);
        }
    }
}
