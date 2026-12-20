package fe;

import java.util.Date;
import java.util.GregorianCalendar;

/* loaded from: classes3.dex */
class u implements g0 {

    /* renamed from: a, reason: collision with root package name */
    private final n f28009a;

    public u() {
        this(Date.class);
    }

    private GregorianCalendar c(Date date) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        if (date != null) {
            gregorianCalendar.setTime(date);
        }
        return gregorianCalendar;
    }

    @Override // fe.g0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public GregorianCalendar a(String str) {
        return c(this.f28009a.a(str));
    }

    public u(Class cls) {
        this.f28009a = new n(cls);
    }
}
