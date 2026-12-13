package q;

import J2.C0086m;
import J2.C0094v;
import J2.C0097y;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.cardview.widget.CardView;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;
import q2.C1159d;
import q2.C1164i;
import q2.InterfaceC1158c;
import s0.C1227b;
import u7.C1303K;
import v0.C1372o;
import w.AbstractC1401b;
import w.C1400a;
import x4.AbstractC1451L;

/* renamed from: q.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1124m implements p.w, InterfaceC1158c, J2.M, com.google.android.gms.common.internal.r, q8.a, x1.j {
    public static byte[] l(long j9, AbstractC1451L abstractC1451L) {
        C1303K c1303k = new C1303K(9);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(abstractC1451L.size());
        Iterator<E> it = abstractC1451L.iterator();
        while (it.hasNext()) {
            arrayList.add((Bundle) c1303k.apply(it.next()));
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j9);
        Parcel obtain = Parcel.obtain();
        obtain.writeBundle(bundle);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }

    @Override // q8.a
    public q8.b b(String str) {
        return s8.d.f16053a;
    }

    @Override // x1.j
    public int c(C1372o c1372o) {
        return 1;
    }

    @Override // q2.InterfaceC1158c
    public String d() {
        return "refresh_access_token";
    }

    @Override // x1.j
    public boolean e(C1372o c1372o) {
        return false;
    }

    @Override // J2.M
    public void f(q2.m mVar) {
        Log.e("F", "Got unexpected exception: " + mVar);
    }

    @Override // J2.M
    public void g(JSONObject jSONObject) {
        String optString = jSONObject != null ? jSONObject.optString("id") : null;
        if (optString == null) {
            Log.w("F", "No user ID returned on Me request");
            return;
        }
        String optString2 = jSONObject.optString("link");
        String optString3 = jSONObject.optString("profile_picture", null);
        C1164i.f15544f.q().a(new q2.F(optString, jSONObject.optString("first_name"), jSONObject.optString("middle_name"), jSONObject.optString("last_name"), jSONObject.optString("name"), optString2 != null ? Uri.parse(optString2) : null, optString3 != null ? Uri.parse(optString3) : null), true);
    }

    @Override // x1.j
    public x1.l h(C1372o c1372o) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // com.google.android.gms.common.internal.r
    public Object i(com.google.android.gms.common.api.s sVar) {
        return ((r3.c) sVar).f15732b;
    }

    @Override // p.w
    public boolean j(p.l lVar) {
        return false;
    }

    @Override // q2.InterfaceC1158c
    public String k() {
        return "ig_refresh_token";
    }

    public synchronized C0086m m() {
        C0094v b9 = C0097y.b(q2.s.b());
        if (b9 == null) {
            return C0086m.f3564d.g();
        }
        return b9.f3630e;
    }

    public C1159d n() {
        C1159d c1159d;
        C1159d c1159d2 = C1159d.f15498g;
        if (c1159d2 != null) {
            return c1159d2;
        }
        synchronized (this) {
            c1159d = C1159d.f15498g;
            if (c1159d == null) {
                C1227b a2 = C1227b.a(q2.s.a());
                kotlin.jvm.internal.k.e(a2, "getInstance(applicationContext)");
                C1159d c1159d3 = new C1159d(a2, new J5.D(1));
                C1159d.f15498g = c1159d3;
                c1159d = c1159d3;
            }
        }
        return c1159d;
    }

    public void o(l5.g gVar, float f9) {
        C1400a c1400a = (C1400a) ((Drawable) gVar.f14178b);
        CardView cardView = (CardView) gVar.f14179c;
        boolean useCompatPadding = cardView.getUseCompatPadding();
        boolean preventCornerOverlap = cardView.getPreventCornerOverlap();
        if (f9 != c1400a.f17216e || c1400a.f17217f != useCompatPadding || c1400a.f17218g != preventCornerOverlap) {
            c1400a.f17216e = f9;
            c1400a.f17217f = useCompatPadding;
            c1400a.f17218g = preventCornerOverlap;
            c1400a.b(null);
            c1400a.invalidateSelf();
        }
        if (!cardView.getUseCompatPadding()) {
            gVar.w(0, 0, 0, 0);
            return;
        }
        C1400a c1400a2 = (C1400a) ((Drawable) gVar.f14178b);
        float f10 = c1400a2.f17216e;
        float f11 = c1400a2.f17212a;
        int ceil = (int) Math.ceil(AbstractC1401b.a(f10, f11, cardView.getPreventCornerOverlap()));
        int ceil2 = (int) Math.ceil(AbstractC1401b.b(f10, f11, cardView.getPreventCornerOverlap()));
        gVar.w(ceil, ceil2, ceil, ceil2);
    }

    @Override // p.w
    public void a(p.l lVar, boolean z8) {
    }
}
