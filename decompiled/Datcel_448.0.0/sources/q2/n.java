package q2;

import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class n extends m {

    /* renamed from: a, reason: collision with root package name */
    public final C f15552a;

    public n(C c3, String str) {
        super(str);
        this.f15552a = c3;
    }

    @Override // q2.m, java.lang.Throwable
    public final String toString() {
        C c3 = this.f15552a;
        p pVar = c3 != null ? c3.f15445c : null;
        StringBuilder sb = new StringBuilder("{FacebookGraphResponseException: ");
        String message = getMessage();
        if (message != null) {
            sb.append(message);
            sb.append(StringUtils.SPACE);
        }
        if (pVar != null) {
            sb.append("httpResponseCode: ");
            sb.append(pVar.f15554a);
            sb.append(", facebookErrorCode: ");
            sb.append(pVar.f15555b);
            sb.append(", facebookErrorType: ");
            sb.append(pVar.f15557d);
            sb.append(", message: ");
            sb.append(pVar.a());
            sb.append("}");
        }
        String sb2 = sb.toString();
        kotlin.jvm.internal.k.e(sb2, "errorStringBuilder.toString()");
        return sb2;
    }
}
