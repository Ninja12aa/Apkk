package io.sentry.internal.modules;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class c implements IModulesLoader {

    /* renamed from: d, reason: collision with root package name */
    public static final Charset f9946d = Charset.forName("UTF-8");

    /* renamed from: a, reason: collision with root package name */
    public final ILogger f9947a;

    /* renamed from: b, reason: collision with root package name */
    public final AutoClosableReentrantLock f9948b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public volatile Map f9949c = null;

    /* JADX WARN: Type inference failed for: r0v0, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public c(ILogger iLogger) {
        this.f9947a = iLogger;
    }

    @Override // io.sentry.internal.modules.IModulesLoader
    public final Map a() {
        if (this.f9949c == null) {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f9948b;
            autoClosableReentrantLock.a();
            try {
                if (this.f9949c == null) {
                    this.f9949c = b();
                }
                autoClosableReentrantLock.close();
            } catch (Throwable th) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        return this.f9949c;
    }

    public abstract Map b();

    public final TreeMap c(InputStream inputStream) {
        ILogger iLogger = this.f9947a;
        TreeMap treeMap = new TreeMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, f9946d));
            try {
                for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                    int lastIndexOf = readLine.lastIndexOf(58);
                    treeMap.put(readLine.substring(0, lastIndexOf), readLine.substring(lastIndexOf + 1));
                }
                iLogger.r(SentryLevel.DEBUG, "Extracted %d modules from resources.", Integer.valueOf(treeMap.size()));
                bufferedReader.close();
                return treeMap;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e5) {
            iLogger.E(SentryLevel.ERROR, "Error extracting modules.", e5);
            return treeMap;
        } catch (RuntimeException e6) {
            iLogger.C(SentryLevel.ERROR, e6, "%s file is malformed.", "sentry-external-modules.txt");
            return treeMap;
        }
    }
}
