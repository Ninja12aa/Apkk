package com.grupopakar.zapateriaspakarapp.repository;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.location.LocationRequestCompat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: UserRepository.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.repository.UserRepository", f = "UserRepository.kt", i = {0, 0, 1, 1, 1, 1, 1, 2, 2, 2}, l = {LocationRequestCompat.QUALITY_LOW_POWER, 260, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR}, m = "delFavorite", n = {"key", "idUser", "key", "idUser", "response", "$this$body$iv", "$i$f$body", "key", "idUser", "response"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2"})
/* loaded from: classes3.dex */
final class UserRepository$delFavorite$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UserRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UserRepository$delFavorite$1(UserRepository userRepository, Continuation<? super UserRepository$delFavorite$1> continuation) {
        super(continuation);
        this.this$0 = userRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.delFavorite(null, null, this);
    }
}
