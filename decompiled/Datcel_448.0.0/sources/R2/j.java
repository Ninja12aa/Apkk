package R2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import l0.AbstractActivityC0918A;

/* loaded from: classes.dex */
public final class j extends y {

    /* renamed from: e, reason: collision with root package name */
    public static ScheduledThreadPoolExecutor f5764e;

    /* renamed from: c, reason: collision with root package name */
    public final String f5765c;

    /* renamed from: d, reason: collision with root package name */
    public static final w f5763d = new w();
    public static final Parcelable.Creator<j> CREATOR = new C0247a(2);

    public j(Parcel parcel) {
        super(parcel);
        this.f5765c = "device_auth";
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // R2.y
    public final String e() {
        return this.f5765c;
    }

    @Override // R2.y
    public final int k(o request) {
        kotlin.jvm.internal.k.f(request, "request");
        AbstractActivityC0918A e9 = d().e();
        if (e9 == null || e9.isFinishing()) {
            return 1;
        }
        i iVar = new i();
        iVar.c0(e9.p(), "login_with_facebook");
        iVar.l0(request);
        return 1;
    }

    public j(q qVar) {
        this.f5834b = qVar;
        this.f5765c = "device_auth";
    }
}
