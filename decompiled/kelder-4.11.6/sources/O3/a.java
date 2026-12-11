package O3;

import X2.AbstractC0357y3;
import Y2.AbstractC0535t;
import Y2.g8;
import android.graphics.Rect;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class a extends d {

    /* renamed from: e, reason: collision with root package name */
    public final AbstractCollection f2814e;

    /* renamed from: f, reason: collision with root package name */
    public final float f2815f;

    /* renamed from: g, reason: collision with root package name */
    public final float f2816g;

    public a(g8 g8Var) {
        super(g8Var.f4723S, g8Var.f4724T, g8Var.f4725U, g8Var.f4726V);
        this.f2815f = g8Var.f4727W;
        this.f2816g = g8Var.f4728X;
        ArrayList arrayList = g8Var.f4729Y;
        this.f2814e = AbstractC0357y3.a(arrayList == null ? new ArrayList() : arrayList, new E1.g(8));
    }

    public a(String str, Rect rect, List list, String str2, float f6, float f7, AbstractC0535t abstractC0535t) {
        super(str, rect, list, str2);
        this.f2815f = f6;
        this.f2816g = f7;
        this.f2814e = abstractC0535t;
    }
}
