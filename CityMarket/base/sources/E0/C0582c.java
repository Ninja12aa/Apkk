package E0;

import android.content.ClipData;
import android.hardware.camera2.MultiResolutionImageReader;
import android.hardware.camera2.params.MultiResolutionStreamInfo;
import android.view.ContentInfo;
import java.util.Set;

/* JADX INFO: renamed from: E0.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0582c {
    public static /* synthetic */ MultiResolutionImageReader d(Set set, int i10, int i11) {
        return new MultiResolutionImageReader(set, i10, i11);
    }

    public static /* synthetic */ MultiResolutionStreamInfo e(int i10, int i11, String str) {
        return new MultiResolutionStreamInfo(i10, i11, str);
    }

    public static /* synthetic */ ContentInfo.Builder h(ClipData clipData, int i10) {
        return new ContentInfo.Builder(clipData, i10);
    }

    public static /* synthetic */ ContentInfo.Builder i(ContentInfo contentInfo) {
        return new ContentInfo.Builder(contentInfo);
    }

    public static /* bridge */ /* synthetic */ ContentInfo j(Object obj) {
        return (ContentInfo) obj;
    }
}
