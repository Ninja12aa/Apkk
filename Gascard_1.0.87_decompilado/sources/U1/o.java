package U1;

import O2.G5;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import t1.C1696b;
import t1.C1701g;
import t1.EnumC1700f;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o extends F {
    public static final Parcelable.Creator<o> CREATOR = new C0612b(3);

    /* renamed from: M, reason: collision with root package name */
    public n f4368M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f4369Q;

    public o(v vVar) {
        this.f4313L = vVar;
        this.f4369Q = "get_token";
    }

    @Override // U1.F
    public final void b() {
        n nVar = this.f4368M;
        if (nVar != null) {
            nVar.f2013d = false;
            nVar.f2012c = null;
            this.f4368M = null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // U1.F
    public final String e() {
        return this.f4369Q;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [M1.L, U1.n] */
    @Override // U1.F
    public final int k(s sVar) {
        G5.i.f(SentryBaseEvent.JsonKeys.REQUEST, sVar);
        Context e5 = d().e();
        if (e5 == null) {
            e5 = t1.s.a();
        }
        ?? l4 = new M1.L(e5, 65536, 65537, 20121101, sVar.f4376Q, sVar.h0);
        this.f4368M = l4;
        if (!l4.c()) {
            return 0;
        }
        A.j jVar = d().f4402X;
        if (jVar != null) {
            View view = ((x) jVar.f24L).f4417T0;
            if (view != null) {
                view.setVisibility(0);
            } else {
                G5.i.i("progressBar");
                throw null;
            }
        }
        A.h hVar = new A.h(this, 13, sVar);
        n nVar = this.f4368M;
        if (nVar != null) {
            nVar.f2012c = hVar;
            return 1;
        }
        return 1;
    }

    public final void l(s sVar, Bundle bundle) {
        u uVar;
        C1696b a6;
        String str;
        String string;
        C1701g c1701g;
        G5.i.f(SentryBaseEvent.JsonKeys.REQUEST, sVar);
        G5.i.f("result", bundle);
        try {
            a6 = G5.a(bundle, EnumC1700f.FACEBOOK_APPLICATION_SERVICE, sVar.f4376Q);
            str = sVar.h0;
            string = bundle.getString("com.facebook.platform.extra.ID_TOKEN");
        } catch (t1.n e5) {
            s sVar2 = d().f4404Z;
            String message = e5.getMessage();
            ArrayList arrayList = new ArrayList();
            if (message != null) {
                arrayList.add(message);
            }
            uVar = new u(sVar2, t.ERROR, null, TextUtils.join(": ", arrayList), null);
        }
        if (string != null && string.length() != 0 && str != null && str.length() != 0) {
            try {
                c1701g = new C1701g(string, str);
                uVar = new u(sVar, t.SUCCESS, a6, c1701g, null, null);
                d().d(uVar);
            } catch (Exception e6) {
                throw new t1.n(e6.getMessage());
            }
        }
        c1701g = null;
        uVar = new u(sVar, t.SUCCESS, a6, c1701g, null, null);
        d().d(uVar);
    }

    public o(Parcel parcel) {
        super(parcel);
        this.f4369Q = "get_token";
    }
}
