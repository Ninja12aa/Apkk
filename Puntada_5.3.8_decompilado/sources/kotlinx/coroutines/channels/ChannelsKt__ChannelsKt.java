package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.channels.ChannelResult;

/* loaded from: classes2.dex */
abstract /* synthetic */ class ChannelsKt__ChannelsKt {
    public static final Object trySendBlocking(SendChannel sendChannel, Object obj) {
        Object runBlocking$default;
        Object mo561trySendJP2dKIU = sendChannel.mo561trySendJP2dKIU(obj);
        if (mo561trySendJP2dKIU instanceof ChannelResult.Failed) {
            runBlocking$default = BuildersKt__BuildersKt.runBlocking$default(null, new ChannelsKt__ChannelsKt$trySendBlocking$2(sendChannel, obj, null), 1, null);
            return ((ChannelResult) runBlocking$default).m572unboximpl();
        }
        return ChannelResult.Companion.m575successJP2dKIU(Unit.INSTANCE);
    }
}
