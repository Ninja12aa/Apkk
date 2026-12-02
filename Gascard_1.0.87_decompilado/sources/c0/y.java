package c0;

import android.app.Notification;
import android.app.Person;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f6400a;

    /* renamed from: b, reason: collision with root package name */
    public final long f6401b;

    /* renamed from: c, reason: collision with root package name */
    public final O f6402c;

    /* renamed from: d, reason: collision with root package name */
    public final Bundle f6403d = new Bundle();

    /* renamed from: e, reason: collision with root package name */
    public String f6404e;

    /* renamed from: f, reason: collision with root package name */
    public Uri f6405f;

    public y(CharSequence charSequence, long j, O o6) {
        this.f6400a = charSequence;
        this.f6401b = j;
        this.f6402c = o6;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            y yVar = (y) arrayList.get(i6);
            O o6 = yVar.f6402c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = yVar.f6400a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", yVar.f6401b);
            if (o6 != null) {
                bundle.putCharSequence("sender", o6.f6319a);
                if (Build.VERSION.SDK_INT >= 28) {
                    bundle.putParcelable("sender_person", x.a(AbstractC0747F.u(o6)));
                } else {
                    bundle.putBundle("person", o6.b());
                }
            }
            String str = yVar.f6404e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = yVar.f6405f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            Bundle bundle2 = yVar.f6403d;
            if (bundle2 != null) {
                bundle.putBundle("extras", bundle2);
            }
            bundleArr[i6] = bundle;
        }
        return bundleArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00af, code lost:
    
        r0.add(r12);
     */
    /* JADX WARN: Type inference failed for: r8v2, types: [c0.O, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList b(Parcelable[] parcelableArr) {
        O o6;
        ArrayList arrayList = new ArrayList(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable instanceof Bundle) {
                Bundle bundle = (Bundle) parcelable;
                y yVar = null;
                try {
                    if (bundle.containsKey("text") && bundle.containsKey("time")) {
                        if (bundle.containsKey("person")) {
                            o6 = O.a(bundle.getBundle("person"));
                        } else if (bundle.containsKey("sender_person") && Build.VERSION.SDK_INT >= 28) {
                            o6 = AbstractC0747F.e((Person) bundle.getParcelable("sender_person"));
                        } else if (bundle.containsKey("sender")) {
                            CharSequence charSequence = bundle.getCharSequence("sender");
                            ?? obj = new Object();
                            obj.f6319a = charSequence;
                            obj.f6320b = null;
                            obj.f6321c = null;
                            obj.f6322d = null;
                            obj.f6323e = false;
                            obj.f6324f = false;
                            o6 = obj;
                        } else {
                            o6 = null;
                        }
                        y yVar2 = new y(bundle.getCharSequence("text"), bundle.getLong("time"), o6);
                        if (bundle.containsKey("type") && bundle.containsKey("uri")) {
                            String string = bundle.getString("type");
                            Uri uri = (Uri) bundle.getParcelable("uri");
                            yVar2.f6404e = string;
                            yVar2.f6405f = uri;
                        }
                        if (bundle.containsKey("extras")) {
                            yVar2.f6403d.putAll(bundle.getBundle("extras"));
                        }
                        yVar = yVar2;
                    }
                } catch (ClassCastException unused) {
                }
            }
        }
        return arrayList;
    }

    public final Notification.MessagingStyle.Message c() {
        Notification.MessagingStyle.Message a6;
        int i6 = Build.VERSION.SDK_INT;
        CharSequence charSequence = null;
        Person person = null;
        long j = this.f6401b;
        CharSequence charSequence2 = this.f6400a;
        O o6 = this.f6402c;
        if (i6 >= 28) {
            if (o6 != null) {
                person = AbstractC0747F.u(o6);
            }
            a6 = x.b(charSequence2, j, person);
        } else {
            if (o6 != null) {
                charSequence = o6.f6319a;
            }
            a6 = w.a(charSequence2, j, charSequence);
        }
        String str = this.f6404e;
        if (str != null) {
            w.b(a6, str, this.f6405f);
        }
        return a6;
    }
}
