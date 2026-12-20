package io.flutter.embedding.engine.image;

import android.media.MediaDataSource;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import androidx.annotation.NonNull;
import io.flutter.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
class MediaMetadataReader {
    private static final String TAG = "MediaMetadataReader";

    @NonNull
    private static MediaExtractor getMediaExtractor(final byte[] bArr) throws IOException {
        MediaDataSource mediaDataSource = new MediaDataSource() { // from class: io.flutter.embedding.engine.image.MediaMetadataReader.1
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // android.media.MediaDataSource
            public long getSize() {
                return bArr.length;
            }

            @Override // android.media.MediaDataSource
            public int readAt(long j10, byte[] bArr2, int i10, int i11) {
                byte[] bArr3 = bArr;
                if (j10 >= bArr3.length) {
                    return -1;
                }
                if (((long) i11) + j10 > bArr3.length) {
                    i11 = (int) (((long) bArr3.length) - j10);
                }
                System.arraycopy(bArr3, (int) j10, bArr2, i10, i11);
                return i11;
            }
        };
        MediaExtractor mediaExtractor = new MediaExtractor();
        mediaExtractor.setDataSource(mediaDataSource);
        return mediaExtractor;
    }

    public static void read(byte[] bArr, @NonNull Metadata metadata) {
        try {
            read(bArr, metadata, getMediaExtractor(bArr));
        } catch (Exception e10) {
            Log.e(TAG, "Failed to decode HEIF image using MediaExtractor", e10);
        }
    }

    public static void read(byte[] bArr, @NonNull Metadata metadata, MediaExtractor mediaExtractor) {
        try {
            int trackCount = mediaExtractor.getTrackCount();
            for (int i10 = 0; i10 < trackCount; i10++) {
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(i10);
                String string = trackFormat.getString("mime");
                if (string != null && string.startsWith("image/")) {
                    int integer = trackFormat.containsKey("rotation-degrees") ? trackFormat.getInteger("rotation-degrees") : 0;
                    int i11 = metadata.originalWidth;
                    int i12 = metadata.originalHeight;
                    if (integer != 90 && integer != 270) {
                        i12 = i11;
                        i11 = i12;
                    }
                    metadata.height = i11;
                    metadata.width = i12;
                    metadata.rotation = integer;
                    return;
                }
            }
        } catch (Exception e10) {
            Log.e(TAG, "Failed to decode HEIF image using MediaExtractor", e10);
        }
    }
}
