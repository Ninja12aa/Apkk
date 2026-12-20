package com.medallia.mobile.sdk.internal.eventbus;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: Subscriber.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00052\u0010\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005H&J\u0014\u0010\b\u001a\u00020\u00032\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\u0006H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/medallia/mobile/sdk/internal/eventbus/Subscriber;", "", "onSubscribe", "", "queue", "", "Lcom/medallia/mobile/sdk/internal/eventbus/Event;", "stack", "onEvent", "event", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Subscriber {
    void onEvent(@NotNull Event<?> event);

    void onSubscribe(@NotNull List<? extends Event<?>> queue, @NotNull List<? extends Event<?>> stack);
}
