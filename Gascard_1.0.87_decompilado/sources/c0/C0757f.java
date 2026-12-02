package c0;

import M1.C0153z;
import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: c0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0757f {

    /* renamed from: a, reason: collision with root package name */
    public boolean f6334a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6335b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f6336c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f6337d;

    /* renamed from: e, reason: collision with root package name */
    public final CharSequence f6338e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f6339f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f6340g;

    /* renamed from: h, reason: collision with root package name */
    public Serializable f6341h;

    public C0757f(String str, String str2, String str3, C0153z c0153z, boolean z3, boolean z4, boolean z6, Integer num) {
        this.f6337d = str;
        this.f6338e = str2;
        this.f6339f = str3;
        this.f6340g = c0153z;
        this.f6334a = z3;
        this.f6335b = z4;
        this.f6336c = z6;
        this.f6341h = num;
    }

    public C0758g a() {
        Q[] qArr;
        CharSequence[] charSequenceArr;
        if (!this.f6336c || ((PendingIntent) this.f6339f) != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = (ArrayList) this.f6341h;
            if (arrayList3 != null) {
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    Q q6 = (Q) it.next();
                    if (!q6.f6328c && (((charSequenceArr = q6.f6327b) == null || charSequenceArr.length == 0) && !q6.f6330e.isEmpty())) {
                        arrayList.add(q6);
                    } else {
                        arrayList2.add(q6);
                    }
                }
            }
            Q[] qArr2 = null;
            if (arrayList.isEmpty()) {
                qArr = null;
            } else {
                qArr = (Q[]) arrayList.toArray(new Q[arrayList.size()]);
            }
            if (!arrayList2.isEmpty()) {
                qArr2 = (Q[]) arrayList2.toArray(new Q[arrayList2.size()]);
            }
            return new C0758g((IconCompat) this.f6337d, this.f6338e, (PendingIntent) this.f6339f, (Bundle) this.f6340g, qArr2, qArr, this.f6334a, this.f6335b, this.f6336c);
        }
        throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
    }

    public C0757f(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
        Bundle bundle = new Bundle();
        this.f6334a = true;
        this.f6335b = true;
        this.f6337d = iconCompat;
        this.f6338e = C0764m.b(charSequence);
        this.f6339f = pendingIntent;
        this.f6340g = bundle;
        this.f6341h = null;
        this.f6334a = true;
        this.f6335b = true;
        this.f6336c = false;
    }
}
