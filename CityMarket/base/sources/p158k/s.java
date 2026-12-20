package p158k;

import android.content.Context;
import android.location.LocationManager;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: TwilightManager.java */
/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static s f30960d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f30961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LocationManager f30962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f30963c = new a();

    /* JADX INFO: compiled from: TwilightManager.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f30964a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f30965b;
    }

    public s(@NonNull Context context, @NonNull LocationManager locationManager) {
        this.f30961a = context;
        this.f30962b = locationManager;
    }
}
