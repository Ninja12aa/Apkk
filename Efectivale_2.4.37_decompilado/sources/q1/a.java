package q1;

import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a extends Exception {

    /* renamed from: b, reason: collision with root package name */
    protected final Status f14366b;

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
        this.f14366b = status;
    }

    public Status a() {
        return this.f14366b;
    }
}
