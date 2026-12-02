package company.codeman.efectivale.connection.utils;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import j$.util.Objects;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class MyFirebaseMessagingService extends FirebaseMessagingService {
    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void o(RemoteMessage remoteMessage) {
        remoteMessage.u0();
        if (remoteMessage.t0().size() > 0) {
            Objects.toString(remoteMessage.t0());
        }
        if (remoteMessage.v0() != null) {
            remoteMessage.v0().a();
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void q(String str) {
        t(str);
    }

    private void t(String str) {
    }
}
