package io.sentry.android.replay.viewhierarchy;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f9766a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9767b;

    /* renamed from: c, reason: collision with root package name */
    public final float f9768c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f9769d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f9770e;

    /* renamed from: f, reason: collision with root package name */
    public final Rect f9771f;

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f9772g;

    public h(int i6, int i7, float f2, h hVar, boolean z3, boolean z4, Rect rect) {
        this.f9766a = i6;
        this.f9767b = i7;
        this.f9768c = f2;
        this.f9769d = z3;
        this.f9770e = z4;
        this.f9771f = rect;
    }

    public final void a(io.sentry.android.replay.util.f fVar) {
        ArrayList arrayList;
        if (((Boolean) fVar.invoke(this)).booleanValue() && (arrayList = this.f9772g) != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((h) it.next()).a(fVar);
            }
        }
    }
}
