package retrofit2;

import g5.l;
import g5.m;
import g5.r;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmName;
import kotlinx.coroutines.CancellableContinuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x5.b0;
import x5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@JvmName
/* loaded from: classes.dex */
public final class KotlinExtensions {
    @Nullable
    public static final <T> Object await(@NotNull Call<T> call, @NotNull Continuation<? super T> continuation) {
        final h hVar = new h(k5.b.b(continuation), 1);
        hVar.a(new KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$1(call));
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$await$2$2
            @Override // retrofit2.Callback
            public void onFailure(@NotNull Call<T> call2, @NotNull Throwable th) {
                s5.h.g(call2, "call");
                s5.h.g(th, "t");
                CancellableContinuation cancellableContinuation = CancellableContinuation.this;
                l.a aVar = l.f11908b;
                cancellableContinuation.resumeWith(l.a(m.a(th)));
            }

            @Override // retrofit2.Callback
            public void onResponse(@NotNull Call<T> call2, @NotNull Response<T> response) {
                s5.h.g(call2, "call");
                s5.h.g(response, "response");
                if (response.isSuccessful()) {
                    T body = response.body();
                    if (body == null) {
                        Object k6 = call2.request().k(Invocation.class);
                        if (k6 == null) {
                            s5.h.p();
                        }
                        s5.h.b(k6, "call.request().tag(Invocation::class.java)!!");
                        Method method = ((Invocation) k6).method();
                        StringBuilder sb = new StringBuilder();
                        sb.append("Response from ");
                        s5.h.b(method, "method");
                        Class<?> declaringClass = method.getDeclaringClass();
                        s5.h.b(declaringClass, "method.declaringClass");
                        sb.append(declaringClass.getName());
                        sb.append('.');
                        sb.append(method.getName());
                        sb.append(" was null but response body type was declared as non-null");
                        g5.e eVar = new g5.e(sb.toString());
                        CancellableContinuation cancellableContinuation = CancellableContinuation.this;
                        l.a aVar = l.f11908b;
                        cancellableContinuation.resumeWith(l.a(m.a(eVar)));
                        return;
                    }
                    CancellableContinuation.this.resumeWith(l.a(body));
                    return;
                }
                CancellableContinuation cancellableContinuation2 = CancellableContinuation.this;
                HttpException httpException = new HttpException(response);
                l.a aVar2 = l.f11908b;
                cancellableContinuation2.resumeWith(l.a(m.a(httpException)));
            }
        });
        Object r6 = hVar.r();
        if (r6 == k5.b.c()) {
            kotlin.coroutines.jvm.internal.e.c(continuation);
        }
        return r6;
    }

    @JvmName
    @Nullable
    public static final <T> Object awaitNullable(@NotNull Call<T> call, @NotNull Continuation<? super T> continuation) {
        final h hVar = new h(k5.b.b(continuation), 1);
        hVar.a(new KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$2(call));
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$await$4$2
            @Override // retrofit2.Callback
            public void onFailure(@NotNull Call<T> call2, @NotNull Throwable th) {
                s5.h.g(call2, "call");
                s5.h.g(th, "t");
                CancellableContinuation cancellableContinuation = CancellableContinuation.this;
                l.a aVar = l.f11908b;
                cancellableContinuation.resumeWith(l.a(m.a(th)));
            }

            @Override // retrofit2.Callback
            public void onResponse(@NotNull Call<T> call2, @NotNull Response<T> response) {
                s5.h.g(call2, "call");
                s5.h.g(response, "response");
                if (response.isSuccessful()) {
                    CancellableContinuation.this.resumeWith(l.a(response.body()));
                    return;
                }
                CancellableContinuation cancellableContinuation = CancellableContinuation.this;
                HttpException httpException = new HttpException(response);
                l.a aVar = l.f11908b;
                cancellableContinuation.resumeWith(l.a(m.a(httpException)));
            }
        });
        Object r6 = hVar.r();
        if (r6 == k5.b.c()) {
            kotlin.coroutines.jvm.internal.e.c(continuation);
        }
        return r6;
    }

    @Nullable
    public static final <T> Object awaitResponse(@NotNull Call<T> call, @NotNull Continuation<? super Response<T>> continuation) {
        final h hVar = new h(k5.b.b(continuation), 1);
        hVar.a(new KotlinExtensions$awaitResponse$$inlined$suspendCancellableCoroutine$lambda$1(call));
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$awaitResponse$2$2
            @Override // retrofit2.Callback
            public void onFailure(@NotNull Call<T> call2, @NotNull Throwable th) {
                s5.h.g(call2, "call");
                s5.h.g(th, "t");
                CancellableContinuation cancellableContinuation = CancellableContinuation.this;
                l.a aVar = l.f11908b;
                cancellableContinuation.resumeWith(l.a(m.a(th)));
            }

            @Override // retrofit2.Callback
            public void onResponse(@NotNull Call<T> call2, @NotNull Response<T> response) {
                s5.h.g(call2, "call");
                s5.h.g(response, "response");
                CancellableContinuation.this.resumeWith(l.a(response));
            }
        });
        Object r6 = hVar.r();
        if (r6 == k5.b.c()) {
            kotlin.coroutines.jvm.internal.e.c(continuation);
        }
        return r6;
    }

    public static final /* synthetic */ <T> T create(@NotNull Retrofit retrofit) {
        s5.h.g(retrofit, "$this$create");
        s5.h.k(4, "T");
        return (T) retrofit.create(Object.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object suspendAndThrow(@NotNull final Exception exc, @NotNull Continuation<?> continuation) {
        final KotlinExtensions$suspendAndThrow$1 kotlinExtensions$suspendAndThrow$1;
        int i6;
        if (continuation instanceof KotlinExtensions$suspendAndThrow$1) {
            kotlinExtensions$suspendAndThrow$1 = (KotlinExtensions$suspendAndThrow$1) continuation;
            int i7 = kotlinExtensions$suspendAndThrow$1.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                kotlinExtensions$suspendAndThrow$1.label = i7 - Integer.MIN_VALUE;
                Object obj = kotlinExtensions$suspendAndThrow$1.result;
                Object c7 = k5.b.c();
                i6 = kotlinExtensions$suspendAndThrow$1.label;
                if (i6 == 0) {
                    if (i6 == 1) {
                        m.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    m.b(obj);
                    kotlinExtensions$suspendAndThrow$1.L$0 = exc;
                    kotlinExtensions$suspendAndThrow$1.label = 1;
                    b0.a().m0(kotlinExtensions$suspendAndThrow$1.getContext(), new Runnable() { // from class: retrofit2.KotlinExtensions$suspendAndThrow$$inlined$suspendCoroutineUninterceptedOrReturn$lambda$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            Continuation b7 = k5.b.b(Continuation.this);
                            Exception exc2 = exc;
                            l.a aVar = l.f11908b;
                            b7.resumeWith(l.a(m.a(exc2)));
                        }
                    });
                    Object c8 = k5.b.c();
                    if (c8 == k5.b.c()) {
                        kotlin.coroutines.jvm.internal.e.c(kotlinExtensions$suspendAndThrow$1);
                    }
                    if (c8 == c7) {
                        return c7;
                    }
                }
                return r.f11914a;
            }
        }
        kotlinExtensions$suspendAndThrow$1 = new KotlinExtensions$suspendAndThrow$1(continuation);
        Object obj2 = kotlinExtensions$suspendAndThrow$1.result;
        Object c72 = k5.b.c();
        i6 = kotlinExtensions$suspendAndThrow$1.label;
        if (i6 == 0) {
        }
        return r.f11914a;
    }
}
