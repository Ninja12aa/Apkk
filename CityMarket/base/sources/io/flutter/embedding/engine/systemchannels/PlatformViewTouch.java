package io.flutter.embedding.engine.systemchannels;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class PlatformViewTouch {
    public final int action;
    public final int buttonState;
    public final int deviceId;

    @NonNull
    public final Number downTime;
    public final int edgeFlags;

    @NonNull
    public final Number eventTime;
    public final int flags;
    public final int metaState;
    public final long motionEventId;
    public final int pointerCount;

    @NonNull
    public final Object rawPointerCoords;

    @NonNull
    public final Object rawPointerPropertiesList;
    public final int source;
    public final int viewId;
    public final float xPrecision;
    public final float yPrecision;

    public PlatformViewTouch(int i10, @NonNull Number number, @NonNull Number number2, int i11, int i12, @NonNull Object obj, @NonNull Object obj2, int i13, int i14, float f10, float f11, int i15, int i16, int i17, int i18, long j10) {
        this.viewId = i10;
        this.downTime = number;
        this.eventTime = number2;
        this.action = i11;
        this.pointerCount = i12;
        this.rawPointerPropertiesList = obj;
        this.rawPointerCoords = obj2;
        this.metaState = i13;
        this.buttonState = i14;
        this.xPrecision = f10;
        this.yPrecision = f11;
        this.deviceId = i15;
        this.edgeFlags = i16;
        this.source = i17;
        this.flags = i18;
        this.motionEventId = j10;
    }
}
