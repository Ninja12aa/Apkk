package v5;

import android.content.Context;
import android.location.Location;
import i2.w;
import java.text.DateFormat;
import java.util.Date;
import u3.g0;

/* loaded from: classes.dex */
abstract class g {
    static String a(Context context, Location location) {
        return context.getString(w.f29205x, DateFormat.getDateTimeInstance().format(new Date()));
    }

    static String b(Context context) {
        return context.getString(w.f29206y);
    }

    static boolean c() {
        return g0.f34470o.a().b("requesting_locaction_updates", false);
    }

    static void d(boolean z10) {
        g0.f34470o.a().setBoolean("requesting_locaction_updates", z10);
    }
}
