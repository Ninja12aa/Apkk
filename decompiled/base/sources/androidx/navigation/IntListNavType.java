package androidx.navigation;

import android.os.Bundle;
import androidx.savedstate.SavedStateReader;
import androidx.savedstate.SavedStateWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NavType.kt */
/* loaded from: classes.dex */
public final class IntListNavType extends CollectionNavType {
    @Override // androidx.navigation.NavType
    public boolean valueEquals(List list, List list2) {
        return ArraysKt.contentDeepEquals(list != null ? (Integer[]) list.toArray(new Integer[0]) : null, list2 != null ? (Integer[]) list2.toArray(new Integer[0]) : null);
    }

    @Override // androidx.navigation.NavType
    public List get(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle m82constructorimpl = SavedStateReader.m82constructorimpl(bundle);
        if (!SavedStateReader.m83containsimpl(m82constructorimpl, key) || SavedStateReader.m104isNullimpl(m82constructorimpl, key)) {
            return null;
        }
        return ArraysKt.toList(SavedStateReader.m92getIntArrayimpl(m82constructorimpl, key));
    }

    @Override // androidx.navigation.NavType
    public void put(Bundle bundle, String key, List list) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        if (list != null) {
            SavedStateWriter.m114putIntArrayimpl(SavedStateWriter.m107constructorimpl(bundle), key, CollectionsKt.toIntArray(list));
        }
    }

    public IntListNavType() {
        super(true);
    }

    @Override // androidx.navigation.NavType
    public String getName() {
        return "List<Int>";
    }

    @Override // androidx.navigation.NavType
    public List parseValue(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return CollectionsKt.listOf(NavType.IntType.parseValue(value));
    }

    @Override // androidx.navigation.NavType
    public List parseValue(String value, List list) {
        List plus;
        Intrinsics.checkNotNullParameter(value, "value");
        return (list == null || (plus = CollectionsKt.plus((Collection) list, (Iterable) parseValue(value))) == null) ? parseValue(value) : plus;
    }

    @Override // androidx.navigation.CollectionNavType
    public List emptyCollection() {
        return CollectionsKt.emptyList();
    }

    @Override // androidx.navigation.CollectionNavType
    public List serializeAsValues(List list) {
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        return arrayList;
    }
}
