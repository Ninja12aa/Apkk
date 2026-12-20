package j0;

import aa.k;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private final Map f29487a = new LinkedHashMap();

    /* renamed from: j0.a$a, reason: collision with other inner class name */
    public static final class C0236a extends a {

        /* renamed from: b, reason: collision with root package name */
        public static final C0236a f29488b = new C0236a();

        private C0236a() {
        }

        @Override // j0.a
        public Object a(b bVar) {
            k.f(bVar, "key");
            return null;
        }
    }

    public interface b {
    }

    public abstract Object a(b bVar);

    public final Map b() {
        return this.f29487a;
    }
}
