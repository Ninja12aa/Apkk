package p275r5;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import p243p5.b;
import p243p5.m;

/* JADX INFO: renamed from: r5.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class C3233b {
    @NonNull
    public static b a(@NonNull Status status) {
        return status.f17124c != null ? new m(status) : new b(status);
    }
}
