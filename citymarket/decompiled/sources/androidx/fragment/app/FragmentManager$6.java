package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.i;
import java.util.Map;

/* loaded from: classes.dex */
class FragmentManager$6 implements androidx.lifecycle.m {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f3482a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ androidx.lifecycle.i f3483b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ n f3484c;

    @Override // androidx.lifecycle.m
    public void c(androidx.lifecycle.o oVar, i.a aVar) {
        Map map;
        Map map2;
        if (aVar == i.a.ON_START) {
            map2 = this.f3484c.f3633j;
            if (((Bundle) map2.get(this.f3482a)) != null) {
                throw null;
            }
        }
        if (aVar == i.a.ON_DESTROY) {
            this.f3483b.c(this);
            map = this.f3484c.f3634k;
            map.remove(this.f3482a);
        }
    }
}
