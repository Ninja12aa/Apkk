package androidx.datastore.preferences.protobuf;

import com.google.android.gms.internal.measurement.C0964u;
import com.google.android.gms.internal.measurement.L8;
import com.google.android.gms.internal.measurement.P0;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1025a6;
import com.google.protobuf.C0;
import h0.C1432c;
import h0.C1434e;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public class d0 extends AbstractSet {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f5725S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f5726T;

    public /* synthetic */ d0(int i5, Map map) {
        this.f5725S = i5;
        this.f5726T = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        switch (this.f5725S) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                if (contains(entry)) {
                    return false;
                }
                ((a0) this.f5726T).put((Comparable) entry.getKey(), entry.getValue());
                return true;
            case 1:
                Map.Entry entry2 = (Map.Entry) obj;
                if (contains(entry2)) {
                    return false;
                }
                ((P0) this.f5726T).put((Comparable) entry2.getKey(), entry2.getValue());
                return true;
            case 2:
            default:
                return super.add(obj);
            case 3:
                Map.Entry entry3 = (Map.Entry) obj;
                if (contains(entry3)) {
                    return false;
                }
                ((C1025a6) this.f5726T).put((Comparable) entry3.getKey(), entry3.getValue());
                return true;
            case 4:
                Map.Entry entry4 = (Map.Entry) obj;
                if (contains(entry4)) {
                    return false;
                }
                ((C0) this.f5726T).put((Comparable) entry4.getKey(), entry4.getValue());
                return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        switch (this.f5725S) {
            case 0:
                ((a0) this.f5726T).clear();
                break;
            case 1:
                ((P0) this.f5726T).clear();
                break;
            case 2:
            default:
                super.clear();
                break;
            case 3:
                ((C1025a6) this.f5726T).clear();
                break;
            case 4:
                ((C0) this.f5726T).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.f5725S) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = ((a0) this.f5726T).get(entry.getKey());
                Object value = entry.getValue();
                return obj2 == value || (obj2 != null && obj2.equals(value));
            case 1:
                Map.Entry entry2 = (Map.Entry) obj;
                Object obj3 = ((P0) this.f5726T).get(entry2.getKey());
                Object value2 = entry2.getValue();
                if (obj3 != value2) {
                    return obj3 != null && obj3.equals(value2);
                }
                return true;
            case 2:
            default:
                return super.contains(obj);
            case 3:
                Map.Entry entry3 = (Map.Entry) obj;
                Object obj4 = ((C1025a6) this.f5726T).get(entry3.getKey());
                Object value3 = entry3.getValue();
                if (obj4 != value3) {
                    return obj4 != null && obj4.equals(value3);
                }
                return true;
            case 4:
                Map.Entry entry4 = (Map.Entry) obj;
                Object obj5 = ((C0) this.f5726T).get(entry4.getKey());
                Object value4 = entry4.getValue();
                return obj5 == value4 || (obj5 != null && obj5.equals(value4));
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        switch (this.f5725S) {
            case 0:
                return new c0((a0) this.f5726T, 0);
            case 1:
                return new c0((P0) this.f5726T);
            case 2:
                return new C0964u(this, 1);
            case 3:
                return new c0((C1025a6) this.f5726T, 2);
            case 4:
                return new c0((C0) this.f5726T, 3);
            default:
                return new C1432c((C1434e) this.f5726T);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.f5725S) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                if (!contains(entry)) {
                    return false;
                }
                ((a0) this.f5726T).remove(entry.getKey());
                return true;
            case 1:
                Map.Entry entry2 = (Map.Entry) obj;
                if (!contains(entry2)) {
                    return false;
                }
                ((P0) this.f5726T).remove(entry2.getKey());
                return true;
            case 2:
            default:
                return super.remove(obj);
            case 3:
                Map.Entry entry3 = (Map.Entry) obj;
                if (!contains(entry3)) {
                    return false;
                }
                ((C1025a6) this.f5726T).remove(entry3.getKey());
                return true;
            case 4:
                Map.Entry entry4 = (Map.Entry) obj;
                if (!contains(entry4)) {
                    return false;
                }
                ((C0) this.f5726T).remove(entry4.getKey());
                return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f5725S) {
            case 0:
                return ((a0) this.f5726T).size();
            case 1:
                return ((P0) this.f5726T).size();
            case 2:
                return ((L8) this.f5726T).f7032e;
            case 3:
                return ((C1025a6) this.f5726T).size();
            case 4:
                return ((C0) this.f5726T).size();
            default:
                return ((C1434e) this.f5726T).f9899U;
        }
    }

    public d0(L8 l8) {
        this.f5725S = 2;
        Objects.requireNonNull(l8);
        this.f5726T = l8;
    }
}
