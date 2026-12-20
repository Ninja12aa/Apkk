package com.huawei.hms.common.data;

import com.huawei.hms.common.internal.Preconditions;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class DBInnerIter<O> implements Iterator<O> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DataBuffer<O> f22732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22733b = -1;

    public DBInnerIter(DataBuffer<O> dataBuffer) {
        Preconditions.checkNotNull(dataBuffer, "dataBuffer cannot be null");
        this.f22732a = dataBuffer;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f22733b + 1 < this.f22732a.getCount();
    }

    @Override // java.util.Iterator
    public O next() {
        if (!hasNext()) {
            return null;
        }
        int i10 = this.f22733b + 1;
        this.f22733b = i10;
        return this.f22732a.get(i10);
    }
}
