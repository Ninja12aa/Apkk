package p072e8;

import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.LatLng;
import java.util.Collection;
import java.util.LinkedHashSet;
import p056d8.a;
import p056d8.b;

/* JADX INFO: compiled from: StaticCluster.java */
/* JADX INFO: loaded from: classes.dex */
public class f<T extends b> implements a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LatLng f26829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f26830b = new LinkedHashSet();

    public f(LatLng latLng) {
        this.f26829a = latLng;
    }

    @Override // p056d8.a
    public final Collection<T> b() {
        return this.f26830b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return fVar.f26829a.equals(this.f26829a) && fVar.f26830b.equals(this.f26830b);
    }

    @Override // p056d8.a
    public final int g() {
        return this.f26830b.size();
    }

    @Override // p056d8.a
    public final LatLng getPosition() {
        return this.f26829a;
    }

    public final int hashCode() {
        return this.f26830b.hashCode() + this.f26829a.hashCode();
    }

    @NonNull
    public final String toString() {
        return "StaticCluster{mCenter=" + this.f26829a + ", mItems.size=" + this.f26830b.size() + '}';
    }
}
