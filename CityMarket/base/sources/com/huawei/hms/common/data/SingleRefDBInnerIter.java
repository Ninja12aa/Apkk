package com.huawei.hms.common.data;

import com.huawei.hms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public class SingleRefDBInnerIter<T> extends DBInnerIter<T> {
    public SingleRefDBInnerIter(DataBuffer<T> dataBuffer) {
        super(dataBuffer);
    }

    @Override // com.huawei.hms.common.data.DBInnerIter, java.util.Iterator
    public T next() {
        if (!hasNext()) {
            return null;
        }
        int i10 = this.f22733b + 1;
        this.f22733b = i10;
        DataBuffer<O> dataBuffer = this.f22732a;
        if (i10 == 0) {
            Preconditions.checkState(dataBuffer.get(0) instanceof DataBufferRef, "DataBuffer reference of type " + dataBuffer.get(0).getClass() + " is not movable");
            DataBufferRef dataBufferRef = (DataBufferRef) dataBuffer.get(0);
            int i11 = this.f22733b;
            DataHolder dataHolder = dataBufferRef.f22734a;
            Preconditions.checkArgument(i11 >= 0 && i11 < dataHolder.getCount(), "rowNum is out of index");
            dataBufferRef.f22735b = i11;
            dataBufferRef.f22736c = dataHolder.getWindowIndex(i11);
        }
        return (T) dataBuffer.get(0);
    }
}
