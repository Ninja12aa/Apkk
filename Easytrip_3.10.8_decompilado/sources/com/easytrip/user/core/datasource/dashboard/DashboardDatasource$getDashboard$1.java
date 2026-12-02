package com.easytrip.user.core.datasource.dashboard;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DashboardDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.dashboard.DashboardDatasource", f = "DashboardDatasource.kt", i = {}, l = {18, 24}, m = "getDashboard", n = {}, s = {})
/* loaded from: classes3.dex */
public final class DashboardDatasource$getDashboard$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DashboardDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashboardDatasource$getDashboard$1(DashboardDatasource dashboardDatasource, Continuation<? super DashboardDatasource$getDashboard$1> continuation) {
        super(continuation);
        this.this$0 = dashboardDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getDashboard(this);
    }
}
