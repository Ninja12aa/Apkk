package P2;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import y1.C1924f;
import y1.EnumC1923e;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P2.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0480j {
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00db, code lost:
    
        if (r8.getClass().getSimpleName().equals((java.lang.String) r11.get(r11.size() - 1)) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0113, code lost:
    
        if (G5.i.a(r11, r4) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0146, code lost:
    
        if (G5.i.a(r11, r5) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x016b, code lost:
    
        if (G5.i.a(r11, r5) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x019a, code lost:
    
        if (G5.i.a(r11, r1) == false) goto L81;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList a(View view, List list, int i6, int i7, String str) {
        String obj;
        G5.i.f("path", list);
        G5.i.f("mapKey", str);
        String str2 = str + '.' + i7;
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            int i8 = 0;
            if (i6 >= list.size()) {
                arrayList.add(new x1.e(view, str2));
            } else {
                C1924f c1924f = (C1924f) list.get(i6);
                String str3 = c1924f.f14123a;
                if (G5.i.a(str3, "..")) {
                    ViewParent parent = view.getParent();
                    if (parent instanceof ViewGroup) {
                        ArrayList b6 = b((ViewGroup) parent);
                        int size = b6.size();
                        while (i8 < size) {
                            arrayList.addAll(a((View) b6.get(i8), list, i6 + 1, i8, str2));
                            i8++;
                        }
                    }
                } else {
                    if (G5.i.a(str3, ".")) {
                        arrayList.add(new x1.e(view, str2));
                        return arrayList;
                    }
                    int i9 = c1924f.f14124b;
                    int i10 = c1924f.f14130h;
                    if (i9 == -1 || i7 == i9) {
                        if (!G5.i.a(view.getClass().getCanonicalName(), str3)) {
                            Pattern compile = Pattern.compile(".*android\\..*");
                            G5.i.e("compile(...)", compile);
                            G5.i.f("input", str3);
                            if (compile.matcher(str3).matches()) {
                                List q6 = O5.h.q(c1924f.f14123a, new String[]{"."}, 0, 6);
                                if (!q6.isEmpty()) {
                                }
                            }
                        }
                        if ((EnumC1923e.ID.a() & i10) <= 0 || c1924f.f14125c == view.getId()) {
                            if ((EnumC1923e.TEXT.a() & i10) > 0) {
                                String str4 = c1924f.f14126d;
                                String i11 = y1.h.i(view);
                                String e5 = M1.T.e(M1.T.J(i11));
                                if (!G5.i.a(str4, i11)) {
                                }
                            }
                            String str5 = "";
                            if ((EnumC1923e.DESCRIPTION.a() & i10) > 0) {
                                String str6 = c1924f.f14128f;
                                if (view.getContentDescription() == null) {
                                    obj = "";
                                } else {
                                    obj = view.getContentDescription().toString();
                                }
                                String e6 = M1.T.e(M1.T.J(obj));
                                if (!G5.i.a(str6, obj)) {
                                }
                            }
                            if ((EnumC1923e.HINT.a() & i10) > 0) {
                                String str7 = c1924f.f14129g;
                                String g6 = y1.h.g(view);
                                String e7 = M1.T.e(M1.T.J(g6));
                                if (!G5.i.a(str7, g6)) {
                                }
                            }
                            if ((EnumC1923e.TAG.a() & i10) > 0) {
                                String str8 = c1924f.f14127e;
                                if (view.getTag() != null) {
                                    str5 = view.getTag().toString();
                                }
                                String e8 = M1.T.e(M1.T.J(str5));
                                if (!G5.i.a(str8, str5)) {
                                }
                            }
                            if (i6 == list.size() - 1) {
                                arrayList.add(new x1.e(view, str2));
                            }
                        }
                    }
                }
            }
            if (view instanceof ViewGroup) {
                ArrayList b7 = b((ViewGroup) view);
                int size2 = b7.size();
                while (i8 < size2) {
                    arrayList.addAll(a((View) b7.get(i8), list, i6 + 1, i8, str2));
                    i8++;
                }
            }
        }
        return arrayList;
    }

    public static ArrayList b(ViewGroup viewGroup) {
        ArrayList arrayList = new ArrayList();
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = viewGroup.getChildAt(i6);
            if (childAt.getVisibility() == 0) {
                arrayList.add(childAt);
            }
        }
        return arrayList;
    }
}
