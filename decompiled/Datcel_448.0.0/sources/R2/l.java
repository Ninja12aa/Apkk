package R2;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import q2.C1156a;
import q2.C1161f;

/* loaded from: classes.dex */
public final class l extends y {
    public static final Parcelable.Creator<l> CREATOR = new C0247a(3);

    /* renamed from: c, reason: collision with root package name */
    public k f5766c;

    /* renamed from: d, reason: collision with root package name */
    public final String f5767d;

    public l(q qVar) {
        this.f5834b = qVar;
        this.f5767d = "get_token";
    }

    @Override // R2.y
    public final void b() {
        k kVar = this.f5766c;
        if (kVar != null) {
            kVar.f3488d = false;
            kVar.f3487c = null;
            this.f5766c = null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // R2.y
    public final String e() {
        return this.f5767d;
    }

    @Override // R2.y
    public final int k(o request) {
        kotlin.jvm.internal.k.f(request, "request");
        Context e9 = d().e();
        if (e9 == null) {
            e9 = q2.s.a();
        }
        k kVar = new k(e9, 65536, 65537, 20121101, request.f5779d, request.f5772B);
        this.f5766c = kVar;
        if (!kVar.c()) {
            return 0;
        }
        L5.c cVar = d().f5801e;
        if (cVar != null) {
            View view = ((r) cVar.f4340a).f5813o0;
            if (view == null) {
                kotlin.jvm.internal.k.k("progressBar");
                throw null;
            }
            view.setVisibility(0);
        }
        D0.b bVar = new D0.b(6, this, request);
        k kVar2 = this.f5766c;
        if (kVar2 == null) {
            return 1;
        }
        kVar2.f3487c = bVar;
        return 1;
    }

    public final void l(o request, Bundle result) {
        p pVar;
        C1156a b9;
        String str;
        String string;
        C1161f c1161f;
        kotlin.jvm.internal.k.f(request, "request");
        kotlin.jvm.internal.k.f(result, "result");
        try {
            b9 = p8.a.b(request.f5779d, result);
            str = request.f5772B;
            string = result.getString("com.facebook.platform.extra.ID_TOKEN");
        } catch (q2.m e9) {
            o oVar = d().f5803t;
            String message = e9.getMessage();
            ArrayList arrayList = new ArrayList();
            if (message != null) {
                arrayList.add(message);
            }
            pVar = new p(oVar, 3, null, TextUtils.join(": ", arrayList), null);
        }
        if (string != null && string.length() != 0 && str != null && str.length() != 0) {
            try {
                c1161f = new C1161f(string, str);
                pVar = new p(request, 1, b9, c1161f, null, null);
                d().d(pVar);
            } catch (Exception e10) {
                throw new q2.m(e10.getMessage());
            }
        }
        c1161f = null;
        pVar = new p(request, 1, b9, c1161f, null, null);
        d().d(pVar);
    }

    public l(Parcel parcel) {
        super(parcel);
        this.f5767d = "get_token";
    }
}
