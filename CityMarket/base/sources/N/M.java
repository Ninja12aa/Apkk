package N;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.InterfaceC1414b0;
import androidx.camera.core.W;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: compiled from: RgbaImageProxy.java */
/* JADX INFO: loaded from: classes.dex */
public final class M implements InterfaceC1414b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InterfaceC1414b0.a[] f4762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final L f4763e;

    public M(W.m<Bitmap> mVar) {
        this(mVar.c(), mVar.b(), mVar.f(), mVar.g(), mVar.a().getTimestamp());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public M(Bitmap bitmap, Rect rect, int i10, Matrix matrix, long j10) {
        D0.f.a("Only accept Bitmap with ARGB_8888 format for now.", bitmap.getConfig() == Bitmap.Config.ARGB_8888);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bitmap.getAllocationByteCount());
        ImageProcessingUtil.e(bitmap, byteBufferAllocateDirect, bitmap.getRowBytes());
        byteBufferAllocateDirect.rewind();
        this(byteBufferAllocateDirect, 4, bitmap.getWidth(), bitmap.getHeight(), rect, i10, matrix, j10);
    }

    public M(ByteBuffer byteBuffer, int i10, int i11, int i12, Rect rect, int i13, Matrix matrix, long j10) {
        this.f4759a = new Object();
        this.f4760b = i11;
        this.f4761c = i12;
        this.f4763e = new L(j10, i13, matrix);
        byteBuffer.rewind();
        this.f4762d = new InterfaceC1414b0.a[]{new K(i11 * i10, i10, byteBuffer)};
    }

    @Override // androidx.camera.core.InterfaceC1414b0
    public final Image K0() {
        synchronized (this.f4759a) {
            a();
        }
        return null;
    }

    public final void a() {
        synchronized (this.f4759a) {
            D0.f.g("The image is closed.", this.f4762d != null);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f4759a) {
            a();
            this.f4762d = null;
        }
    }

    @Override // androidx.camera.core.InterfaceC1414b0
    public final int getFormat() {
        synchronized (this.f4759a) {
            a();
        }
        return 1;
    }

    @Override // androidx.camera.core.InterfaceC1414b0
    public final int getHeight() {
        int i10;
        synchronized (this.f4759a) {
            a();
            i10 = this.f4761c;
        }
        return i10;
    }

    @Override // androidx.camera.core.InterfaceC1414b0
    public final int getWidth() {
        int i10;
        synchronized (this.f4759a) {
            a();
            i10 = this.f4760b;
        }
        return i10;
    }

    @Override // androidx.camera.core.InterfaceC1414b0
    public final W p0() {
        L l9;
        synchronized (this.f4759a) {
            a();
            l9 = this.f4763e;
        }
        return l9;
    }

    @Override // androidx.camera.core.InterfaceC1414b0
    public final InterfaceC1414b0.a[] t() {
        InterfaceC1414b0.a[] aVarArr;
        synchronized (this.f4759a) {
            a();
            InterfaceC1414b0.a[] aVarArr2 = this.f4762d;
            Objects.requireNonNull(aVarArr2);
            aVarArr = aVarArr2;
        }
        return aVarArr;
    }
}
