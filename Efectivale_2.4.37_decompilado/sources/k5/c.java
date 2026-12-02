package k5;

import g5.m;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.e;
import kotlin.coroutines.jvm.internal.g;
import kotlin.jvm.functions.Function2;
import s5.h;
import s5.t;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class c {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a extends g {

        /* renamed from: b, reason: collision with root package name */
        private int f13306b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2 f13307e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ Object f13308f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Continuation continuation, Function2 function2, Object obj) {
            super(continuation);
            this.f13307e = function2;
            this.f13308f = obj;
            h.d(continuation, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object obj) {
            int i6 = this.f13306b;
            if (i6 != 0) {
                if (i6 == 1) {
                    this.f13306b = 2;
                    m.b(obj);
                    return obj;
                }
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f13306b = 1;
            m.b(obj);
            h.d(this.f13307e, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
            return ((Function2) t.b(this.f13307e, 2)).b(this.f13308f, this);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends kotlin.coroutines.jvm.internal.c {

        /* renamed from: b, reason: collision with root package name */
        private int f13309b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2 f13310e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ Object f13311f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Continuation continuation, CoroutineContext coroutineContext, Function2 function2, Object obj) {
            super(continuation, coroutineContext);
            this.f13310e = function2;
            this.f13311f = obj;
            h.d(continuation, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object obj) {
            int i6 = this.f13309b;
            if (i6 != 0) {
                if (i6 == 1) {
                    this.f13309b = 2;
                    m.b(obj);
                    return obj;
                }
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f13309b = 1;
            m.b(obj);
            h.d(this.f13310e, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
            return ((Function2) t.b(this.f13310e, 2)).b(this.f13311f, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Continuation a(Function2 function2, Object obj, Continuation continuation) {
        h.f(function2, "<this>");
        h.f(continuation, "completion");
        Continuation<?> a7 = e.a(continuation);
        if (function2 instanceof kotlin.coroutines.jvm.internal.a) {
            return ((kotlin.coroutines.jvm.internal.a) function2).create(obj, a7);
        }
        CoroutineContext context = a7.getContext();
        if (context == kotlin.coroutines.c.f13341b) {
            return new a(a7, function2, obj);
        }
        return new b(a7, context, function2, obj);
    }

    public static Continuation b(Continuation continuation) {
        kotlin.coroutines.jvm.internal.c cVar;
        Continuation<Object> intercepted;
        h.f(continuation, "<this>");
        if (continuation instanceof kotlin.coroutines.jvm.internal.c) {
            cVar = (kotlin.coroutines.jvm.internal.c) continuation;
        } else {
            cVar = null;
        }
        if (cVar != null && (intercepted = cVar.intercepted()) != null) {
            return intercepted;
        }
        return continuation;
    }
}
