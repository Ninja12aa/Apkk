package c9;

import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes3.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    private static final Logger f5884a = Logger.getLogger(v.class.getName());

    /* renamed from: b, reason: collision with root package name */
    private static final q f5885b = c(q.class.getClassLoader());

    public static d9.b a() {
        return f5885b.a();
    }

    public static t b() {
        return f5885b.b();
    }

    static q c(ClassLoader classLoader) {
        try {
            return (q) b9.a.a(Class.forName("io.opencensus.impl.trace.TraceComponentImpl", true, classLoader), q.class);
        } catch (ClassNotFoundException e10) {
            f5884a.log(Level.FINE, "Couldn't load full implementation for TraceComponent, now trying to load lite implementation.", (Throwable) e10);
            try {
                return (q) b9.a.a(Class.forName("io.opencensus.impllite.trace.TraceComponentImplLite", true, classLoader), q.class);
            } catch (ClassNotFoundException e11) {
                f5884a.log(Level.FINE, "Couldn't load lite implementation for TraceComponent, now using default implementation for TraceComponent.", (Throwable) e11);
                return q.c();
            }
        }
    }
}
