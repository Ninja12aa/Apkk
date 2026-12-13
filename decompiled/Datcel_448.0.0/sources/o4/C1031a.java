package o4;

import android.app.PendingIntent;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* renamed from: o4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1031a {

    /* renamed from: a, reason: collision with root package name */
    public final String f14613a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14614b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14615c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14616d;

    /* renamed from: e, reason: collision with root package name */
    public final Integer f14617e;

    /* renamed from: f, reason: collision with root package name */
    public final int f14618f;

    /* renamed from: g, reason: collision with root package name */
    public final PendingIntent f14619g;

    /* renamed from: h, reason: collision with root package name */
    public final PendingIntent f14620h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f14621i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f14622j = false;

    public C1031a(String str, int i9, int i10, int i11, Integer num, int i12, long j9, long j10, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4, HashMap hashMap) {
        this.f14613a = str;
        this.f14614b = i9;
        this.f14615c = i10;
        this.f14616d = i11;
        this.f14617e = num;
        this.f14618f = i12;
        this.f14619g = pendingIntent;
        this.f14620h = pendingIntent2;
        this.f14621i = hashMap;
    }

    public final Set a(C1043m c1043m) {
        HashMap hashMap = this.f14621i;
        if (c1043m.f14657a == 0) {
            Set set = (Set) hashMap.get("nonblocking.intent");
            return set == null ? new HashSet() : set;
        }
        Set set2 = (Set) hashMap.get("blocking.intent");
        return set2 == null ? new HashSet() : set2;
    }

    public final PendingIntent b(C1043m c1043m) {
        PendingIntent pendingIntent;
        int i9 = c1043m.f14657a;
        if (i9 == 0) {
            PendingIntent pendingIntent2 = this.f14620h;
            if (pendingIntent2 != null) {
                return pendingIntent2;
            }
            return null;
        }
        if (i9 != 1 || (pendingIntent = this.f14619g) == null) {
            return null;
        }
        return pendingIntent;
    }
}
