package com.huawei.hms.core.aidl;

import android.os.Bundle;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MessageCodecV2.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends g {
    @Override // com.huawei.hms.core.aidl.g
    public final ArrayList d(Type type, Bundle bundle) throws InstantiationException {
        int i10 = bundle.getInt("_list_size_");
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = bundle.get("_list_item_" + i11);
            if (obj.getClass().isPrimitive() || (obj instanceof String) || (obj instanceof Serializable)) {
                arrayList.add(obj);
            } else if (obj instanceof Bundle) {
                Bundle bundle2 = (Bundle) obj;
                int i12 = bundle2.getInt("_val_type_", -1);
                if (i12 == 1) {
                    throw new InstantiationException("Nested List can not be supported");
                }
                if (i12 != 0) {
                    throw new InstantiationException("Unknown type can not be supported");
                }
                arrayList.add(b(bundle2, (f) ((Class) ((ParameterizedType) type).getActualTypeArguments()[0]).newInstance()));
            } else {
                continue;
            }
        }
        return arrayList;
    }

    @Override // com.huawei.hms.core.aidl.g
    public final void e(String str, List list, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt("_val_type_", 1);
        bundle2.putInt("_list_size_", list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            f(bundle2, list.get(i10), Dc.a.k(i10, "_list_item_"));
        }
        bundle.putBundle(str, bundle2);
    }
}
