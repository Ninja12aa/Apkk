package p055d7;

import java.nio.ByteBuffer;
import p166k7.a;

/* JADX INFO: compiled from: OutputPrefixUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f26556a = a.b(new byte[0]);

    private v() {
    }

    public static final a a(int i10) {
        return a.b(ByteBuffer.allocate(5).put((byte) 0).putInt(i10).array());
    }

    public static final a b(int i10) {
        return a.b(ByteBuffer.allocate(5).put((byte) 1).putInt(i10).array());
    }
}
