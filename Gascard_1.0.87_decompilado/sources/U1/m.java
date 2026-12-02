package U1;

import android.os.Parcel;
import android.os.Parcelable;
import io.sentry.SentryBaseEvent;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m extends F {

    /* renamed from: X, reason: collision with root package name */
    public static ScheduledThreadPoolExecutor f4366X;

    /* renamed from: M, reason: collision with root package name */
    public final String f4367M;

    /* renamed from: Q, reason: collision with root package name */
    public static final D f4365Q = new Object();
    public static final Parcelable.Creator<m> CREATOR = new C0612b(2);

    public m(Parcel parcel) {
        super(parcel);
        this.f4367M = "device_auth";
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // U1.F
    public final String e() {
        return this.f4367M;
    }

    @Override // U1.F
    public final int k(s sVar) {
        G5.i.f(SentryBaseEvent.JsonKeys.REQUEST, sVar);
        B0.H e5 = d().e();
        if (e5 != null && !e5.isFinishing()) {
            C0622l c0622l = new C0622l();
            c0622l.S(e5.j(), "login_with_facebook");
            c0622l.b0(sVar);
            return 1;
        }
        return 1;
    }

    public m(v vVar) {
        this.f4313L = vVar;
        this.f4367M = "device_auth";
    }
}
