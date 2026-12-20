package V6;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* JADX INFO: compiled from: BinaryKeysetReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f8538a;

    private c(InputStream inputStream) {
        this.f8538a = inputStream;
    }

    public static c a(byte[] bArr) {
        return new c(new ByteArrayInputStream(bArr));
    }
}
