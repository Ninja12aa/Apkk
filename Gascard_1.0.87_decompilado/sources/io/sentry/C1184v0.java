package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.v0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1184v0 extends AbstractC1179t {

    /* renamed from: i, reason: collision with root package name */
    public static final Charset f10423i = Charset.forName("UTF-8");

    /* renamed from: e, reason: collision with root package name */
    public final IScopes f10424e;

    /* renamed from: f, reason: collision with root package name */
    public final IEnvelopeReader f10425f;

    /* renamed from: g, reason: collision with root package name */
    public final ISerializer f10426g;

    /* renamed from: h, reason: collision with root package name */
    public final ILogger f10427h;

    public C1184v0(IScopes iScopes, IEnvelopeReader iEnvelopeReader, ISerializer iSerializer, ILogger iLogger, long j, int i6) {
        super(iScopes, iLogger, j, i6);
        io.sentry.util.a.s("Scopes are required.", iScopes);
        this.f10424e = iScopes;
        io.sentry.util.a.s("Envelope reader is required.", iEnvelopeReader);
        this.f10425f = iEnvelopeReader;
        io.sentry.util.a.s("Serializer is required.", iSerializer);
        this.f10426g = iSerializer;
        io.sentry.util.a.s("Logger is required.", iLogger);
        this.f10427h = iLogger;
    }

    public static /* synthetic */ void c(C1184v0 c1184v0, File file, io.sentry.hints.h hVar) {
        ILogger iLogger = c1184v0.f10427h;
        if (!hVar.a()) {
            try {
                if (!file.delete()) {
                    iLogger.r(SentryLevel.ERROR, "Failed to delete: %s", file.getAbsolutePath());
                }
            } catch (RuntimeException e5) {
                iLogger.C(SentryLevel.ERROR, e5, "Failed to delete: %s", file.getAbsolutePath());
            }
        }
    }

    @Override // io.sentry.AbstractC1179t
    public final boolean a(String str) {
        if (str != null && !str.startsWith("session") && !str.startsWith("previous_session") && !str.startsWith("startup_crash")) {
            return true;
        }
        return false;
    }

    @Override // io.sentry.AbstractC1179t
    public final void b(File file, Hint hint) {
        boolean a6 = a(file.getName());
        ILogger iLogger = this.f10427h;
        try {
            if (!a6) {
                iLogger.r(SentryLevel.DEBUG, "File '%s' should be ignored.", file.getAbsolutePath());
                return;
            }
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    SentryEnvelope a7 = this.f10425f.a(bufferedInputStream);
                    if (a7 == null) {
                        iLogger.r(SentryLevel.ERROR, "Stream from path %s resulted in a null envelope.", file.getAbsolutePath());
                    } else {
                        e(a7, hint);
                        iLogger.r(SentryLevel.DEBUG, "File '%s' is done.", file.getAbsolutePath());
                    }
                    bufferedInputStream.close();
                    Object obj = hint.get("sentry:typeCheckHint");
                    if (io.sentry.hints.h.class.isInstance(hint.get("sentry:typeCheckHint")) && obj != null) {
                        c(this, file, (io.sentry.hints.h) obj);
                    } else {
                        io.sentry.util.a.o(io.sentry.hints.h.class, obj, iLogger);
                    }
                } catch (Throwable th) {
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e5) {
                iLogger.E(SentryLevel.ERROR, "Error processing envelope.", e5);
                Object obj2 = hint.get("sentry:typeCheckHint");
                if (io.sentry.hints.h.class.isInstance(hint.get("sentry:typeCheckHint")) && obj2 != null) {
                    c(this, file, (io.sentry.hints.h) obj2);
                } else {
                    io.sentry.util.a.o(io.sentry.hints.h.class, obj2, iLogger);
                }
            }
        } catch (Throwable th3) {
            Object obj3 = hint.get("sentry:typeCheckHint");
            if (io.sentry.hints.h.class.isInstance(hint.get("sentry:typeCheckHint")) && obj3 != null) {
                c(this, file, (io.sentry.hints.h) obj3);
            } else {
                io.sentry.util.a.o(io.sentry.hints.h.class, obj3, iLogger);
            }
            throw th3;
        }
    }

    public final TracesSamplingDecision d(TraceContext traceContext) {
        String str;
        ILogger iLogger = this.f10427h;
        if (traceContext != null && (str = traceContext.f8740Z) != null) {
            try {
                Double valueOf = Double.valueOf(Double.parseDouble(str));
                if (!io.sentry.util.a.n(valueOf, false)) {
                    iLogger.r(SentryLevel.ERROR, "Invalid sample rate parsed from TraceContext: %s", str);
                } else {
                    String str2 = traceContext.f8741a0;
                    if (str2 != null) {
                        Double valueOf2 = Double.valueOf(Double.parseDouble(str2));
                        if (io.sentry.util.a.n(valueOf2, false)) {
                            return new TracesSamplingDecision(Boolean.TRUE, valueOf, valueOf2);
                        }
                    }
                    return io.sentry.util.a.b(new TracesSamplingDecision(Boolean.TRUE, valueOf));
                }
            } catch (Exception unused) {
                iLogger.r(SentryLevel.ERROR, "Unable to parse sample rate from TraceContext: %s", str);
            }
        }
        return new TracesSamplingDecision(Boolean.TRUE, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0286 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(SentryEnvelope sentryEnvelope, Hint hint) {
        int i6;
        Iterator it;
        int i7;
        String str;
        BufferedReader bufferedReader;
        Object obj;
        Object obj2;
        String str2;
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        Iterable iterable = sentryEnvelope.f8666b;
        R0 r02 = sentryEnvelope.f8665a;
        if (iterable instanceof Collection) {
            i6 = ((Collection) iterable).size();
        } else {
            Iterator it2 = iterable.iterator();
            int i8 = 0;
            while (it2.hasNext()) {
                it2.next();
                i8++;
            }
            i6 = i8;
        }
        Object[] objArr = {Integer.valueOf(i6)};
        ILogger iLogger = this.f10427h;
        iLogger.r(sentryLevel, "Processing Envelope with %d item(s)", objArr);
        Iterator it3 = iterable.iterator();
        int i9 = 0;
        while (it3.hasNext()) {
            W0 w02 = (W0) it3.next();
            int i10 = i9 + 1;
            X0 x02 = w02.f8789a;
            X0 x03 = w02.f8789a;
            if (x02 == null) {
                iLogger.r(SentryLevel.ERROR, "Item %d has no header", Integer.valueOf(i10));
                it = it3;
                i7 = i10;
            } else {
                boolean equals = e1.Event.equals(x02.f8796X);
                ISerializer iSerializer = this.f10426g;
                it = it3;
                Charset charset = f10423i;
                i7 = i10;
                IScopes iScopes = this.f10424e;
                if (equals) {
                    try {
                        str = "Item failed to process.";
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(w02.g()), charset));
                            try {
                                SentryEvent sentryEvent = (SentryEvent) iSerializer.a(bufferedReader, SentryEvent.class);
                                if (sentryEvent == null) {
                                    iLogger.r(SentryLevel.ERROR, "Item %d of type %s returned null by the parser.", Integer.valueOf(i7), x03.f8796X);
                                } else {
                                    if (sentryEvent.getSdk() != null) {
                                        String name = sentryEvent.getSdk().getName();
                                        if (name.startsWith("sentry.javascript") || name.startsWith("sentry.dart") || name.startsWith("sentry.dotnet")) {
                                            hint.set("sentry:isFromHybridSdk", Boolean.TRUE);
                                        }
                                    }
                                    SentryId sentryId = r02.f8651H;
                                    if (sentryId != null && !sentryId.equals(sentryEvent.getEventId())) {
                                        iLogger.r(SentryLevel.ERROR, "Item %d of has a different event id (%s) to the envelope header (%s)", Integer.valueOf(i7), r02.f8651H, sentryEvent.getEventId());
                                        bufferedReader.close();
                                    } else {
                                        iScopes.captureEvent(sentryEvent, hint);
                                        iLogger.r(SentryLevel.DEBUG, "Item %d is being captured.", Integer.valueOf(i7));
                                        if (!f(hint)) {
                                            iLogger.r(SentryLevel.WARNING, "Timed out waiting for event id submission: %s", sentryEvent.getEventId());
                                            bufferedReader.close();
                                            return;
                                        }
                                    }
                                }
                                bufferedReader.close();
                            } finally {
                            }
                        } catch (Throwable th) {
                            th = th;
                            iLogger.E(SentryLevel.ERROR, str, th);
                            obj = hint.get("sentry:typeCheckHint");
                            if (!(obj instanceof io.sentry.hints.k)) {
                            }
                            obj2 = hint.get("sentry:typeCheckHint");
                            if (io.sentry.android.core.X.class.isInstance(hint.get("sentry:typeCheckHint"))) {
                            }
                            it3 = it;
                            i9 = i7;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        str = "Item failed to process.";
                    }
                    obj = hint.get("sentry:typeCheckHint");
                    if (!(obj instanceof io.sentry.hints.k) && !((io.sentry.hints.k) obj).d()) {
                        iLogger.r(SentryLevel.WARNING, "Envelope had a failed capture at item %d. No more items will be sent.", Integer.valueOf(i7));
                        return;
                    }
                    obj2 = hint.get("sentry:typeCheckHint");
                    if (io.sentry.android.core.X.class.isInstance(hint.get("sentry:typeCheckHint")) && obj2 != null) {
                        io.sentry.android.core.X x6 = (io.sentry.android.core.X) obj2;
                        x6.f9028M = new CountDownLatch(1);
                        x6.f9026H = false;
                        x6.f9027L = false;
                        it3 = it;
                        i9 = i7;
                    }
                } else {
                    e1 e1Var = e1.Transaction;
                    e1 e1Var2 = x02.f8796X;
                    e1 e1Var3 = x02.f8796X;
                    if (e1Var.equals(e1Var2)) {
                        try {
                            str2 = "Item failed to process.";
                        } catch (Throwable th3) {
                            th = th3;
                            str2 = "Item failed to process.";
                        }
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(w02.g()), charset));
                            try {
                                SentryTransaction sentryTransaction = (SentryTransaction) iSerializer.a(bufferedReader, SentryTransaction.class);
                                if (sentryTransaction == null) {
                                    iLogger.r(SentryLevel.ERROR, "Item %d of type %s returned null by the parser.", Integer.valueOf(i7), x03.f8796X);
                                } else {
                                    SentryId sentryId2 = r02.f8651H;
                                    if (sentryId2 != null && !sentryId2.equals(sentryTransaction.getEventId())) {
                                        iLogger.r(SentryLevel.ERROR, "Item %d of has a different event id (%s) to the envelope header (%s)", Integer.valueOf(i7), r02.f8651H, sentryTransaction.getEventId());
                                        bufferedReader.close();
                                    } else {
                                        TraceContext traceContext = r02.f8653M;
                                        if (sentryTransaction.getContexts().j() != null) {
                                            sentryTransaction.getContexts().j().a(d(traceContext));
                                        }
                                        iScopes.captureTransaction(sentryTransaction, traceContext, hint);
                                        iLogger.r(SentryLevel.DEBUG, "Item %d is being captured.", Integer.valueOf(i7));
                                        if (!f(hint)) {
                                            iLogger.r(SentryLevel.WARNING, "Timed out waiting for event id submission: %s", sentryTransaction.getEventId());
                                            bufferedReader.close();
                                            return;
                                        }
                                    }
                                }
                                bufferedReader.close();
                            } finally {
                                try {
                                    bufferedReader.close();
                                    throw th;
                                } catch (Throwable th4) {
                                    th.addSuppressed(th4);
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            iLogger.E(SentryLevel.ERROR, str2, th);
                            obj = hint.get("sentry:typeCheckHint");
                            if (!(obj instanceof io.sentry.hints.k)) {
                            }
                            obj2 = hint.get("sentry:typeCheckHint");
                            if (io.sentry.android.core.X.class.isInstance(hint.get("sentry:typeCheckHint"))) {
                            }
                            it3 = it;
                            i9 = i7;
                        }
                    } else {
                        iScopes.captureEnvelope(new SentryEnvelope(r02.f8651H, r02.f8652L, w02), hint);
                        iLogger.r(SentryLevel.DEBUG, "%s item %d is being captured.", e1Var3.getItemType(), Integer.valueOf(i7));
                        if (!f(hint)) {
                            iLogger.r(SentryLevel.WARNING, "Timed out waiting for item type submission: %s", e1Var3.getItemType());
                            return;
                        }
                    }
                    obj = hint.get("sentry:typeCheckHint");
                    if (!(obj instanceof io.sentry.hints.k)) {
                    }
                    obj2 = hint.get("sentry:typeCheckHint");
                    if (io.sentry.android.core.X.class.isInstance(hint.get("sentry:typeCheckHint"))) {
                        io.sentry.android.core.X x62 = (io.sentry.android.core.X) obj2;
                        x62.f9028M = new CountDownLatch(1);
                        x62.f9026H = false;
                        x62.f9027L = false;
                        it3 = it;
                        i9 = i7;
                    }
                }
            }
            it3 = it;
            i9 = i7;
        }
    }

    public final boolean f(Hint hint) {
        Object obj = hint.get("sentry:typeCheckHint");
        if (obj instanceof io.sentry.hints.f) {
            return ((io.sentry.hints.f) obj).c();
        }
        io.sentry.util.a.o(io.sentry.hints.f.class, obj, this.f10427h);
        return true;
    }
}
