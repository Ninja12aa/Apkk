package com.google.firebase.sessions;

import android.content.ServiceConnection;
import android.os.Messenger;

/* loaded from: classes2.dex */
public interface SessionLifecycleServiceBinder {
    void bindToService(Messenger messenger, ServiceConnection serviceConnection);
}
