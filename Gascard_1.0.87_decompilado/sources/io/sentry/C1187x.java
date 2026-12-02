package io.sentry;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1187x extends AbstractC1179t {

    /* renamed from: e, reason: collision with root package name */
    public final IScopes f10475e;

    /* renamed from: f, reason: collision with root package name */
    public final ISerializer f10476f;

    /* renamed from: g, reason: collision with root package name */
    public final ILogger f10477g;

    public C1187x(IScopes iScopes, ISerializer iSerializer, ILogger iLogger, long j, int i6) {
        super(iScopes, iLogger, j, i6);
        io.sentry.util.a.s("Scopes are required.", iScopes);
        this.f10475e = iScopes;
        io.sentry.util.a.s("Serializer is required.", iSerializer);
        this.f10476f = iSerializer;
        io.sentry.util.a.s("Logger is required.", iLogger);
        this.f10477g = iLogger;
    }

    public static void c(C1187x c1187x, File file, io.sentry.hints.h hVar) {
        ILogger iLogger = c1187x.f10477g;
        if (!hVar.a()) {
            try {
                if (!file.delete()) {
                    iLogger.r(SentryLevel.ERROR, "Failed to delete '%s' %s", file.getAbsolutePath(), "after trying to capture it");
                }
            } catch (Throwable th) {
                iLogger.C(SentryLevel.ERROR, th, "Failed to delete '%s' %s", file.getAbsolutePath(), "after trying to capture it");
            }
            iLogger.r(SentryLevel.DEBUG, "Deleted file %s.", file.getAbsolutePath());
            return;
        }
        iLogger.r(SentryLevel.INFO, "File not deleted since retry was marked. %s.", file.getAbsolutePath());
    }

    @Override // io.sentry.AbstractC1179t
    public final boolean a(String str) {
        return str.endsWith(".envelope");
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0140, code lost:
    
        if (r2 != null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0117, code lost:
    
        c(r8, r9, (io.sentry.hints.h) r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0163, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0160, code lost:
    
        if (r2 != null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0115, code lost:
    
        if (r2 != null) goto L56;
     */
    @Override // io.sentry.AbstractC1179t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(File file, Hint hint) {
        Object obj;
        boolean isFile = file.isFile();
        ILogger iLogger = this.f10477g;
        if (!isFile) {
            iLogger.r(SentryLevel.DEBUG, "'%s' is not a file.", file.getAbsolutePath());
            return;
        }
        if (!file.getName().endsWith(".envelope")) {
            iLogger.r(SentryLevel.DEBUG, "File '%s' doesn't match extension expected.", file.getAbsolutePath());
            return;
        }
        if (!file.getParentFile().canWrite()) {
            iLogger.r(SentryLevel.WARNING, "File '%s' cannot be deleted so it will not be processed.", file.getAbsolutePath());
            return;
        }
        try {
            try {
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                    try {
                        SentryEnvelope d6 = this.f10476f.d(bufferedInputStream);
                        if (d6 == null) {
                            iLogger.r(SentryLevel.ERROR, "Failed to deserialize cached envelope %s", file.getAbsolutePath());
                        } else {
                            this.f10475e.captureEnvelope(d6, hint);
                        }
                        Object obj2 = hint.get("sentry:typeCheckHint");
                        if (io.sentry.hints.f.class.isInstance(hint.get("sentry:typeCheckHint")) && obj2 != null) {
                            if (!((io.sentry.hints.f) obj2).c()) {
                                iLogger.r(SentryLevel.WARNING, "Timed out waiting for envelope submission.", new Object[0]);
                            }
                        } else {
                            io.sentry.util.a.o(io.sentry.hints.f.class, obj2, iLogger);
                        }
                        bufferedInputStream.close();
                        Object obj3 = hint.get("sentry:typeCheckHint");
                        if (io.sentry.hints.h.class.isInstance(hint.get("sentry:typeCheckHint")) && obj3 != null) {
                            c(this, file, (io.sentry.hints.h) obj3);
                        } else {
                            io.sentry.util.a.o(io.sentry.hints.h.class, obj3, iLogger);
                        }
                    } catch (Throwable th) {
                        try {
                            bufferedInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    Object obj4 = hint.get("sentry:typeCheckHint");
                    if (io.sentry.hints.h.class.isInstance(hint.get("sentry:typeCheckHint")) && obj4 != null) {
                        c(this, file, (io.sentry.hints.h) obj4);
                    } else {
                        io.sentry.util.a.o(io.sentry.hints.h.class, obj4, iLogger);
                    }
                    throw th3;
                }
            } catch (IOException e5) {
                iLogger.C(SentryLevel.ERROR, e5, "I/O on file '%s' failed.", file.getAbsolutePath());
                obj = hint.get("sentry:typeCheckHint");
                if (io.sentry.hints.h.class.isInstance(hint.get("sentry:typeCheckHint"))) {
                }
                io.sentry.util.a.o(io.sentry.hints.h.class, obj, iLogger);
            }
        } catch (FileNotFoundException e6) {
            iLogger.C(SentryLevel.ERROR, e6, "File '%s' cannot be found.", file.getAbsolutePath());
            obj = hint.get("sentry:typeCheckHint");
            if (io.sentry.hints.h.class.isInstance(hint.get("sentry:typeCheckHint"))) {
            }
            io.sentry.util.a.o(io.sentry.hints.h.class, obj, iLogger);
        } catch (Throwable th4) {
            iLogger.C(SentryLevel.ERROR, th4, "Failed to capture cached envelope %s", file.getAbsolutePath());
            Object obj5 = hint.get("sentry:typeCheckHint");
            if (io.sentry.hints.h.class.isInstance(hint.get("sentry:typeCheckHint")) && obj5 != null) {
                ((io.sentry.hints.h) obj5).e(false);
                iLogger.C(SentryLevel.INFO, th4, "File '%s' won't retry.", file.getAbsolutePath());
            } else {
                io.sentry.util.a.o(io.sentry.hints.h.class, obj5, iLogger);
            }
            obj = hint.get("sentry:typeCheckHint");
            if (io.sentry.hints.h.class.isInstance(hint.get("sentry:typeCheckHint"))) {
            }
            io.sentry.util.a.o(io.sentry.hints.h.class, obj, iLogger);
        }
    }
}
