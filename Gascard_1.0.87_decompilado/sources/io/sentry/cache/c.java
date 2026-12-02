package io.sentry.cache;

import H.C0097r0;
import M1.Q;
import O2.R6;
import O2.S6;
import io.flutter.plugins.googlemaps.r;
import io.sentry.C1;
import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.ISerializer;
import io.sentry.O0;
import io.sentry.SentryEnvelope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.W0;
import io.sentry.X0;
import io.sentry.android.core.J0;
import io.sentry.clientreport.DiscardReason;
import io.sentry.e1;
import io.sentry.hints.g;
import io.sentry.hints.i;
import io.sentry.hints.j;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.LazyEvaluator;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class c extends a implements IEnvelopeCache {

    /* renamed from: d0, reason: collision with root package name */
    public static final /* synthetic */ int f9816d0 = 0;

    /* renamed from: Y, reason: collision with root package name */
    public final CountDownLatch f9817Y;

    /* renamed from: Z, reason: collision with root package name */
    public final WeakHashMap f9818Z;

    /* renamed from: a0, reason: collision with root package name */
    public final AutoClosableReentrantLock f9819a0;

    /* renamed from: b0, reason: collision with root package name */
    public final AutoClosableReentrantLock f9820b0;

    /* renamed from: c0, reason: collision with root package name */
    public String f9821c0;

    /* JADX WARN: Type inference failed for: r1v2, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public c(SentryOptions sentryOptions, String str, int i6) {
        super(sentryOptions, str, i6);
        this.f9818Z = new WeakHashMap();
        this.f9819a0 = new Object();
        this.f9820b0 = new Object();
        this.f9817Y = new CountDownLatch(1);
    }

    public void C(SentryEnvelope sentryEnvelope, Hint hint) {
        j(sentryEnvelope, hint);
    }

    public boolean L(SentryEnvelope sentryEnvelope, Hint hint) {
        return j(sentryEnvelope, hint);
    }

    @Override // io.sentry.cache.IEnvelopeCache
    public final void c(SentryEnvelope sentryEnvelope) {
        io.sentry.util.a.s("Envelope is required.", sentryEnvelope);
        File g6 = g(sentryEnvelope);
        boolean delete = g6.delete();
        SentryOptions sentryOptions = this.f9811H;
        if (delete) {
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "Discarding envelope from cache: %s", g6.getAbsolutePath());
        } else {
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "Envelope was not cached or could not be deleted: %s", g6.getAbsolutePath());
        }
    }

    public final File[] f() {
        r rVar = this.f9813M;
        File file = (File) rVar.f8262H;
        if (file.isDirectory() && file.canWrite() && file.canRead()) {
            File[] listFiles = ((File) rVar.f8262H).listFiles(new Q(5));
            if (listFiles != null) {
                return listFiles;
            }
        } else {
            this.f9811H.getLogger().r(SentryLevel.ERROR, "The directory for caching files is inaccessible.: %s", file.getAbsolutePath());
        }
        return new File[0];
    }

    public final File g(SentryEnvelope sentryEnvelope) {
        String str;
        WeakHashMap weakHashMap = this.f9818Z;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9819a0;
        autoClosableReentrantLock.a();
        try {
            if (weakHashMap.containsKey(sentryEnvelope)) {
                str = (String) weakHashMap.get(sentryEnvelope);
            } else {
                String concat = S6.a().concat(".envelope");
                weakHashMap.put(sentryEnvelope, concat);
                str = concat;
            }
            File file = new File((File) this.f9813M.f8262H, str);
            autoClosableReentrantLock.close();
            return file;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void h(File file, File file2) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9820b0;
        autoClosableReentrantLock.a();
        try {
            if (!file.exists()) {
                autoClosableReentrantLock.close();
                return;
            }
            boolean exists = file2.exists();
            SentryOptions sentryOptions = this.f9811H;
            if (exists) {
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "Previous session file already exists, deleting it.", new Object[0]);
                if (!file2.delete()) {
                    sentryOptions.getLogger().r(SentryLevel.WARNING, "Unable to delete previous session file: %s", file2);
                }
            }
            sentryOptions.getLogger().r(SentryLevel.INFO, "Moving current session to previous session.", new Object[0]);
            try {
                if (!file.renameTo(file2)) {
                    sentryOptions.getLogger().r(SentryLevel.WARNING, "Unable to move current session to previous session.", new Object[0]);
                }
            } catch (Throwable th) {
                sentryOptions.getLogger().E(SentryLevel.ERROR, "Error moving current session to previous session.", th);
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final Session i(SentryEnvelope sentryEnvelope) {
        Iterable iterable = sentryEnvelope.f8666b;
        boolean hasNext = iterable.iterator().hasNext();
        SentryOptions sentryOptions = this.f9811H;
        if (hasNext) {
            W0 w02 = (W0) iterable.iterator().next();
            e1 e1Var = e1.Session;
            X0 x02 = w02.f8789a;
            if (e1Var.equals(x02.f8796X)) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(w02.g()), a.f9810X));
                    try {
                        Session session = (Session) ((ISerializer) this.f9812L.a()).a(bufferedReader, Session.class);
                        if (session == null) {
                            sentryOptions.getLogger().r(SentryLevel.ERROR, "Item of type %s returned null by the parser.", x02.f8796X);
                            bufferedReader.close();
                            return null;
                        }
                        bufferedReader.close();
                        return session;
                    } finally {
                    }
                } catch (Throwable th) {
                    sentryOptions.getLogger().E(SentryLevel.ERROR, "Item failed to process.", th);
                    return null;
                }
            }
            sentryOptions.getLogger().r(SentryLevel.INFO, "Current envelope has a different envelope type %s", x02.f8796X);
            return null;
        }
        sentryOptions.getLogger().r(SentryLevel.INFO, "Current envelope is empty.", new Object[0]);
        return null;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        SentryOptions sentryOptions = this.f9811H;
        File[] f2 = f();
        ArrayList arrayList = new ArrayList(f2.length);
        for (File file : f2) {
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    arrayList.add(((ISerializer) this.f9812L.a()).d(bufferedInputStream));
                    bufferedInputStream.close();
                } catch (Throwable th) {
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                    break;
                }
            } catch (FileNotFoundException unused) {
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "Envelope file '%s' disappeared while converting all cached files to envelopes.", file.getAbsolutePath());
            } catch (IOException e5) {
                sentryOptions.getLogger().E(SentryLevel.ERROR, "Error while reading cached envelope from file " + file.getAbsolutePath(), e5);
            }
        }
        return arrayList.iterator();
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x021b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0240 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01a9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j(SentryEnvelope sentryEnvelope, Hint hint) {
        Date date;
        io.sentry.hints.a aVar;
        boolean z3;
        FileOutputStream fileOutputStream;
        String str;
        boolean z4;
        File[] fileArr;
        SentryOptions sentryOptions;
        LazyEvaluator lazyEvaluator;
        int i6;
        Session session;
        boolean z6;
        Boolean bool;
        String str2;
        int i7;
        int i8;
        Iterable iterable;
        W0 w02;
        boolean equals;
        Session e5;
        boolean z7;
        boolean equals2;
        io.sentry.util.a.s("Envelope is required.", sentryEnvelope);
        r rVar = this.f9813M;
        File file = (File) rVar.f8262H;
        io.sentry.util.a.e(file);
        String absolutePath = file.getAbsolutePath();
        File[] f2 = f();
        int length = f2.length;
        LazyEvaluator lazyEvaluator2 = this.f9812L;
        SentryOptions sentryOptions2 = this.f9811H;
        int i9 = this.f9814Q;
        if (length >= i9) {
            sentryOptions2.getLogger().r(SentryLevel.WARNING, "Cache folder if full (respecting maxSize). Rotating files", new Object[0]);
            int i10 = (length - i9) + 1;
            if (f2.length > 1) {
                Arrays.sort(f2, new C0097r0(6));
            }
            File[] fileArr2 = (File[]) Arrays.copyOfRange(f2, i10, length);
            int i11 = 0;
            while (i11 < i10) {
                File file2 = f2[i11];
                SentryEnvelope d6 = d(file2);
                if (d6 != null) {
                    Iterable iterable2 = d6.f8666b;
                    if (iterable2.iterator().hasNext()) {
                        fileArr = f2;
                        sentryOptions2.getClientReportRecorder().k(DiscardReason.CACHE_OVERFLOW, d6);
                        Iterator it = iterable2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                W0 w03 = (W0) it.next();
                                if (w03 == null) {
                                    equals2 = false;
                                } else {
                                    equals2 = w03.f8789a.f8796X.equals(e1.Session);
                                }
                                if (equals2) {
                                    session = e(w03);
                                    break;
                                }
                            } else {
                                session = null;
                                break;
                            }
                        }
                        if (session != null) {
                            String str3 = session.f8713X;
                            if (session.f8715Z.equals(Session.State.Ok) && str3 != null) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (z6 && (bool = session.f8714Y) != null && bool.booleanValue()) {
                                int length2 = fileArr2.length;
                                int i12 = 0;
                                while (i12 < length2) {
                                    i6 = i10;
                                    File file3 = fileArr2[i12];
                                    lazyEvaluator = lazyEvaluator2;
                                    SentryEnvelope d7 = d(file3);
                                    if (d7 != null) {
                                        i7 = length2;
                                        Iterable iterable3 = d7.f8666b;
                                        if (!iterable3.iterator().hasNext()) {
                                            str2 = str3;
                                        } else {
                                            Iterator it2 = iterable3.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    Iterator it3 = it2;
                                                    W0 w04 = (W0) it2.next();
                                                    if (w04 == null) {
                                                        iterable = iterable3;
                                                        sentryOptions = sentryOptions2;
                                                        equals = false;
                                                    } else {
                                                        iterable = iterable3;
                                                        sentryOptions = sentryOptions2;
                                                        equals = w04.f8789a.f8796X.equals(e1.Session);
                                                    }
                                                    if (!equals || (e5 = e(w04)) == null) {
                                                        iterable3 = iterable;
                                                        it2 = it3;
                                                        sentryOptions2 = sentryOptions;
                                                    } else {
                                                        String str4 = e5.f8713X;
                                                        i8 = i12;
                                                        if (e5.f8715Z.equals(Session.State.Ok) && str4 != null) {
                                                            z7 = true;
                                                        } else {
                                                            z7 = false;
                                                        }
                                                        if (!z7) {
                                                            iterable3 = iterable;
                                                            it2 = it3;
                                                            sentryOptions2 = sentryOptions;
                                                            i12 = i8;
                                                        } else {
                                                            Boolean bool2 = e5.f8714Y;
                                                            if (bool2 != null && bool2.booleanValue()) {
                                                                sentryOptions.getLogger().r(SentryLevel.ERROR, "Session %s has 2 times the init flag.", str3);
                                                                break;
                                                            }
                                                            if (str3 != null && str3.equals(str4)) {
                                                                e5.f8714Y = Boolean.TRUE;
                                                                try {
                                                                    w02 = W0.e((ISerializer) lazyEvaluator.a(), e5);
                                                                } catch (IOException e6) {
                                                                    e = e6;
                                                                    w02 = null;
                                                                }
                                                                try {
                                                                    it3.remove();
                                                                    str2 = str3;
                                                                    break;
                                                                } catch (IOException e7) {
                                                                    e = e7;
                                                                    str2 = str3;
                                                                    sentryOptions.getLogger().C(SentryLevel.ERROR, e, "Failed to create new envelope item for the session %s", str2);
                                                                    w02 = w02;
                                                                    if (w02 == null) {
                                                                    }
                                                                }
                                                            } else {
                                                                iterable3 = iterable;
                                                                it2 = it3;
                                                                sentryOptions2 = sentryOptions;
                                                                i12 = i8;
                                                                str3 = str3;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    str2 = str3;
                                                    iterable = iterable3;
                                                    sentryOptions = sentryOptions2;
                                                    i8 = i12;
                                                    w02 = null;
                                                    break;
                                                }
                                            }
                                            if (w02 == null) {
                                                ArrayList arrayList = new ArrayList();
                                                Iterator it4 = iterable.iterator();
                                                while (it4.hasNext()) {
                                                    arrayList.add((W0) it4.next());
                                                }
                                                arrayList.add(w02);
                                                SentryEnvelope sentryEnvelope2 = new SentryEnvelope(d7.f8665a, arrayList);
                                                long lastModified = file3.lastModified();
                                                if (!file3.delete()) {
                                                    sentryOptions.getLogger().r(SentryLevel.WARNING, "File can't be deleted: %s", file3.getAbsolutePath());
                                                }
                                                try {
                                                    FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                                                    try {
                                                        ((ISerializer) lazyEvaluator.a()).c(sentryEnvelope2, fileOutputStream2);
                                                        file3.setLastModified(lastModified);
                                                        fileOutputStream2.close();
                                                    } finally {
                                                        break;
                                                    }
                                                } catch (Throwable th) {
                                                    sentryOptions.getLogger().E(SentryLevel.ERROR, "Failed to serialize the new envelope to the disk.", th);
                                                }
                                            } else {
                                                i12 = i8 + 1;
                                                i10 = i6;
                                                lazyEvaluator2 = lazyEvaluator;
                                                length2 = i7;
                                                sentryOptions2 = sentryOptions;
                                                str3 = str2;
                                            }
                                        }
                                    } else {
                                        str2 = str3;
                                        i7 = length2;
                                    }
                                    sentryOptions = sentryOptions2;
                                    i8 = i12;
                                    i12 = i8 + 1;
                                    i10 = i6;
                                    lazyEvaluator2 = lazyEvaluator;
                                    length2 = i7;
                                    sentryOptions2 = sentryOptions;
                                    str3 = str2;
                                }
                            }
                        }
                        i6 = i10;
                        lazyEvaluator = lazyEvaluator2;
                        sentryOptions = sentryOptions2;
                        if (file2.delete()) {
                            sentryOptions.getLogger().r(SentryLevel.WARNING, "File can't be deleted: %s", file2.getAbsolutePath());
                        }
                        i11++;
                        f2 = fileArr;
                        i10 = i6;
                        lazyEvaluator2 = lazyEvaluator;
                        sentryOptions2 = sentryOptions;
                    }
                }
                fileArr = f2;
                i6 = i10;
                lazyEvaluator = lazyEvaluator2;
                sentryOptions = sentryOptions2;
                if (file2.delete()) {
                }
                i11++;
                f2 = fileArr;
                i10 = i6;
                lazyEvaluator2 = lazyEvaluator;
                sentryOptions2 = sentryOptions;
            }
        }
        LazyEvaluator lazyEvaluator3 = lazyEvaluator2;
        SentryOptions sentryOptions3 = sentryOptions2;
        File file4 = new File(absolutePath, "session.json");
        File file5 = new File(absolutePath, "previous_session.json");
        boolean k6 = io.sentry.util.a.k(hint, i.class);
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9820b0;
        if (k6) {
            autoClosableReentrantLock.a();
            try {
                this.f9821c0 = null;
                if (!file4.delete()) {
                    sentryOptions3.getLogger().r(SentryLevel.WARNING, "Current envelope doesn't exist.", new Object[0]);
                }
                autoClosableReentrantLock.close();
            } finally {
            }
        }
        boolean isInstance = io.sentry.hints.a.class.isInstance(hint.get("sentry:typeCheckHint"));
        Charset charset = a.f9810X;
        if (isInstance || g.class.isInstance(hint.get("sentry:typeCheckHint"))) {
            Object obj = hint.get("sentry:typeCheckHint");
            File file6 = new File(((File) rVar.f8262H).getAbsolutePath(), "previous_session.json");
            if (file6.exists()) {
                ILogger logger = sentryOptions3.getLogger();
                SentryLevel sentryLevel = SentryLevel.WARNING;
                logger.r(sentryLevel, "Previous session is not ended, we'd need to end it.", new Object[0]);
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file6), charset));
                    try {
                        Session session2 = (Session) ((ISerializer) lazyEvaluator3.a()).a(bufferedReader, Session.class);
                        if (session2 != null) {
                            Date date2 = session2.f8709H;
                            if (obj instanceof io.sentry.hints.a) {
                                io.sentry.hints.a aVar2 = (io.sentry.hints.a) obj;
                                Long a6 = aVar2.a();
                                if (a6 != null) {
                                    aVar = aVar2;
                                    date = new Date(a6.longValue());
                                    if (date2 != null) {
                                        if (date.before(date2)) {
                                        }
                                    }
                                    sentryOptions3.getLogger().r(sentryLevel, "Abnormal exit happened before previous session start, not ending the session.", new Object[0]);
                                } else {
                                    aVar = aVar2;
                                    date = null;
                                }
                                session2.c(Session.State.Abnormal, null, true, aVar.d());
                                session2.b(date);
                                l(file6, session2);
                            } else {
                                if (obj instanceof g) {
                                    date = new Date(((J0) ((g) obj)).f8937Q);
                                    if (date2 != null && !date.before(date2)) {
                                        session2.c(Session.State.Crashed, null, true, null);
                                    }
                                    sentryOptions3.getLogger().r(sentryLevel, "Native crash exit happened before previous session start, not ending the session.", new Object[0]);
                                } else {
                                    date = null;
                                }
                                session2.b(date);
                                l(file6, session2);
                            }
                        }
                        bufferedReader.close();
                    } finally {
                    }
                } catch (Throwable th2) {
                    sentryOptions3.getLogger().E(SentryLevel.ERROR, "Error processing previous session.", th2);
                }
            } else {
                sentryOptions3.getLogger().r(SentryLevel.DEBUG, "No previous session file to end.", new Object[0]);
            }
        }
        if (j.class.isInstance(hint.get("sentry:typeCheckHint"))) {
            autoClosableReentrantLock.a();
            try {
                Session i13 = i(sentryEnvelope);
                if (i13 == null || (str = i13.f8713X) == null || !str.equals(this.f9821c0)) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (!z4) {
                    h(file4, file5);
                    if (i13 != null) {
                        l(file4, i13);
                    }
                }
                autoClosableReentrantLock.close();
                boolean exists = new File(sentryOptions3.getCacheDirPath(), ".sentry-native/last_crash").exists();
                if (!exists) {
                    File file7 = new File(sentryOptions3.getCacheDirPath(), "last_crash");
                    if (file7.exists()) {
                        z3 = false;
                        sentryOptions3.getLogger().r(SentryLevel.INFO, "Crash marker file exists, crashedLastRun will return true.", new Object[0]);
                        if (!file7.delete()) {
                            sentryOptions3.getLogger().r(SentryLevel.ERROR, "Failed to delete the crash marker file. %s.", file7.getAbsolutePath());
                        }
                        exists = true;
                        O0.f8599d.a(exists);
                        this.f9817Y.countDown();
                    }
                }
                z3 = false;
                O0.f8599d.a(exists);
                this.f9817Y.countDown();
            } finally {
            }
        } else {
            z3 = false;
        }
        File g6 = g(sentryEnvelope);
        if (g6.exists()) {
            sentryOptions3.getLogger().r(SentryLevel.WARNING, "Not adding Envelope to offline storage because it already exists: %s", g6.getAbsolutePath());
            return true;
        }
        ILogger logger2 = sentryOptions3.getLogger();
        SentryLevel sentryLevel2 = SentryLevel.DEBUG;
        logger2.r(sentryLevel2, "Adding Envelope to offline storage: %s", g6.getAbsolutePath());
        if (g6.exists()) {
            sentryOptions3.getLogger().r(sentryLevel2, "Overwriting envelope to offline storage: %s", g6.getAbsolutePath());
            if (!g6.delete()) {
                sentryOptions3.getLogger().r(SentryLevel.ERROR, "Failed to delete: %s", g6.getAbsolutePath());
            }
        }
        try {
            fileOutputStream = new FileOutputStream(g6);
        } catch (Throwable th3) {
            sentryOptions3.getLogger().C(SentryLevel.ERROR, th3, "Error writing Envelope %s to offline storage", g6.getAbsolutePath());
        }
        try {
            ((ISerializer) lazyEvaluator3.a()).c(sentryEnvelope, fileOutputStream);
            fileOutputStream.close();
            z3 = true;
            if (C1.class.isInstance(hint.get("sentry:typeCheckHint"))) {
                try {
                    fileOutputStream = new FileOutputStream(new File(sentryOptions3.getCacheDirPath(), "last_crash"));
                    try {
                        fileOutputStream.write(R6.d(new Date().getTime()).getBytes(charset));
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } finally {
                    }
                } catch (Throwable th4) {
                    sentryOptions3.getLogger().E(SentryLevel.ERROR, "Error writing the crash marker file to the disk", th4);
                }
            }
            return z3;
        } finally {
            try {
                fileOutputStream.close();
                throw th;
            } catch (Throwable th5) {
                th.addSuppressed(th5);
            }
        }
    }

    public final boolean k() {
        SentryOptions sentryOptions = this.f9811H;
        try {
            return this.f9817Y.await(sentryOptions.getSessionFlushTimeoutMillis(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "Timed out waiting for previous session to flush.", new Object[0]);
            return false;
        }
    }

    public final boolean l(File file, Session session) {
        String str = session.f8713X;
        SentryOptions sentryOptions = this.f9811H;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, a.f9810X));
                try {
                    sentryOptions.getLogger().r(SentryLevel.DEBUG, "Overwriting session to offline storage: %s", str);
                    ((ISerializer) this.f9812L.a()).b(session, bufferedWriter);
                    bufferedWriter.close();
                    fileOutputStream.close();
                    return true;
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
            sentryOptions.getLogger().C(SentryLevel.ERROR, th3, "Error writing Session to offline storage: %s", str);
            return false;
        }
    }
}
