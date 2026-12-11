package expo.modules.fetch;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Response;

/* compiled from: NativeResponse.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "expo.modules.fetch.NativeResponse$onResponse$1", f = "NativeResponse.kt", i = {}, l = {146, 150, 150}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
final class NativeResponse$onResponse$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Response $response;
    Object L$0;
    int label;
    final /* synthetic */ NativeResponse this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NativeResponse$onResponse$1(Response response, NativeResponse nativeResponse, Continuation<? super NativeResponse$onResponse$1> continuation) {
        super(2, continuation);
        this.$response = response;
        this.this$0 = nativeResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NativeResponse$onResponse$1(this.$response, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((NativeResponse$onResponse$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r8, r1, r2) == r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b3, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
    
        if (r8 == r0) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2, types: [okhttp3.Response] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L2d
            if (r1 == r5) goto L27
            if (r1 == r4) goto L23
            if (r1 == r3) goto L1a
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1a:
            java.lang.Object r0 = r7.L$0
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lb5
        L23:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6f
        L27:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L2b
            goto L4e
        L2b:
            r8 = move-exception
            goto L91
        L2d:
            kotlin.ResultKt.throwOnFailure(r8)
            okhttp3.Response r8 = r7.$response
            okhttp3.ResponseBody r8 = r8.body()
            if (r8 == 0) goto Lb6
            okio.BufferedSource r8 = r8.getSource()
            if (r8 != 0) goto L40
            goto Lb6
        L40:
            expo.modules.fetch.NativeResponse r1 = r7.this$0     // Catch: java.lang.Throwable -> L2b
            r6 = r7
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6     // Catch: java.lang.Throwable -> L2b
            r7.label = r5     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r8 = expo.modules.fetch.NativeResponse.access$pumpResponseBodyStream(r1, r8, r6)     // Catch: java.lang.Throwable -> L2b
            if (r8 != r0) goto L4e
            goto Lb3
        L4e:
            kotlinx.coroutines.NonCancellable r8 = kotlinx.coroutines.NonCancellable.INSTANCE
            kotlinx.coroutines.CoroutineDispatcher r1 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            kotlin.coroutines.CoroutineContext r8 = r8.plus(r1)
            expo.modules.fetch.NativeResponse$onResponse$1$1 r1 = new expo.modules.fetch.NativeResponse$onResponse$1$1
            okhttp3.Response r3 = r7.$response
            r1.<init>(r3, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r2 = r7
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r7.label = r4
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r1, r2)
            if (r8 != r0) goto L6f
            goto Lb3
        L6f:
            expo.modules.fetch.NativeResponse r8 = r7.this$0
            expo.modules.fetch.ResponseState r8 = expo.modules.fetch.NativeResponse.access$getState(r8)
            expo.modules.fetch.ResponseState r0 = expo.modules.fetch.ResponseState.BODY_STREAMING_STARTED
            if (r8 != r0) goto L80
            expo.modules.fetch.NativeResponse r8 = r7.this$0
            java.lang.String r0 = "didComplete"
            r8.emit(r0)
        L80:
            expo.modules.fetch.NativeResponse r8 = r7.this$0
            expo.modules.fetch.ResponseState r0 = expo.modules.fetch.ResponseState.BODY_COMPLETED
            expo.modules.fetch.NativeResponse.access$setState(r8, r0)
            expo.modules.fetch.NativeResponse r8 = r7.this$0
            java.lang.String r0 = "readyForJSFinalization"
            r8.emit(r0)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L91:
            kotlinx.coroutines.NonCancellable r1 = kotlinx.coroutines.NonCancellable.INSTANCE
            kotlinx.coroutines.CoroutineDispatcher r4 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r4 = (kotlin.coroutines.CoroutineContext) r4
            kotlin.coroutines.CoroutineContext r1 = r1.plus(r4)
            expo.modules.fetch.NativeResponse$onResponse$1$1 r4 = new expo.modules.fetch.NativeResponse$onResponse$1$1
            okhttp3.Response r5 = r7.$response
            r4.<init>(r5, r2)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r2 = r7
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r7.L$0 = r8
            r7.label = r3
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r1, r4, r2)
            if (r1 != r0) goto Lb4
        Lb3:
            return r0
        Lb4:
            r0 = r8
        Lb5:
            throw r0
        Lb6:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.fetch.NativeResponse$onResponse$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: NativeResponse.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.fetch.NativeResponse$onResponse$1$1", f = "NativeResponse.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: expo.modules.fetch.NativeResponse$onResponse$1$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Response $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Response response, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$response = response;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$response, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$response.close();
            return Unit.INSTANCE;
        }
    }
}
