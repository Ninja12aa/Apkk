package com.grupopakar.zapateriaspakarapp.viewmodel;

import androidx.compose.material3.MenuKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: NavigationViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel", f = "NavigationViewModel.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2}, l = {113, 116, MenuKt.InTransitionDuration}, m = "validatePermission", n = {"permission", "context", "onGranted", "permission", "context", "onGranted", "permission", "context", "onGranted", "granted"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "Z$0"})
/* loaded from: classes3.dex */
final class NavigationViewModel$validatePermission$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ NavigationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NavigationViewModel$validatePermission$1(NavigationViewModel navigationViewModel, Continuation<? super NavigationViewModel$validatePermission$1> continuation) {
        super(continuation);
        this.this$0 = navigationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.validatePermission(null, null, null, this);
    }
}
