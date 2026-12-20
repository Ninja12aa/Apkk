package retrofit2;

import java.lang.reflect.Method;
import kotlin.KotlinNullPointerException;
import kotlin.Result;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3289l;
import p316te.InterfaceC3285j;
import p316te.X;

/* JADX INFO: compiled from: KotlinExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u001c\u0010\u0002\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0002\u0010\u0003\u001a'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0000*\u00020\u0004*\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\u0006\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0000*\u00020\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0005H\u0087@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a)\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0007\u001a\u001b\u0010\u000e\u001a\u00020\r*\u00060\u000bj\u0002`\fH\u0080@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"T", "Lretrofit2/Retrofit;", "create", "(Lretrofit2/Retrofit;)Ljava/lang/Object;", "", "Lretrofit2/Call;", "await", "(Lretrofit2/Call;Lcd/b;)Ljava/lang/Object;", "awaitNullable", "Lretrofit2/Response;", "awaitResponse", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "suspendAndThrow", "(Ljava/lang/Exception;Lcd/b;)Ljava/lang/Object;", "retrofit"}, k = 2, mv = {1, 4, 0})
public final class KotlinExtensions {

    /* JADX INFO: renamed from: retrofit2.KotlinExtensions$suspendAndThrow$1, reason: invalid class name */
    /* JADX INFO: compiled from: KotlinExtensions.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00060\u0000j\u0002`\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0080@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Ljava/lang/Exception;", "Lkotlin/Exception;", "Lcd/b;", "", "continuation", "", "suspendAndThrow", "(Ljava/lang/Exception;Lcd/b;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 0})
    @e(c = "retrofit2.KotlinExtensions", f = "KotlinExtensions.kt", l = {113}, m = "suspendAndThrow")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(p045cd.b bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KotlinExtensions.suspendAndThrow(null, this);
        }
    }

    @Nullable
    public static final <T> Object await(@NotNull Call<T> call, @NotNull p045cd.b<? super T> frame) throws Throwable {
        final C3289l c3289l = new C3289l(p061dd.a.b(frame), 1);
        c3289l.w(new KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$1(call));
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$await$2$2
            @Override // retrofit2.Callback
            public void onFailure(@NotNull Call<T> call2, @NotNull Throwable t10) {
                Intrinsics.e(call2, "call");
                Intrinsics.e(t10, "t");
                InterfaceC3285j interfaceC3285j = c3289l;
                Result.a aVar = Result.f10350b;
                interfaceC3285j.resumeWith(q.a(t10));
            }

            @Override // retrofit2.Callback
            public void onResponse(@NotNull Call<T> call2, @NotNull Response<T> response) {
                Intrinsics.e(call2, "call");
                Intrinsics.e(response, "response");
                if (!response.isSuccessful()) {
                    InterfaceC3285j interfaceC3285j = c3289l;
                    HttpException httpException = new HttpException(response);
                    Result.a aVar = Result.f10350b;
                    interfaceC3285j.resumeWith(q.a(httpException));
                    return;
                }
                T tBody = response.body();
                if (tBody != null) {
                    InterfaceC3285j interfaceC3285j2 = c3289l;
                    Result.a aVar2 = Result.f10350b;
                    interfaceC3285j2.resumeWith(tBody);
                    return;
                }
                Object objTag = call2.request().tag(Invocation.class);
                if (objTag == null) {
                    Intrinsics.k();
                }
                Intrinsics.b(objTag, "call.request().tag(Invocation::class.java)!!");
                Method method = ((Invocation) objTag).method();
                StringBuilder sb2 = new StringBuilder("Response from ");
                Intrinsics.b(method, "method");
                Class<?> declaringClass = method.getDeclaringClass();
                Intrinsics.b(declaringClass, "method.declaringClass");
                sb2.append(declaringClass.getName());
                sb2.append('.');
                sb2.append(method.getName());
                sb2.append(" was null but response body type was declared as non-null");
                KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException(sb2.toString());
                InterfaceC3285j interfaceC3285j3 = c3289l;
                Result.a aVar3 = Result.f10350b;
                interfaceC3285j3.resumeWith(q.a(kotlinNullPointerException));
            }
        });
        Object objR = c3289l.r();
        if (objR == CoroutineSingletons.COROUTINE_SUSPENDED) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR;
    }

    @Nullable
    public static final <T> Object awaitNullable(@NotNull Call<T> call, @NotNull p045cd.b<? super T> frame) throws Throwable {
        final C3289l c3289l = new C3289l(p061dd.a.b(frame), 1);
        c3289l.w(new KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$2(call));
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$await$4$2
            @Override // retrofit2.Callback
            public void onFailure(@NotNull Call<T> call2, @NotNull Throwable t10) {
                Intrinsics.e(call2, "call");
                Intrinsics.e(t10, "t");
                InterfaceC3285j interfaceC3285j = c3289l;
                Result.a aVar = Result.f10350b;
                interfaceC3285j.resumeWith(q.a(t10));
            }

            @Override // retrofit2.Callback
            public void onResponse(@NotNull Call<T> call2, @NotNull Response<T> response) {
                Intrinsics.e(call2, "call");
                Intrinsics.e(response, "response");
                if (response.isSuccessful()) {
                    InterfaceC3285j interfaceC3285j = c3289l;
                    T tBody = response.body();
                    Result.a aVar = Result.f10350b;
                    interfaceC3285j.resumeWith(tBody);
                    return;
                }
                InterfaceC3285j interfaceC3285j2 = c3289l;
                HttpException httpException = new HttpException(response);
                Result.a aVar2 = Result.f10350b;
                interfaceC3285j2.resumeWith(q.a(httpException));
            }
        });
        Object objR = c3289l.r();
        if (objR == CoroutineSingletons.COROUTINE_SUSPENDED) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR;
    }

    @Nullable
    public static final <T> Object awaitResponse(@NotNull Call<T> call, @NotNull p045cd.b<? super Response<T>> frame) throws Throwable {
        final C3289l c3289l = new C3289l(p061dd.a.b(frame), 1);
        c3289l.w(new KotlinExtensions$awaitResponse$$inlined$suspendCancellableCoroutine$lambda$1(call));
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$awaitResponse$2$2
            @Override // retrofit2.Callback
            public void onFailure(@NotNull Call<T> call2, @NotNull Throwable t10) {
                Intrinsics.e(call2, "call");
                Intrinsics.e(t10, "t");
                InterfaceC3285j interfaceC3285j = c3289l;
                Result.a aVar = Result.f10350b;
                interfaceC3285j.resumeWith(q.a(t10));
            }

            @Override // retrofit2.Callback
            public void onResponse(@NotNull Call<T> call2, @NotNull Response<T> response) {
                Intrinsics.e(call2, "call");
                Intrinsics.e(response, "response");
                InterfaceC3285j interfaceC3285j = c3289l;
                Result.a aVar = Result.f10350b;
                interfaceC3285j.resumeWith(response);
            }
        });
        Object objR = c3289l.r();
        if (objR == CoroutineSingletons.COROUTINE_SUSPENDED) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR;
    }

    public static final /* synthetic */ <T> T create(@NotNull Retrofit create) {
        Intrinsics.e(create, "$this$create");
        Intrinsics.h();
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final Object suspendAndThrow(@NotNull final Exception exc, @NotNull p045cd.b<?> bVar) {
        final AnonymousClass1 frame;
        if (bVar instanceof AnonymousClass1) {
            frame = (AnonymousClass1) bVar;
            int i10 = frame.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                frame.label = i10 - Integer.MIN_VALUE;
            } else {
                frame = new AnonymousClass1(bVar);
            }
        } else {
            frame = new AnonymousClass1(bVar);
        }
        Object obj = frame.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = frame.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
            return Unit.f31176a;
        }
        q.b(obj);
        frame.L$0 = exc;
        frame.label = 1;
        X.f36277a.U0(frame.getF37585b(), new Runnable() { // from class: retrofit2.KotlinExtensions$suspendAndThrow$$inlined$suspendCoroutineUninterceptedOrReturn$lambda$1
            @Override // java.lang.Runnable
            public final void run() {
                p045cd.b bVarB = p061dd.a.b(frame);
                Exception exc2 = exc;
                Result.a aVar = Result.f10350b;
                bVarB.resumeWith(q.a(exc2));
            }
        });
        Intrinsics.checkNotNullParameter(frame, "frame");
        return coroutineSingletons;
    }
}
