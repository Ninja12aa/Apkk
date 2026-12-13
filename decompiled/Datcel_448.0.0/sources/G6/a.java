package G6;

import Z6.t;
import Z6.v;
import android.content.Context;
import android.content.Intent;
import java.util.LinkedHashMap;
import l0.AbstractActivityC0918A;
import y7.s;

/* loaded from: classes.dex */
public final class a implements t, v {

    /* renamed from: a, reason: collision with root package name */
    public final Context f2445a;

    /* renamed from: b, reason: collision with root package name */
    public AbstractActivityC0918A f2446b = null;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f2447c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f2448d = new LinkedHashMap();

    public a(Context context) {
        this.f2445a = context;
    }

    @Override // Z6.t
    public final boolean onActivityResult(int i9, int i10, Intent intent) {
        LinkedHashMap linkedHashMap = this.f2447c;
        if (!linkedHashMap.containsKey(Integer.valueOf(i9))) {
            return false;
        }
        t tVar = (t) s.B(Integer.valueOf(i9), linkedHashMap);
        linkedHashMap.remove(Integer.valueOf(i9));
        return tVar.onActivityResult(i9, i10, intent);
    }

    @Override // Z6.v
    public final boolean onRequestPermissionsResult(int i9, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.k.f(permissions, "permissions");
        kotlin.jvm.internal.k.f(grantResults, "grantResults");
        LinkedHashMap linkedHashMap = this.f2448d;
        if (linkedHashMap.containsKey(Integer.valueOf(i9))) {
            return ((v) s.B(Integer.valueOf(i9), linkedHashMap)).onRequestPermissionsResult(i9, permissions, grantResults);
        }
        return false;
    }
}
