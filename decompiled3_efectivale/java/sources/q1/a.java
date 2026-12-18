package q1;

import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a extends Exception {

    /* renamed from: b, reason: collision with root package name */
    protected final Status f14363b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a(Status status) {
        super(r0 + ": " + r1);
        String str;
        int u02 = status.u0();
        if (status.v0() != null) {
            str = status.v0();
        } else {
            str = "";
        }
        this.f14363b = status;
    }

    public Status a() {
        return this.f14363b;
    }
}
