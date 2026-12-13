package z3;

import com.google.android.gms.common.internal.D;
import v3.InterfaceC1391b;

/* loaded from: classes.dex */
public abstract class c extends b implements InterfaceC1391b {
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!getClass().isInstance(obj)) {
            return false;
        }
        b bVar = (b) obj;
        for (C1554a c1554a : getFieldMappings().values()) {
            if (isFieldSet(c1554a)) {
                if (!bVar.isFieldSet(c1554a) || !D.j(getFieldValue(c1554a), bVar.getFieldValue(c1554a))) {
                    return false;
                }
            } else if (bVar.isFieldSet(c1554a)) {
                return false;
            }
        }
        return true;
    }

    @Override // z3.b
    public Object getValueObject(String str) {
        return null;
    }

    public int hashCode() {
        int i9 = 0;
        for (C1554a c1554a : getFieldMappings().values()) {
            if (isFieldSet(c1554a)) {
                Object fieldValue = getFieldValue(c1554a);
                D.g(fieldValue);
                i9 = (i9 * 31) + fieldValue.hashCode();
            }
        }
        return i9;
    }

    @Override // z3.b
    public boolean isPrimitiveFieldSet(String str) {
        return false;
    }
}
