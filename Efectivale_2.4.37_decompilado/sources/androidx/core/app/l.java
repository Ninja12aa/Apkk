package androidx.core.app;

import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.onesignal.OneSignalDbContract;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f2672a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static final Object f2673b = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Bundle a(NotificationCompat.Action action) {
        int i6;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        IconCompat d6 = action.d();
        if (d6 != null) {
            i6 = d6.e();
        } else {
            i6 = 0;
        }
        bundle2.putInt("icon", i6);
        bundle2.putCharSequence(OneSignalDbContract.NotificationTable.COLUMN_NAME_TITLE, action.h());
        bundle2.putParcelable("actionIntent", action.a());
        if (action.c() != null) {
            bundle = new Bundle(action.c());
        } else {
            bundle = new Bundle();
        }
        bundle.putBoolean("android.support.allowGeneratedReplies", action.b());
        bundle2.putBundle("extras", bundle);
        bundle2.putParcelableArray("remoteInputs", c(action.e()));
        bundle2.putBoolean("showsUserInterface", action.g());
        bundle2.putInt("semanticAction", action.f());
        return bundle2;
    }

    private static Bundle b(RemoteInput remoteInput) {
        new Bundle();
        throw null;
    }

    private static Bundle[] c(RemoteInput[] remoteInputArr) {
        if (remoteInputArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[remoteInputArr.length];
        for (int i6 = 0; i6 < remoteInputArr.length; i6++) {
            RemoteInput remoteInput = remoteInputArr[i6];
            bundleArr[i6] = b(null);
        }
        return bundleArr;
    }
}
