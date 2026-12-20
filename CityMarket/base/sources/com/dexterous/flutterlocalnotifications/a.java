package com.dexterous.flutterlocalnotifications;

import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.dexterous.flutterlocalnotifications.models.NotificationDetails;
import java.util.ArrayList;

/* JADX INFO: compiled from: ForegroundService.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends Service {
    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        int i12 = Build.VERSION.SDK_INT;
        b bVar = i12 >= 33 ? (b) intent.getSerializableExtra("com.dexterous.flutterlocalnotifications.ForegroundServiceStartParameter", b.class) : (b) intent.getSerializableExtra("com.dexterous.flutterlocalnotifications.ForegroundServiceStartParameter");
        Notification notificationCreateNotification = FlutterLocalNotificationsPlugin.createNotification(this, bVar.f16947a);
        NotificationDetails notificationDetails = bVar.f16947a;
        ArrayList<Integer> arrayList = bVar.f16949c;
        if (arrayList == null || i12 < 29) {
            startForeground(notificationDetails.f16957id.intValue(), notificationCreateNotification);
        } else {
            int iIntValue = notificationDetails.f16957id.intValue();
            int iIntValue2 = arrayList.get(0).intValue();
            for (int i13 = 1; i13 < arrayList.size(); i13++) {
                iIntValue2 |= arrayList.get(i13).intValue();
            }
            startForeground(iIntValue, notificationCreateNotification, iIntValue2);
        }
        return bVar.f16948b;
    }
}
