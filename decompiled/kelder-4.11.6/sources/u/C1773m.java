package u;

import B.C0033v;
import B.C0034w;
import D.C0071b;
import Y2.AbstractC0572x0;
import Y2.AbstractC0581y0;
import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import com.facebook.appevents.AppEventsConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import n.C1610n;
import v.C1792a;
import v.C1806o;

/* renamed from: u.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1773m {

    /* renamed from: a, reason: collision with root package name */
    public final Context f12045a;

    /* renamed from: b, reason: collision with root package name */
    public final C1610n f12046b;

    /* renamed from: c, reason: collision with root package name */
    public final C0071b f12047c;

    /* renamed from: d, reason: collision with root package name */
    public final D.K f12048d;

    /* renamed from: e, reason: collision with root package name */
    public final C1806o f12049e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f12050f;

    /* renamed from: g, reason: collision with root package name */
    public final f0 f12051g;

    /* renamed from: h, reason: collision with root package name */
    public final long f12052h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f12053i = new HashMap();

    public C1773m(Context context, C0071b c0071b, C0033v c0033v, long j) {
        String str;
        this.f12045a = context;
        this.f12047c = c0071b;
        C1806o a3 = C1806o.a(context, c0071b.f1058b);
        this.f12049e = a3;
        this.f12051g = f0.b(context);
        try {
            ArrayList arrayList = new ArrayList();
            n2.g gVar = a3.f12234a;
            gVar.getClass();
            try {
                List<String> asList = Arrays.asList(((CameraManager) gVar.f11324T).getCameraIdList());
                if (c0033v == null) {
                    Iterator it = asList.iterator();
                    while (it.hasNext()) {
                        arrayList.add((String) it.next());
                    }
                } else {
                    try {
                        str = AbstractC0581y0.a(a3, c0033v.b(), asList);
                    } catch (IllegalStateException unused) {
                        str = null;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (String str2 : asList) {
                        if (!str2.equals(str)) {
                            arrayList2.add(b(str2));
                        }
                    }
                    Iterator it2 = c0033v.a(arrayList2).iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((D.D) it2.next()).f());
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    String str3 = (String) it3.next();
                    if (str3.equals(AppEventsConstants.EVENT_PARAM_VALUE_NO) || str3.equals(AppEventsConstants.EVENT_PARAM_VALUE_YES)) {
                        arrayList3.add(str3);
                    } else if (AbstractC0572x0.a(str3, this.f12049e)) {
                        arrayList3.add(str3);
                    } else {
                        B5.a.b("Camera2CameraFactory", "Camera " + str3 + " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.");
                    }
                }
                this.f12050f = arrayList3;
                C1610n c1610n = new C1610n(this.f12049e);
                this.f12046b = c1610n;
                D.K k6 = new D.K(c1610n);
                this.f12048d = k6;
                ((ArrayList) c1610n.f11191c).add(k6);
                this.f12052h = j;
            } catch (CameraAccessException e6) {
                throw new C1792a(e6);
            }
        } catch (C0034w e7) {
            throw new B.k0(e7);
        } catch (C1792a e8) {
            throw new B.k0(new C0034w(e8));
        }
    }

    public final C1785z a(String str) {
        if (!this.f12050f.contains(str)) {
            throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
        }
        C1751C b2 = b(str);
        C0071b c0071b = this.f12047c;
        Executor executor = c0071b.f1057a;
        return new C1785z(this.f12045a, this.f12049e, str, b2, this.f12046b, this.f12048d, executor, c0071b.f1058b, this.f12051g, this.f12052h);
    }

    public final C1751C b(String str) {
        HashMap hashMap = this.f12053i;
        try {
            C1751C c1751c = (C1751C) hashMap.get(str);
            if (c1751c != null) {
                return c1751c;
            }
            C1751C c1751c2 = new C1751C(str, this.f12049e);
            hashMap.put(str, c1751c2);
            return c1751c2;
        } catch (C1792a e6) {
            throw new C0034w(e6);
        }
    }
}
