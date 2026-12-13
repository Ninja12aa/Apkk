package D0;

import android.content.ClipData;
import android.graphics.fonts.Font;
import android.media.AudioProfile;
import android.view.ContentInfo;

/* loaded from: classes.dex */
public abstract /* synthetic */ class m {
    public static /* synthetic */ Font.Builder i(Font font) {
        return new Font.Builder(font);
    }

    public static /* bridge */ /* synthetic */ AudioProfile l(Object obj) {
        return (AudioProfile) obj;
    }

    public static /* synthetic */ ContentInfo.Builder m(ClipData clipData, int i9) {
        return new ContentInfo.Builder(clipData, i9);
    }

    public static /* bridge */ /* synthetic */ ContentInfo o(Object obj) {
        return (ContentInfo) obj;
    }
}
