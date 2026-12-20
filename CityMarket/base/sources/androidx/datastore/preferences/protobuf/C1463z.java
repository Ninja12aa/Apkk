package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Internal.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1463z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f14837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f14838b;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z$a */
    /* JADX INFO: compiled from: Internal.java */
    public interface a {
        int getNumber();
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z$b */
    /* JADX INFO: compiled from: Internal.java */
    public interface b<T extends a> {
        T a(int i10);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z$c */
    /* JADX INFO: compiled from: Internal.java */
    public interface c {
        boolean a(int i10);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z$d */
    /* JADX INFO: compiled from: Internal.java */
    public interface d<E> extends List<E>, RandomAccess {
        void k();

        d<E> m(int i10);

        boolean r();
    }

    static {
        Charset.forName("US-ASCII");
        f14837a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f14838b = bArr;
        ByteBuffer.wrap(bArr);
        AbstractC1448j.d(bArr, 0, 0, false);
    }

    private C1463z() {
    }

    public static void a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static int b(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }
}
