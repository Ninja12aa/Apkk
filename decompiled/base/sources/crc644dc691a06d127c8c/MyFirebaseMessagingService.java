package crc644dc691a06d127c8c;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import java.util.ArrayList;
import mono.android.IGCUserPeer;
import mono.android.TypeManager;

/* loaded from: classes2.dex */
public class MyFirebaseMessagingService extends FirebaseMessagingService implements IGCUserPeer {
    private ArrayList refList;

    private native void n_onMessageReceived(RemoteMessage remoteMessage);

    private native void n_onNewToken(String str);

    public MyFirebaseMessagingService() {
        if (getClass() == MyFirebaseMessagingService.class) {
            TypeManager.Activate("Broxel.Firebase.CloudMessaging.Platforms.Android.MyFirebaseMessagingService, Broxel.Firebase.CloudMessaging.Maui", "", this, new Object[0]);
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage remoteMessage) {
        n_onMessageReceived(remoteMessage);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(String str) {
        n_onNewToken(str);
    }

    @Override // mono.android.IGCUserPeer
    public void monodroidAddReference(Object obj) {
        if (this.refList == null) {
            this.refList = new ArrayList();
        }
        this.refList.add(obj);
    }

    @Override // mono.android.IGCUserPeer
    public void monodroidClearReferences() {
        ArrayList arrayList = this.refList;
        if (arrayList != null) {
            arrayList.clear();
        }
    }
}
