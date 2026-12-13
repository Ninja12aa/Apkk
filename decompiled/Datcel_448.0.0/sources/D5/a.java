package D5;

import org.apache.tika.utils.StringUtils;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public String f1511a;

    /* renamed from: b, reason: collision with root package name */
    public int f1512b;

    /* renamed from: c, reason: collision with root package name */
    public String f1513c;

    /* renamed from: d, reason: collision with root package name */
    public String f1514d;

    /* renamed from: e, reason: collision with root package name */
    public Long f1515e;

    /* renamed from: f, reason: collision with root package name */
    public Long f1516f;

    /* renamed from: g, reason: collision with root package name */
    public String f1517g;

    public final b a() {
        String str = this.f1512b == 0 ? " registrationStatus" : StringUtils.EMPTY;
        if (this.f1515e == null) {
            str = str.concat(" expiresInSecs");
        }
        if (this.f1516f == null) {
            str = AbstractC1330t.c(str, " tokenCreationEpochInSecs");
        }
        if (str.isEmpty()) {
            return new b(this.f1511a, this.f1512b, this.f1513c, this.f1514d, this.f1515e.longValue(), this.f1516f.longValue(), this.f1517g);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }
}
