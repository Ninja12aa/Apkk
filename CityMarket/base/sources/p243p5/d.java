package p243p5;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import p080f0.a;
import p183l7.i;
import p227o5.C3125b;
import p259q5.C3183b;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class d extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f34416a;

    public d(@NonNull a aVar) {
        this.f34416a = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Throwable
    @NonNull
    public final String getMessage() {
        ArrayList arrayList = new ArrayList();
        a aVar = this.f34416a;
        Iterator it = ((a.c) aVar.keySet()).iterator();
        boolean z10 = true;
        while (true) {
            p080f0.d dVar = (p080f0.d) it;
            if (!dVar.hasNext()) {
                break;
            }
            C3183b c3183b = (C3183b) dVar.next();
            C3125b c3125b = (C3125b) aVar.get(c3183b);
            C3247p.h(c3125b);
            z10 &= !c3125b.v();
            String str = c3183b.f35063b.f34406c;
            String strValueOf = String.valueOf(c3125b);
            StringBuilder sb2 = new StringBuilder(i.e(2, str) + strValueOf.length());
            sb2.append(str);
            sb2.append(": ");
            sb2.append(strValueOf);
            arrayList.add(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder();
        if (z10) {
            sb3.append("None of the queried APIs are available. ");
        } else {
            sb3.append("Some of the queried APIs are unavailable. ");
        }
        sb3.append(TextUtils.join("; ", arrayList));
        return sb3.toString();
    }
}
