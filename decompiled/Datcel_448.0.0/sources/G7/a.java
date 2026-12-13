package G7;

import java.io.ByteArrayOutputStream;
import kotlin.jvm.internal.k;

/* loaded from: classes.dex */
public final class a extends ByteArrayOutputStream {
    public byte[] a() {
        return ((ByteArrayOutputStream) this).buf;
    }

    public byte[] b() {
        byte[] buf = ((ByteArrayOutputStream) this).buf;
        k.e(buf, "buf");
        return buf;
    }
}
