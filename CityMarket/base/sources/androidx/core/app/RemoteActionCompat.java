package androidx.core.app;

import A1.d;
import android.app.PendingIntent;
import androidx.annotation.NonNull;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes.dex */
public final class RemoteActionCompat implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public IconCompat f14554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public CharSequence f14555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public CharSequence f14556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public PendingIntent f14557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14558e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14559f;

    public RemoteActionCompat() {
    }

    public RemoteActionCompat(@NonNull RemoteActionCompat remoteActionCompat) {
        remoteActionCompat.getClass();
        this.f14554a = remoteActionCompat.f14554a;
        this.f14555b = remoteActionCompat.f14555b;
        this.f14556c = remoteActionCompat.f14556c;
        this.f14557d = remoteActionCompat.f14557d;
        this.f14558e = remoteActionCompat.f14558e;
        this.f14559f = remoteActionCompat.f14559f;
    }

    public RemoteActionCompat(@NonNull IconCompat iconCompat, @NonNull CharSequence charSequence, @NonNull CharSequence charSequence2, @NonNull PendingIntent pendingIntent) {
        iconCompat.getClass();
        this.f14554a = iconCompat;
        charSequence.getClass();
        this.f14555b = charSequence;
        charSequence2.getClass();
        this.f14556c = charSequence2;
        pendingIntent.getClass();
        this.f14557d = pendingIntent;
        this.f14558e = true;
        this.f14559f = true;
    }
}
