package l3;

import android.content.Context;

/* loaded from: classes.dex */
public abstract class e {
    public static j3.b a(Context context, t3.b bVar) {
        j3.b bVar2 = new j3.b();
        bVar2.j(bVar.l("DefaultLanguage"));
        for (t3.b bVar3 : bVar.e("Languages")) {
            String string = bVar3.getString("Name");
            String l10 = bVar3.l("LanguageCode");
            String l11 = bVar3.l("CountryCode");
            t3.b c10 = i.c(context, string + ".language");
            if (c10 != null) {
                j3.a aVar = new j3.a(string, l10, l11);
                b(aVar, c10, bVar3.c("properties"));
                bVar2.a(aVar);
            }
        }
        return bVar2;
    }

    private static void b(j3.a aVar, t3.b bVar, t3.b bVar2) {
        if (bVar2 != null) {
            for (String str : bVar2.m()) {
                aVar.h().put(str, bVar2.getString(str));
            }
        }
        for (t3.b bVar3 : bVar.e("Translations")) {
            aVar.a(bVar3.getString("M"), bVar3.getString("T"));
        }
    }
}
