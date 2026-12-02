package io.flutter.plugins.googlemaps;

import O2.AbstractC0232h7;
import O2.O6;
import O2.P6;
import java.util.ArrayList;
import java.util.List;
import l5.C1388f;
import l5.C1389g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class A implements C0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8006a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f8007b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ V0.a f8008c;

    public /* synthetic */ A(ArrayList arrayList, V0.a aVar, int i6) {
        this.f8006a = i6;
        this.f8007b = arrayList;
        this.f8008c = aVar;
    }

    @Override // io.flutter.plugins.googlemaps.C0
    public void a(Object obj) {
        switch (this.f8006a) {
            case 1:
                ArrayList arrayList = this.f8007b;
                arrayList.add(0, (byte[]) obj);
                this.f8008c.K(arrayList);
                return;
            case 2:
                ArrayList arrayList2 = this.f8007b;
                arrayList2.add(0, (w0) obj);
                this.f8008c.K(arrayList2);
                return;
            case 3:
                ArrayList arrayList3 = this.f8007b;
                arrayList3.add(0, (io.flutter.plugins.googlesignin.i) obj);
                this.f8008c.K(arrayList3);
                return;
            case 4:
                ArrayList arrayList4 = this.f8007b;
                arrayList4.add(0, (io.flutter.plugins.googlesignin.i) obj);
                this.f8008c.K(arrayList4);
                return;
            case 5:
                ArrayList arrayList5 = this.f8007b;
                arrayList5.add(0, (String) obj);
                this.f8008c.K(arrayList5);
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
            case 9:
            case 10:
            case 11:
            default:
                ArrayList arrayList6 = this.f8007b;
                arrayList6.add(0, (C1388f) obj);
                this.f8008c.K(arrayList6);
                return;
            case 8:
                ArrayList arrayList7 = this.f8007b;
                arrayList7.add(0, (Boolean) obj);
                this.f8008c.K(arrayList7);
                return;
            case 12:
                ArrayList arrayList8 = this.f8007b;
                arrayList8.add(0, (C1389g) obj);
                this.f8008c.K(arrayList8);
                return;
            case 13:
                ArrayList arrayList9 = this.f8007b;
                arrayList9.add(0, (List) obj);
                this.f8008c.K(arrayList9);
                return;
        }
    }

    @Override // io.flutter.plugins.googlemaps.C0
    public void b(C1097y c1097y) {
        switch (this.f8006a) {
            case 1:
                this.f8008c.K(O6.b(c1097y));
                return;
            default:
                this.f8008c.K(O6.b(c1097y));
                return;
        }
    }

    public void c(io.flutter.plugins.googlesignin.e eVar) {
        switch (this.f8006a) {
            case 3:
                this.f8008c.K(P6.a(eVar));
                return;
            case 4:
                this.f8008c.K(P6.a(eVar));
                return;
            case 5:
                this.f8008c.K(P6.a(eVar));
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                this.f8008c.K(P6.a(eVar));
                return;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                this.f8008c.K(P6.a(eVar));
                return;
            default:
                this.f8008c.K(P6.a(eVar));
                return;
        }
    }

    public void d(Exception exc) {
        switch (this.f8006a) {
            case 9:
                this.f8008c.K(AbstractC0232h7.a(exc));
                return;
            case 10:
                this.f8008c.K(AbstractC0232h7.a(exc));
                return;
            case 11:
                this.f8008c.K(AbstractC0232h7.a(exc));
                return;
            case 12:
                this.f8008c.K(AbstractC0232h7.a(exc));
                return;
            case 13:
                this.f8008c.K(AbstractC0232h7.a(exc));
                return;
            default:
                this.f8008c.K(AbstractC0232h7.a(exc));
                return;
        }
    }

    public void e() {
        switch (this.f8006a) {
            case 0:
                ArrayList arrayList = this.f8007b;
                arrayList.add(0, null);
                this.f8008c.K(arrayList);
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                ArrayList arrayList2 = this.f8007b;
                arrayList2.add(0, null);
                this.f8008c.K(arrayList2);
                return;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                ArrayList arrayList3 = this.f8007b;
                arrayList3.add(0, null);
                this.f8008c.K(arrayList3);
                return;
            case 9:
                ArrayList arrayList4 = this.f8007b;
                arrayList4.add(0, null);
                this.f8008c.K(arrayList4);
                return;
            case 10:
                ArrayList arrayList5 = this.f8007b;
                arrayList5.add(0, null);
                this.f8008c.K(arrayList5);
                return;
            default:
                ArrayList arrayList6 = this.f8007b;
                arrayList6.add(0, null);
                this.f8008c.K(arrayList6);
                return;
        }
    }
}
