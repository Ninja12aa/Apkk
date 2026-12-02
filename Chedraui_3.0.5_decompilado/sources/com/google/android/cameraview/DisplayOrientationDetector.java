package com.google.android.cameraview;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.OrientationEventListener;

/* loaded from: classes.dex */
abstract class DisplayOrientationDetector {
    static final SparseIntArray DISPLAY_ORIENTATIONS;
    Display mDisplay;
    private final OrientationEventListener mOrientationEventListener;
    private int mLastKnownDisplayOrientation = 0;
    private int mLastKnownDeviceOrientation = 0;

    public abstract void onDisplayOrientationChanged(int displayOrientation, int deviceOrientation);

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        DISPLAY_ORIENTATIONS = sparseIntArray;
        sparseIntArray.put(0, 0);
        sparseIntArray.put(1, 90);
        sparseIntArray.put(2, 180);
        sparseIntArray.put(3, 270);
    }

    public DisplayOrientationDetector(Context context) {
        this.mOrientationEventListener = new OrientationEventListener(context) { // from class: com.google.android.cameraview.DisplayOrientationDetector.1
            private int mLastKnownRotation = -1;

            /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
            /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
            /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
            @Override // android.view.OrientationEventListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onOrientationChanged(int orientation) {
                int i;
                boolean z;
                int rotation;
                if (orientation == -1 || DisplayOrientationDetector.this.mDisplay == null) {
                    return;
                }
                boolean z2 = false;
                if (orientation <= 315 && orientation >= 45) {
                    if (orientation > 45 && orientation < 135) {
                        i = 90;
                    } else if (orientation > 135 && orientation < 225) {
                        i = 180;
                    } else if (orientation > 225 && orientation < 315) {
                        i = 270;
                    }
                    z = true;
                    if (DisplayOrientationDetector.this.mLastKnownDeviceOrientation != i) {
                        DisplayOrientationDetector.this.mLastKnownDeviceOrientation = i;
                        z2 = true;
                    }
                    rotation = DisplayOrientationDetector.this.mDisplay.getRotation();
                    if (this.mLastKnownRotation == rotation) {
                        this.mLastKnownRotation = rotation;
                    } else {
                        z = z2;
                    }
                    if (z) {
                        return;
                    }
                    DisplayOrientationDetector.this.dispatchOnDisplayOrientationChanged(DisplayOrientationDetector.DISPLAY_ORIENTATIONS.get(rotation));
                    return;
                }
                i = 0;
                z = true;
                if (DisplayOrientationDetector.this.mLastKnownDeviceOrientation != i) {
                }
                rotation = DisplayOrientationDetector.this.mDisplay.getRotation();
                if (this.mLastKnownRotation == rotation) {
                }
                if (z) {
                }
            }
        };
    }

    public void enable(Display display) {
        this.mDisplay = display;
        this.mOrientationEventListener.enable();
        dispatchOnDisplayOrientationChanged(DISPLAY_ORIENTATIONS.get(display.getRotation()));
    }

    public void disable() {
        this.mOrientationEventListener.disable();
        this.mDisplay = null;
    }

    public int getLastKnownDisplayOrientation() {
        return this.mLastKnownDisplayOrientation;
    }

    void dispatchOnDisplayOrientationChanged(int displayOrientation) {
        this.mLastKnownDisplayOrientation = displayOrientation;
        onDisplayOrientationChanged(displayOrientation, this.mLastKnownDeviceOrientation);
    }
}
