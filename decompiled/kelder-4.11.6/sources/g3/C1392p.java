package g3;

import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import u.AbstractC1781v;

/* renamed from: g3.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1392p extends AbstractC1416x0 {

    /* renamed from: U, reason: collision with root package name */
    public long f9692U;

    /* renamed from: V, reason: collision with root package name */
    public String f9693V;

    @Override // g3.AbstractC1416x0
    public final boolean D() {
        Calendar calendar = Calendar.getInstance();
        this.f9692U = TimeUnit.MINUTES.convert(calendar.get(16) + calendar.get(15), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        String lowerCase = language.toLowerCase(locale2);
        String lowerCase2 = locale.getCountry().toLowerCase(locale2);
        this.f9693V = AbstractC1781v.f(new StringBuilder(String.valueOf(lowerCase).length() + 1 + String.valueOf(lowerCase2).length()), lowerCase, "-", lowerCase2);
        return false;
    }

    public final long G() {
        E();
        return this.f9692U;
    }

    public final String H() {
        E();
        return this.f9693V;
    }
}
