package a1;

import java.util.ArrayList;

/* renamed from: a1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0603b extends r {

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f5158e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f5159f;

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f5160g;

    /* renamed from: h, reason: collision with root package name */
    public ArrayList f5161h;

    /* renamed from: i, reason: collision with root package name */
    public ArrayList f5162i;
    public ArrayList j;

    /* renamed from: k, reason: collision with root package name */
    public ArrayList f5163k;

    /* renamed from: l, reason: collision with root package name */
    public ArrayList f5164l;

    /* renamed from: m, reason: collision with root package name */
    public ArrayList f5165m;

    /* renamed from: n, reason: collision with root package name */
    public ArrayList f5166n;

    /* renamed from: o, reason: collision with root package name */
    public ArrayList f5167o;

    public static void c(ArrayList arrayList) {
        int size = arrayList.size() - 1;
        if (size < 0) {
            return;
        }
        arrayList.get(size).getClass();
        throw new ClassCastException();
    }

    @Override // a1.r
    public final void a() {
        ArrayList arrayList = this.f5160g;
        int size = arrayList.size() - 1;
        if (size >= 0) {
            android.support.v4.media.session.a.s(arrayList.get(size));
            throw null;
        }
        ArrayList arrayList2 = this.f5158e;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            if (arrayList2.get(size2) != null) {
                throw new ClassCastException();
            }
            if (this.f5219a != null) {
                throw null;
            }
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.f5159f;
        int size3 = arrayList3.size() - 1;
        if (size3 >= 0) {
            arrayList3.get(size3).getClass();
            throw new ClassCastException();
        }
        ArrayList arrayList4 = this.f5161h;
        int size4 = arrayList4.size() - 1;
        if (size4 >= 0) {
            android.support.v4.media.session.a.s(arrayList4.get(size4));
            throw null;
        }
        arrayList4.clear();
        if (b()) {
            ArrayList arrayList5 = this.j;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                int size6 = arrayList6.size() - 1;
                if (size6 >= 0) {
                    android.support.v4.media.session.a.s(arrayList6.get(size6));
                    throw null;
                }
            }
            ArrayList arrayList7 = this.f5162i;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                int size8 = arrayList8.size() - 1;
                if (size8 >= 0) {
                    arrayList8.get(size8).getClass();
                    throw new ClassCastException();
                }
            }
            ArrayList arrayList9 = this.f5163k;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                int size10 = arrayList10.size() - 1;
                if (size10 >= 0) {
                    android.support.v4.media.session.a.s(arrayList10.get(size10));
                    throw null;
                }
            }
            c(this.f5166n);
            c(this.f5165m);
            c(this.f5164l);
            c(this.f5167o);
            ArrayList arrayList11 = this.f5220b;
            if (arrayList11.size() > 0) {
                arrayList11.get(0).getClass();
                throw new ClassCastException();
            }
            arrayList11.clear();
        }
    }

    @Override // a1.r
    public final boolean b() {
        return (this.f5159f.isEmpty() && this.f5161h.isEmpty() && this.f5160g.isEmpty() && this.f5158e.isEmpty() && this.f5165m.isEmpty() && this.f5166n.isEmpty() && this.f5164l.isEmpty() && this.f5167o.isEmpty() && this.j.isEmpty() && this.f5162i.isEmpty() && this.f5163k.isEmpty()) ? false : true;
    }
}
