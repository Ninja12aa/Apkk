package io.sentry;

import java.util.Locale;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public enum i1 implements T {
    TRACE(1),
    DEBUG(5),
    INFO(9),
    WARN(13),
    ERROR(17),
    FATAL(21);

    private final int severityNumber;

    i1(int i6) {
        this.severityNumber = i6;
    }

    public int getSeverityNumber() {
        return this.severityNumber;
    }

    @Override // io.sentry.T
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.q(name().toLowerCase(Locale.ROOT));
    }
}
