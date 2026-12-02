package io.sentry.android.core.anr;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.cache.tape.h;
import io.sentry.hints.j;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements AutoCloseable {

    /* renamed from: H, reason: collision with root package name */
    public final io.sentry.cache.tape.e f9077H;

    /* JADX WARN: Type inference failed for: r5v3, types: [io.sentry.cache.tape.e, java.lang.Object] */
    public d(SentryOptions sentryOptions, File file) {
        h hVar;
        ILogger logger = sentryOptions.getLogger();
        try {
            try {
                try {
                    hVar = new h(file, h.P(file, true), 120, true);
                } finally {
                }
            } catch (IOException unused) {
                if (file.delete()) {
                    try {
                        hVar = new h(file, h.P(file, true), 120, true);
                    } finally {
                    }
                } else {
                    throw new IOException("Could not delete file");
                }
            }
        } catch (IOException e5) {
            logger.E(SentryLevel.ERROR, "Failed to create stacktrace queue", e5);
            hVar = null;
        }
        if (hVar == null) {
            this.f9077H = new Object();
        } else {
            this.f9077H = new io.sentry.cache.tape.c(hVar, new j(11));
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f9077H.close();
    }
}
