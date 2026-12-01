package com.grupopakar.zapateriaspakarapp.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: UserViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel$inputText$1", f = "UserViewModel.kt", i = {}, l = {377}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class UserViewModel$inputText$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $input;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    int label;
    final /* synthetic */ UserViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserViewModel$inputText$1(UserViewModel userViewModel, String str, NavigationViewModel navigationViewModel, Continuation<? super UserViewModel$inputText$1> continuation) {
        super(2, continuation);
        this.this$0 = userViewModel;
        this.$input = str;
        this.$navigationViewModel = navigationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserViewModel$inputText$1(this.this$0, this.$input, this.$navigationViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UserViewModel$inputText$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InlineMethods
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to process method for inline: com.grupopakar.zapateriaspakarapp.viewmodel.UserState.copy$default(com.grupopakar.zapateriaspakarapp.viewmodel.UserState, com.grupopakar.zapateriaspakarapp.viewmodel.LoyaltyStatus, com.grupopakar.zapateriaspakarapp.dto.UserGeneralDTO, java.util.List, com.grupopakar.zapateriaspakarapp.dto.UserValidateMember, java.util.List, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.util.List, java.lang.String, java.util.List, int, boolean, java.lang.String, boolean, int, java.lang.Object):com.grupopakar.zapateriaspakarapp.viewmodel.UserState
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:79)
        	at jadx.core.dex.visitors.InlineMethods.visit(InlineMethods.java:49)
        Caused by: java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList.removeIf(ArrayList.java:1768)
        	at java.base/java.util.ArrayList.removeIf(ArrayList.java:1743)
        	at jadx.core.dex.instructions.args.SSAVar.removeUse(SSAVar.java:141)
        	at jadx.core.dex.instructions.args.SSAVar.use(SSAVar.java:134)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:493)
        	at jadx.core.dex.instructions.mods.TernaryInsn.rebindArgs(TernaryInsn.java:92)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:496)
        	at jadx.core.utils.BlockUtils.replaceInsn(BlockUtils.java:1122)
        	at jadx.core.utils.BlockUtils.replaceInsn(BlockUtils.java:1131)
        	at jadx.core.dex.visitors.InlineMethods.inlineMethod(InlineMethods.java:118)
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:77)
        	... 1 more
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            r26 = this;
            r1 = r26
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r1.label
            r3 = 1
            if (r2 == 0) goto L1d
            if (r2 != r3) goto L15
            kotlin.ResultKt.throwOnFailure(r27)     // Catch: java.lang.Exception -> L13
            r2 = r27
            goto L34
        L13:
            r0 = move-exception
            goto L72
        L15:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L1d:
            kotlin.ResultKt.throwOnFailure(r27)
            com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel r2 = r1.this$0     // Catch: java.lang.Exception -> L13
            com.grupopakar.zapateriaspakarapp.repository.UserRepository r2 = com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel.access$getAccess$p(r2)     // Catch: java.lang.Exception -> L13
            java.lang.String r4 = r1.$input     // Catch: java.lang.Exception -> L13
            r5 = r1
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5     // Catch: java.lang.Exception -> L13
            r1.label = r3     // Catch: java.lang.Exception -> L13
            java.lang.Object r2 = r2.inputText(r4, r5)     // Catch: java.lang.Exception -> L13
            if (r2 != r0) goto L34
            return r0
        L34:
            r10 = r2
            java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Exception -> L13
            com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel r0 = r1.this$0     // Catch: java.lang.Exception -> L13
            kotlinx.coroutines.flow.MutableStateFlow r0 = com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel.access$get_state$p(r0)     // Catch: java.lang.Exception -> L13
            com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel r2 = r1.this$0     // Catch: java.lang.Exception -> L13
            kotlinx.coroutines.flow.MutableStateFlow r2 = com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel.access$get_state$p(r2)     // Catch: java.lang.Exception -> L13
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Exception -> L13
            r3 = r2
            com.grupopakar.zapateriaspakarapp.viewmodel.UserState r3 = (com.grupopakar.zapateriaspakarapp.viewmodel.UserState) r3     // Catch: java.lang.Exception -> L13
            r24 = 1048511(0xfffbf, float:1.469277E-39)
            r25 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            com.grupopakar.zapateriaspakarapp.viewmodel.UserState r2 = com.grupopakar.zapateriaspakarapp.viewmodel.UserState.copy$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)     // Catch: java.lang.Exception -> L13
            r0.setValue(r2)     // Catch: java.lang.Exception -> L13
            goto Lbd
        L72:
            com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel r2 = r1.$navigationViewModel
            java.lang.String r0 = r0.getMessage()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            com.grupopakar.zapateriaspakarapp.enums.SnackbarType r3 = com.grupopakar.zapateriaspakarapp.enums.SnackbarType.ERROR
            r2.showMessage(r0, r3)
            com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel r0 = r1.this$0
            kotlinx.coroutines.flow.MutableStateFlow r0 = com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel.access$get_state$p(r0)
            com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel r2 = r1.this$0
            kotlinx.coroutines.flow.MutableStateFlow r2 = com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel.access$get_state$p(r2)
            java.lang.Object r2 = r2.getValue()
            r3 = r2
            com.grupopakar.zapateriaspakarapp.viewmodel.UserState r3 = (com.grupopakar.zapateriaspakarapp.viewmodel.UserState) r3
            r24 = 1048511(0xfffbf, float:1.469277E-39)
            r25 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            java.lang.String r10 = ""
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            com.grupopakar.zapateriaspakarapp.viewmodel.UserState r2 = com.grupopakar.zapateriaspakarapp.viewmodel.UserState.copy$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r0.setValue(r2)
        Lbd:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel$inputText$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
