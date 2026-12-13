package a7;

import R2.C;
import Z6.r;
import android.content.Context;
import android.content.res.Configuration;
import android.os.LocaleList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: a7.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0364b {

    /* renamed from: a, reason: collision with root package name */
    public final C f8462a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f8463b;

    public C0364b(Context context, C c3) {
        C0363a c0363a = new C0363a(this, 0);
        this.f8463b = context;
        this.f8462a = c3;
        c3.f5718c = c0363a;
    }

    public static Locale a(String str) {
        Locale.Builder builder = new Locale.Builder();
        String[] split = str.replace('_', '-').split("-");
        builder.setLanguage(split[0]);
        int i9 = 1;
        if (split.length > 1 && split[1].length() == 4) {
            builder.setScript(split[1]);
            i9 = 2;
        }
        if (split.length > i9 && split[i9].length() >= 2 && split[i9].length() <= 3) {
            builder.setRegion(split[i9]);
        }
        return builder.build();
    }

    public final void b(Configuration configuration) {
        ArrayList arrayList = new ArrayList();
        LocaleList locales = configuration.getLocales();
        int size = locales.size();
        for (int i9 = 0; i9 < size; i9++) {
            arrayList.add(locales.get(i9));
        }
        C c3 = this.f8462a;
        c3.getClass();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Locale locale = (Locale) it.next();
            locale.getLanguage();
            locale.getCountry();
            locale.getVariant();
            arrayList2.add(locale.getLanguage());
            arrayList2.add(locale.getCountry());
            arrayList2.add(locale.getScript());
            arrayList2.add(locale.getVariant());
        }
        ((r) c3.f5717b).a("setLocale", arrayList2, null);
    }
}
