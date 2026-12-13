package L0;

import android.media.MediaCodec;

/* loaded from: classes.dex */
public class n extends B0.e {

    /* renamed from: a, reason: collision with root package name */
    public final int f4185a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n(IllegalStateException illegalStateException, o oVar) {
        super(r0.toString(), illegalStateException);
        StringBuilder sb = new StringBuilder("Decoder failed: ");
        sb.append(oVar == null ? null : oVar.f4186a);
        boolean z8 = illegalStateException instanceof MediaCodec.CodecException;
        if (z8) {
            ((MediaCodec.CodecException) illegalStateException).getDiagnosticInfo();
        }
        this.f4185a = z8 ? ((MediaCodec.CodecException) illegalStateException).getErrorCode() : 0;
    }
}
