package io.invertase.firebase.messaging;

import com.facebook.react.bridge.WritableMap;
import com.google.firebase.messaging.RemoteMessage;

/* loaded from: classes2.dex */
public interface ReactNativeFirebaseMessagingStore {
    void clearFirebaseMessage(String remoteMessageId);

    @Deprecated
    RemoteMessage getFirebaseMessage(String remoteMessageId);

    WritableMap getFirebaseMessageMap(String remoteMessageId);

    void storeFirebaseMessage(RemoteMessage remoteMessage);
}
