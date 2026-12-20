package N;

import O.q0;
import android.graphics.Matrix;
import androidx.camera.core.W;
import androidx.camera.core.impl.utils.ExifData;

/* JADX INFO: compiled from: RgbaImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
public class L implements W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f4757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4758b;

    public L(long j10, int i10, Matrix matrix) {
        this.f4757a = j10;
        this.f4758b = i10;
    }

    @Override // androidx.camera.core.W
    public final q0 a() {
        throw new UnsupportedOperationException("Custom ImageProxy does not contain TagBundle");
    }

    @Override // androidx.camera.core.W
    public final int b() {
        return this.f4758b;
    }

    @Override // androidx.camera.core.W
    public final void e(ExifData.b bVar) {
        throw new UnsupportedOperationException("Custom ImageProxy does not contain Exif data.");
    }

    @Override // androidx.camera.core.W
    public final long getTimestamp() {
        return this.f4757a;
    }
}
