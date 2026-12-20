package E0;

import android.hardware.camera2.CameraExtensionCharacteristics;
import android.hardware.camera2.CameraExtensionSession;
import android.hardware.camera2.CameraExtensionSession$StateCallback;
import android.hardware.camera2.MultiResolutionImageReader;
import android.hardware.camera2.params.ExtensionSessionConfiguration;
import android.location.LocationRequest;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: E0.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0585f {
    public static /* bridge */ /* synthetic */ CameraExtensionCharacteristics f(Object obj) {
        return (CameraExtensionCharacteristics) obj;
    }

    public static /* bridge */ /* synthetic */ CameraExtensionSession g(Object obj) {
        return (CameraExtensionSession) obj;
    }

    public static /* synthetic */ ExtensionSessionConfiguration h(int i10, ArrayList arrayList, Executor executor, CameraExtensionSession$StateCallback cameraExtensionSession$StateCallback) {
        return new ExtensionSessionConfiguration(i10, arrayList, executor, cameraExtensionSession$StateCallback);
    }

    public static /* bridge */ /* synthetic */ LocationRequest i(Object obj) {
        return (LocationRequest) obj;
    }

    public static /* bridge */ /* synthetic */ Class m() {
        return MultiResolutionImageReader.class;
    }

    public static /* synthetic */ void p() {
    }
}
