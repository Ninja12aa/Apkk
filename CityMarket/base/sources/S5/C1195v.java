package S5;

import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: S5.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1195v extends W3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f7658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f7659d;

    public C1195v(C1178s3 c1178s3) {
        super(c1178s3);
    }

    @Override // S5.W3
    public final boolean h() {
        Calendar calendar = Calendar.getInstance();
        this.f7658c = TimeUnit.MINUTES.convert(calendar.get(16) + calendar.get(15), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        String lowerCase = language.toLowerCase(locale2);
        String lowerCase2 = locale.getCountry().toLowerCase(locale2);
        StringBuilder sb2 = new StringBuilder(String.valueOf(lowerCase).length() + 1 + String.valueOf(lowerCase2).length());
        sb2.append(lowerCase);
        sb2.append('-');
        sb2.append(lowerCase2);
        this.f7659d = sb2.toString();
        return false;
    }

    public final long k() {
        i();
        return this.f7658c;
    }

    public final String l() {
        i();
        return this.f7659d;
    }
}
