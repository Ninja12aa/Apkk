package C;

import E.C0575p;
import E.C0579u;
import E.InterfaceC0572m;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Log;
import androidx.camera.camera2.impl.C1306c;
import androidx.camera.core.h0;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraSelectionOptimizer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"LC/b;", "", "<init>", "()V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f886a = new a(null);

    /* JADX INFO: compiled from: CameraSelectionOptimizer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LC/b$a;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static String a(InterfaceC0572m interfaceC0572m, Integer num) {
            if (num == null) {
                return null;
            }
            try {
                if (num.intValue() == 1) {
                    C0575p.b("0");
                    androidx.camera.camera2.pipe.g gVarC = interfaceC0572m.c("0", null);
                    if (gVarC == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    CameraCharacteristics.Key LENS_FACING = CameraCharacteristics.LENS_FACING;
                    Intrinsics.checkNotNullExpressionValue(LENS_FACING, "LENS_FACING");
                    Integer num2 = (Integer) gVarC.l0(LENS_FACING);
                    if (num2 != null && num2.intValue() == 1) {
                        return "1";
                    }
                    return null;
                }
                if (num.intValue() != 0) {
                    return null;
                }
                C0575p.b("1");
                androidx.camera.camera2.pipe.g gVarC2 = interfaceC0572m.c("1", null);
                if (gVarC2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                CameraCharacteristics.Key LENS_FACING2 = CameraCharacteristics.LENS_FACING;
                Intrinsics.checkNotNullExpressionValue(LENS_FACING2, "LENS_FACING");
                Integer num3 = (Integer) gVarC2.l0(LENS_FACING2);
                if (num3 != null && num3.intValue() == 0) {
                    return "0";
                }
                return null;
            } catch (C0579u unused) {
                String str = C1306c.f12063a;
                if (!h0.e(6, "CXCP")) {
                    return null;
                }
                Log.e(C1306c.f12063a, "Received Do Not Disturb exception while deciding camera id to skip. Please turn off Do Not Disturb mode");
                return null;
            }
        }
    }
}
