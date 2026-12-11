package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CaptureResult;
import android.os.Build;
import androidx.lifecycle.E;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
class AdvancedSessionProcessor$ExtensionMetadataMonitor {
    private final E mCurrentExtensionTypeLiveData;
    private final E mExtensionStrengthLiveData;

    public AdvancedSessionProcessor$ExtensionMetadataMonitor(E e6, E e7) {
        this.mCurrentExtensionTypeLiveData = e6;
        this.mExtensionStrengthLiveData = e7;
    }

    private int convertExtensionMode(int i5) {
        if (i5 == 0) {
            return 5;
        }
        if (i5 == 1) {
            return 4;
        }
        if (i5 == 2) {
            return 1;
        }
        if (i5 != 3) {
            return i5 != 4 ? 0 : 3;
        }
        return 2;
    }

    public void checkExtensionMetadata(Map<CaptureResult.Key, Object> map) {
        CaptureResult.Key key;
        CaptureResult.Key key2;
        if (Build.VERSION.SDK_INT >= 34) {
            if (this.mCurrentExtensionTypeLiveData != null) {
                key2 = CaptureResult.EXTENSION_CURRENT_TYPE;
                Object obj = map.get(key2);
                if (obj != null) {
                    Integer num = (Integer) obj;
                    if (!Objects.equals(this.mCurrentExtensionTypeLiveData.getValue(), Integer.valueOf(convertExtensionMode(num.intValue())))) {
                        this.mCurrentExtensionTypeLiveData.postValue(Integer.valueOf(convertExtensionMode(num.intValue())));
                    }
                }
            }
            if (this.mExtensionStrengthLiveData != null) {
                key = CaptureResult.EXTENSION_STRENGTH;
                Object obj2 = map.get(key);
                if (obj2 == null || Objects.equals(this.mExtensionStrengthLiveData.getValue(), obj2)) {
                    return;
                }
                this.mExtensionStrengthLiveData.postValue((Integer) obj2);
            }
        }
    }
}
