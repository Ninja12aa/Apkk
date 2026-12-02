package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.ThreadContextElement;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static final n f13442a = new n("NO_THREAD_ELEMENTS");

    /* renamed from: b, reason: collision with root package name */
    private static final Function2 f13443b = a.f13446b;

    /* renamed from: c, reason: collision with root package name */
    private static final Function2 f13444c = b.f13447b;

    /* renamed from: d, reason: collision with root package name */
    private static final Function2 f13445d = c.f13448b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static final class a extends s5.i implements Function2 {

        /* renamed from: b, reason: collision with root package name */
        public static final a f13446b = new a();

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object b(Object obj, CoroutineContext.Element element) {
            Integer num;
            int i6;
            if (element instanceof ThreadContextElement) {
                if (obj instanceof Integer) {
                    num = (Integer) obj;
                } else {
                    num = null;
                }
                if (num != null) {
                    i6 = num.intValue();
                } else {
                    i6 = 1;
                }
                if (i6 == 0) {
                    return element;
                }
                return Integer.valueOf(i6 + 1);
            }
            return obj;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static final class b extends s5.i implements Function2 {

        /* renamed from: b, reason: collision with root package name */
        public static final b f13447b = new b();

        b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ThreadContextElement b(ThreadContextElement threadContextElement, CoroutineContext.Element element) {
            if (threadContextElement != null) {
                return threadContextElement;
            }
            if (element instanceof ThreadContextElement) {
                return (ThreadContextElement) element;
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static final class c extends s5.i implements Function2 {

        /* renamed from: b, reason: collision with root package name */
        public static final c f13448b = new c();

        c() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final t b(t tVar, CoroutineContext.Element element) {
            if (element instanceof ThreadContextElement) {
                ThreadContextElement threadContextElement = (ThreadContextElement) element;
                tVar.a(threadContextElement, threadContextElement.f0(tVar.f13449a));
            }
            return tVar;
        }
    }

    public static final void a(CoroutineContext coroutineContext, Object obj) {
        if (obj == f13442a) {
            return;
        }
        if (obj instanceof t) {
            ((t) obj).b(coroutineContext);
            return;
        }
        Object W = coroutineContext.W(null, f13444c);
        if (W != null) {
            ((ThreadContextElement) W).T(coroutineContext, obj);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
    }

    public static final Object b(CoroutineContext coroutineContext) {
        Object W = coroutineContext.W(0, f13443b);
        s5.h.c(W);
        return W;
    }

    public static final Object c(CoroutineContext coroutineContext, Object obj) {
        if (obj == null) {
            obj = b(coroutineContext);
        }
        if (obj == 0) {
            return f13442a;
        }
        if (obj instanceof Integer) {
            return coroutineContext.W(new t(coroutineContext, ((Number) obj).intValue()), f13445d);
        }
        return ((ThreadContextElement) obj).f0(coroutineContext);
    }
}
