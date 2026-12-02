package io.sentry.android.core.util;

import io.sentry.protocol.Device;

/* loaded from: classes2.dex */
public final class DeviceOrientations {
    private DeviceOrientations() {
    }

    public static Device.DeviceOrientation getOrientation(int orientation) {
        if (orientation == 1) {
            return Device.DeviceOrientation.PORTRAIT;
        }
        if (orientation != 2) {
            return null;
        }
        return Device.DeviceOrientation.LANDSCAPE;
    }
}
