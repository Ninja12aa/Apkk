package O2;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.util.Log;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class X5 {
    public static void a(Z4.e eVar, MediaExtractor mediaExtractor) {
        try {
            int trackCount = mediaExtractor.getTrackCount();
            int i6 = 0;
            for (int i7 = 0; i7 < trackCount; i7++) {
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(i7);
                String string = trackFormat.getString("mime");
                if (string != null && string.startsWith("image/")) {
                    if (trackFormat.containsKey("rotation-degrees")) {
                        i6 = trackFormat.getInteger("rotation-degrees");
                    }
                    int i8 = eVar.f5359g;
                    int i9 = eVar.f5358f;
                    if (i6 != 90 && i6 != 270) {
                        i9 = i8;
                        i8 = i9;
                    }
                    eVar.f5354b = i8;
                    eVar.f5353a = i9;
                    eVar.f5355c = i6;
                    return;
                }
            }
        } catch (Exception e5) {
            Log.e("MediaMetadataReader", "Failed to decode HEIF image using MediaExtractor", e5);
        }
    }
}
