package com.medallia.mobile.sdk.internal.eventbus;

import io.flutter.plugins.firebase.crashlytics.Constants;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: Event.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00028\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/medallia/mobile/sdk/internal/eventbus/Event;", "T", "", "id", "", "getId", "()I", "payload", "getPayload", "()Ljava/lang/Object;", Constants.TIMESTAMP, "", "getTimestamp", "()J", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Event<T> {
    int getId();

    T getPayload();

    long getTimestamp();
}
