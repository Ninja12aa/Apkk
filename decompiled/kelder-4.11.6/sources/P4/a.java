package P4;

import java.io.ByteArrayOutputStream;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class a extends ByteArrayOutputStream {
    public final byte[] a() {
        byte[] buf = ((ByteArrayOutputStream) this).buf;
        l.e(buf, "buf");
        return buf;
    }
}
