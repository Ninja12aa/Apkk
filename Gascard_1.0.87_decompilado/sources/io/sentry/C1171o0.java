package io.sentry;

import java.io.BufferedInputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.o0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1171o0 implements ISerializer {

    /* renamed from: a, reason: collision with root package name */
    public static final C1171o0 f9987a = new Object();

    @Override // io.sentry.ISerializer
    public final Object a(Reader reader, Class cls) {
        return null;
    }

    @Override // io.sentry.ISerializer
    public final SentryEnvelope d(BufferedInputStream bufferedInputStream) {
        return null;
    }

    @Override // io.sentry.ISerializer
    public final String e(Map map) {
        return "";
    }

    @Override // io.sentry.ISerializer
    public final void b(Object obj, Writer writer) {
    }

    @Override // io.sentry.ISerializer
    public final void c(SentryEnvelope sentryEnvelope, OutputStream outputStream) {
    }
}
