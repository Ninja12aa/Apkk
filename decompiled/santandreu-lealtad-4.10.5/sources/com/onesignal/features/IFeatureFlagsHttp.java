package com.onesignal.features;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* compiled from: IFeatureFlagsHttp.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/onesignal/features/IFeatureFlagsHttp;", "", "get", "Lcom/onesignal/features/FeatureFlagsHttpResponse;", "relativePath", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface IFeatureFlagsHttp {
    Object get(String str, Continuation<? super FeatureFlagsHttpResponse> continuation) throws Exception;
}
