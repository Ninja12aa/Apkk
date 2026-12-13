package I;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f2867a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2868b;

    /* renamed from: c, reason: collision with root package name */
    public final U f2869c;

    /* renamed from: d, reason: collision with root package name */
    public final Bundle f2870d = new Bundle();

    /* renamed from: e, reason: collision with root package name */
    public String f2871e;

    /* renamed from: f, reason: collision with root package name */
    public Uri f2872f;

    public D(CharSequence charSequence, long j9, U u6) {
        this.f2867a = charSequence;
        this.f2868b = j9;
        this.f2869c = u6;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            D d4 = (D) arrayList.get(i9);
            d4.getClass();
            Bundle bundle = new Bundle();
            CharSequence charSequence = d4.f2867a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", d4.f2868b);
            U u6 = d4.f2869c;
            if (u6 != null) {
                bundle.putCharSequence("sender", u6.f2917a);
                if (Build.VERSION.SDK_INT >= 28) {
                    bundle.putParcelable("sender_person", C.a(L.d(u6)));
                } else {
                    bundle.putBundle("person", u6.b());
                }
            }
            String str = d4.f2871e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = d4.f2872f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            Bundle bundle2 = d4.f2870d;
            if (bundle2 != null) {
                bundle.putBundle("extras", bundle2);
            }
            bundleArr[i9] = bundle;
        }
        return bundleArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b1, code lost:
    
        r0.add(r12);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList b(Parcelable[] parcelableArr) {
        U u6;
        ArrayList arrayList = new ArrayList(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable instanceof Bundle) {
                Bundle bundle = (Bundle) parcelable;
                D d4 = null;
                try {
                    if (bundle.containsKey("text") && bundle.containsKey("time")) {
                        if (bundle.containsKey("person")) {
                            u6 = U.a(bundle.getBundle("person"));
                        } else if (bundle.containsKey("sender_person") && Build.VERSION.SDK_INT >= 28) {
                            u6 = L.b(B3.d.f(bundle.getParcelable("sender_person")));
                        } else if (bundle.containsKey("sender")) {
                            CharSequence charSequence = bundle.getCharSequence("sender");
                            U u9 = new U();
                            u9.f2917a = charSequence;
                            u9.f2918b = null;
                            u9.f2919c = null;
                            u9.f2920d = null;
                            u9.f2921e = false;
                            u9.f2922f = false;
                            u6 = u9;
                        } else {
                            u6 = null;
                        }
                        D d7 = new D(bundle.getCharSequence("text"), bundle.getLong("time"), u6);
                        if (bundle.containsKey("type") && bundle.containsKey("uri")) {
                            String string = bundle.getString("type");
                            Uri uri = (Uri) bundle.getParcelable("uri");
                            d7.f2871e = string;
                            d7.f2872f = uri;
                        }
                        if (bundle.containsKey("extras")) {
                            d7.f2870d.putAll(bundle.getBundle("extras"));
                        }
                        d4 = d7;
                    }
                } catch (ClassCastException unused) {
                }
            }
        }
        return arrayList;
    }

    public final Notification.MessagingStyle.Message c() {
        Notification.MessagingStyle.Message a2;
        int i9 = Build.VERSION.SDK_INT;
        long j9 = this.f2868b;
        CharSequence charSequence = this.f2867a;
        U u6 = this.f2869c;
        if (i9 >= 28) {
            a2 = C.b(charSequence, j9, u6 != null ? L.d(u6) : null);
        } else {
            a2 = B.a(charSequence, j9, u6 != null ? u6.f2917a : null);
        }
        String str = this.f2871e;
        if (str != null) {
            B.b(a2, str, this.f2872f);
        }
        return a2;
    }
}
