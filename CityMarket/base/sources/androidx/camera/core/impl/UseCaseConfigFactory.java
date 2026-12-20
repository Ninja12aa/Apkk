package androidx.camera.core.impl;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public interface UseCaseConfigFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f13682a = new a();

    public enum CaptureType {
        IMAGE_CAPTURE,
        PREVIEW,
        IMAGE_ANALYSIS,
        VIDEO_CAPTURE,
        STREAM_SHARING,
        METERING_REPEATING
    }

    public class a implements UseCaseConfigFactory {
        @Override // androidx.camera.core.impl.UseCaseConfigFactory
        public final Config a(CaptureType captureType, int i10) {
            return null;
        }
    }

    public interface b {
        p364x.n a(Context context);
    }

    Config a(CaptureType captureType, int i10);
}
