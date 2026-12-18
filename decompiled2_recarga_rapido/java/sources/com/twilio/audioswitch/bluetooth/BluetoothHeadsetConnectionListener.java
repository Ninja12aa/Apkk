package com.twilio.audioswitch.bluetooth;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;

/* compiled from: BluetoothHeadsetConnectionListener.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u001e\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH&J\u0012\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bH&¨\u0006\n"}, d2 = {"Lcom/twilio/audioswitch/bluetooth/BluetoothHeadsetConnectionListener;", "", "onBluetoothHeadsetActivationError", "", "onBluetoothHeadsetStateChanged", "headsetName", "", "state", "", "onBluetoothScoStateChanged", "audioswitch_release"}, k = 1, mv = {1, 6, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes3.dex */
public interface BluetoothHeadsetConnectionListener {
    void onBluetoothHeadsetActivationError();

    void onBluetoothHeadsetStateChanged(String headsetName, int state);

    void onBluetoothScoStateChanged(int state);

    /* compiled from: BluetoothHeadsetConnectionListener.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes3.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void onBluetoothHeadsetStateChanged$default(BluetoothHeadsetConnectionListener bluetoothHeadsetConnectionListener, String str, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onBluetoothHeadsetStateChanged");
            }
            if ((i2 & 1) != 0) {
                str = null;
            }
            if ((i2 & 2) != 0) {
                i = 0;
            }
            bluetoothHeadsetConnectionListener.onBluetoothHeadsetStateChanged(str, i);
        }

        public static /* synthetic */ void onBluetoothScoStateChanged$default(BluetoothHeadsetConnectionListener bluetoothHeadsetConnectionListener, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onBluetoothScoStateChanged");
            }
            if ((i2 & 1) != 0) {
                i = 0;
            }
            bluetoothHeadsetConnectionListener.onBluetoothScoStateChanged(i);
        }
    }
}
