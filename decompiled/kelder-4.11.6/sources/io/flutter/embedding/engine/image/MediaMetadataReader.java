package io.flutter.embedding.engine.image;

import android.media.MediaDataSource;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import io.flutter.Log;

/* loaded from: classes.dex */
class MediaMetadataReader {
    private static final String TAG = "MediaMetadataReader";

    private static MediaExtractor getMediaExtractor(final byte[] bArr) {
        MediaDataSource mediaDataSource = new MediaDataSource() { // from class: io.flutter.embedding.engine.image.MediaMetadataReader.1
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // android.media.MediaDataSource
            public long getSize() {
                return bArr.length;
            }

            @Override // android.media.MediaDataSource
            public int readAt(long j, byte[] bArr2, int i5, int i6) {
                byte[] bArr3 = bArr;
                if (j >= bArr3.length) {
                    return -1;
                }
                if (i6 + j > bArr3.length) {
                    i6 = (int) (bArr3.length - j);
                }
                System.arraycopy(bArr3, (int) j, bArr2, i5, i6);
                return i6;
            }
        };
        MediaExtractor mediaExtractor = new MediaExtractor();
        mediaExtractor.setDataSource(mediaDataSource);
        return mediaExtractor;
    }

    public static void read(byte[] bArr, Metadata metadata) {
        try {
            read(bArr, metadata, getMediaExtractor(bArr));
        } catch (Exception e6) {
            Log.e(TAG, "Failed to decode HEIF image using MediaExtractor", e6);
        }
    }

    public static void read(byte[] bArr, Metadata metadata, MediaExtractor mediaExtractor) {
        try {
            int trackCount = mediaExtractor.getTrackCount();
            for (int i5 = 0; i5 < trackCount; i5++) {
                MediaFormat trackFormat = mediaExtractor.getTrackFormat(i5);
                String string = trackFormat.getString("mime");
                if (string != null && string.startsWith("image/")) {
                    int integer = trackFormat.containsKey("rotation-degrees") ? trackFormat.getInteger("rotation-degrees") : 0;
                    int i6 = metadata.originalWidth;
                    int i7 = metadata.originalHeight;
                    if (integer != 90 && integer != 270) {
                        i7 = i6;
                        i6 = i7;
                    }
                    metadata.height = i6;
                    metadata.width = i7;
                    metadata.rotation = integer;
                    return;
                }
            }
        } catch (Exception e6) {
            Log.e(TAG, "Failed to decode HEIF image using MediaExtractor", e6);
        }
    }
}
