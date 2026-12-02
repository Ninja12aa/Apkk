package v1;

import G1.e;
import G5.i;
import O2.U7;
import O5.h;
import O5.p;
import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: v1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1828a {

    /* renamed from: a, reason: collision with root package name */
    public static final C1828a f13692a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f13693b;

    /* JADX WARN: Code restructure failed: missing block: B:18:0x007f, code lost:
    
        if (r6.equals("r5") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x008b, code lost:
    
        r0 = java.util.regex.Pattern.compile("[^a-z]+");
        G5.i.e("compile(...)", r0);
        r7 = r0.matcher(r7).replaceAll("");
        G5.i.e("replaceAll(...)", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        if (r6.equals("r4") == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(HashMap hashMap, String str, String str2) {
        List list;
        HashMap hashMap2 = d.f13699X;
        switch (str.hashCode()) {
            case 3585:
                if (str.equals("r3")) {
                    if (p.g(str2, "m") || p.g(str2, "b") || p.g(str2, "ge")) {
                        str2 = "m";
                        break;
                    } else {
                        str2 = "f";
                        break;
                    }
                }
                break;
            case 3588:
                if (str.equals("r6") && h.h(str2, "-", false)) {
                    Pattern compile = Pattern.compile("-");
                    i.e("compile(...)", compile);
                    h.p(0);
                    Matcher matcher = compile.matcher(str2);
                    if (!matcher.find()) {
                        list = U7.a(str2.toString());
                    } else {
                        ArrayList arrayList = new ArrayList(10);
                        int i6 = 0;
                        do {
                            arrayList.add(str2.subSequence(i6, matcher.start()).toString());
                            i6 = matcher.end();
                        } while (matcher.find());
                        arrayList.add(str2.subSequence(i6, str2.length()).toString());
                        list = arrayList;
                    }
                    str2 = ((String[]) list.toArray(new String[0]))[0];
                    break;
                }
                break;
        }
        hashMap.put(str, str2);
    }

    public static void b(Activity activity) {
        View a6;
        int hashCode = activity.hashCode();
        HashMap hashMap = null;
        if (!R1.a.b(d.class)) {
            try {
                hashMap = d.f13699X;
            } catch (Throwable th) {
                R1.a.a(th, d.class);
            }
        }
        Integer valueOf = Integer.valueOf(hashCode);
        Object obj = hashMap.get(valueOf);
        if (obj == null) {
            obj = new d(activity);
            hashMap.put(valueOf, obj);
        }
        d dVar = (d) obj;
        if (!R1.a.b(d.class)) {
            try {
                if (!R1.a.b(dVar)) {
                    try {
                        if (!dVar.f13703Q.getAndSet(true) && (a6 = e.a((Activity) dVar.f13702M.get())) != null) {
                            ViewTreeObserver viewTreeObserver = a6.getViewTreeObserver();
                            if (viewTreeObserver.isAlive()) {
                                viewTreeObserver.addOnGlobalFocusChangeListener(dVar);
                            }
                        }
                    } catch (Throwable th2) {
                        R1.a.a(th2, dVar);
                    }
                }
            } catch (Throwable th3) {
                R1.a.a(th3, d.class);
            }
        }
    }
}
