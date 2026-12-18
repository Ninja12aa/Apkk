package com.onesignal;

import androidx.core.app.NotificationCompat;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class OSMutableNotification extends OSNotification {
    /* JADX INFO: Access modifiers changed from: package-private */
    public OSMutableNotification(OSNotification oSNotification) {
        super(oSNotification);
    }

    @Override // com.onesignal.OSNotification
    public void setAndroidNotificationId(int i6) {
        super.setAndroidNotificationId(i6);
    }

    public void setExtender(NotificationCompat.Extender extender) {
        setNotificationExtender(extender);
    }
}
