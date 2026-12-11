package C0;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import java.io.File;
import java.io.IOException;

/* loaded from: classes.dex */
public final class k0 extends kotlin.jvm.internal.m implements R4.a {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f655S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ n0 f656T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k0(n0 n0Var, int i5) {
        super(0);
        this.f655S = i5;
        this.f656T = n0Var;
    }

    @Override // R4.a
    public final Object invoke() {
        ParcelFileDescriptor parcelFileDescriptor;
        switch (this.f655S) {
            case 0:
                n0 n0Var = this.f656T;
                File file = new File(n0Var.f692b.getAbsolutePath() + n0Var.f695e);
                n0.f(n0Var, file);
                return file;
            case 1:
                System.loadLibrary("datastore_shared_counter");
                try {
                    parcelFileDescriptor = ParcelFileDescriptor.open((File) new k0(this.f656T, 0).invoke(), 939524096);
                } catch (Throwable th) {
                    th = th;
                    parcelFileDescriptor = null;
                }
                try {
                    int fd = parcelFileDescriptor.getFd();
                    NativeSharedCounter nativeSharedCounter = v0.f737b;
                    if (nativeSharedCounter.nativeTruncateFile(fd) != 0) {
                        throw new IOException("Failed to truncate counter file");
                    }
                    long nativeCreateSharedCounter = nativeSharedCounter.nativeCreateSharedCounter(fd);
                    if (nativeCreateSharedCounter < 0) {
                        throw new IOException("Failed to mmap counter file");
                    }
                    v0 v0Var = new v0(nativeCreateSharedCounter);
                    parcelFileDescriptor.close();
                    return v0Var;
                } catch (Throwable th2) {
                    th = th2;
                    if (parcelFileDescriptor != null) {
                        parcelFileDescriptor.close();
                    }
                    throw th;
                }
            default:
                n0 n0Var2 = this.f656T;
                File file2 = new File(n0Var2.f692b.getAbsolutePath() + n0Var2.f694d);
                n0.f(n0Var2, file2);
                return file2;
        }
    }
}
