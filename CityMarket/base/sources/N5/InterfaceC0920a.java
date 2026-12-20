package N5;

import W5.K;
import android.app.PendingIntent;
import androidx.annotation.NonNull;
import com.google.android.gms.location.LocationRequest;

/* JADX INFO: renamed from: N5.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0920a extends p243p5.i<p5.a.d.c> {
    @NonNull
    K b();

    @NonNull
    K c(@NonNull PendingIntent pendingIntent);

    @NonNull
    K d(@NonNull PendingIntent pendingIntent, @NonNull LocationRequest locationRequest);
}
