package com.huawei.hms.common.data;

import com.huawei.hms.common.internal.Objects;
import com.huawei.hms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public class DataBufferRef {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DataHolder f22734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22736c;

    public DataBufferRef(DataHolder dataHolder, int i10) {
        Preconditions.checkNotNull(dataHolder, "dataHolder cannot be null");
        this.f22734a = dataHolder;
        Preconditions.checkArgument(i10 >= 0 && i10 < dataHolder.getCount(), "rowNum is out of index");
        this.f22735b = i10;
        this.f22736c = dataHolder.getWindowIndex(i10);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DataBufferRef)) {
            return false;
        }
        DataBufferRef dataBufferRef = (DataBufferRef) obj;
        return dataBufferRef.f22735b == this.f22735b && dataBufferRef.f22736c == this.f22736c && dataBufferRef.f22734a == this.f22734a;
    }

    public boolean hasColumn(String str) {
        return this.f22734a.hasColumn(str);
    }

    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.f22735b), Integer.valueOf(this.f22736c), this.f22734a);
    }

    public boolean isDataValid() {
        return !this.f22734a.isClosed();
    }
}
