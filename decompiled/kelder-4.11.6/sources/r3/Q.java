package r3;

import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class Q {

    /* renamed from: a, reason: collision with root package name */
    public final Object f11633a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final String f11634b;

    /* renamed from: c, reason: collision with root package name */
    public volatile Logger f11635c;

    public Q(Class cls) {
        this.f11634b = cls.getName();
    }

    public final Logger a() {
        Logger logger = this.f11635c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f11633a) {
            try {
                Logger logger2 = this.f11635c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f11634b);
                this.f11635c = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
