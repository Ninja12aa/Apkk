package u3;

import android.app.NotificationChannel;
import android.media.AudioFocusRequest;

/* renamed from: u3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1286e {
    public static /* synthetic */ NotificationChannel b(String str) {
        return new NotificationChannel("com.google.android.gms.availability", str, 4);
    }

    public static /* synthetic */ AudioFocusRequest.Builder c(int i9) {
        return new AudioFocusRequest.Builder(i9);
    }
}
