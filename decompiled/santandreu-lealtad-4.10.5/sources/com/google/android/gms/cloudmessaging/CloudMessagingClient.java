package com.google.android.gms.cloudmessaging;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;

/* compiled from: com.google.android.gms:play-services-cloud-messaging@@17.4.0 */
/* loaded from: classes3.dex */
public interface CloudMessagingClient extends HasApiKey<Api.ApiOptions.NoOptions> {
    Task<String> register(RegisterRequest registerRequest);

    Task<Void> unregister(UnregisterRequest unregisterRequest);
}
