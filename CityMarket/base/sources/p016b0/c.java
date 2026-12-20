package p016b0;

import android.content.Context;
import android.hardware.camera2.CameraManager;

/* JADX INFO: compiled from: Camera2CameraDeviceSetupCompatProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CameraManager f16183a;

    public c(Context context) {
        this.f16183a = (CameraManager) context.getSystemService(CameraManager.class);
    }

    @Override // p016b0.f
    public final b a(String str) {
        return new b(this.f16183a, str);
    }
}
