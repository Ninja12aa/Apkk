package y8;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.io.Closeable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes3.dex */
public class b {

    /* renamed from: d, reason: collision with root package name */
    private static final Logger f36544d = Logger.getLogger(b.class.getName());

    /* renamed from: e, reason: collision with root package name */
    private static final y8.c f36545e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f36546f;

    /* renamed from: g, reason: collision with root package name */
    private static final AtomicReference f36547g;

    /* renamed from: a, reason: collision with root package name */
    private InterfaceC0325b f36548a = new d(this, null);

    /* renamed from: b, reason: collision with root package name */
    final y8.c f36549b;

    /* renamed from: c, reason: collision with root package name */
    final int f36550c;

    public static final class a extends b implements Closeable {
    }

    /* renamed from: y8.b$b, reason: collision with other inner class name */
    public interface InterfaceC0325b {
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        private final String f36551a;

        /* renamed from: b, reason: collision with root package name */
        private final Object f36552b;

        c(String str) {
            this(str, null);
        }

        public Object a() {
            return b(b.g());
        }

        public Object b(b bVar) {
            Object j10 = bVar.j(this);
            return j10 == null ? this.f36552b : j10;
        }

        public String toString() {
            return this.f36551a;
        }

        c(String str, Object obj) {
            this.f36551a = (String) b.e(str, AppMeasurementSdk.ConditionalUserProperty.NAME);
            this.f36552b = obj;
        }
    }

    private class d implements InterfaceC0325b {
        private d() {
        }

        /* synthetic */ d(b bVar, y8.a aVar) {
            this();
        }
    }

    public static abstract class e {
        public abstract b a();

        public abstract void b(b bVar, b bVar2);

        public abstract b c(b bVar);
    }

    static {
        y8.c cVar = new y8.c();
        f36545e = cVar;
        f36546f = new b(null, cVar);
        f36547g = new AtomicReference();
    }

    private b(b bVar, y8.c cVar) {
        d(bVar);
        this.f36549b = cVar;
        int i10 = bVar == null ? 0 : bVar.f36550c + 1;
        this.f36550c = i10;
        n(i10);
    }

    static a d(b bVar) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object e(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(String.valueOf(obj2));
    }

    private static e f() {
        try {
            com.fasterxml.jackson.core.sym.a.a(f36547g, null, (e) Class.forName("io.grpc.override.ContextStorageOverride").getConstructor(new Class[0]).newInstance(new Object[0]));
        } catch (ClassNotFoundException e10) {
            if (com.fasterxml.jackson.core.sym.a.a(f36547g, null, new y8.d())) {
                f36544d.log(Level.FINE, "Storage override doesn't exist. Using default", (Throwable) e10);
            }
        } catch (Exception e11) {
            throw new RuntimeException("Storage override failed to initialize", e11);
        }
        return (e) f36547g.get();
    }

    public static b g() {
        b a10 = k().a();
        return a10 == null ? f36546f : a10;
    }

    public static c i(String str) {
        return new c(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object j(c cVar) {
        return this.f36549b.a(cVar);
    }

    static e k() {
        e eVar = (e) f36547g.get();
        return eVar == null ? f() : eVar;
    }

    private static void n(int i10) {
        if (i10 == 1000) {
            f36544d.log(Level.SEVERE, "Context ancestry chain length is abnormally long. This suggests an error in application code. Length exceeded: 1000", (Throwable) new Exception());
        }
    }

    public b c() {
        b c10 = k().c(this);
        return c10 == null ? f36546f : c10;
    }

    public void h(b bVar) {
        e(bVar, "toAttach");
        k().b(this, bVar);
    }

    public b p(c cVar, Object obj) {
        return new b(this, this.f36549b.b(cVar, obj));
    }
}
