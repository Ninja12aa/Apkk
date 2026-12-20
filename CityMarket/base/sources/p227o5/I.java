package p227o5;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class I extends J {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Callable f33879e;

    public /* synthetic */ I(Callable callable, byte[] bArr) {
        super(false, 1, 5, null, null, -1L, null);
        this.f33879e = callable;
    }

    @Override // p227o5.J
    public final String a() {
        try {
            return (String) this.f33879e.call();
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }
}
