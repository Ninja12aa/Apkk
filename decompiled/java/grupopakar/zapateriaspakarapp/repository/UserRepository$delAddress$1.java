package com.grupopakar.zapateriaspakarapp.repository;

import com.google.zxing.pdf417.PDF417Common;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: UserRepository.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.repository.UserRepository", f = "UserRepository.kt", i = {0, 1, 1, 1, 1, 2, 2}, l = {86, 260, PDF417Common.MAX_ROWS_IN_BARCODE}, m = "delAddress", n = {"idAddress", "response", "$this$body$iv", "idAddress", "$i$f$body", "response", "idAddress"}, s = {"I$0", "L$0", "L$1", "I$0", "I$1", "L$0", "I$0"})
/* loaded from: classes3.dex */
final class UserRepository$delAddress$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserRepository$delAddress$1(UserRepository userRepository, Continuation<? super UserRepository$delAddress$1> continuation) {
        super(continuation);
        this.this$0 = userRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.delAddress(0, this);
    }
}
