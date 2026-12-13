package io.capawesome.capacitorjs.plugins.firebase.messaging;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.List;

/* loaded from: classes2.dex */
public class FirebaseMessaging {
    private NotificationManager notificationManager;
    private FirebaseMessagingPlugin plugin;

    public FirebaseMessaging(FirebaseMessagingPlugin firebaseMessagingPlugin) {
        this.plugin = firebaseMessagingPlugin;
        this.notificationManager = (NotificationManager) firebaseMessagingPlugin.getActivity().getSystemService("notification");
    }

    public void getToken(final GetTokenResultCallback getTokenResultCallback) {
        getFirebaseMessagingInstance().setAutoInitEnabled(true);
        getFirebaseMessagingInstance().getToken().addOnCompleteListener(new OnCompleteListener() { // from class: io.capawesome.capacitorjs.plugins.firebase.messaging.FirebaseMessaging$$ExternalSyntheticLambda4
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                FirebaseMessaging.lambda$getToken$0(GetTokenResultCallback.this, task);
            }
        });
    }

    static /* synthetic */ void lambda$getToken$0(GetTokenResultCallback getTokenResultCallback, Task task) {
        if (!task.isSuccessful()) {
            Exception exception = task.getException();
            Log.w("FirebaseMessaging", "Fetching FCM registration token failed", exception);
            getTokenResultCallback.error(exception.getMessage());
            return;
        }
        getTokenResultCallback.success((String) task.getResult());
    }

    public void deleteToken() {
        getFirebaseMessagingInstance().deleteToken();
    }

    public StatusBarNotification[] getDeliveredNotifications() {
        StatusBarNotification[] activeNotifications;
        if (Build.VERSION.SDK_INT < 23) {
            return new StatusBarNotification[0];
        }
        activeNotifications = this.notificationManager.getActiveNotifications();
        return activeNotifications;
    }

    public void removeDeliveredNotifications(List<String> list, List<String> list2) {
        for (int i = 0; i < list.size(); i++) {
            try {
                this.notificationManager.cancel(list.get(i), Integer.parseInt(list2.get(i)));
            } catch (NumberFormatException e) {
                Log.w("FirebaseMessaging", "removeDeliveredNotifications failed", e);
            }
        }
    }

    public void removeAllDeliveredNotifications() {
        this.notificationManager.cancelAll();
    }

    public void subscribeToTopic(String str) {
        getFirebaseMessagingInstance().subscribeToTopic(str);
    }

    public void unsubscribeFromTopic(String str) {
        getFirebaseMessagingInstance().unsubscribeFromTopic(str);
    }

    public void createChannel(NotificationChannel notificationChannel) {
        this.notificationManager.createNotificationChannel(notificationChannel);
    }

    public void deleteChannelById(String str) {
        this.notificationManager.deleteNotificationChannel(str);
    }

    public List<NotificationChannel> getNotificationChannels() {
        List<NotificationChannel> notificationChannels;
        notificationChannels = this.notificationManager.getNotificationChannels();
        return notificationChannels;
    }

    private com.google.firebase.messaging.FirebaseMessaging getFirebaseMessagingInstance() {
        return com.google.firebase.messaging.FirebaseMessaging.getInstance();
    }
}
