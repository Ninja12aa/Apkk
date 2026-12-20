package O;

import android.hardware.camera2.CaptureResult;
import androidx.camera.core.impl.CameraCaptureMetaData$AeState;
import androidx.camera.core.impl.CameraCaptureMetaData$AfState;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbState;
import androidx.camera.core.impl.CameraCaptureMetaData$FlashState;
import androidx.camera.core.impl.utils.ExifData;
import java.util.ArrayList;

/* JADX INFO: renamed from: O.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraCaptureResult.java */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0963n {

    /* JADX INFO: renamed from: O.n$a */
    /* JADX INFO: compiled from: CameraCaptureResult.java */
    public static final class a implements InterfaceC0963n {
        @Override // O.InterfaceC0963n
        public final q0 a() {
            return q0.f5404b;
        }

        @Override // O.InterfaceC0963n
        public final CameraCaptureMetaData$FlashState d() {
            return CameraCaptureMetaData$FlashState.UNKNOWN;
        }

        @Override // O.InterfaceC0963n
        public final CameraCaptureMetaData$AwbState g() {
            return CameraCaptureMetaData$AwbState.UNKNOWN;
        }

        @Override // O.InterfaceC0963n
        public final long getTimestamp() {
            return -1L;
        }

        @Override // O.InterfaceC0963n
        public final CameraCaptureMetaData$AeState h() {
            return CameraCaptureMetaData$AeState.UNKNOWN;
        }

        @Override // O.InterfaceC0963n
        public final CaptureResult m() {
            return null;
        }

        @Override // O.InterfaceC0963n
        public final CameraCaptureMetaData$AfState p() {
            return CameraCaptureMetaData$AfState.UNKNOWN;
        }
    }

    q0 a();

    CameraCaptureMetaData$FlashState d();

    default void e(ExifData.b bVar) {
        int i10;
        CameraCaptureMetaData$FlashState cameraCaptureMetaData$FlashStateD = d();
        if (cameraCaptureMetaData$FlashStateD == CameraCaptureMetaData$FlashState.UNKNOWN) {
            return;
        }
        int i11 = ExifData.a.f13795a[cameraCaptureMetaData$FlashStateD.ordinal()];
        if (i11 == 1) {
            i10 = 0;
        } else if (i11 == 2) {
            i10 = 32;
        } else {
            if (i11 != 3) {
                androidx.camera.core.h0.f("ExifData", "Unknown flash state: " + cameraCaptureMetaData$FlashStateD);
                return;
            }
            i10 = 1;
        }
        int i12 = i10 & 1;
        ArrayList arrayList = bVar.f13800a;
        if (i12 == 1) {
            bVar.c("LightSource", String.valueOf(4), arrayList);
        }
        bVar.c("Flash", String.valueOf(i10), arrayList);
    }

    CameraCaptureMetaData$AwbState g();

    long getTimestamp();

    CameraCaptureMetaData$AeState h();

    default CaptureResult m() {
        return null;
    }

    CameraCaptureMetaData$AfState p();
}
