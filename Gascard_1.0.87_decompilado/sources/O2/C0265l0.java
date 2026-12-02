package O2;

import java.util.logging.Logger;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0265l0 {

    /* renamed from: a, reason: collision with root package name */
    public final C0244j f2973a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final String f2974b;

    /* renamed from: c, reason: collision with root package name */
    public volatile Logger f2975c;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, O2.j] */
    public C0265l0(Class cls) {
        this.f2974b = cls.getName();
    }

    public final Logger a() {
        Logger logger = this.f2975c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f2973a) {
            try {
                Logger logger2 = this.f2975c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f2974b);
                this.f2975c = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
