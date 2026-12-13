package A0;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apache.tika.utils.StringUtils;
import v0.AbstractC1382y;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f39i = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Uri f40a;

    /* renamed from: b, reason: collision with root package name */
    public final int f41b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f42c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f43d;

    /* renamed from: e, reason: collision with root package name */
    public final long f44e;

    /* renamed from: f, reason: collision with root package name */
    public final long f45f;

    /* renamed from: g, reason: collision with root package name */
    public final String f46g;

    /* renamed from: h, reason: collision with root package name */
    public final int f47h;

    static {
        AbstractC1382y.a("media3.datasource");
    }

    public k(Uri uri, int i9, byte[] bArr, Map map, long j9, long j10, String str, int i10) {
        AbstractC1506a.c(j9 >= 0);
        AbstractC1506a.c(j9 >= 0);
        AbstractC1506a.c(j10 > 0 || j10 == -1);
        uri.getClass();
        this.f40a = uri;
        this.f41b = i9;
        this.f42c = (bArr == null || bArr.length == 0) ? null : bArr;
        this.f43d = Collections.unmodifiableMap(new HashMap(map));
        this.f44e = j9;
        this.f45f = j10;
        this.f46g = str;
        this.f47h = i10;
    }

    public final k a(long j9) {
        long j10 = this.f45f;
        long j11 = j10 != -1 ? j10 - j9 : -1L;
        if (j9 == 0 && j10 == j11) {
            return this;
        }
        return new k(this.f40a, this.f41b, this.f42c, this.f43d, this.f44e + j9, j11, this.f46g, this.f47h);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("DataSpec[");
        int i9 = this.f41b;
        if (i9 == 1) {
            str = "GET";
        } else if (i9 == 2) {
            str = "POST";
        } else {
            if (i9 != 3) {
                throw new IllegalStateException();
            }
            str = "HEAD";
        }
        sb.append(str);
        sb.append(StringUtils.SPACE);
        sb.append(this.f40a);
        sb.append(", ");
        sb.append(this.f44e);
        sb.append(", ");
        sb.append(this.f45f);
        sb.append(", ");
        sb.append(this.f46g);
        sb.append(", ");
        return B2.v.m(sb, this.f47h, "]");
    }
}
