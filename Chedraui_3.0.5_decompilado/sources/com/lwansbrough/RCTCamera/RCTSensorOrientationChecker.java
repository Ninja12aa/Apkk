package com.lwansbrough.RCTCamera;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.facebook.react.bridge.ReactApplicationContext;

/* loaded from: classes2.dex */
public class RCTSensorOrientationChecker {
    private SensorManager mSensorManager;
    int mOrientation = 0;
    private RCTSensorOrientationListener mListener = null;
    private SensorEventListener mSensorEventListener = new Listener();

    public RCTSensorOrientationChecker(ReactApplicationContext reactContext) {
        this.mSensorManager = (SensorManager) reactContext.getSystemService("sensor");
    }

    public void onResume() {
        SensorManager sensorManager = this.mSensorManager;
        sensorManager.registerListener(this.mSensorEventListener, sensorManager.getDefaultSensor(1), 3);
    }

    public void onPause() {
        this.mSensorManager.unregisterListener(this.mSensorEventListener);
    }

    /* loaded from: classes2.dex */
    private class Listener implements SensorEventListener {
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int accuracy) {
        }

        private Listener() {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent event) {
            float f = event.values[0];
            float f2 = event.values[1];
            if (f < 5.0f && f > -5.0f && f2 > 5.0f) {
                RCTSensorOrientationChecker.this.mOrientation = 0;
            } else if (f < -5.0f && f2 < 5.0f && f2 > -5.0f) {
                RCTSensorOrientationChecker.this.mOrientation = 3;
            } else if (f < 5.0f && f > -5.0f && f2 < -5.0f) {
                RCTSensorOrientationChecker.this.mOrientation = 2;
            } else if (f > 5.0f && f2 < 5.0f && f2 > -5.0f) {
                RCTSensorOrientationChecker.this.mOrientation = 1;
            }
            if (RCTSensorOrientationChecker.this.mListener != null) {
                RCTSensorOrientationChecker.this.mListener.orientationEvent();
            }
        }
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public void registerOrientationListener(RCTSensorOrientationListener listener) {
        this.mListener = listener;
    }

    public void unregisterOrientationListener() {
        this.mListener = null;
    }
}
