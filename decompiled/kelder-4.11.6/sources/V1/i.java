package V1;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.M;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* loaded from: classes.dex */
public final class i extends t {

    /* renamed from: W, reason: collision with root package name */
    public static ScheduledThreadPoolExecutor f3448W;

    /* renamed from: U, reason: collision with root package name */
    public final String f3449U;

    /* renamed from: V, reason: collision with root package name */
    public static final K3.b f3447V = new K3.b(12);
    public static final Parcelable.Creator<i> CREATOR = new U2.x(4);

    public i(Parcel parcel) {
        super(parcel);
        this.f3449U = "device_auth";
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // V1.t
    public final String e() {
        return this.f3449U;
    }

    @Override // V1.t
    public final int k(n request) {
        kotlin.jvm.internal.l.f(request, "request");
        M e6 = d().e();
        if (e6 == null || e6.isFinishing()) {
            return 1;
        }
        h hVar = new h();
        hVar.j(e6.getSupportFragmentManager(), "login_with_facebook");
        hVar.s(request);
        return 1;
    }

    public i(p pVar) {
        this.f3516T = pVar;
        this.f3449U = "device_auth";
    }
}
