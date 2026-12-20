package Q5;

import androidx.annotation.NonNull;
import androidx.datastore.preferences.protobuf.C1443e;
import p275r5.C3247p;

/* JADX INFO: renamed from: Q5.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1021i extends C1018f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final C1015c f6242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f6243e;

    public C1021i(@NonNull C1015c c1015c) {
        this(c1015c, 10.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1021i(@NonNull C1015c c1015c, float f10) {
        super(c1015c, f10);
        C3247p.i(c1015c, "bitmapDescriptor must not be null");
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("refWidth must be positive");
        }
        this.f6242d = c1015c;
        this.f6243e = f10;
    }

    @Override // Q5.C1018f
    @NonNull
    public final String toString() {
        StringBuilder sbQ = C1443e.q("[CustomCap: bitmapDescriptor=", String.valueOf(this.f6242d), " refWidth=");
        sbQ.append(this.f6243e);
        sbQ.append("]");
        return sbQ.toString();
    }
}
