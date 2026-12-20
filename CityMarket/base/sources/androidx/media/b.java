package androidx.media;

import C0.e;
import android.media.session.MediaSessionManager;

/* JADX INFO: compiled from: MediaSessionManagerImplApi28.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends c {
    public b(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        super(remoteUserInfo.getPackageName(), remoteUserInfo.getPid(), remoteUserInfo.getUid());
    }

    public b(String str, int i10, int i11) {
        super(str, i10, i11);
        e.r(i10, i11, str);
    }
}
