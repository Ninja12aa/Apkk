package s5;

import java.io.Serializable;
import kotlin.reflect.KCallable;
import kotlin.reflect.KDeclarationContainer;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class c implements KCallable, Serializable {

    /* renamed from: j, reason: collision with root package name */
    public static final Object f14593j = a.f14600b;

    /* renamed from: b, reason: collision with root package name */
    private transient KCallable f14594b;

    /* renamed from: e, reason: collision with root package name */
    protected final Object f14595e;

    /* renamed from: f, reason: collision with root package name */
    private final Class f14596f;

    /* renamed from: g, reason: collision with root package name */
    private final String f14597g;

    /* renamed from: h, reason: collision with root package name */
    private final String f14598h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f14599i;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class a implements Serializable {

        /* renamed from: b, reason: collision with root package name */
        private static final a f14600b = new a();

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public c(Object obj, Class cls, String str, String str2, boolean z6) {
        this.f14595e = obj;
        this.f14596f = cls;
        this.f14597g = str;
        this.f14598h = str2;
        this.f14599i = z6;
    }

    public KCallable c() {
        KCallable kCallable = this.f14594b;
        if (kCallable == null) {
            KCallable d6 = d();
            this.f14594b = d6;
            return d6;
        }
        return kCallable;
    }

    protected abstract KCallable d();

    public Object e() {
        return this.f14595e;
    }

    public String f() {
        return this.f14597g;
    }

    public KDeclarationContainer g() {
        Class cls = this.f14596f;
        if (cls == null) {
            return null;
        }
        if (this.f14599i) {
            return q.b(cls);
        }
        return q.a(cls);
    }

    public String h() {
        return this.f14598h;
    }
}
