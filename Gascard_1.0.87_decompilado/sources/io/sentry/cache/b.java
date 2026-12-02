package io.sentry.cache;

import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.SentryAndroidOptions;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f9815a = Charset.forName("UTF-8");

    public static void a(SentryAndroidOptions sentryAndroidOptions, String str, String str2) {
        File b6 = b(str, sentryAndroidOptions);
        if (b6 == null) {
            sentryAndroidOptions.getLogger().r(SentryLevel.INFO, "Cache dir is not set, cannot delete from scope cache", new Object[0]);
            return;
        }
        File file = new File(b6, str2);
        sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "Deleting %s from scope cache", str2);
        if (!file.delete()) {
            sentryAndroidOptions.getLogger().r(SentryLevel.INFO, "Failed to delete: %s", file.getAbsolutePath());
        }
    }

    public static File b(String str, SentryOptions sentryOptions) {
        String cacheDirPath = sentryOptions.getCacheDirPath();
        if (cacheDirPath == null) {
            return null;
        }
        File file = new File(cacheDirPath, str);
        file.mkdirs();
        return file;
    }

    public static Object c(SentryOptions sentryOptions, String str, String str2, Class cls) {
        File b6 = b(str, sentryOptions);
        if (b6 == null) {
            sentryOptions.getLogger().r(SentryLevel.INFO, "Cache dir is not set, cannot read from scope cache", new Object[0]);
            return null;
        }
        File file = new File(b6, str2);
        if (file.exists()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), f9815a));
                try {
                    Object a6 = sentryOptions.getSerializer().a(bufferedReader, cls);
                    bufferedReader.close();
                    return a6;
                } finally {
                }
            } catch (Throwable th) {
                sentryOptions.getLogger().C(SentryLevel.ERROR, th, "Error reading entity from scope cache: %s", str2);
                return null;
            }
        }
        sentryOptions.getLogger().r(SentryLevel.DEBUG, "No entry stored for %s", str2);
        return null;
    }

    public static void d(SentryOptions sentryOptions, Object obj, String str, String str2) {
        File b6 = b(str, sentryOptions);
        if (b6 == null) {
            sentryOptions.getLogger().r(SentryLevel.INFO, "Cache dir is not set, cannot store in scope cache", new Object[0]);
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(b6, str2));
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, f9815a));
                try {
                    sentryOptions.getSerializer().b(obj, bufferedWriter);
                    bufferedWriter.close();
                    fileOutputStream.close();
                } finally {
                }
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            sentryOptions.getLogger().C(SentryLevel.ERROR, th3, "Error persisting entity: %s", str2);
        }
    }
}
