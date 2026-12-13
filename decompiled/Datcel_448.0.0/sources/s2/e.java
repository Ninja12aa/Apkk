package s2;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import kotlin.jvm.internal.k;
import org.apache.tika.utils.StringUtils;
import v2.C1389e;

/* loaded from: classes.dex */
public final class e implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f15986e = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f15989c;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f15987a = new LinkedHashSet();

    /* renamed from: b, reason: collision with root package name */
    public final Handler f15988b = new Handler(Looper.getMainLooper());

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f15990d = new AtomicBoolean(false);

    public e(Activity activity) {
        this.f15989c = new WeakReference(activity);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x002e -> B:6:0x0031). Please report as a decompilation issue!!! */
    public final void a(View view) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            d dVar = new d(0, view, this);
            if (!O2.a.b(this)) {
                try {
                    if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                        dVar.run();
                    } else {
                        this.f15988b.post(dVar);
                    }
                } catch (Throwable th) {
                    O2.a.a(th, this);
                }
            }
        } catch (Throwable th2) {
            O2.a.a(th2, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x003e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0121 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view) {
        String str;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean matches;
        boolean z8;
        if (O2.a.b(this)) {
            return;
        }
        try {
            String obj = ((EditText) view).getText().toString();
            k.f(obj, "<this>");
            int length = obj.length() - 1;
            int i9 = 0;
            boolean z9 = false;
            while (i9 <= length) {
                char charAt = obj.charAt(!z9 ? i9 : length);
                if (!Character.isWhitespace(charAt) && !Character.isSpaceChar(charAt)) {
                    z8 = false;
                    if (z9) {
                        if (z8) {
                            i9++;
                        } else {
                            z9 = true;
                        }
                    } else if (!z8) {
                        break;
                    } else {
                        length--;
                    }
                }
                z8 = true;
                if (z9) {
                }
            }
            String lowerCase = obj.subSequence(i9, length + 1).toString().toLowerCase();
            k.e(lowerCase, "this as java.lang.String).toLowerCase()");
            if (lowerCase.length() == 0) {
                return;
            }
            LinkedHashSet linkedHashSet = this.f15987a;
            if (!linkedHashSet.contains(lowerCase) && lowerCase.length() <= 100) {
                linkedHashSet.add(lowerCase);
                HashMap hashMap = new HashMap();
                ArrayList a2 = C1234b.a(view);
                CopyOnWriteArraySet copyOnWriteArraySet = C1235c.f15979d;
                Iterator it = new HashSet(C1235c.a()).iterator();
                ArrayList arrayList3 = null;
                while (it.hasNext()) {
                    C1235c c1235c = (C1235c) it.next();
                    if ("r2".equals(c1235c.b())) {
                        Pattern compile = Pattern.compile("[^\\d.]");
                        k.e(compile, "compile(...)");
                        str = compile.matcher(lowerCase).replaceAll(StringUtils.EMPTY);
                        k.e(str, "replaceAll(...)");
                    } else {
                        str = lowerCase;
                    }
                    boolean b9 = O2.a.b(c1235c);
                    String rule = c1235c.f15981b;
                    if ((b9 ? null : rule).length() > 0) {
                        if (O2.a.b(c1235c)) {
                            rule = null;
                        }
                        if (!O2.a.b(C1234b.class)) {
                            try {
                                k.f(rule, "rule");
                                Pattern compile2 = Pattern.compile(rule);
                                k.e(compile2, "compile(...)");
                                matches = compile2.matcher(str).matches();
                            } catch (Throwable th) {
                                O2.a.a(th, C1234b.class);
                            }
                            if (matches) {
                            }
                        }
                        matches = false;
                        if (matches) {
                        }
                    }
                    boolean b10 = O2.a.b(c1235c);
                    List list = c1235c.f15982c;
                    if (!b10) {
                        try {
                            arrayList = new ArrayList(list);
                        } catch (Throwable th2) {
                            O2.a.a(th2, c1235c);
                        }
                        if (C1234b.c(a2, arrayList)) {
                            if (arrayList3 == null) {
                                if (!O2.a.b(C1234b.class)) {
                                    try {
                                        arrayList3 = new ArrayList();
                                        ViewGroup h9 = C1389e.h(view);
                                        if (h9 != null) {
                                            Iterator it2 = C1389e.a(h9).iterator();
                                            while (it2.hasNext()) {
                                                View view2 = (View) it2.next();
                                                if (view != view2) {
                                                    arrayList3.addAll(C1234b.f15978a.b(view2));
                                                }
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        O2.a.a(th3, C1234b.class);
                                    }
                                }
                                arrayList3 = null;
                            }
                            if (!O2.a.b(c1235c)) {
                                try {
                                    arrayList2 = new ArrayList(list);
                                } catch (Throwable th4) {
                                    O2.a.a(th4, c1235c);
                                }
                                if (!C1234b.c(arrayList3, arrayList2)) {
                                    C1233a.a(c1235c.b(), str, hashMap);
                                }
                            }
                            arrayList2 = null;
                            if (!C1234b.c(arrayList3, arrayList2)) {
                            }
                        } else {
                            C1233a.a(c1235c.b(), str, hashMap);
                        }
                    }
                    arrayList = null;
                    if (C1234b.c(a2, arrayList)) {
                    }
                }
                t2.c.z(hashMap);
            }
        } catch (Throwable th5) {
            O2.a.a(th5, this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        if (O2.a.b(this)) {
            return;
        }
        if (view != null) {
            try {
                a(view);
            } catch (Throwable th) {
                O2.a.a(th, this);
                return;
            }
        }
        if (view2 != null) {
            a(view2);
        }
    }
}
