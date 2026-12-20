package com.genexus.android.core.externalobjects;

import com.genexus.android.core.activities.ActivityHelper;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ProgressIndicatorAPIOffline {

    /* renamed from: a, reason: collision with root package name */
    private static ProgressIndicatorAPI f7197a = new ProgressIndicatorAPI(null);

    private static void a() {
        b();
        f7197a.hideIndicator(f7197a.getCurrentProvider());
    }

    private static void b() {
        if (f7197a.getAction() == null || !(ActivityHelper.j() == null || f7197a.getActivity().equals(ActivityHelper.j()))) {
            f7197a = new ProgressIndicatorAPI(new x2.m(new x2.h1(ActivityHelper.j(), null, null, f3.b.Offline), new e3.a(null), null, true));
        }
    }

    private static void c(List list) {
        b();
        f7197a.showIndicator(f7197a.getCurrentProvider(), list);
    }

    public static String getDescription() {
        b();
        return f7197a.getCurrentIndicator().f6980c;
    }

    public static Integer getMaxValue() {
        b();
        return Integer.valueOf(f7197a.getCurrentIndicator().f6981d);
    }

    public static String getTitle() {
        b();
        return f7197a.getCurrentIndicator().f6979b;
    }

    public static Byte getType() {
        b();
        return Byte.valueOf(Integer.toString(f7197a.getCurrentIndicator().f6978a));
    }

    public static Integer getValue() {
        b();
        return Integer.valueOf(f7197a.getCurrentIndicator().f6982e);
    }

    public static void hide() {
        a();
    }

    public static void setDescription(String str) {
        b();
        f7197a.getCurrentIndicator().f6980c = str;
        f7197a.updateIndicator(f7197a.getCurrentProvider());
    }

    public static void setMaxValue(Integer num) {
        b();
        f7197a.getCurrentIndicator().f6981d = num.intValue();
        f7197a.updateIndicator(f7197a.getCurrentProvider());
    }

    public static void setTitle(String str) {
        b();
        f7197a.getCurrentIndicator().f6979b = str;
        f7197a.updateIndicator(f7197a.getCurrentProvider());
    }

    public static void setType(Byte b10) {
        b();
        f7197a.getCurrentIndicator().f6978a = b10.byteValue();
        f7197a.updateIndicator(f7197a.getCurrentProvider());
    }

    public static void setValue(Integer num) {
        b();
        f7197a.getCurrentIndicator().f6982e = num.intValue();
        f7197a.updateIndicator(f7197a.getCurrentProvider());
    }

    public static void show() {
        c(new ArrayList());
    }

    public static void showWithTitle(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        c(arrayList);
    }

    public static void showWithTitleAndDescription(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        arrayList.add(str2);
        c(arrayList);
    }
}
