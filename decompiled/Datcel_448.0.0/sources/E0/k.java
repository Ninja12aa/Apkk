package E0;

import org.apache.tika.utils.StringUtils;
import v0.C1372o;

/* loaded from: classes.dex */
public final class k extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final int f1932a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f1933b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public k(int i9, int i10, int i11, int i12, int i13, C1372o c1372o, boolean z8, RuntimeException runtimeException) {
        super(r5.toString(), runtimeException);
        StringBuilder o8 = B2.v.o("AudioTrack init failed ", i9, " Config(", i10, ", ");
        o8.append(i11);
        o8.append(", ");
        o8.append(i12);
        o8.append(", ");
        o8.append(i13);
        o8.append(") ");
        o8.append(c1372o);
        o8.append(z8 ? " (recoverable)" : StringUtils.EMPTY);
        this.f1932a = i9;
        this.f1933b = z8;
    }
}
