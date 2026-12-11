package V1;

import B.AbstractC0020i;
import H1.EnumC0154k;
import N1.AbstractC0166g;
import N1.K;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.M;
import com.facebook.CustomTabMainActivity;
import com.facebook.appevents.AppEventsConstants;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a extends u {
    public static final Parcelable.Creator<a> CREATOR = new U2.x(2);

    /* renamed from: b0, reason: collision with root package name */
    public static boolean f3417b0;

    /* renamed from: W, reason: collision with root package name */
    public String f3418W;

    /* renamed from: X, reason: collision with root package name */
    public final String f3419X;

    /* renamed from: Y, reason: collision with root package name */
    public final String f3420Y;

    /* renamed from: Z, reason: collision with root package name */
    public final String f3421Z;

    /* renamed from: a0, reason: collision with root package name */
    public final EnumC0154k f3422a0;

    public a(Parcel parcel) {
        super(parcel, 1);
        this.f3421Z = "custom_tab";
        this.f3422a0 = EnumC0154k.f1935W;
        this.f3419X = parcel.readString();
        this.f3420Y = AbstractC0166g.h(super.f());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // V1.t
    public final String e() {
        return this.f3421Z;
    }

    @Override // V1.t
    public final String f() {
        return this.f3420Y;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000b, code lost:
    
        if (r9.getBooleanExtra("CustomTabMainActivity.no_activity_exception", false) != false) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0101  */
    @Override // V1.u, V1.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h(int r7, int r8, android.content.Intent r9) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: V1.a.h(int, int, android.content.Intent):boolean");
    }

    @Override // V1.t
    public final void j(JSONObject jSONObject) {
        jSONObject.put("7_challenge", this.f3419X);
    }

    @Override // V1.t
    public final int k(n request) {
        kotlin.jvm.internal.l.f(request, "request");
        p d4 = d();
        if (this.f3420Y.length() == 0) {
            return 0;
        }
        Bundle n4 = n(request);
        l(request, n4);
        if (f3417b0) {
            n4.putString("cct_over_app_switch", AppEventsConstants.EVENT_PARAM_VALUE_YES);
        }
        boolean z2 = H1.w.f1997l;
        int i5 = request.f3478f0;
        if (z2) {
            if (i5 == 2) {
                ReentrantLock reentrantLock = b.f3423a;
                K.a(AbstractC0166g.f(), "oauth/authorize", n4);
                ReentrantLock reentrantLock2 = b.f3423a;
                reentrantLock2.lock();
                reentrantLock2.unlock();
                reentrantLock2.lock();
                reentrantLock2.unlock();
            } else {
                ReentrantLock reentrantLock3 = b.f3423a;
                K.a(AbstractC0166g.e(), H1.w.d() + "/dialog/oauth", n4);
                ReentrantLock reentrantLock4 = b.f3423a;
                reentrantLock4.lock();
                reentrantLock4.unlock();
                reentrantLock4.lock();
                reentrantLock4.unlock();
            }
        }
        M e6 = d4.e();
        if (e6 == null) {
            return 0;
        }
        Intent intent = new Intent(e6, (Class<?>) CustomTabMainActivity.class);
        int i6 = CustomTabMainActivity.f6666U;
        intent.putExtra("CustomTabMainActivity.extra_action", "oauth");
        intent.putExtra("CustomTabMainActivity.extra_params", n4);
        String str = this.f3418W;
        if (str == null) {
            str = AbstractC0166g.c();
            this.f3418W = str;
        }
        intent.putExtra("CustomTabMainActivity.extra_chromePackage", str);
        intent.putExtra("CustomTabMainActivity.extra_targetApp", AbstractC0020i.e(i5));
        q qVar = d4.f3496U;
        if (qVar != null) {
            qVar.startActivityForResult(intent, 1);
        }
        return 1;
    }

    @Override // V1.u
    public final void l(n request, Bundle bundle) {
        kotlin.jvm.internal.l.f(request, "request");
        super.l(request, bundle);
        String str = request.f3469W;
        if (str == null || str.length() == 0) {
            String str2 = request.f3470X;
            str = (str2 == null || str2.length() == 0) ? this.f3420Y : "intent://".concat(str2);
        }
        bundle.putString("redirect_uri", str);
    }

    @Override // V1.u
    public final String o() {
        return "chrome_custom_tab";
    }

    @Override // V1.u
    public final EnumC0154k p() {
        return this.f3422a0;
    }

    @Override // V1.t, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i5) {
        kotlin.jvm.internal.l.f(dest, "dest");
        super.writeToParcel(dest, i5);
        dest.writeString(this.f3419X);
    }

    public a(p pVar) {
        this.f3516T = pVar;
        this.f3421Z = "custom_tab";
        this.f3422a0 = EnumC0154k.f1935W;
        String bigInteger = new BigInteger(100, new SecureRandom()).toString(32);
        kotlin.jvm.internal.l.e(bigInteger, "BigInteger(length * 5, r).toString(32)");
        this.f3419X = bigInteger;
        f3417b0 = false;
        this.f3420Y = AbstractC0166g.h(super.f());
    }
}
