package p227o5;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x extends u {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final WeakReference f33923h = new WeakReference(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public WeakReference f33924g;

    public x(byte[] bArr) {
        super(bArr);
        this.f33924g = f33923h;
    }

    @Override // p227o5.u
    public final byte[] M3() {
        byte[] bArrU3;
        synchronized (this) {
            try {
                bArrU3 = (byte[]) this.f33924g.get();
                if (bArrU3 == null) {
                    bArrU3 = U3();
                    this.f33924g = new WeakReference(bArrU3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrU3;
    }

    public abstract byte[] U3();
}
