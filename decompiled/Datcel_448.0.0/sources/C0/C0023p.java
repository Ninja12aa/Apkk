package C0;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import u7.AbstractC1330t;
import v0.AbstractC1343F;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* renamed from: C0.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0023p extends AbstractC1343F {

    /* renamed from: c, reason: collision with root package name */
    public final int f979c;

    /* renamed from: d, reason: collision with root package name */
    public final String f980d;

    /* renamed from: e, reason: collision with root package name */
    public final int f981e;

    /* renamed from: f, reason: collision with root package name */
    public final C1372o f982f;

    /* renamed from: t, reason: collision with root package name */
    public final int f983t;

    /* renamed from: u, reason: collision with root package name */
    public final S0.J f984u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f985v;

    public C0023p(int i9, Exception exc, int i10) {
        this(i9, exc, i10, null, -1, null, 4, null, false);
    }

    public final C0023p a(S0.J j9) {
        String message = getMessage();
        String str = AbstractC1527v.f17731a;
        return new C0023p(message, getCause(), this.f16761a, this.f979c, this.f980d, this.f981e, this.f982f, this.f983t, j9, this.f16762b, this.f985v);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0023p(String str, Throwable th, int i9, int i10, String str2, int i11, C1372o c1372o, int i12, S0.J j9, long j10, boolean z8) {
        super(str, th, i9, j10);
        Bundle bundle = Bundle.EMPTY;
        AbstractC1506a.c(!z8 || i10 == 1);
        AbstractC1506a.c(th != null || i10 == 3);
        this.f979c = i10;
        this.f980d = str2;
        this.f981e = i11;
        this.f982f = c1372o;
        this.f983t = i12;
        this.f984u = j9;
        this.f985v = z8;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0023p(int i9, Exception exc, int i10, String str, int i11, C1372o c1372o, int i12, S0.J j9, boolean z8) {
        this(TextUtils.isEmpty(null) ? r0 : AbstractC1330t.c(r0, ": null"), exc, i10, i9, r5, r6, r7, i12, j9, SystemClock.elapsedRealtime(), z8);
        String str2;
        int i13;
        C1372o c1372o2;
        String str3;
        String str4;
        if (i9 == 0) {
            str2 = str;
            i13 = i11;
            c1372o2 = c1372o;
            str3 = "Source error";
        } else if (i9 != 1) {
            if (i9 != 3) {
                str3 = "Unexpected runtime error";
            } else {
                str3 = "Remote error";
            }
            str2 = str;
            i13 = i11;
            c1372o2 = c1372o;
        } else {
            StringBuilder sb = new StringBuilder();
            str2 = str;
            sb.append(str2);
            sb.append(" error, index=");
            i13 = i11;
            sb.append(i13);
            sb.append(", format=");
            c1372o2 = c1372o;
            sb.append(c1372o2);
            sb.append(", format_supported=");
            String str5 = AbstractC1527v.f17731a;
            if (i12 == 0) {
                str4 = "NO";
            } else if (i12 == 1) {
                str4 = "NO_UNSUPPORTED_TYPE";
            } else if (i12 == 2) {
                str4 = "NO_UNSUPPORTED_DRM";
            } else if (i12 == 3) {
                str4 = "NO_EXCEEDS_CAPABILITIES";
            } else if (i12 == 4) {
                str4 = "YES";
            } else {
                throw new IllegalStateException();
            }
            sb.append(str4);
            str3 = sb.toString();
        }
    }
}
