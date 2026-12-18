package com.squareup.wire.internal;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImmutableList.kt */
/* loaded from: classes2.dex */
public final class ImmutableList extends AbstractList implements RandomAccess, Serializable {
    private final ArrayList list;

    public ImmutableList(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.list = new ArrayList(list);
    }

    @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
    public int getSize() {
        return this.list.size();
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public Object get(int i) {
        return this.list.get(i);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return this.list.toArray(new Object[0]);
    }
}
