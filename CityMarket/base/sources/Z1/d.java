package Z1;

import android.content.Context;
import android.location.Geocoder;
import android.os.Build;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: compiled from: Geocoding.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Locale f10151b;

    public d(Context context) {
        this.f10150a = context;
    }

    public final void a(String str, a aVar) {
        Locale locale = this.f10151b;
        Context context = this.f10150a;
        Geocoder geocoder = locale != null ? new Geocoder(context, locale) : new Geocoder(context);
        if (Build.VERSION.SDK_INT >= 33) {
            geocoder.getFromLocationName(str, 5, new b(this, aVar));
            return;
        }
        try {
            aVar.onGeocode(geocoder.getFromLocationName(str, 5));
        } catch (IOException e10) {
            aVar.onError(e10.getMessage());
        }
    }
}
