package expo.modules.image;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AsyncFunctionBuilder.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0010\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0004H\n¨\u0006\u0005"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "<destruct>", "", "expo/modules/kotlin/functions/AsyncFunctionBuilder$SuspendBody$5"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$Coroutine$3", f = "ExpoImageModule.kt", i = {0, 0, 0, 1, 1}, l = {275, 285}, m = "invokeSuspend", n = {"cacheKey", "context", "isImageRef", "localFilePath", "isImageRef"}, s = {"L$0", "L$1", "Z$0", "L$0", "Z$0"})
/* loaded from: classes4.dex */
public final class ExpoImageModule$definition$lambda$32$$inlined$Coroutine$3 extends SuspendLambda implements Function3<CoroutineScope, Object[], Continuation<? super Object>, Object> {
    /* synthetic */ Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    final /* synthetic */ ExpoImageModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpoImageModule$definition$lambda$32$$inlined$Coroutine$3(Continuation continuation, ExpoImageModule expoImageModule) {
        super(3, continuation);
        this.this$0 = expoImageModule;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object[] objArr, Continuation<? super Object> continuation) {
        return invoke2(coroutineScope, objArr, (Continuation<Object>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Object[] objArr, Continuation<Object> continuation) {
        ExpoImageModule$definition$lambda$32$$inlined$Coroutine$3 expoImageModule$definition$lambda$32$$inlined$Coroutine$3 = new ExpoImageModule$definition$lambda$32$$inlined$Coroutine$3(continuation, this.this$0);
        expoImageModule$definition$lambda$32$$inlined$Coroutine$3.L$0 = objArr;
        return expoImageModule$definition$lambda$32$$inlined$Coroutine$3.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00bf  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L33
            if (r1 == r4) goto L25
            if (r1 != r2) goto L1d
            boolean r0 = r11.Z$0
            java.lang.Object r1 = r11.L$0
            java.io.File r1 = (java.io.File) r1
            kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Throwable -> L1a
            goto Lb0
        L1a:
            r12 = move-exception
            goto Lbd
        L1d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L25:
            boolean r1 = r11.Z$0
            java.lang.Object r4 = r11.L$1
            android.content.Context r4 = (android.content.Context) r4
            java.lang.Object r5 = r11.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r12)
            goto L7c
        L33:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.L$0
            java.lang.Object[] r12 = (java.lang.Object[]) r12
            r1 = 0
            r1 = r12[r1]
            r12 = r12[r4]
            r5 = r11
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r5 = r12
            java.lang.String r5 = (java.lang.String) r5
            expo.modules.kotlin.types.Either r1 = (expo.modules.kotlin.types.Either) r1
            expo.modules.image.ExpoImageModule r12 = r11.this$0
            expo.modules.kotlin.AppContext r12 = r12.getAppContext()
            android.content.Context r12 = r12.getReactContext()
            if (r12 == 0) goto Lc3
            java.lang.Class<expo.modules.image.Image> r6 = expo.modules.image.Image.class
            kotlin.reflect.KClass r6 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r6)
            boolean r6 = r1.isSecondType(r6)
            kotlinx.coroutines.CoroutineDispatcher r7 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r7 = (kotlin.coroutines.CoroutineContext) r7
            expo.modules.image.ExpoImageModule$definition$1$6$localFilePath$1 r8 = new expo.modules.image.ExpoImageModule$definition$1$6$localFilePath$1
            r8.<init>(r6, r1, r12, r3)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r11.L$0 = r5
            r11.L$1 = r12
            r11.Z$0 = r6
            r11.label = r4
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r7, r8, r11)
            if (r1 != r0) goto L79
            goto Lac
        L79:
            r4 = r12
            r12 = r1
            r1 = r6
        L7c:
            java.io.File r12 = (java.io.File) r12
            expo.modules.image.okhttp.GlideUrlWithCustomCacheKey r6 = new expo.modules.image.okhttp.GlideUrlWithCustomCacheKey     // Catch: java.lang.Throwable -> Lb8
            java.net.URI r7 = r12.toURI()     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> Lb8
            com.bumptech.glide.load.model.Headers r8 = com.bumptech.glide.load.model.Headers.DEFAULT     // Catch: java.lang.Throwable -> Lb8
            java.lang.String r9 = r12.getAbsolutePath()     // Catch: java.lang.Throwable -> Lb8
            r6.<init>(r7, r8, r5, r9)     // Catch: java.lang.Throwable -> Lb8
            kotlinx.coroutines.CoroutineDispatcher r5 = kotlinx.coroutines.Dispatchers.getIO()     // Catch: java.lang.Throwable -> Lb8
            kotlin.coroutines.CoroutineContext r5 = (kotlin.coroutines.CoroutineContext) r5     // Catch: java.lang.Throwable -> Lb8
            expo.modules.image.ExpoImageModule$definition$1$6$1 r7 = new expo.modules.image.ExpoImageModule$definition$1$6$1     // Catch: java.lang.Throwable -> Lb8
            r7.<init>(r4, r6, r3)     // Catch: java.lang.Throwable -> Lb8
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7     // Catch: java.lang.Throwable -> Lb8
            r11.L$0 = r12     // Catch: java.lang.Throwable -> Lb8
            r11.L$1 = r3     // Catch: java.lang.Throwable -> Lb8
            r11.Z$0 = r1     // Catch: java.lang.Throwable -> Lb8
            r11.label = r2     // Catch: java.lang.Throwable -> Lb8
            java.lang.Object r2 = kotlinx.coroutines.BuildersKt.withContext(r5, r7, r11)     // Catch: java.lang.Throwable -> Lb8
            if (r2 != r0) goto Lad
        Lac:
            return r0
        Lad:
            r0 = r1
            r1 = r12
            r12 = r2
        Lb0:
            java.io.File r12 = (java.io.File) r12     // Catch: java.lang.Throwable -> L1a
            if (r0 == 0) goto Lb7
            r1.delete()
        Lb7:
            return r12
        Lb8:
            r0 = move-exception
            r10 = r1
            r1 = r12
            r12 = r0
            r0 = r10
        Lbd:
            if (r0 == 0) goto Lc2
            r1.delete()
        Lc2:
            throw r12
        Lc3:
            expo.modules.kotlin.exception.Exceptions$ReactContextLost r12 = new expo.modules.kotlin.exception.Exceptions$ReactContextLost
            r12.<init>()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.image.ExpoImageModule$definition$lambda$32$$inlined$Coroutine$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
