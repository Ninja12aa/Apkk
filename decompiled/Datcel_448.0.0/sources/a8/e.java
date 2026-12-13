package a8;

import android.hardware.Camera;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final Camera f8494a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8495b;

    public e(Camera camera, int i9) {
        if (camera == null) {
            throw new NullPointerException("Camera cannot be null");
        }
        this.f8494a = camera;
        this.f8495b = i9;
    }
}
