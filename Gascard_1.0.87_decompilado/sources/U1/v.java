package U1;

import B.C0036y;
import M1.T;
import O2.K7;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.CustomTabMainActivity;
import com.github.dart_lang.jni.R;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONObject;
import t1.C1696b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class v implements Parcelable {
    public static final Parcelable.Creator<v> CREATOR = new C0612b(6);

    /* renamed from: H, reason: collision with root package name */
    public F[] f4398H;

    /* renamed from: L, reason: collision with root package name */
    public int f4399L;

    /* renamed from: M, reason: collision with root package name */
    public x f4400M;

    /* renamed from: Q, reason: collision with root package name */
    public C0036y f4401Q;

    /* renamed from: X, reason: collision with root package name */
    public A.j f4402X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f4403Y;

    /* renamed from: Z, reason: collision with root package name */
    public s f4404Z;

    /* renamed from: a0, reason: collision with root package name */
    public Map f4405a0;

    /* renamed from: b0, reason: collision with root package name */
    public LinkedHashMap f4406b0;

    /* renamed from: c0, reason: collision with root package name */
    public z f4407c0;

    /* renamed from: d0, reason: collision with root package name */
    public int f4408d0;

    /* renamed from: e0, reason: collision with root package name */
    public int f4409e0;

    public final void a(String str, String str2, boolean z3) {
        Map map = this.f4405a0;
        if (map == null) {
            map = new HashMap();
        }
        if (this.f4405a0 == null) {
            this.f4405a0 = map;
        }
        if (map.containsKey(str) && z3) {
            str2 = ((String) map.get(str)) + ',' + str2;
        }
        map.put(str, str2);
    }

    public final boolean b() {
        int i6;
        String str;
        if (this.f4403Y) {
            return true;
        }
        B0.H e5 = e();
        if (e5 != null) {
            i6 = e5.checkCallingOrSelfPermission("android.permission.INTERNET");
        } else {
            i6 = -1;
        }
        if (i6 != 0) {
            B0.H e6 = e();
            String str2 = null;
            if (e6 != null) {
                str = e6.getString(R.string.com_facebook_internet_permission_error_title);
            } else {
                str = null;
            }
            if (e6 != null) {
                str2 = e6.getString(R.string.com_facebook_internet_permission_error_message);
            }
            s sVar = this.f4404Z;
            ArrayList arrayList = new ArrayList();
            if (str != null) {
                arrayList.add(str);
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            c(new u(sVar, t.ERROR, null, TextUtils.join(": ", arrayList), null));
            return false;
        }
        this.f4403Y = true;
        return true;
    }

    public final void c(u uVar) {
        v vVar;
        G5.i.f("outcome", uVar);
        t tVar = uVar.f4390H;
        F f2 = f();
        if (f2 != null) {
            vVar = this;
            vVar.h(f2.e(), tVar.a(), uVar.f4393Q, uVar.f4394X, f2.f4312H);
        } else {
            vVar = this;
        }
        Map map = vVar.f4405a0;
        if (map != null) {
            uVar.f4396Z = map;
        }
        LinkedHashMap linkedHashMap = vVar.f4406b0;
        if (linkedHashMap != null) {
            uVar.f4397a0 = linkedHashMap;
        }
        vVar.f4398H = null;
        int i6 = -1;
        vVar.f4399L = -1;
        vVar.f4404Z = null;
        vVar.f4405a0 = null;
        vVar.f4408d0 = 0;
        vVar.f4409e0 = 0;
        C0036y c0036y = vVar.f4401Q;
        if (c0036y != null) {
            x xVar = (x) c0036y.f341L;
            xVar.f4414Q0 = null;
            if (tVar == t.CANCEL) {
                i6 = 0;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("com.facebook.LoginFragment:Result", uVar);
            Intent intent = new Intent();
            intent.putExtras(bundle);
            B0.H l4 = xVar.l();
            if (xVar.t() && l4 != null) {
                l4.setResult(i6, intent);
                l4.finish();
            }
        }
    }

    public final void d(u uVar) {
        u uVar2;
        G5.i.f("outcome", uVar);
        C1696b c1696b = uVar.f4391L;
        if (c1696b != null) {
            Date date = C1696b.f12919e0;
            if (K7.c()) {
                C1696b b6 = K7.b();
                if (b6 != null) {
                    try {
                        if (G5.i.a(b6.f12930b0, c1696b.f12930b0)) {
                            uVar2 = new u(this.f4404Z, t.SUCCESS, uVar.f4391L, uVar.f4392M, null, null);
                            c(uVar2);
                            return;
                        }
                    } catch (Exception e5) {
                        s sVar = this.f4404Z;
                        String message = e5.getMessage();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add("Caught exception");
                        if (message != null) {
                            arrayList.add(message);
                        }
                        c(new u(sVar, t.ERROR, null, TextUtils.join(": ", arrayList), null));
                        return;
                    }
                }
                s sVar2 = this.f4404Z;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add("User logged in as different Facebook user.");
                uVar2 = new u(sVar2, t.ERROR, null, TextUtils.join(": ", arrayList2), null);
                c(uVar2);
                return;
            }
        }
        c(uVar);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final B0.H e() {
        x xVar = this.f4400M;
        if (xVar != null) {
            return xVar.l();
        }
        return null;
    }

    public final F f() {
        F[] fArr;
        int i6 = this.f4399L;
        if (i6 < 0 || (fArr = this.f4398H) == null) {
            return null;
        }
        return fArr[i6];
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        if (G5.i.a(r1, r2) != false) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final z g() {
        String b6;
        String str;
        s sVar;
        z zVar = this.f4407c0;
        if (zVar != null) {
            String str2 = null;
            if (!R1.a.b(zVar)) {
                try {
                    str = zVar.f4422a;
                } catch (Throwable th) {
                    R1.a.a(th, zVar);
                }
                sVar = this.f4404Z;
                if (sVar != null) {
                    str2 = sVar.f4376Q;
                }
            }
            str = null;
            sVar = this.f4404Z;
            if (sVar != null) {
            }
        }
        Context e5 = e();
        if (e5 == null) {
            e5 = t1.s.a();
        }
        s sVar2 = this.f4404Z;
        if (sVar2 == null || (b6 = sVar2.f4376Q) == null) {
            b6 = t1.s.b();
        }
        zVar = new z(e5, b6);
        this.f4407c0 = zVar;
        return zVar;
    }

    public final void h(String str, String str2, String str3, String str4, Map map) {
        s sVar = this.f4404Z;
        String str5 = "fb_mobile_login_method_complete";
        if (sVar == null) {
            g().b("fb_mobile_login_method_complete", str);
            return;
        }
        z g6 = g();
        String str6 = sVar.f4377X;
        if (sVar.f4385f0) {
            str5 = "foa_mobile_login_method_complete";
        }
        if (R1.a.b(g6)) {
            return;
        }
        try {
            ScheduledExecutorService scheduledExecutorService = z.f4421d;
            Bundle b6 = D.b(str6);
            if (str2 != null) {
                b6.putString("2_result", str2);
            }
            if (str3 != null) {
                b6.putString("5_error_message", str3);
            }
            if (str4 != null) {
                b6.putString("4_error_code", str4);
            }
            if (map != null && !map.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (((String) entry.getKey()) != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                b6.putString("6_extras", new JSONObject(linkedHashMap).toString());
            }
            b6.putString("3_method", str);
            g6.f4423b.J(str5, b6);
        } catch (Throwable th) {
            R1.a.a(th, g6);
        }
    }

    public final void i(int i6, int i7, Intent intent) {
        this.f4408d0++;
        if (this.f4404Z != null) {
            if (intent != null) {
                int i8 = CustomTabMainActivity.f6472M;
                if (intent.getBooleanExtra("CustomTabMainActivity.no_activity_exception", false)) {
                    j();
                    return;
                }
            }
            F f2 = f();
            if (f2 != null) {
                if (!(f2 instanceof q) || intent != null || this.f4408d0 >= this.f4409e0) {
                    f2.h(i6, i7, intent);
                }
            }
        }
    }

    public final void j() {
        v vVar;
        String str;
        String str2;
        F f2 = f();
        if (f2 != null) {
            vVar = this;
            vVar.h(f2.e(), "skipped", null, null, f2.f4312H);
        } else {
            vVar = this;
        }
        F[] fArr = vVar.f4398H;
        while (fArr != null) {
            int i6 = vVar.f4399L;
            if (i6 >= fArr.length - 1) {
                break;
            }
            vVar.f4399L = i6 + 1;
            F f6 = f();
            if (f6 != null) {
                if ((f6 instanceof L) && !b()) {
                    a("no_internet_permission", "1", false);
                } else {
                    s sVar = vVar.f4404Z;
                    if (sVar == null) {
                        continue;
                    } else {
                        String str3 = sVar.f4377X;
                        int k6 = f6.k(sVar);
                        vVar.f4408d0 = 0;
                        if (k6 > 0) {
                            z g6 = g();
                            String e5 = f6.e();
                            if (sVar.f4385f0) {
                                str2 = "foa_mobile_login_method_start";
                            } else {
                                str2 = "fb_mobile_login_method_start";
                            }
                            if (!R1.a.b(g6)) {
                                try {
                                    ScheduledExecutorService scheduledExecutorService = z.f4421d;
                                    Bundle b6 = D.b(str3);
                                    b6.putString("3_method", e5);
                                    g6.f4423b.J(str2, b6);
                                } catch (Throwable th) {
                                    R1.a.a(th, g6);
                                }
                            }
                            vVar.f4409e0 = k6;
                        } else {
                            z g7 = g();
                            String e6 = f6.e();
                            if (sVar.f4385f0) {
                                str = "foa_mobile_login_method_not_tried";
                            } else {
                                str = "fb_mobile_login_method_not_tried";
                            }
                            if (!R1.a.b(g7)) {
                                try {
                                    ScheduledExecutorService scheduledExecutorService2 = z.f4421d;
                                    Bundle b7 = D.b(str3);
                                    b7.putString("3_method", e6);
                                    g7.f4423b.J(str, b7);
                                } catch (Throwable th2) {
                                    R1.a.a(th2, g7);
                                }
                            }
                            a("not_tried", f6.e(), true);
                        }
                        if (k6 > 0) {
                            return;
                        }
                    }
                }
            }
        }
        s sVar2 = vVar.f4404Z;
        if (sVar2 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("Login attempt failed.");
            c(new u(sVar2, t.ERROR, null, TextUtils.join(": ", arrayList), null));
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        G5.i.f("dest", parcel);
        parcel.writeParcelableArray(this.f4398H, i6);
        parcel.writeInt(this.f4399L);
        parcel.writeParcelable(this.f4404Z, i6);
        T.K(parcel, this.f4405a0);
        T.K(parcel, this.f4406b0);
    }
}
