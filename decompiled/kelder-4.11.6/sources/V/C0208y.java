package V;

import android.media.MediaMuxer;
import android.net.Uri;
import java.io.File;

/* renamed from: V.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0208y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0198n f3414a;

    public /* synthetic */ C0208y(C0198n c0198n) {
        this.f3414a = c0198n;
    }

    public final MediaMuxer a(int i5, M.p pVar) {
        Uri uri = Uri.EMPTY;
        C0198n c0198n = this.f3414a;
        if (c0198n == null) {
            throw new AssertionError("Invalid output options type: ".concat(c0198n.getClass().getSimpleName()));
        }
        File file = c0198n.f3388b.f3337c;
        File parentFile = file.getParentFile();
        if (!(parentFile == null ? false : parentFile.exists() ? parentFile.isDirectory() : parentFile.mkdirs())) {
            B5.a.h("Recorder", "Failed to create folder for " + file.getAbsolutePath());
        }
        MediaMuxer mediaMuxer = new MediaMuxer(file.getAbsolutePath(), i5);
        ((E) pVar.f2455b).f3228H = Uri.fromFile(file);
        return mediaMuxer;
    }
}
