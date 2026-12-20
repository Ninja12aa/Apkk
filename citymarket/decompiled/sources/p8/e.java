package p8;

import aa.k;
import android.hardware.Camera;
import m8.f;

/* loaded from: classes3.dex */
public abstract class e {
    public static final f a(Camera.Size size) {
        k.g(size, "receiver$0");
        return new f(size.width, size.height);
    }
}
