package io.reactivex.internal.util;

import Ic.c;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public enum ListAddBiConsumer implements c<List, Object, List> {
    INSTANCE;

    public static <T> c<List<T>, T, List<T>> instance() {
        return INSTANCE;
    }

    @Override // Ic.c
    public List apply(List list, Object obj) {
        list.add(obj);
        return list;
    }
}
