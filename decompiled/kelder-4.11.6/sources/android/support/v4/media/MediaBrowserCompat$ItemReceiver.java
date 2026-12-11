package android.support.v4.media;

import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.media.session.c;
import d.C1270d;

/* loaded from: classes.dex */
class MediaBrowserCompat$ItemReceiver extends C1270d {
    @Override // d.C1270d
    public final void a(int i5, Bundle bundle) {
        if (bundle != null) {
            bundle = c.a(bundle);
        }
        if (i5 != 0) {
            throw null;
        }
        if (bundle == null) {
            throw null;
        }
        if (!bundle.containsKey("media_item")) {
            throw null;
        }
        Parcelable parcelable = bundle.getParcelable("media_item");
        if (parcelable != null && !(parcelable instanceof MediaBrowserCompat$MediaItem)) {
            throw null;
        }
        throw null;
    }
}
