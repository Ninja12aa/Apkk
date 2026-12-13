package v0;

import java.io.IOException;
import org.apache.tika.utils.StringUtils;

/* renamed from: v0.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1342E extends IOException {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f16759a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16760b;

    public C1342E(String str, Exception exc, boolean z8, int i9) {
        super(str, exc);
        this.f16759a = z8;
        this.f16760b = i9;
    }

    public static C1342E a(RuntimeException runtimeException, String str) {
        return new C1342E(str, runtimeException, true, 1);
    }

    public static C1342E b(String str, Exception exc) {
        return new C1342E(str, exc, true, 4);
    }

    public static C1342E c(String str) {
        return new C1342E(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder();
        sb.append(message != null ? message.concat(StringUtils.SPACE) : StringUtils.EMPTY);
        sb.append("{contentIsMalformed=");
        sb.append(this.f16759a);
        sb.append(", dataType=");
        return B2.v.m(sb, this.f16760b, "}");
    }
}
