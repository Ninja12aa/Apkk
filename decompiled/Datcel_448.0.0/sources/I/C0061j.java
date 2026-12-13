package I;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: I.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0061j {

    /* renamed from: a, reason: collision with root package name */
    public final IconCompat f2948a;

    /* renamed from: b, reason: collision with root package name */
    public final CharSequence f2949b;

    /* renamed from: c, reason: collision with root package name */
    public final PendingIntent f2950c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2951d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f2952e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f2953f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f2954g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f2955h;

    public C0061j(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
        Bundle bundle = new Bundle();
        this.f2951d = true;
        this.f2954g = true;
        this.f2948a = iconCompat;
        this.f2949b = C0068q.b(charSequence);
        this.f2950c = pendingIntent;
        this.f2952e = bundle;
        this.f2953f = null;
        this.f2951d = true;
        this.f2954g = true;
        this.f2955h = false;
    }

    public final C0062k a() {
        CharSequence[] charSequenceArr;
        if (this.f2955h && this.f2950c == null) {
            throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f2953f;
        if (arrayList3 != null) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                W w9 = (W) it.next();
                if (w9.f2926c || (!((charSequenceArr = w9.f2925b) == null || charSequenceArr.length == 0) || w9.f2928e.isEmpty())) {
                    arrayList2.add(w9);
                } else {
                    arrayList.add(w9);
                }
            }
        }
        return new C0062k(this.f2948a, this.f2949b, this.f2950c, this.f2952e, arrayList2.isEmpty() ? null : (W[]) arrayList2.toArray(new W[arrayList2.size()]), arrayList.isEmpty() ? null : (W[]) arrayList.toArray(new W[arrayList.size()]), this.f2951d, this.f2954g, this.f2955h);
    }
}
