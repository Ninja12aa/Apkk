package C0;

import android.app.Person;
import android.hardware.camera2.params.SessionConfiguration;
import android.media.session.MediaSessionManager;
import android.os.Parcelable;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e {
    public static /* bridge */ /* synthetic */ Person e(Parcelable parcelable) {
        return (Person) parcelable;
    }

    public static /* bridge */ /* synthetic */ SessionConfiguration h(Object obj) {
        return (SessionConfiguration) obj;
    }

    public static /* synthetic */ void r(int i10, int i11, String str) {
        new MediaSessionManager.RemoteUserInfo(str, i10, i11);
    }
}
