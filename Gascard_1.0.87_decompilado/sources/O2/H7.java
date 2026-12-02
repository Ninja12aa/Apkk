package O2;

import io.sentry.SentryEvent;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class H7 {
    public static void a(Throwable th, Throwable th2) {
        G5.i.f("<this>", th);
        G5.i.f(SentryEvent.JsonKeys.EXCEPTION, th2);
        if (th != th2) {
            Integer num = A5.a.f59a;
            if (num != null && num.intValue() < 19) {
                Method method = z5.a.f14218a;
                if (method != null) {
                    method.invoke(th, th2);
                    return;
                }
                return;
            }
            th.addSuppressed(th2);
        }
    }

    public static String b(Exception exc) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        exc.printStackTrace(printWriter);
        printWriter.flush();
        String stringWriter2 = stringWriter.toString();
        G5.i.e("toString(...)", stringWriter2);
        return stringWriter2;
    }
}
