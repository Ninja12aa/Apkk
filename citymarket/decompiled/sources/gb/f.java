package gb;

import java.util.logging.Handler;
import java.util.logging.LogRecord;

/* loaded from: classes3.dex */
public final class f extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public static final f f28231a = new f();

    private f() {
    }

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }

    @Override // java.util.logging.Handler
    public void publish(LogRecord logRecord) {
        int b10;
        aa.k.f(logRecord, "record");
        e eVar = e.f28230c;
        String loggerName = logRecord.getLoggerName();
        aa.k.e(loggerName, "record.loggerName");
        b10 = g.b(logRecord);
        String message = logRecord.getMessage();
        aa.k.e(message, "record.message");
        eVar.a(loggerName, b10, message, logRecord.getThrown());
    }
}
