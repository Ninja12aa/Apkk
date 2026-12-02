package io.sentry.util;

import B.AbstractC0025m0;
import com.google.android.libraries.barhopper.RecognitionOptions;
import io.sentry.C1149d1;
import io.sentry.C1182u0;
import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.TracesSamplingDecision;
import io.sentry.android.core.X;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f10395a = new String[0];

    public static void a(String str) {
        C1149d1.d().a(str);
    }

    public static TracesSamplingDecision b(TracesSamplingDecision tracesSamplingDecision) {
        if (tracesSamplingDecision.f8748c != null) {
            return tracesSamplingDecision;
        }
        return new TracesSamplingDecision(tracesSamplingDecision.f8746a, tracesSamplingDecision.f8747b, c(tracesSamplingDecision.f8746a, null, tracesSamplingDecision.f8747b), tracesSamplingDecision.f8749d, tracesSamplingDecision.f8750e);
    }

    public static Double c(Boolean bool, Double d6, Double d7) {
        if (d6 != null) {
            return d6;
        }
        double c6 = n.a().c();
        if (d7 != null && bool != null) {
            if (bool.booleanValue()) {
                return Double.valueOf(d7.doubleValue() * c6);
            }
            return Double.valueOf(((1.0d - d7.doubleValue()) * c6) + d7.doubleValue());
        }
        return Double.valueOf(c6);
    }

    public static ClassLoader d(ClassLoader classLoader) {
        if (classLoader == null) {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader != null) {
                return contextClassLoader;
            }
            return ClassLoader.getSystemClassLoader();
        }
        return classLoader;
    }

    public static boolean e(File file) {
        if (!file.isDirectory() && !file.mkdirs() && !file.isDirectory()) {
            return false;
        }
        return true;
    }

    public static Hint f(Object obj) {
        Hint hint = new Hint();
        hint.set("sentry:typeCheckHint", obj);
        return hint;
    }

    public static boolean g(File file) {
        if (file == null || !file.exists()) {
            return true;
        }
        if (file.isFile()) {
            return file.delete();
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return true;
        }
        for (File file2 : listFiles) {
            if (!g(file2)) {
                return false;
            }
        }
        return file.delete();
    }

    public static boolean h(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj == null || !obj.equals(obj2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static String i(String str) {
        if (!str.contains("@")) {
            return str;
        }
        String str2 = "[Filtered]";
        if (str.startsWith("@")) {
            return "[Filtered]".concat(str);
        }
        if (str.substring(0, str.indexOf(64)).contains(":")) {
            str2 = "[Filtered]:[Filtered]";
        }
        return str2 + str.substring(str.indexOf(64));
    }

    public static void j(SentryOptions sentryOptions) {
        if (sentryOptions.getProfilingTracesDirPath() != null) {
            return;
        }
        File file = new File(System.getProperty("java.io.tmpdir"), "sentry_profiling_traces");
        if (!file.mkdirs() && !file.exists()) {
            throw new IllegalArgumentException("Creating a fallback directory for profiling failed in " + file.getAbsolutePath());
        }
        sentryOptions.setProfilingTracesDirPath(file.getAbsolutePath());
    }

    public static boolean k(Hint hint, Class cls) {
        return cls.isInstance(hint.get("sentry:typeCheckHint"));
    }

    public static byte[] l(InputStream inputStream, long j) {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[RecognitionOptions.UPC_E];
                long j6 = 0;
                while (true) {
                    int read = bufferedInputStream.read(bArr);
                    if (read != -1) {
                        j6 += read;
                        if (j6 <= j) {
                            byteArrayOutputStream.write(bArr, 0, read);
                        } else {
                            throw new IOException(String.format("Reading input failed, because %d read bytes is bigger than the maximum allowed size of %d bytes.", Long.valueOf(j6), Long.valueOf(j)));
                        }
                    } else {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        bufferedInputStream.close();
                        return byteArray;
                    }
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                bufferedInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static boolean m(Hint hint) {
        return Boolean.TRUE.equals(hint.getAs("sentry:isFromHybridSdk", Boolean.class));
    }

    public static boolean n(Double d6, boolean z3) {
        if (d6 == null) {
            return z3;
        }
        if (!d6.isNaN() && d6.doubleValue() >= 0.0d && d6.doubleValue() <= 1.0d) {
            return true;
        }
        return false;
    }

    public static void o(Class cls, Object obj, ILogger iLogger) {
        String str;
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        if (obj != null) {
            str = obj.getClass().getCanonicalName();
        } else {
            str = "Hint";
        }
        iLogger.r(sentryLevel, "%s is not %s", str, cls.getCanonicalName());
    }

    public static ConcurrentHashMap p(Map map) {
        if (map != null) {
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    concurrentHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return concurrentHashMap;
        }
        return null;
    }

    public static byte[] q(String str, long j) {
        File file = new File(str);
        if (file.exists()) {
            if (file.isFile()) {
                if (file.canRead()) {
                    if (file.length() <= j) {
                        FileInputStream fileInputStream = new FileInputStream(str);
                        try {
                            BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
                            try {
                                byte[] l4 = l(bufferedInputStream, j);
                                bufferedInputStream.close();
                                fileInputStream.close();
                                return l4;
                            } finally {
                            }
                        } catch (Throwable th) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    throw new IOException(String.format("Reading file failed, because size located at '%s' with %d bytes is bigger than the maximum allowed size of %d bytes.", str, Long.valueOf(file.length()), Long.valueOf(j)));
                }
                throw new IOException(AbstractC0025m0.D("Reading the item ", str, " failed, because can't read the file."));
            }
            throw new IOException(AbstractC0025m0.D("Reading path ", str, " failed, because it's not a file."));
        }
        throw new IOException(AbstractC0025m0.D("File '", file.getName(), "' doesn't exists"));
    }

    public static String r(File file) {
        if (file.exists() && file.isFile() && file.canRead()) {
            StringBuilder sb = new StringBuilder();
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            try {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                }
                while (true) {
                    String readLine2 = bufferedReader.readLine();
                    if (readLine2 != null) {
                        sb.append("\n");
                        sb.append(readLine2);
                    } else {
                        bufferedReader.close();
                        return sb.toString();
                    }
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } else {
            return null;
        }
    }

    public static void s(String str, Object obj) {
        if (obj != null) {
        } else {
            throw new IllegalArgumentException(str);
        }
    }

    public static void t(Throwable th) {
        if (!(th instanceof VirtualMachineError) && !(th instanceof ThreadDeath) && !(th instanceof LinkageError)) {
            if (th instanceof InterruptedException) {
                Thread.currentThread().interrupt();
                return;
            }
            return;
        }
        throw ((Error) th);
    }

    public static boolean u(Hint hint) {
        if ((!io.sentry.hints.d.class.isInstance(hint.get("sentry:typeCheckHint")) && !io.sentry.hints.b.class.isInstance(hint.get("sentry:typeCheckHint"))) || X.class.isInstance(hint.get("sentry:typeCheckHint"))) {
            return true;
        }
        return false;
    }

    public static boolean v(SentryOptions sentryOptions, SentryOptions sentryOptions2, boolean z3) {
        String str;
        boolean z4 = j.f10405a;
        if (!z4 && (sentryOptions2.getVersionDetector() instanceof C1182u0)) {
            sentryOptions2.setVersionDetector(new io.flutter.plugins.googlemaps.r(sentryOptions2));
        }
        if (sentryOptions2.getVersionDetector().n()) {
            sentryOptions2.getLogger().r(SentryLevel.ERROR, "Not initializing Sentry because mixed SDK versions have been detected.", new Object[0]);
            if (z4) {
                str = "https://docs.sentry.io/platforms/android/troubleshooting/mixed-versions";
            } else {
                str = "https://docs.sentry.io/platforms/java/troubleshooting/mixed-versions";
            }
            throw new IllegalStateException(AbstractC0025m0.D("Sentry SDK has detected a mix of versions. This is not supported and likely leads to crashes. Please always use the same version of all SDK modules (dependencies). See ", str, " for more details."));
        }
        if (z3 && sentryOptions != null && !sentryOptions2.isForceInit() && sentryOptions.getInitPriority().ordinal() > sentryOptions2.getInitPriority().ordinal()) {
            return false;
        }
        return true;
    }

    public static CopyOnWriteArrayList w(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((io.sentry.internal.eventprocessor.a) it.next()).f9935H);
            }
        }
        return new CopyOnWriteArrayList(arrayList);
    }
}
