package com.grupopakar.zapateriaspakarapp;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import io.ktor.http.LinkHeader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* compiled from: FirebaseNotificationService.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J>\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0002J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000e\u001a\u00020\nH\u0002¨\u0006\u0011"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/FirebaseNotificationService;", "Lcom/google/firebase/messaging/FirebaseMessagingService;", "<init>", "()V", "onMessageReceived", "", "message", "Lcom/google/firebase/messaging/RemoteMessage;", "showNotification", LinkHeader.Parameters.Title, "", "body", "imageUrl", "actividad", ImagesContract.URL, "getBitmapFromUrl", "Landroid/graphics/Bitmap;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FirebaseNotificationService extends FirebaseMessagingService {
    public static final int $stable = 8;

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage message) {
        String str;
        String str2;
        String str3;
        Uri imageUrl;
        Intrinsics.checkNotNullParameter(message, "message");
        super.onMessageReceived(message);
        if (message.getNotification() != null) {
            RemoteMessage.Notification notification = message.getNotification();
            str3 = null;
            str = notification != null ? notification.getTitle() : null;
            RemoteMessage.Notification notification2 = message.getNotification();
            str2 = notification2 != null ? notification2.getBody() : null;
            RemoteMessage.Notification notification3 = message.getNotification();
            if (notification3 != null && (imageUrl = notification3.getImageUrl()) != null) {
                str3 = imageUrl.toString();
            }
        } else {
            str = message.getData().get(LinkHeader.Parameters.Title);
            if (str == null) {
                str = Strings.lb_notif;
            }
            String str4 = message.getData().get("body");
            if (str4 == null) {
                str4 = Strings.lb_new_msg;
            }
            str2 = str4;
            str3 = message.getData().get("image");
        }
        showNotification(str, str2, str3, message.getData().get("actividad"), message.getData().get(ImagesContract.URL));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showNotification(String title, String body, String imageUrl, String actividad, String url) {
        Bitmap bitmapFromUrl;
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (Build.VERSION.SDK_INT >= 26) {
            notificationManager.createNotificationChannel(new NotificationChannel(Strings.lb_cart_channel, Strings.lb_notif_general, 4));
        }
        int nextInt = Random.INSTANCE.nextInt(1000, 9999);
        FirebaseNotificationService firebaseNotificationService = this;
        Intent intent = new Intent(firebaseNotificationService, (Class<?>) MainActivity.class);
        intent.setFlags(268468224);
        intent.putExtra("actividad", actividad);
        intent.putExtra(ImagesContract.URL, url);
        NotificationCompat.Builder contentIntent = new NotificationCompat.Builder(firebaseNotificationService, Strings.lb_cart_channel).setContentTitle(title).setContentText(body).setSmallIcon(R.drawable.logo_pakar_noti).setPriority(1).setAutoCancel(true).setContentIntent(PendingIntent.getActivity(firebaseNotificationService, 0, intent, 201326592));
        Intrinsics.checkNotNullExpressionValue(contentIntent, "setContentIntent(...)");
        String str = imageUrl;
        if (str != null && str.length() != 0 && (bitmapFromUrl = getBitmapFromUrl(imageUrl)) != null) {
            contentIntent.setStyle(new NotificationCompat.BigPictureStyle().bigPicture(bitmapFromUrl));
            contentIntent.setLargeIcon(bitmapFromUrl);
        }
        if (Build.VERSION.SDK_INT >= 33 && !NotificationManagerCompat.from(firebaseNotificationService).areNotificationsEnabled()) {
            System.out.println((Object) "⚠️ No tienes permisos de notificación en Android 13+. Habilítalos en configuración.");
        } else {
            notificationManager.notify(nextInt, contentIntent.build());
        }
    }

    private final Bitmap getBitmapFromUrl(String url) {
        try {
            URLConnection openConnection = new URL(url).openConnection();
            Intrinsics.checkNotNull(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            httpURLConnection.setDoInput(true);
            httpURLConnection.connect();
            return BitmapFactory.decodeStream(httpURLConnection.getInputStream());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
