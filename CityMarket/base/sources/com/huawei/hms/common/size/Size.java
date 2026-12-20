package com.huawei.hms.common.size;

import com.huawei.hms.common.internal.Objects;

/* JADX INFO: loaded from: classes.dex */
public class Size {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22839b;

    public Size(int i10, int i11) {
        this.f22838a = i10;
        this.f22839b = i11;
    }

    public static Size parseSize(String str) {
        try {
            int iIndexOf = str.indexOf("x");
            if (iIndexOf < 0) {
                iIndexOf = str.indexOf("*");
            }
            return new Size(Integer.parseInt(str.substring(0, iIndexOf)), Integer.parseInt(str.substring(iIndexOf + 1)));
        } catch (Exception unused) {
            throw new IllegalArgumentException("Size parses failed");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Size)) {
            return false;
        }
        Size size = (Size) obj;
        return this.f22838a == size.f22838a && this.f22839b == size.f22839b;
    }

    public final int getHeight() {
        return this.f22839b;
    }

    public final int getWidth() {
        return this.f22838a;
    }

    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(getWidth()), Integer.valueOf(getHeight()));
    }

    public final String toString() {
        return "Width is " + this.f22838a + " Height is " + this.f22839b;
    }
}
