package x5;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class r extends kotlin.coroutines.a implements ContinuationInterceptor {

    /* renamed from: e, reason: collision with root package name */
    public static final a f15509e = new a(null);

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a extends kotlin.coroutines.b {

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: x5.r$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static final class C0175a extends s5.i implements Function1 {

            /* renamed from: b, reason: collision with root package name */
            public static final C0175a f15510b = new C0175a();

            C0175a() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final r invoke(CoroutineContext.Element element) {
                if (element instanceof r) {
                    return (r) element;
                }
                return null;
            }
        }

        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        private a() {
            super(ContinuationInterceptor.f13336a, C0175a.f15510b);
        }
    }

    public r() {
        super(ContinuationInterceptor.f13336a);
    }

    @Override // kotlin.coroutines.ContinuationInterceptor
    public final void c(Continuation continuation) {
        ((kotlinx.coroutines.internal.b) continuation).l();
    }

    @Override // kotlin.coroutines.ContinuationInterceptor
    public final Continuation j(Continuation continuation) {
        return new kotlinx.coroutines.internal.b(this, continuation);
    }

    @Override // kotlin.coroutines.a, kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element m(CoroutineContext.Key key) {
        return ContinuationInterceptor.a.a(this, key);
    }

    public abstract void m0(CoroutineContext coroutineContext, Runnable runnable);

    public boolean t0(CoroutineContext coroutineContext) {
        return true;
    }

    public String toString() {
        return v.a(this) + '@' + v.b(this);
    }

    public r u0(int i6) {
        kotlinx.coroutines.internal.e.a(i6);
        return new kotlinx.coroutines.internal.d(this, i6);
    }
}
