package androidx.camera.extensions.internal.sessionprocessor;

import D.R0;
import D.V0;
import android.hardware.camera2.CaptureResult;
import androidx.camera.extensions.impl.advanced.SessionProcessorImpl;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
class AdvancedSessionProcessor$SessionProcessorImplCaptureCallbackAdapter implements SessionProcessorImpl.CaptureCallback {
    private final R0 mCaptureCallback;
    private final AdvancedSessionProcessor$ExtensionMetadataMonitor mExtensionMetadataMonitor;
    private long mOnCaptureStartedTimestamp;
    private final V0 mTagBundle;
    private boolean mWillReceiveOnCaptureCompleted;

    public AdvancedSessionProcessor$SessionProcessorImplCaptureCallbackAdapter(R0 r02, V0 v02, boolean z2) {
        this(r02, v02, null, z2);
    }

    public void onCaptureCompleted(long j, int i5, Map<CaptureResult.Key, Object> map) {
        AdvancedSessionProcessor$ExtensionMetadataMonitor advancedSessionProcessor$ExtensionMetadataMonitor = this.mExtensionMetadataMonitor;
        if (advancedSessionProcessor$ExtensionMetadataMonitor != null) {
            advancedSessionProcessor$ExtensionMetadataMonitor.checkExtensionMetadata(map);
        }
        if (this.mWillReceiveOnCaptureCompleted) {
            this.mCaptureCallback.getClass();
            this.mCaptureCallback.getClass();
        }
    }

    public void onCaptureFailed(int i5) {
        this.mCaptureCallback.getClass();
    }

    public void onCaptureProcessProgressed(int i5) {
        this.mCaptureCallback.getClass();
    }

    public void onCaptureProcessStarted(int i5) {
        this.mCaptureCallback.getClass();
    }

    public void onCaptureSequenceAborted(int i5) {
        this.mCaptureCallback.getClass();
    }

    public void onCaptureSequenceCompleted(int i5) {
        if (this.mWillReceiveOnCaptureCompleted) {
            return;
        }
        R0 r02 = this.mCaptureCallback;
        Map map = Collections.EMPTY_MAP;
        r02.getClass();
        this.mCaptureCallback.getClass();
    }

    public void onCaptureStarted(int i5, long j) {
        this.mOnCaptureStartedTimestamp = j;
        this.mCaptureCallback.getClass();
    }

    public AdvancedSessionProcessor$SessionProcessorImplCaptureCallbackAdapter(R0 r02, V0 v02, AdvancedSessionProcessor$ExtensionMetadataMonitor advancedSessionProcessor$ExtensionMetadataMonitor, boolean z2) {
        this.mOnCaptureStartedTimestamp = -1L;
        this.mCaptureCallback = r02;
        this.mTagBundle = v02;
        this.mExtensionMetadataMonitor = advancedSessionProcessor$ExtensionMetadataMonitor;
        this.mWillReceiveOnCaptureCompleted = z2;
    }
}
