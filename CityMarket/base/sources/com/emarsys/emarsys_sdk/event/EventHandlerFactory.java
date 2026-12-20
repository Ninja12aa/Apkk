package com.emarsys.emarsys_sdk.event;

import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import p092fd.b;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.H;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EventHandlerFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/emarsys/emarsys_sdk/event/EventHandlerFactory;", "", "binaryMessenger", "Lio/flutter/plugin/common/BinaryMessenger;", "<init>", "(Lio/flutter/plugin/common/BinaryMessenger;)V", "eventChannels", "", "Lcom/emarsys/emarsys_sdk/event/EventHandlerFactory$EventChannelName;", "Lio/flutter/plugin/common/EventChannel;", "create", "Lcom/emarsys/mobileengage/api/event/EventHandler;", "eventChannelName", "EventChannelName", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EventHandlerFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final BinaryMessenger f17001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f17002b;

    /* JADX INFO: compiled from: EventHandlerFactory.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/emarsys/emarsys_sdk/event/EventHandlerFactory$EventChannelName;", "", "channelName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getChannelName", "()Ljava/lang/String;", "PUSH", "SILENT_PUSH", "GEOFENCE", "INAPP", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum EventChannelName {
        PUSH("com.emarsys.events.push"),
        SILENT_PUSH("com.emarsys.events.silentPush"),
        GEOFENCE("com.emarsys.events.geofence"),
        INAPP("com.emarsys.events.inApp");

        private static final /* synthetic */ p092fd.a $ENTRIES = b.a(values());

        @NotNull
        private final String channelName;

        EventChannelName(String str) {
            this.channelName = str;
        }

        @NotNull
        public static p092fd.a<EventChannelName> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getChannelName() {
            return this.channelName;
        }
    }

    public EventHandlerFactory(@NotNull BinaryMessenger binaryMessenger) {
        Intrinsics.checkNotNullParameter(binaryMessenger, "binaryMessenger");
        this.f17001a = binaryMessenger;
        EventChannelName[] eventChannelNameArrValues = EventChannelName.values();
        int iC = H.c(eventChannelNameArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC < 16 ? 16 : iC);
        for (EventChannelName eventChannelName : eventChannelNameArrValues) {
            Pair pair = new Pair(eventChannelName, new EventChannel(this.f17001a, eventChannelName.getChannelName()));
            linkedHashMap.put(pair.f31174a, pair.f31175b);
        }
        this.f17002b = linkedHashMap;
    }

    @NotNull
    public final a a(@NotNull EventChannelName eventChannelName) {
        Intrinsics.checkNotNullParameter(eventChannelName, "eventChannelName");
        a aVar = new a();
        Object obj = this.f17002b.get(eventChannelName);
        Intrinsics.c(obj);
        ((EventChannel) obj).setStreamHandler(aVar);
        return aVar;
    }
}
