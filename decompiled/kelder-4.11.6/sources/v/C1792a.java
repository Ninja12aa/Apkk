package v;

import android.hardware.camera2.CameraAccessException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: v.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1792a extends Exception {

    /* renamed from: T, reason: collision with root package name */
    public static final Set f12201T = Collections.unmodifiableSet(new HashSet(Arrays.asList(4, 5, 1, 2, 3)));

    /* renamed from: S, reason: collision with root package name */
    public final int f12202S;

    static {
        Collections.unmodifiableSet(new HashSet(Arrays.asList(10001, 10002)));
    }

    public C1792a(RuntimeException runtimeException) {
        super("Some API 28 devices cannot access the camera when the device is in \"Do Not Disturb\" mode. The camera will not be accessible until \"Do Not Disturb\" mode is disabled.", runtimeException);
        this.f12202S = 10001;
        if (f12201T.contains(10001)) {
            new CameraAccessException(10001, null, runtimeException);
        }
    }

    public C1792a(CameraAccessException cameraAccessException) {
        super(cameraAccessException.getMessage(), cameraAccessException.getCause());
        this.f12202S = cameraAccessException.getReason();
    }

    public C1792a(String str, AssertionError assertionError) {
        super(String.format("%s (%d): %s", "CAMERA_CHARACTERISTICS_CREATION_ERROR", 10002, str), assertionError);
        this.f12202S = 10002;
        if (f12201T.contains(10002)) {
            new CameraAccessException(10002, str, assertionError);
        }
    }
}
