package Y;

import androidx.datastore.preferences.protobuf.e0;
import androidx.datastore.preferences.protobuf.g0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.L0;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class a extends AbstractSet {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f5226H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Map f5227L;

    public /* synthetic */ a(Map map, int i6) {
        this.f5226H = i6;
        this.f5227L = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        switch (this.f5226H) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                if (!contains(entry)) {
                    ((e0) this.f5227L).put((Comparable) entry.getKey(), entry.getValue());
                    return true;
                }
                return false;
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                if (!contains(entry2)) {
                    ((L0) this.f5227L).put((Comparable) entry2.getKey(), entry2.getValue());
                    return true;
                }
                return false;
            default:
                return super.add(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.f5226H) {
            case 1:
                ((e0) this.f5227L).clear();
                return;
            case 2:
                ((L0) this.f5227L).clear();
                return;
            default:
                super.clear();
                return;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.f5226H) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = ((e0) this.f5227L).get(entry.getKey());
                Object value = entry.getValue();
                if (obj2 != value && (obj2 == null || !obj2.equals(value))) {
                    return false;
                }
                return true;
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                Object obj3 = ((L0) this.f5227L).get(entry2.getKey());
                Object value2 = entry2.getValue();
                if (obj3 == value2) {
                    return true;
                }
                if (obj3 != null && obj3.equals(value2)) {
                    return true;
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        switch (this.f5226H) {
            case 0:
                return new d((f) this.f5227L);
            case 1:
                return new g0((e0) this.f5227L, 0);
            default:
                return new g0((L0) this.f5227L, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.f5226H) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                if (contains(entry)) {
                    ((e0) this.f5227L).remove(entry.getKey());
                    return true;
                }
                return false;
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                if (contains(entry2)) {
                    ((L0) this.f5227L).remove(entry2.getKey());
                    return true;
                }
                return false;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f5226H) {
            case 0:
                return ((f) this.f5227L).f5259M;
            case 1:
                return ((e0) this.f5227L).size();
            default:
                return ((L0) this.f5227L).size();
        }
    }
}
