package B;

import N1.AbstractC0166g;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import u.AbstractC1781v;

/* renamed from: B.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0011d0 {

    /* renamed from: a, reason: collision with root package name */
    public Uri f197a;

    public C0011d0(Bundle bundle, String str) {
        Uri a3;
        String str2;
        bundle = bundle == null ? new Bundle() : bundle;
        int[] m6 = AbstractC1781v.m(2);
        ArrayList arrayList = new ArrayList(m6.length);
        for (int i5 : m6) {
            if (i5 == 1) {
                str2 = "context_choose";
            } else {
                if (i5 != 2) {
                    throw null;
                }
                str2 = "join_tournament";
            }
            arrayList.add(str2);
        }
        if (arrayList.contains(str)) {
            H1.w wVar = H1.w.f1987a;
            a3 = N1.K.a(String.format("%s", Arrays.copyOf(new Object[]{"fb.gg"}, 1)), "/dialog/".concat(str), bundle);
        } else {
            a3 = N1.K.a(AbstractC0166g.e(), H1.w.d() + "/dialog/" + str, bundle);
        }
        this.f197a = a3;
    }
}
