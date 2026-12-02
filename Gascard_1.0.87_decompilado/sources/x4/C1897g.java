package x4;

import P2.AbstractC0492l;
import P2.AbstractC0498m;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0843k0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: x4.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1897g implements InterfaceC0843k0 {

    /* renamed from: b, reason: collision with root package name */
    public static final C1897g f14074b = new C1897g(0);

    /* renamed from: c, reason: collision with root package name */
    public static final C1897g f14075c = new C1897g(1);

    /* renamed from: d, reason: collision with root package name */
    public static final C1897g f14076d = new C1897g(2);

    /* renamed from: e, reason: collision with root package name */
    public static final C1897g f14077e = new C1897g(3);

    /* renamed from: f, reason: collision with root package name */
    public static final C1897g f14078f = new C1897g(4);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14079a;

    public /* synthetic */ C1897g(int i6) {
        this.f14079a = i6;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC0843k0
    public final boolean a(int i6) {
        switch (this.f14079a) {
            case 0:
                if (i6 == 0 || i6 == 1 || i6 == 2) {
                    return true;
                }
                return false;
            case 1:
                if (i6 == 0 || i6 == 1 || i6 == 2 || i6 == 3 || i6 == 4) {
                    return true;
                }
                return false;
            case 2:
                if (AbstractC0492l.a(i6) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (AbstractC0498m.a(i6) != 0) {
                    return true;
                }
                return false;
            default:
                if (i6 == 0 || i6 == 1 || i6 == 2) {
                    return true;
                }
                return false;
        }
    }
}
