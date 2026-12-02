package com.easytrip.user.core.datasource.appnotices;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AppNoticesDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.appnotices.AppNoticesDatasource", f = "AppNoticesDatasource.kt", i = {}, l = {18, 24}, m = "getAppNotices", n = {}, s = {})
/* loaded from: classes3.dex */
public final class AppNoticesDatasource$getAppNotices$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppNoticesDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppNoticesDatasource$getAppNotices$1(AppNoticesDatasource appNoticesDatasource, Continuation<? super AppNoticesDatasource$getAppNotices$1> continuation) {
        super(continuation);
        this.this$0 = appNoticesDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getAppNotices(this);
    }
}
