package m4;

import H1.C0145b;
import android.content.SharedPreferences;
import com.facebook.appevents.internal.Constants;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import l4.C1561c;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: c, reason: collision with root package name */
    public static final SimpleDateFormat f10976c = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

    /* renamed from: d, reason: collision with root package name */
    public static final SimpleDateFormat f10977d = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss", Locale.getDefault());

    /* renamed from: a, reason: collision with root package name */
    public final e f10978a;

    /* renamed from: b, reason: collision with root package name */
    public final C0145b f10979b = new C0145b(C1561c.c());

    public i(e eVar) {
        this.f10978a = eVar;
    }

    public final Boolean a(o4.c cVar) {
        e eVar = this.f10978a;
        return Boolean.valueOf(eVar.f10965a && !eVar.f10966b.contains(cVar));
    }

    public final void b() {
        SharedPreferences sharedPreferences;
        String string;
        C0145b c0145b = this.f10979b;
        if (c0145b.f1906a.getString("com.tiktok.sdk.2drTime", null) == null && (string = (sharedPreferences = c0145b.f1906a).getString("com.tiktok.sdk.firstInstall", null)) != null) {
            SimpleDateFormat simpleDateFormat = f10977d;
            try {
                Date parse = simpleDateFormat.parse(string);
                Date date = new Date();
                if (a(o4.c.f11437T).booleanValue()) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(parse);
                    calendar.add(5, 1);
                    SimpleDateFormat simpleDateFormat2 = f10976c;
                    if (simpleDateFormat2.format(calendar.getTime()).equals(simpleDateFormat2.format(date)) && e.j) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.putOpt(Constants.GP_IAP_TYPE, "auto");
                            this.f10978a.g(jSONObject, "2Dretention");
                        } catch (JSONException e6) {
                            e6.printStackTrace();
                        }
                        sharedPreferences.edit().putString("com.tiktok.sdk.2drTime", simpleDateFormat.format(date).toString()).apply();
                    }
                }
            } catch (ParseException unused) {
            }
        }
    }
}
