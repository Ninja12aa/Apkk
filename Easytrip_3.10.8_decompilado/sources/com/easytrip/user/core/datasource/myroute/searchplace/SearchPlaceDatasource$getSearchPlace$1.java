package com.easytrip.user.core.datasource.myroute.searchplace;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SearchPlaceDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.myroute.searchplace.SearchPlaceDatasource", f = "SearchPlaceDatasource.kt", i = {}, l = {21, 27}, m = "getSearchPlace", n = {}, s = {})
/* loaded from: classes3.dex */
public final class SearchPlaceDatasource$getSearchPlace$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SearchPlaceDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchPlaceDatasource$getSearchPlace$1(SearchPlaceDatasource searchPlaceDatasource, Continuation<? super SearchPlaceDatasource$getSearchPlace$1> continuation) {
        super(continuation);
        this.this$0 = searchPlaceDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getSearchPlace(null, this);
    }
}
