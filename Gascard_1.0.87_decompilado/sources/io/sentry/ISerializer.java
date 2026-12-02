package io.sentry;

import java.io.BufferedInputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface ISerializer {
    Object a(Reader reader, Class cls);

    void b(Object obj, Writer writer);

    void c(SentryEnvelope sentryEnvelope, OutputStream outputStream);

    SentryEnvelope d(BufferedInputStream bufferedInputStream);

    String e(Map map);
}
