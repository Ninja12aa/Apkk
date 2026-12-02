package b;

import android.content.Context;
import android.content.Intent;
import androidx.core.content.ContextCompat;
import b.a;
import g5.k;
import g5.o;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.c0;
import kotlin.collections.g;
import kotlin.collections.m;
import s5.f;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b extends b.a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f5358a = new a(null);

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        public final Intent a(String[] strArr) {
            h.f(strArr, "input");
            Intent putExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
            h.e(putExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
            return putExtra;
        }

        private a() {
        }
    }

    @Override // b.a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, String[] strArr) {
        h.f(context, "context");
        h.f(strArr, "input");
        return f5358a.a(strArr);
    }

    @Override // b.a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public a.C0072a b(Context context, String[] strArr) {
        h.f(context, "context");
        h.f(strArr, "input");
        if (strArr.length == 0) {
            return new a.C0072a(c0.d());
        }
        for (String str : strArr) {
            if (ContextCompat.a(context, str) != 0) {
                return null;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(v5.d.b(c0.a(strArr.length), 16));
        for (String str2 : strArr) {
            k a7 = o.a(str2, Boolean.TRUE);
            linkedHashMap.put(a7.c(), a7.d());
        }
        return new a.C0072a(linkedHashMap);
    }

    @Override // b.a
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Map c(int i6, Intent intent) {
        boolean z6;
        if (i6 != -1) {
            return c0.d();
        }
        if (intent == null) {
            return c0.d();
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra != null && stringArrayExtra != null) {
            ArrayList arrayList = new ArrayList(intArrayExtra.length);
            for (int i7 : intArrayExtra) {
                if (i7 == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                arrayList.add(Boolean.valueOf(z6));
            }
            return c0.i(m.Y(g.q(stringArrayExtra), arrayList));
        }
        return c0.d();
    }
}
