package com.grupopakar.zapateriaspakarapp.repository;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: UserRepository.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.repository.UserRepository", f = "UserRepository.kt", i = {0, 0, 1, 1, 1, 1, 1, 2, 2, 2}, l = {225, 260, 229}, m = "activeScheme", n = {"idUser", HintConstants.AUTOFILL_HINT_PHONE, "idUser", HintConstants.AUTOFILL_HINT_PHONE, "response", "$this$body$iv", "$i$f$body", "idUser", HintConstants.AUTOFILL_HINT_PHONE, "response"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2"})
/* loaded from: classes3.dex */
final class UserRepository$activeScheme$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserRepository$activeScheme$1(UserRepository userRepository, Continuation<? super UserRepository$activeScheme$1> continuation) {
        super(continuation);
        this.this$0 = userRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.activeScheme(null, null, this);
    }
}
