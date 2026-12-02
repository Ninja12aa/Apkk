package io.sentry.android.replay;

import io.sentry.Breadcrumb;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.replay.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1140c extends LinkedHashMap {
    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof Breadcrumb)) {
            return false;
        }
        return super.containsKey((Breadcrumb) obj);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (!(obj instanceof Breadcrumb) || super.get((Breadcrumb) obj) == null) {
            return null;
        }
        throw new ClassCastException();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof Breadcrumb)) {
            return obj2;
        }
        Breadcrumb breadcrumb = (Breadcrumb) obj;
        if (obj2 == null) {
            if (super.getOrDefault(breadcrumb, null) == null) {
                return null;
            }
            throw new ClassCastException();
        }
        throw new ClassCastException();
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        return false;
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        if (super.size() > 32) {
            return true;
        }
        return false;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if ((obj instanceof Breadcrumb) && super.remove((Breadcrumb) obj) != null) {
            throw new ClassCastException();
        }
        return null;
    }
}
