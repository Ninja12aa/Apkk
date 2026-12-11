package expo.modules;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ReactActivityDelegateWrapper.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "expo.modules.ReactActivityDelegateWrapper$onCreate$2", f = "ReactActivityDelegateWrapper.kt", i = {}, l = {145, 164}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
final class ReactActivityDelegateWrapper$onCreate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ReactActivityDelegateWrapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReactActivityDelegateWrapper$onCreate$2(ReactActivityDelegateWrapper reactActivityDelegateWrapper, Continuation<? super ReactActivityDelegateWrapper$onCreate$2> continuation) {
        super(2, continuation);
        this.this$0 = reactActivityDelegateWrapper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReactActivityDelegateWrapper$onCreate$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ReactActivityDelegateWrapper$onCreate$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a3, code lost:
    
        if (r8 == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a5, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0031, code lost:
    
        if (r8 == r0) goto L22;
     */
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r8)
            goto La6
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1b:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L34
        L1f:
            kotlin.ResultKt.throwOnFailure(r8)
            expo.modules.ReactActivityDelegateWrapper r8 = r7.this$0
            expo.modules.core.interfaces.ReactActivityHandler$DelayLoadAppHandler r1 = expo.modules.ReactActivityDelegateWrapper.access$getDelayLoadAppHandler(r8)
            r4 = r7
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r7.label = r3
            java.lang.Object r8 = expo.modules.ReactActivityDelegateWrapper.access$awaitDelayLoadAppWhenReady(r8, r1, r4)
            if (r8 != r0) goto L34
            goto La5
        L34:
            expo.modules.ReactActivityDelegateWrapper r8 = r7.this$0
            kotlinx.coroutines.CompletableDeferred r8 = expo.modules.ReactActivityDelegateWrapper.access$getLoadAppReady$p(r8)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r8.complete(r1)
            int r8 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            if (r8 < r1) goto L5a
            expo.modules.ReactActivityDelegateWrapper r8 = r7.this$0
            boolean r8 = r8.isWideColorGamutEnabled()
            if (r8 == 0) goto L5a
            expo.modules.ReactActivityDelegateWrapper r8 = r7.this$0
            com.facebook.react.ReactActivity r8 = expo.modules.ReactActivityDelegateWrapper.access$getActivity$p(r8)
            android.view.Window r8 = r8.getWindow()
            r8.setColorMode(r3)
        L5a:
            expo.modules.ReactActivityDelegateWrapper r8 = r7.this$0
            android.os.Bundle r8 = r8.composeLaunchOptions()
            com.facebook.react.ReactDelegate r1 = new com.facebook.react.ReactDelegate
            expo.modules.ReactActivityDelegateWrapper r4 = r7.this$0
            android.app.Activity r4 = r4.getPlainActivity()
            expo.modules.ReactActivityDelegateWrapper r5 = r7.this$0
            com.facebook.react.ReactHost r5 = r5.getReactHost()
            expo.modules.ReactActivityDelegateWrapper r6 = r7.this$0
            java.lang.String r6 = r6.getMainComponentName()
            r1.<init>(r4, r5, r6, r8)
            java.lang.Class<com.facebook.react.ReactActivityDelegate> r8 = com.facebook.react.ReactActivityDelegate.class
            java.lang.String r4 = "mReactDelegate"
            java.lang.reflect.Field r8 = r8.getDeclaredField(r4)
            r8.setAccessible(r3)
            expo.modules.ReactActivityDelegateWrapper r3 = r7.this$0
            com.facebook.react.ReactActivityDelegate r3 = r3.getDelegate()
            r8.set(r3, r1)
            expo.modules.ReactActivityDelegateWrapper r8 = r7.this$0
            java.lang.String r8 = r8.getMainComponentName()
            if (r8 == 0) goto La6
            expo.modules.ReactActivityDelegateWrapper r8 = r7.this$0
            java.lang.String r1 = r8.getMainComponentName()
            r3 = r7
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r7.label = r2
            r2 = 0
            java.lang.Object r8 = expo.modules.ReactActivityDelegateWrapper.access$loadAppImpl(r8, r1, r2, r3)
            if (r8 != r0) goto La6
        La5:
            return r0
        La6:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.ReactActivityDelegateWrapper$onCreate$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
