package u5;

import aa.k;
import android.location.Location;
import com.google.firebase.analytics.FirebaseAnalytics;
import h4.e;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final int f34505a;

    /* renamed from: b, reason: collision with root package name */
    private final Location f34506b;

    /* renamed from: c, reason: collision with root package name */
    private final int f34507c;

    /* renamed from: d, reason: collision with root package name */
    private final long f34508d;

    public a(int i10, Location location, int i11, long j10) {
        k.f(location, FirebaseAnalytics.Param.LOCATION);
        this.f34505a = i10;
        this.f34506b = location;
        this.f34507c = i11;
        this.f34508d = j10;
    }

    public final long a() {
        return this.f34508d;
    }

    public final int b() {
        return this.f34505a;
    }

    public final Location c() {
        return this.f34506b;
    }

    public final int d() {
        return this.f34507c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f34505a == aVar.f34505a && k.a(this.f34506b, aVar.f34506b) && this.f34507c == aVar.f34507c && this.f34508d == aVar.f34508d;
    }

    public int hashCode() {
        return (((((this.f34505a * 31) + this.f34506b.hashCode()) * 31) + this.f34507c) * 31) + e.a(this.f34508d);
    }

    public String toString() {
        return "Geofence(id=" + this.f34505a + ", location=" + this.f34506b + ", radius=" + this.f34507c + ", expiration=" + this.f34508d + PolyshapeWriter.KEY_ARG_END;
    }
}
