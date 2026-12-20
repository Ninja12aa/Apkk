package androidx.camera.core;

import android.graphics.Matrix;
import androidx.camera.core.impl.utils.ExifData;

/* JADX INFO: compiled from: ImmutableImageInfo.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class e0 implements W {
    public abstract Matrix c();

    @Override // androidx.camera.core.W
    public abstract int d();

    @Override // androidx.camera.core.W
    public final void e(ExifData.b bVar) {
        bVar.d(((C1420g) this).f13615c);
    }
}
