package t;

import G5.i;
import android.hardware.camera2.params.OutputConfiguration;
import android.media.ImageReader;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: t.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1690c implements AutoCloseable {

    /* renamed from: H, reason: collision with root package name */
    public final OutputConfiguration f12863H;

    /* renamed from: L, reason: collision with root package name */
    public final ImageReader f12864L;

    public C1690c(OutputConfiguration outputConfiguration, ImageReader imageReader) {
        this.f12863H = outputConfiguration;
        this.f12864L = imageReader;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ImageReader imageReader = this.f12864L;
        if (imageReader != null) {
            imageReader.close();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1690c)) {
            return false;
        }
        C1690c c1690c = (C1690c) obj;
        if (i.a(this.f12863H, c1690c.f12863H) && i.a(this.f12864L, c1690c.f12864L)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f12863H.hashCode() * 31;
        ImageReader imageReader = this.f12864L;
        if (imageReader == null) {
            hashCode = 0;
        } else {
            hashCode = imageReader.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "CloseableOutputConfiguration(value=" + this.f12863H + ", backingImageReader=" + this.f12864L + ')';
    }
}
