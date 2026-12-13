package s2;

import P7.h;
import P7.p;
import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.k;
import r2.AbstractC1198l;

/* renamed from: s2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1233a {

    /* renamed from: a, reason: collision with root package name */
    public static final C1233a f15976a = new C1233a();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f15977b;

    /* JADX WARN: Code restructure failed: missing block: B:18:0x007f, code lost:
    
        if (r5.equals("r5") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x008b, code lost:
    
        r0 = java.util.regex.Pattern.compile("[^a-z]+");
        kotlin.jvm.internal.k.e(r0, "compile(...)");
        r6 = r0.matcher(r6).replaceAll(org.apache.tika.utils.StringUtils.EMPTY);
        kotlin.jvm.internal.k.e(r6, "replaceAll(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        if (r5.equals("r4") == false) goto L37;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(String str, String str2, HashMap hashMap) {
        List list;
        HashMap hashMap2 = e.f15986e;
        switch (str.hashCode()) {
            case 3585:
                if (str.equals("r3")) {
                    if (!p.D(str2, "m") && !p.D(str2, "b") && !p.D(str2, "ge")) {
                        str2 = "f";
                        break;
                    } else {
                        str2 = "m";
                        break;
                    }
                }
                break;
            case 3588:
                if (str.equals("r6") && h.E(str2, "-")) {
                    Pattern compile = Pattern.compile("-");
                    k.e(compile, "compile(...)");
                    h.M(0);
                    Matcher matcher = compile.matcher(str2);
                    if (matcher.find()) {
                        ArrayList arrayList = new ArrayList(10);
                        int i9 = 0;
                        do {
                            arrayList.add(str2.subSequence(i9, matcher.start()).toString());
                            i9 = matcher.end();
                        } while (matcher.find());
                        arrayList.add(str2.subSequence(i9, str2.length()).toString());
                        list = arrayList;
                    } else {
                        list = AbstractC1198l.m(str2.toString());
                    }
                    str2 = ((String[]) list.toArray(new String[0]))[0];
                    break;
                }
                break;
        }
        hashMap.put(str, str2);
    }

    public static void b(Activity activity) {
        View n2;
        int hashCode = activity.hashCode();
        HashMap hashMap = null;
        if (!O2.a.b(e.class)) {
            try {
                hashMap = e.f15986e;
            } catch (Throwable th) {
                O2.a.a(th, e.class);
            }
        }
        Integer valueOf = Integer.valueOf(hashCode);
        Object obj = hashMap.get(valueOf);
        if (obj == null) {
            obj = new e(activity);
            hashMap.put(valueOf, obj);
        }
        e eVar = (e) obj;
        if (O2.a.b(e.class)) {
            return;
        }
        try {
            if (!O2.a.b(eVar)) {
                try {
                    if (!eVar.f15990d.getAndSet(true) && (n2 = D2.e.n((Activity) eVar.f15989c.get())) != null) {
                        ViewTreeObserver viewTreeObserver = n2.getViewTreeObserver();
                        if (viewTreeObserver.isAlive()) {
                            viewTreeObserver.addOnGlobalFocusChangeListener(eVar);
                        }
                    }
                } catch (Throwable th2) {
                    O2.a.a(th2, eVar);
                }
            }
        } catch (Throwable th3) {
            O2.a.a(th3, e.class);
        }
    }
}
