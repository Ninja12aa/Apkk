package com.grupopakar.zapateriaspakarapp.ui.components;

import com.grupopakar.zapateriaspakarapp.ui.components.DialogAppKt$DialogApp$1$1;
import com.grupopakar.zapateriaspakarapp.viewmodel.SnackbarMessage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: DialogApp.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.ui.components.DialogAppKt$DialogApp$1$1$1", f = "DialogApp.kt", i = {0}, l = {44}, m = "emit", n = {"message"}, s = {"L$0"})
/* loaded from: classes3.dex */
final class DialogAppKt$DialogApp$1$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DialogAppKt$DialogApp$1$1.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    DialogAppKt$DialogApp$1$1$1$emit$1(DialogAppKt$DialogApp$1$1.AnonymousClass1<? super T> anonymousClass1, Continuation<? super DialogAppKt$DialogApp$1$1$1$emit$1> continuation) {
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
