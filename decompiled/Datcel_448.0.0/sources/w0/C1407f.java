package w0;

import org.apache.tika.utils.StringUtils;

/* renamed from: w0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1407f extends Exception {
    public C1407f(C1406e c1406e) {
        this("Unhandled input format:", c1406e);
    }

    public C1407f(String str, C1406e c1406e) {
        super(str + StringUtils.SPACE + c1406e);
    }
}
