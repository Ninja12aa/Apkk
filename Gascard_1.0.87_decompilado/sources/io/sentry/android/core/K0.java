package io.sentry.android.core;

import B.C0006d;
import O2.V6;
import android.app.ApplicationExitInfo;
import android.content.Context;
import io.sentry.Attachment;
import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.SentryEnvelope;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.W0;
import io.sentry.X0;
import io.sentry.e1;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.SentryException;
import j$.time.Instant;
import j$.time.format.DateTimeFormatter;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class K0 implements N {

    /* renamed from: a, reason: collision with root package name */
    public final SentryAndroidOptions f8940a;

    /* renamed from: b, reason: collision with root package name */
    public final C0006d f8941b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f8942c;

    public K0(Context context, SentryAndroidOptions sentryAndroidOptions) {
        this.f8940a = sentryAndroidOptions;
        this.f8941b = new C0006d(sentryAndroidOptions);
        this.f8942c = context;
    }

    @Override // io.sentry.android.core.N
    public final int a() {
        return 5;
    }

    @Override // io.sentry.android.core.N
    public final void b(long j) {
        io.sentry.android.core.cache.b.p(this.f8940a, Long.valueOf(j), "last_tombstone_report", "Tombstone");
    }

    @Override // io.sentry.android.core.N
    public final Long c() {
        return io.sentry.android.core.cache.b.m(this.f8940a, "last_tombstone_report", "Tombstone");
    }

    @Override // io.sentry.android.core.N
    public final String d() {
        return "Tombstone";
    }

    @Override // io.sentry.android.core.N
    public final boolean e() {
        return this.f8940a.isReportHistoricalTombstones();
    }

    @Override // io.sentry.android.core.N
    public final e3.m f(ApplicationExitInfo applicationExitInfo, boolean z3) {
        byte[] bArr;
        InputStream inputStream;
        SentryAndroidOptions sentryAndroidOptions = this.f8940a;
        try {
            boolean isAttachRawTombstone = sentryAndroidOptions.isAttachRawTombstone();
            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
            try {
                if (traceInputStream == null) {
                    sentryAndroidOptions.getLogger().r(SentryLevel.WARNING, "No tombstone InputStream available for ApplicationExitInfo from %s", DateTimeFormatter.ISO_INSTANT.format(Instant.ofEpochMilli(applicationExitInfo.getTimestamp())));
                    if (traceInputStream == null) {
                        return null;
                    }
                    traceInputStream.close();
                    return null;
                }
                if (isAttachRawTombstone) {
                    bArr = V6.b(traceInputStream);
                } else {
                    bArr = null;
                }
                if (isAttachRawTombstone) {
                    inputStream = new ByteArrayInputStream(bArr);
                } else {
                    inputStream = traceInputStream;
                }
                io.sentry.android.core.internal.tombstone.c cVar = new io.sentry.android.core.internal.tombstone.c(inputStream, sentryAndroidOptions.getInAppIncludes(), sentryAndroidOptions.getInAppExcludes(), this.f8942c.getApplicationInfo().nativeLibraryDir);
                try {
                    SentryEvent a6 = cVar.a();
                    cVar.close();
                    traceInputStream.close();
                    long timestamp = applicationExitInfo.getTimestamp();
                    a6.setTimestamp(new Date(timestamp));
                    J0 j02 = new J0(sentryAndroidOptions.getFlushTimeoutMillis(), sentryAndroidOptions.getLogger(), timestamp, z3);
                    Hint f2 = io.sentry.util.a.f(j02);
                    if (bArr != null) {
                        f2.setTombstone(new Attachment("tombstone.pb", "application/x-protobuf", bArr));
                    }
                    try {
                        SentryEvent g6 = g(timestamp, a6, f2);
                        if (g6 != null) {
                            a6 = g6;
                        }
                    } catch (Throwable th) {
                        sentryAndroidOptions.getLogger().r(SentryLevel.WARNING, "Failed to merge native event with tombstone, continuing without merge: %s", th.getMessage());
                    }
                    return new e3.m(a6, f2, j02, 13);
                } finally {
                }
            } finally {
            }
        } catch (Throwable th2) {
            sentryAndroidOptions.getLogger().r(SentryLevel.WARNING, "Failed to parse tombstone from %s: %s", DateTimeFormatter.ISO_INSTANT.format(Instant.ofEpochMilli(applicationExitInfo.getTimestamp())), th2.getMessage());
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:194:0x0127, code lost:
    
        r12.close();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0296 A[EDGE_INSN: B:122:0x0296->B:17:0x0296 BREAK  A[LOOP:0: B:5:0x01bd->B:121:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0198 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x01c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SentryEvent g(long j, SentryEvent sentryEvent, Hint hint) {
        SentryEvent sentryEvent2;
        File[] fileArr;
        String name;
        C1119i0 c1119i0;
        C1119i0 c1119i02;
        BufferedInputStream bufferedInputStream;
        int i6;
        int i7;
        String str;
        Iterator it;
        e3.m mVar;
        C0006d c0006d = this.f8941b;
        ArrayList arrayList = (ArrayList) c0006d.f237M;
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) c0006d.f236L;
        int i8 = 0;
        if (!c0006d.f235H) {
            int i9 = 1;
            c0006d.f235H = true;
            String outboxPath = sentryAndroidOptions.getOutboxPath();
            if (outboxPath == null) {
                sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "Outbox path is null, skipping native event collection.", new Object[0]);
            } else {
                File[] listFiles = new File(outboxPath).listFiles();
                if (listFiles == null) {
                    sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "Outbox path is not a directory or an I/O error occurred: %s", outboxPath);
                } else if (listFiles.length == 0) {
                    sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "No envelope files found in outbox.", new Object[0]);
                } else {
                    sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "Scanning %d files in outbox for native events.", Integer.valueOf(listFiles.length));
                    int length = listFiles.length;
                    int i10 = 0;
                    while (i10 < length) {
                        File file = listFiles[i10];
                        if (file.isFile() && (name = file.getName()) != null && !name.startsWith("session") && !name.startsWith("previous_session") && !name.startsWith("startup_crash")) {
                            try {
                                bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                                i6 = i8;
                                while (true) {
                                    try {
                                        int read = bufferedInputStream.read();
                                        i7 = 10;
                                        if (read != -1) {
                                            i6++;
                                            if (read == 10) {
                                                break;
                                            }
                                        } else if (i6 <= 0) {
                                            i6 = -1;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        fileArr = listFiles;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                fileArr = listFiles;
                                c1119i0 = null;
                            }
                            if (i6 < 0) {
                                bufferedInputStream.close();
                                fileArr = listFiles;
                                c1119i02 = null;
                            } else {
                                int i11 = i9;
                                fileArr = listFiles;
                                long j6 = i6;
                                while (true) {
                                    if (j6 < 209715200) {
                                        try {
                                            StringBuilder sb = new StringBuilder();
                                            c1119i0 = null;
                                            while (true) {
                                                try {
                                                    int read2 = bufferedInputStream.read();
                                                    if (read2 != -1) {
                                                        if (read2 == i7) {
                                                            str = sb.toString();
                                                            break;
                                                        }
                                                        sb.append((char) read2);
                                                    } else if (sb.length() > 0) {
                                                        str = sb.toString();
                                                    } else {
                                                        str = null;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    Throwable th4 = th;
                                                    try {
                                                        bufferedInputStream.close();
                                                    } catch (Throwable th5) {
                                                        th4.addSuppressed(th5);
                                                    }
                                                    throw th4;
                                                    break;
                                                }
                                            }
                                            if (str == null || str.isEmpty()) {
                                                break;
                                            }
                                            long length2 = j6 + str.length() + i11;
                                            D3.b g6 = c0006d.g(str);
                                            if (g6 == null) {
                                                break;
                                            }
                                            int i12 = g6.f747a;
                                            if ("event".equals((String) g6.f748b)) {
                                                c1119i02 = c0006d.c(bufferedInputStream, i12, file);
                                                if (c1119i02 != null) {
                                                    try {
                                                        break;
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        sentryAndroidOptions.getLogger().C(SentryLevel.DEBUG, th, "Error extracting metadata from envelope file: %s", file.getAbsolutePath());
                                                        c1119i02 = c1119i0;
                                                        if (c1119i02 == null) {
                                                        }
                                                        i10++;
                                                        listFiles = fileArr;
                                                        i8 = 0;
                                                        i9 = 1;
                                                    }
                                                }
                                            } else {
                                                C0006d.k(bufferedInputStream, i12);
                                            }
                                            long j7 = length2 + i12;
                                            int read3 = bufferedInputStream.read();
                                            if (read3 == -1) {
                                                break;
                                            }
                                            j6 = j7 + 1;
                                            if (read3 != 10) {
                                                break;
                                            }
                                            i7 = 10;
                                            i11 = 1;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            c1119i0 = null;
                                            Throwable th42 = th;
                                            bufferedInputStream.close();
                                            throw th42;
                                            break;
                                            break;
                                        }
                                    } else {
                                        c1119i0 = null;
                                        break;
                                    }
                                }
                                bufferedInputStream.close();
                                c1119i02 = c1119i0;
                            }
                            if (c1119i02 == null) {
                                arrayList.add(c1119i02);
                                sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "Found native event in outbox: %s (timestamp: %d)", file.getName(), Long.valueOf(c1119i02.f9153b));
                            }
                        } else {
                            fileArr = listFiles;
                        }
                        i10++;
                        listFiles = fileArr;
                        i8 = 0;
                        i9 = 1;
                    }
                    sentryEvent2 = null;
                    sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "Collected %d native events from outbox.", Integer.valueOf(arrayList.size()));
                    it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            break;
                        }
                        C1119i0 c1119i03 = (C1119i0) it.next();
                        long abs = Math.abs(j - c1119i03.f9153b);
                        if (abs <= 5000) {
                            sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "Matched native event by timestamp (diff: %d ms)", Long.valueOf(abs));
                            arrayList.remove(c1119i03);
                            File file2 = c1119i03.f9152a;
                            try {
                                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file2));
                                try {
                                    SentryEnvelope a6 = sentryAndroidOptions.getEnvelopeReader().a(bufferedInputStream2);
                                    if (a6 != null) {
                                        for (W0 w02 : a6.f8666b) {
                                            if (e1.Event.equals(w02.f8789a.f8796X)) {
                                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(w02.g()), StandardCharsets.UTF_8));
                                                try {
                                                    SentryEvent sentryEvent3 = (SentryEvent) sentryAndroidOptions.getSerializer().a(bufferedReader, SentryEvent.class);
                                                    if (sentryEvent3 != null && "native".equals(sentryEvent3.getPlatform())) {
                                                        e3.m mVar2 = new e3.m(sentryEvent3, file2, a6, 14);
                                                        bufferedReader.close();
                                                        bufferedInputStream2.close();
                                                        mVar = mVar2;
                                                        break;
                                                    }
                                                    bufferedReader.close();
                                                } finally {
                                                }
                                            }
                                        }
                                    }
                                    bufferedInputStream2.close();
                                } finally {
                                }
                            } catch (Throwable th8) {
                                sentryAndroidOptions.getLogger().C(SentryLevel.DEBUG, th8, "Error loading envelope file: %s", file2.getAbsolutePath());
                            }
                        }
                    }
                }
            }
        }
        sentryEvent2 = null;
        it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        return sentryEvent2;
        mVar = sentryEvent2;
        SentryAndroidOptions sentryAndroidOptions2 = this.f8940a;
        if (mVar == 0) {
            sentryAndroidOptions2.getLogger().r(SentryLevel.DEBUG, "No matching native event found for tombstone.", new Object[0]);
            return sentryEvent2;
        }
        File file3 = (File) mVar.f7338Q;
        ILogger logger = sentryAndroidOptions2.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.r(sentryLevel, "Found matching native event for tombstone, removing from outbox: %s", file3.getName());
        try {
        } catch (Throwable th9) {
            sentryAndroidOptions.getLogger().C(SentryLevel.ERROR, th9, "Error deleting native event file: %s", file3.getAbsolutePath());
        }
        if (file3.delete()) {
            sentryAndroidOptions.getLogger().r(sentryLevel, "Deleted native event file from outbox: %s", file3.getName());
            SentryEvent sentryEvent4 = (SentryEvent) mVar.f7337M;
            List<SentryException> exceptions = sentryEvent.getExceptions();
            DebugMeta debugMeta = sentryEvent.getDebugMeta();
            List<io.sentry.protocol.u> threads = sentryEvent.getThreads();
            if (exceptions != null && !exceptions.isEmpty() && debugMeta != null && threads != null) {
                io.sentry.protocol.k kVar = exceptions.get(0).f10040Y;
                if (kVar != null) {
                    kVar.f10128H = io.sentry.android.core.internal.tombstone.a.TOMBSTONE_MERGED.getValue();
                }
                if (sentryEvent4.getMessage() == null || sentryEvent4.getMessage().f10020L == null || sentryEvent4.getMessage().f10020L.isEmpty()) {
                    sentryEvent4.setMessage(sentryEvent.getMessage());
                }
                sentryEvent4.setExceptions(exceptions);
                sentryEvent4.setDebugMeta(debugMeta);
                sentryEvent4.setThreads(threads);
            }
            for (W0 w03 : ((SentryEnvelope) mVar.f7336L).f8666b) {
                try {
                    X0 x02 = w03.f8789a;
                    String str2 = x02.f8794M;
                    if (x02.f8796X == e1.Attachment && str2 != null) {
                        byte[] g7 = w03.g();
                        X0 x03 = w03.f8789a;
                        try {
                            hint.addAttachment(new Attachment(g7, str2, x03.f8792H, x03.f8799a0));
                        } catch (Throwable th10) {
                            th = th10;
                            sentryAndroidOptions2.getLogger().r(SentryLevel.DEBUG, "Failed to process envelope item: %s", th.getMessage());
                        }
                    }
                } catch (Throwable th11) {
                    th = th11;
                }
            }
            return sentryEvent4;
        }
        sentryAndroidOptions.getLogger().r(SentryLevel.WARNING, "Failed to delete native event file: %s", file3.getAbsolutePath());
        return sentryEvent2;
        while (r4.hasNext()) {
        }
        return sentryEvent4;
    }
}
