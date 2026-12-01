package com.grupopakar.zapateriaspakarapp.repository;

import androidx.appcompat.app.AppCompatDelegate;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ListProductsRepository.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.repository.ListProductsRepository", f = "ListProductsRepository.kt", i = {0, 0, 1, 1, 1, 1, 1, 2, 2, 2}, l = {105, 131, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY}, m = "deleteTokenNotification", n = {"idUser", "token", "idUser", "token", "response", "$this$body$iv", "$i$f$body", "idUser", "token", "response"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2"})
/* loaded from: classes3.dex */
final class ListProductsRepository$deleteTokenNotification$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ListProductsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ListProductsRepository$deleteTokenNotification$1(ListProductsRepository listProductsRepository, Continuation<? super ListProductsRepository$deleteTokenNotification$1> continuation) {
        super(continuation);
        this.this$0 = listProductsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.deleteTokenNotification(null, null, this);
    }
}
