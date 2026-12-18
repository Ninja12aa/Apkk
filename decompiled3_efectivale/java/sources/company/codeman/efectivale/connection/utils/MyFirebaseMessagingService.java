package company.codeman.efectivale.connection.utils;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import company.codeman.efectivale.navigations.splash.SplashActivity;
import java.util.Map;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class MyFirebaseMessagingService extends FirebaseMessagingService {
    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void o(RemoteMessage remoteMessage) {
        RemoteMessage.a u02 = remoteMessage.u0();
        if (u02 != null) {
            if (Build.VERSION.SDK_INT >= 33 && ContextCompat.a(this, "android.permission.POST_NOTIFICATIONS") != 0) {
                return;
            }
            Intent intent = new Intent(this, (Class<?>) SplashActivity.class);
            intent.addFlags(268468224);
            for (Map.Entry entry : remoteMessage.t0().entrySet()) {
                intent.putExtra((String) entry.getKey(), (String) entry.getValue());
            }
            NotificationManagerCompat.d(this).f((int) System.currentTimeMillis(), new NotificationCompat.d(this, "avisos").A(2131230998).m(u02.c()).l(u02.a()).C(new NotificationCompat.b().h(u02.a())).y(1).g(true).k(PendingIntent.getActivity(this, (int) System.currentTimeMillis(), intent, 201326592)).b());
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void q(String str) {
    }
}
