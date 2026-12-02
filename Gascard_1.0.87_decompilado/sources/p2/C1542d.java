package p2;

import com.google.android.gms.common.api.Scope;
import java.util.Comparator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: p2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1542d implements Comparator {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ C1542d f12361b = new C1542d(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12362a;

    public /* synthetic */ C1542d(int i6) {
        this.f12362a = i6;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f12362a) {
            case 0:
                return ((Scope) obj).f6530L.compareTo(((Scope) obj2).f6530L);
            default:
                return ((Scope) obj).f6530L.compareTo(((Scope) obj2).f6530L);
        }
    }
}
