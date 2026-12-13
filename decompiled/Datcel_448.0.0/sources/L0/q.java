package L0;

import org.apache.tika.utils.StringUtils;
import v0.C1372o;

/* loaded from: classes.dex */
public final class q extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final String f4197a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f4198b;

    /* renamed from: c, reason: collision with root package name */
    public final o f4199c;

    /* renamed from: d, reason: collision with root package name */
    public final String f4200d;

    public q(C1372o c1372o, v vVar, boolean z8, int i9) {
        this("Decoder init failed: [" + i9 + "], " + c1372o, vVar, c1372o.f16970n, z8, null, "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i9 < 0 ? "neg_" : StringUtils.EMPTY) + Math.abs(i9));
    }

    public q(String str, Throwable th, String str2, boolean z8, o oVar, String str3) {
        super(str, th);
        this.f4197a = str2;
        this.f4198b = z8;
        this.f4199c = oVar;
        this.f4200d = str3;
    }
}
