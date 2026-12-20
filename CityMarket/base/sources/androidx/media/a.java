package androidx.media;

import android.media.session.MediaSessionManager;
import android.os.Build;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: MediaSessionManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f15360a;

    public a(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        this.f15360a = new b(remoteUserInfo);
    }

    public a(@NonNull String str, int i10, int i11) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f15360a = new b(str, i10, i11);
        } else {
            this.f15360a = new c(str, i10, i11);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        return this.f15360a.equals(((a) obj).f15360a);
    }

    public final int hashCode() {
        return this.f15360a.hashCode();
    }
}
