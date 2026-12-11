package io.sentry.util;

import io.sentry.Breadcrumb;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryStackFrame;
import io.sentry.protocol.SentryStackTrace;
import io.sentry.protocol.SentryThread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class EventSizeLimitingUtils {
    private static final int FRAMES_PER_SIDE = 250;
    private static final int MAX_FRAMES_PER_STACK = 500;

    private EventSizeLimitingUtils() {
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0050 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0051 A[Catch: all -> 0x006f, TryCatch #1 {all -> 0x006f, blocks: (B:2:0x0000, B:7:0x0007, B:9:0x000e, B:12:0x0046, B:15:0x0051, B:17:0x005b, B:26:0x003a, B:21:0x002e), top: B:1:0x0000, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.sentry.SentryEvent limitEventSize(io.sentry.SentryEvent r6, io.sentry.Hint r7, io.sentry.SentryOptions r8) {
        /*
            boolean r0 = r8.isEnableEventSizeLimiting()     // Catch: java.lang.Throwable -> L6f
            if (r0 != 0) goto L7
            goto Ld
        L7:
            boolean r0 = isSizeOk(r6, r8)     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto Le
        Ld:
            return r6
        Le:
            io.sentry.ILogger r0 = r8.getLogger()     // Catch: java.lang.Throwable -> L6f
            io.sentry.SentryLevel r1 = io.sentry.SentryLevel.INFO     // Catch: java.lang.Throwable -> L6f
            java.lang.String r2 = "Event %s exceeds %d bytes limit. Reducing size by dropping fields."
            io.sentry.protocol.SentryId r3 = r6.getEventId()     // Catch: java.lang.Throwable -> L6f
            r4 = 1048576(0x100000, double:5.180654E-318)
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L6f
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4}     // Catch: java.lang.Throwable -> L6f
            r0.log(r1, r2, r3)     // Catch: java.lang.Throwable -> L6f
            io.sentry.SentryOptions$OnOversizedEventCallback r0 = r8.getOnOversizedEvent()     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto L45
            io.sentry.SentryEvent r7 = r0.execute(r6, r7)     // Catch: java.lang.Throwable -> L39
            boolean r0 = isSizeOk(r7, r8)     // Catch: java.lang.Throwable -> L39
            if (r0 == 0) goto L46
            return r7
        L39:
            r7 = move-exception
            io.sentry.ILogger r0 = r8.getLogger()     // Catch: java.lang.Throwable -> L6f
            io.sentry.SentryLevel r1 = io.sentry.SentryLevel.ERROR     // Catch: java.lang.Throwable -> L6f
            java.lang.String r2 = "The onOversizedEvent callback threw an exception. It will be ignored and automatic reduction will continue."
            r0.log(r1, r2, r7)     // Catch: java.lang.Throwable -> L6f
        L45:
            r7 = r6
        L46:
            io.sentry.SentryEvent r7 = removeAllBreadcrumbs(r7, r8)     // Catch: java.lang.Throwable -> L6f
            boolean r0 = isSizeOk(r7, r8)     // Catch: java.lang.Throwable -> L6f
            if (r0 == 0) goto L51
            return r7
        L51:
            io.sentry.SentryEvent r7 = truncateStackFrames(r7, r8)     // Catch: java.lang.Throwable -> L6f
            boolean r0 = isSizeOk(r7, r8)     // Catch: java.lang.Throwable -> L6f
            if (r0 != 0) goto L6e
            io.sentry.ILogger r0 = r8.getLogger()     // Catch: java.lang.Throwable -> L6f
            io.sentry.SentryLevel r1 = io.sentry.SentryLevel.WARNING     // Catch: java.lang.Throwable -> L6f
            java.lang.String r2 = "Event %s still exceeds size limit after reducing all fields. Event may be rejected by server."
            io.sentry.protocol.SentryId r3 = r6.getEventId()     // Catch: java.lang.Throwable -> L6f
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.Throwable -> L6f
            r0.log(r1, r2, r3)     // Catch: java.lang.Throwable -> L6f
        L6e:
            return r7
        L6f:
            r7 = move-exception
            io.sentry.ILogger r8 = r8.getLogger()
            io.sentry.SentryLevel r0 = io.sentry.SentryLevel.ERROR
            java.lang.String r1 = "An error occurred while limiting event size. Event will be sent as-is."
            r8.log(r0, r1, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.util.EventSizeLimitingUtils.limitEventSize(io.sentry.SentryEvent, io.sentry.Hint, io.sentry.SentryOptions):io.sentry.SentryEvent");
    }

    private static boolean isSizeOk(SentryEvent sentryEvent, SentryOptions sentryOptions) {
        return JsonSerializationUtils.byteSizeOf(sentryOptions.getSerializer(), sentryOptions.getLogger(), sentryEvent) <= 1048576;
    }

    private static SentryEvent removeAllBreadcrumbs(SentryEvent sentryEvent, SentryOptions sentryOptions) {
        List<Breadcrumb> breadcrumbs = sentryEvent.getBreadcrumbs();
        if (breadcrumbs != null && !breadcrumbs.isEmpty()) {
            sentryEvent.setBreadcrumbs(null);
            sentryOptions.getLogger().log(SentryLevel.DEBUG, "Removed breadcrumbs to reduce size of event %s", sentryEvent.getEventId());
        }
        return sentryEvent;
    }

    private static SentryEvent truncateStackFrames(SentryEvent sentryEvent, SentryOptions sentryOptions) {
        List<SentryException> exceptions = sentryEvent.getExceptions();
        if (exceptions != null) {
            Iterator<SentryException> it = exceptions.iterator();
            while (it.hasNext()) {
                SentryStackTrace stacktrace = it.next().getStacktrace();
                if (stacktrace != null) {
                    truncateStackFramesInStackTrace(stacktrace, sentryEvent, sentryOptions, "Truncated exception stack frames of event %s");
                }
            }
        }
        List<SentryThread> threads = sentryEvent.getThreads();
        if (threads != null) {
            Iterator<SentryThread> it2 = threads.iterator();
            while (it2.hasNext()) {
                SentryStackTrace stacktrace2 = it2.next().getStacktrace();
                if (stacktrace2 != null) {
                    truncateStackFramesInStackTrace(stacktrace2, sentryEvent, sentryOptions, "Truncated thread stack frames for event %s");
                }
            }
        }
        return sentryEvent;
    }

    private static void truncateStackFramesInStackTrace(SentryStackTrace sentryStackTrace, SentryEvent sentryEvent, SentryOptions sentryOptions, String str) {
        List<SentryStackFrame> frames = sentryStackTrace.getFrames();
        if (frames == null || frames.size() <= 500) {
            return;
        }
        ArrayList arrayList = new ArrayList(500);
        arrayList.addAll(frames.subList(0, 250));
        arrayList.addAll(frames.subList(frames.size() - 250, frames.size()));
        sentryStackTrace.setFrames(arrayList);
        sentryOptions.getLogger().log(SentryLevel.DEBUG, str, sentryEvent.getEventId());
    }
}
