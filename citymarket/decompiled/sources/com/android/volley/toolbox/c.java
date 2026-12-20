package com.android.volley.toolbox;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes.dex */
public class c {

    /* renamed from: e, reason: collision with root package name */
    protected static final Comparator f6211e = new a();

    /* renamed from: a, reason: collision with root package name */
    private final List f6212a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final List f6213b = new ArrayList(64);

    /* renamed from: c, reason: collision with root package name */
    private int f6214c = 0;

    /* renamed from: d, reason: collision with root package name */
    private final int f6215d;

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(byte[] bArr, byte[] bArr2) {
            return bArr.length - bArr2.length;
        }
    }

    public c(int i10) {
        this.f6215d = i10;
    }

    private synchronized void c() {
        while (this.f6214c > this.f6215d) {
            byte[] bArr = (byte[]) this.f6212a.remove(0);
            this.f6213b.remove(bArr);
            this.f6214c -= bArr.length;
        }
    }

    public synchronized byte[] a(int i10) {
        for (int i11 = 0; i11 < this.f6213b.size(); i11++) {
            byte[] bArr = (byte[]) this.f6213b.get(i11);
            if (bArr.length >= i10) {
                this.f6214c -= bArr.length;
                this.f6213b.remove(i11);
                this.f6212a.remove(bArr);
                return bArr;
            }
        }
        return new byte[i10];
    }

    public synchronized void b(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length <= this.f6215d) {
                this.f6212a.add(bArr);
                int binarySearch = Collections.binarySearch(this.f6213b, bArr, f6211e);
                if (binarySearch < 0) {
                    binarySearch = (-binarySearch) - 1;
                }
                this.f6213b.add(binarySearch, bArr);
                this.f6214c += bArr.length;
                c();
            }
        }
    }
}
