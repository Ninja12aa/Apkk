package io.sentry.android.core;

import H.C0079i;
import O2.V6;
import android.app.ApplicationExitInfo;
import io.sentry.Attachment;
import io.sentry.Hint;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class D implements N {

    /* renamed from: a, reason: collision with root package name */
    public final SentryAndroidOptions f8879a;

    public D(SentryAndroidOptions sentryAndroidOptions) {
        this.f8879a = sentryAndroidOptions;
    }

    @Override // io.sentry.android.core.N
    public final int a() {
        return 6;
    }

    @Override // io.sentry.android.core.N
    public final void b(long j) {
        io.sentry.android.core.cache.b.p(this.f8879a, Long.valueOf(j), "last_anr_report", "ANR");
    }

    @Override // io.sentry.android.core.N
    public final Long c() {
        return io.sentry.android.core.cache.b.m(this.f8879a, "last_anr_report", "ANR");
    }

    @Override // io.sentry.android.core.N
    public final String d() {
        return "ANR";
    }

    @Override // io.sentry.android.core.N
    public final boolean e() {
        return this.f8879a.isReportHistoricalAnrs();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [H.i, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object, io.sentry.protocol.Message] */
    /* JADX WARN: Type inference failed for: r4v2, types: [io.sentry.protocol.DebugMeta, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, io.sentry.android.core.internal.threaddump.a] */
    /* JADX WARN: Type inference failed for: r8v4, types: [H.i, java.lang.Object] */
    @Override // io.sentry.android.core.N
    public final e3.m f(ApplicationExitInfo applicationExitInfo, boolean z3) {
        boolean z4;
        C0079i c0079i;
        byte[] bArr;
        InputStream traceInputStream;
        SentryAndroidOptions sentryAndroidOptions = this.f8879a;
        long timestamp = applicationExitInfo.getTimestamp();
        if (applicationExitInfo.getImportance() != 100) {
            z4 = true;
        } else {
            z4 = false;
        }
        boolean z6 = z4;
        try {
            traceInputStream = applicationExitInfo.getTraceInputStream();
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().E(SentryLevel.WARNING, "Failed to read ANR thread dump", th);
            c0079i = new C0079i(E.NO_DUMP);
        }
        try {
            if (traceInputStream == null) {
                C0079i c0079i2 = new C0079i(E.NO_DUMP);
                c0079i = c0079i2;
                traceInputStream = traceInputStream;
                if (traceInputStream != null) {
                    traceInputStream.close();
                    c0079i = c0079i2;
                    traceInputStream = traceInputStream;
                }
            } else {
                byte[] b6 = V6.b(traceInputStream);
                traceInputStream.close();
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(b6)));
                    try {
                        ArrayList arrayList = new ArrayList();
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            }
                            ?? obj = new Object();
                            obj.f9193a = readLine;
                            arrayList.add(obj);
                        }
                        K4.b bVar = new K4.b(arrayList);
                        io.sentry.android.core.internal.threaddump.b bVar2 = new io.sentry.android.core.internal.threaddump.b(sentryAndroidOptions, z6);
                        bVar2.d(bVar);
                        ArrayList arrayList2 = bVar2.f9212f;
                        ArrayList arrayList3 = new ArrayList(bVar2.f9211e.values());
                        io.sentry.protocol.c cVar = (io.sentry.protocol.c) bVar2.f9213g.f8262H;
                        if (arrayList2.isEmpty()) {
                            C0079i c0079i3 = new C0079i(E.NO_DUMP);
                            bufferedReader.close();
                            c0079i = c0079i3;
                            traceInputStream = bufferedReader;
                        } else {
                            E e5 = E.DUMP;
                            ?? obj2 = new Object();
                            obj2.f1326H = e5;
                            obj2.f1328M = b6;
                            obj2.f1327L = arrayList2;
                            obj2.f1329Q = arrayList3;
                            obj2.f1330X = cVar;
                            bufferedReader.close();
                            c0079i = obj2;
                            traceInputStream = bufferedReader;
                        }
                    } finally {
                    }
                } catch (Throwable th2) {
                    sentryAndroidOptions.getLogger().E(SentryLevel.WARNING, "Failed to parse ANR thread dump", th2);
                    E e6 = E.ERROR;
                    ?? obj3 = new Object();
                    obj3.f1326H = e6;
                    obj3.f1328M = b6;
                    traceInputStream = null;
                    obj3.f1327L = null;
                    obj3.f1329Q = null;
                    obj3.f1330X = null;
                    c0079i = obj3;
                }
            }
            io.sentry.protocol.c cVar2 = (io.sentry.protocol.c) c0079i.f1330X;
            E e7 = (E) c0079i.f1326H;
            if (e7 == E.NO_DUMP) {
                sentryAndroidOptions.getLogger().r(SentryLevel.WARNING, "Not reporting ANR event as there was no thread dump for the ANR %s", applicationExitInfo.toString());
                return null;
            }
            C c6 = new C(sentryAndroidOptions.getFlushTimeoutMillis(), sentryAndroidOptions.getLogger(), timestamp, z3, z6);
            Hint f2 = io.sentry.util.a.f(c6);
            SentryEvent sentryEvent = new SentryEvent();
            if (e7 == E.ERROR) {
                ?? obj4 = new Object();
                obj4.f10019H = "Sentry Android SDK failed to parse system thread dump for this ANR. We recommend enabling [SentryOptions.isAttachAnrThreadDump] option to attach the thread dump as plain text and report this issue on GitHub.";
                sentryEvent.setMessage(obj4);
            } else if (e7 == E.DUMP) {
                sentryEvent.setThreads((List) c0079i.f1327L);
                ArrayList arrayList4 = (ArrayList) c0079i.f1329Q;
                if (arrayList4 != null) {
                    ?? obj5 = new Object();
                    obj5.b(arrayList4);
                    sentryEvent.setDebugMeta(obj5);
                }
                if (cVar2 != null) {
                    sentryEvent.getContexts().l("art", cVar2);
                }
            }
            sentryEvent.setLevel(SentryLevel.FATAL);
            sentryEvent.setTimestamp(new Date(timestamp));
            if (sentryAndroidOptions.isAttachAnrThreadDump() && (bArr = (byte[]) c0079i.f1328M) != null) {
                f2.setThreadDump(new Attachment("thread-dump.txt", "text/plain", bArr));
            }
            return new e3.m(sentryEvent, f2, c6, 13);
        } finally {
        }
    }
}
