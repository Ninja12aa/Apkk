package com.easytrip.user.core.datasource.activeTag;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CategoriesCarDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.activeTag.CategoriesCarDatasource", f = "CategoriesCarDatasource.kt", i = {}, l = {21, 27}, m = "getCategoriesCar", n = {}, s = {})
/* loaded from: classes3.dex */
public final class CategoriesCarDatasource$getCategoriesCar$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CategoriesCarDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoriesCarDatasource$getCategoriesCar$1(CategoriesCarDatasource categoriesCarDatasource, Continuation<? super CategoriesCarDatasource$getCategoriesCar$1> continuation) {
        super(continuation);
        this.this$0 = categoriesCarDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getCategoriesCar(this);
    }
}
