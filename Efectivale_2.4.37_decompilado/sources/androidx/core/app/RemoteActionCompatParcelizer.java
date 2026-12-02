package androidx.core.app;

import android.app.PendingIntent;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@RestrictTo
/* loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(androidx.versionedparcelable.a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f2633a = (IconCompat) aVar.v(remoteActionCompat.f2633a, 1);
        remoteActionCompat.f2634b = aVar.l(remoteActionCompat.f2634b, 2);
        remoteActionCompat.f2635c = aVar.l(remoteActionCompat.f2635c, 3);
        remoteActionCompat.f2636d = (PendingIntent) aVar.r(remoteActionCompat.f2636d, 4);
        remoteActionCompat.f2637e = aVar.h(remoteActionCompat.f2637e, 5);
        remoteActionCompat.f2638f = aVar.h(remoteActionCompat.f2638f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, androidx.versionedparcelable.a aVar) {
        aVar.x(false, false);
        aVar.M(remoteActionCompat.f2633a, 1);
        aVar.D(remoteActionCompat.f2634b, 2);
        aVar.D(remoteActionCompat.f2635c, 3);
        aVar.H(remoteActionCompat.f2636d, 4);
        aVar.z(remoteActionCompat.f2637e, 5);
        aVar.z(remoteActionCompat.f2638f, 6);
    }
}
