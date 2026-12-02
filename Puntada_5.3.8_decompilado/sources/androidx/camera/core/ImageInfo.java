package androidx.camera.core;

import android.graphics.Matrix;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.TagBundle;
import androidx.camera.core.impl.utils.ExifData;

/* loaded from: classes.dex */
public interface ImageInfo {
    int getRotationDegrees();

    @NonNull
    Matrix getSensorToBufferTransformMatrix();

    @NonNull
    @RestrictTo
    TagBundle getTagBundle();

    long getTimestamp();

    @RestrictTo
    void populateExifData(@NonNull ExifData.Builder builder);

    /* renamed from: androidx.camera.core.ImageInfo$-CC, reason: invalid class name */
    /* loaded from: classes.dex */
    public abstract /* synthetic */ class CC {
        public static Matrix $default$getSensorToBufferTransformMatrix(ImageInfo imageInfo) {
            return new Matrix();
        }
    }
}
