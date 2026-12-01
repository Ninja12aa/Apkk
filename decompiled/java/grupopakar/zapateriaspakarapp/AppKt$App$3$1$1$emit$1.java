package com.grupopakar.zapateriaspakarapp;

import com.grupopakar.zapateriaspakarapp.AppKt$App$3$1;
import com.grupopakar.zapateriaspakarapp.viewmodel.SnackbarMessage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: App.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.AppKt$App$3$1$1", f = "App.kt", i = {0, 0}, l = {147}, m = "emit", n = {"message", "snackbarJob"}, s = {"L$0", "L$1"})
/* loaded from: classes3.dex */
final class AppKt$App$3$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppKt$App$3$1.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AppKt$App$3$1$1$emit$1(AppKt$App$3$1.AnonymousClass1<? super T> anonymousClass1, Continuation<? super AppKt$App$3$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((SnackbarMessage) null, (Continuation<? super Unit>) this);
    }
}
