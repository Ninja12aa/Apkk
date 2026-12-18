package s5;

import java.io.Serializable;
import kotlin.reflect.KCallable;
import kotlin.reflect.KDeclarationContainer;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class c implements KCallable, Serializable {

    /* renamed from: j, reason: collision with root package name */
    public static final Object f14591j = a.f14598b;

    /* renamed from: b, reason: collision with root package name */
    private transient KCallable f14592b;

    /* renamed from: e, reason: collision with root package name */
    protected final Object f14593e;

    /* renamed from: f, reason: collision with root package name */
    private final Class f14594f;

    /* renamed from: g, reason: collision with root package name */
    private final String f14595g;

    /* renamed from: h, reason: collision with root package name */
    private final String f14596h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f14597i;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    private static class a implements Serializable {

        /* renamed from: b, reason: collision with root package name */
        private static final a f14598b = new a();

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public c(Object obj, Class cls, String str, String str2, boolean z6) {
        this.f14593e = obj;
        this.f14594f = cls;
        this.f14595g = str;
        this.f14596h = str2;
        this.f14597i = z6;
    }

    public KCallable c() {
        KCallable kCallable = this.f14592b;
        if (kCallable == null) {
            KCallable d6 = d();
            this.f14592b = d6;
            return d6;
        }
        return kCallable;
    }

    protected abstract KCallable d();

    public Object e() {
        return this.f14593e;
    }

    public String f() {
        return this.f14595g;
    }

    public KDeclarationContainer g() {
        Class cls = this.f14594f;
        if (cls == null) {
            return null;
        }
        if (this.f14597i) {
            return q.b(cls);
        }
        return q.a(cls);
    }

    public String h() {
        return this.f14596h;
    }
}
