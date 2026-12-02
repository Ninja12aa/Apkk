package v;

import android.hardware.camera2.CameraAccessException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: v.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1821a extends Exception {

    /* renamed from: L, reason: collision with root package name */
    public static final Set f13642L = Collections.unmodifiableSet(new HashSet(Arrays.asList(4, 5, 1, 2, 3)));

    /* renamed from: H, reason: collision with root package name */
    public final int f13643H;

    static {
        Collections.unmodifiableSet(new HashSet(Arrays.asList(10001, 10002)));
    }

    public C1821a(CameraAccessException cameraAccessException) {
        super(cameraAccessException.getMessage(), cameraAccessException.getCause());
        this.f13643H = cameraAccessException.getReason();
    }

    public C1821a(RuntimeException runtimeException) {
        super("Some API 28 devices cannot access the camera when the device is in \"Do Not Disturb\" mode. The camera will not be accessible until \"Do Not Disturb\" mode is disabled.", runtimeException);
        this.f13643H = 10001;
        if (f13642L.contains(10001)) {
            new CameraAccessException(10001, null, runtimeException);
        }
    }

    public C1821a(String str, AssertionError assertionError) {
        super(String.format("%s (%d): %s", "CAMERA_CHARACTERISTICS_CREATION_ERROR", 10002, str), assertionError);
        this.f13643H = 10002;
        if (f13642L.contains(10002)) {
            new CameraAccessException(10002, str, assertionError);
        }
    }
}
