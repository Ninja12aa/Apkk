package O;

import android.content.Context;
import android.util.Size;
import androidx.camera.core.impl.StreamUseCase;
import androidx.camera.core.impl.SurfaceConfig;
import androidx.camera.core.impl.stabilization.VideoStabilization;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Set;

/* JADX INFO: renamed from: O.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraDeviceSurfaceManager.java */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0967s extends U {

    /* JADX INFO: renamed from: O.s$a */
    /* JADX INFO: compiled from: CameraDeviceSurfaceManager.java */
    public interface a {
        p364x.m a(Context context, Object obj, Set set);
    }

    SurfaceConfig b(int i10, String str, int i11, Size size, StreamUseCase streamUseCase);

    p0 d(int i10, String str, ArrayList arrayList, LinkedHashMap linkedHashMap, VideoStabilization videoStabilization, boolean z10, boolean z11);
}
