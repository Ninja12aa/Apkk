package v1;

import G5.i;
import O2.AbstractC0223g8;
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
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import u.RunnableC1758s;
import y1.h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* renamed from: X, reason: collision with root package name */
    public static final HashMap f13699X = new HashMap();

    /* renamed from: M, reason: collision with root package name */
    public final WeakReference f13702M;

    /* renamed from: H, reason: collision with root package name */
    public final LinkedHashSet f13700H = new LinkedHashSet();

    /* renamed from: L, reason: collision with root package name */
    public final Handler f13701L = new Handler(Looper.getMainLooper());

    /* renamed from: Q, reason: collision with root package name */
    public final AtomicBoolean f13703Q = new AtomicBoolean(false);

    public d(Activity activity) {
        this.f13702M = new WeakReference(activity);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x002e -> B:6:0x0031). Please report as a decompilation issue!!! */
    public final void a(View view) {
        if (!R1.a.b(this)) {
            try {
                RunnableC1758s runnableC1758s = new RunnableC1758s(view, 6, this);
                if (!R1.a.b(this)) {
                    try {
                        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                            runnableC1758s.run();
                        } else {
                            this.f13701L.post(runnableC1758s);
                        }
                    } catch (Throwable th) {
                        R1.a.a(th, this);
                    }
                }
            } catch (Throwable th2) {
                R1.a.a(th2, this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e0 A[Catch: all -> 0x013a, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x013a, blocks: (B:4:0x000a, B:8:0x002a, B:10:0x0034, B:132:0x0044, B:17:0x004a, B:22:0x004d, B:27:0x0067, B:29:0x006d, B:33:0x0077, B:34:0x0094, B:36:0x009a, B:39:0x00ae, B:40:0x00c8, B:43:0x00d8, B:46:0x00e0, B:49:0x00f0, B:111:0x010e, B:116:0x00ec, B:54:0x0116, B:57:0x012b, B:97:0x0131, B:61:0x013e, B:80:0x0172, B:81:0x0176, B:84:0x018b, B:87:0x0191, B:95:0x0187, B:103:0x0127, B:122:0x00d4, B:125:0x019a, B:65:0x0146, B:67:0x0151, B:68:0x0159, B:70:0x015f, B:73:0x0167, B:119:0x00d0, B:100:0x011e, B:92:0x017e, B:113:0x00e8, B:108:0x00f8), top: B:3:0x000a, inners: #0, #1, #2, #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0191 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view) {
        String str;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str3;
        boolean matches;
        int i6;
        boolean z3;
        LinkedHashSet linkedHashSet = this.f13700H;
        if (!R1.a.b(this)) {
            try {
                String obj = ((EditText) view).getText().toString();
                i.f("<this>", obj);
                int length = obj.length() - 1;
                int i7 = 0;
                boolean z4 = false;
                while (i7 <= length) {
                    if (!z4) {
                        i6 = i7;
                    } else {
                        i6 = length;
                    }
                    char charAt = obj.charAt(i6);
                    if (!Character.isWhitespace(charAt) && !Character.isSpaceChar(charAt)) {
                        z3 = false;
                        if (z4) {
                            if (!z3) {
                                z4 = true;
                            } else {
                                i7++;
                            }
                        } else if (!z3) {
                            break;
                        } else {
                            length--;
                        }
                    }
                    z3 = true;
                    if (z4) {
                    }
                }
                String lowerCase = obj.subSequence(i7, length + 1).toString().toLowerCase();
                i.e("this as java.lang.String).toLowerCase()", lowerCase);
                if (lowerCase.length() != 0 && !linkedHashSet.contains(lowerCase) && lowerCase.length() <= 100) {
                    linkedHashSet.add(lowerCase);
                    HashMap hashMap = new HashMap();
                    ArrayList a6 = C1829b.a(view);
                    CopyOnWriteArraySet copyOnWriteArraySet = C1830c.f13695d;
                    Iterator it = new HashSet(C1830c.a()).iterator();
                    ArrayList arrayList3 = null;
                    while (it.hasNext()) {
                        C1830c c1830c = (C1830c) it.next();
                        if ("r2".equals(c1830c.b())) {
                            Pattern compile = Pattern.compile("[^\\d.]");
                            i.e("compile(...)", compile);
                            str = compile.matcher(lowerCase).replaceAll("");
                            i.e("replaceAll(...)", str);
                        } else {
                            str = lowerCase;
                        }
                        if (!R1.a.b(c1830c)) {
                            try {
                                str2 = c1830c.f13697b;
                            } catch (Throwable th) {
                                R1.a.a(th, c1830c);
                            }
                            if (str2.length() > 0) {
                                if (!R1.a.b(c1830c)) {
                                    try {
                                        str3 = c1830c.f13697b;
                                    } catch (Throwable th2) {
                                        R1.a.a(th2, c1830c);
                                    }
                                    if (!R1.a.b(C1829b.class)) {
                                        try {
                                            i.f("rule", str3);
                                            Pattern compile2 = Pattern.compile(str3);
                                            i.e("compile(...)", compile2);
                                            matches = compile2.matcher(str).matches();
                                        } catch (Throwable th3) {
                                            R1.a.a(th3, C1829b.class);
                                        }
                                        if (!matches) {
                                        }
                                    }
                                    matches = false;
                                    if (!matches) {
                                    }
                                }
                                str3 = null;
                                if (!R1.a.b(C1829b.class)) {
                                }
                                matches = false;
                                if (!matches) {
                                }
                            }
                            if (!R1.a.b(c1830c)) {
                                try {
                                    arrayList = new ArrayList(c1830c.f13698c);
                                } catch (Throwable th4) {
                                    R1.a.a(th4, c1830c);
                                }
                                if (C1829b.c(a6, arrayList)) {
                                    C1828a.a(hashMap, c1830c.b(), str);
                                } else {
                                    if (arrayList3 == null) {
                                        if (!R1.a.b(C1829b.class)) {
                                            try {
                                                arrayList3 = new ArrayList();
                                                ViewGroup h6 = h.h(view);
                                                if (h6 != null) {
                                                    Iterator it2 = h.a(h6).iterator();
                                                    while (it2.hasNext()) {
                                                        View view2 = (View) it2.next();
                                                        if (view != view2) {
                                                            arrayList3.addAll(C1829b.f13694a.b(view2));
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th5) {
                                                R1.a.a(th5, C1829b.class);
                                            }
                                        }
                                        arrayList3 = null;
                                    }
                                    if (!R1.a.b(c1830c)) {
                                        try {
                                            arrayList2 = new ArrayList(c1830c.f13698c);
                                        } catch (Throwable th6) {
                                            R1.a.a(th6, c1830c);
                                        }
                                        if (!C1829b.c(arrayList3, arrayList2)) {
                                            C1828a.a(hashMap, c1830c.b(), str);
                                        }
                                    }
                                    arrayList2 = null;
                                    if (!C1829b.c(arrayList3, arrayList2)) {
                                    }
                                }
                            }
                            arrayList = null;
                            if (C1829b.c(a6, arrayList)) {
                            }
                        }
                        str2 = null;
                        if (str2.length() > 0) {
                        }
                        if (!R1.a.b(c1830c)) {
                        }
                        arrayList = null;
                        if (C1829b.c(a6, arrayList)) {
                        }
                    }
                    AbstractC0223g8.a(hashMap);
                }
            } catch (Throwable th7) {
                R1.a.a(th7, this);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        if (!R1.a.b(this)) {
            if (view != null) {
                try {
                    a(view);
                } catch (Throwable th) {
                    R1.a.a(th, this);
                    return;
                }
            }
            if (view2 != null) {
                a(view2);
            }
        }
    }
}
