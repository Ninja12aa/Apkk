package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.LruCache;

/* loaded from: classes3.dex */
public final class i implements u7.a {

    /* renamed from: a, reason: collision with root package name */
    final LruCache f25880a;

    class a extends LruCache {
        a(int i10) {
            super(i10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, b bVar) {
            return bVar.f25883b;
        }
    }

    static final class b {

        /* renamed from: a, reason: collision with root package name */
        final Bitmap f25882a;

        /* renamed from: b, reason: collision with root package name */
        final int f25883b;

        b(Bitmap bitmap, int i10) {
            this.f25882a = bitmap;
            this.f25883b = i10;
        }
    }

    public i(int i10) {
        this.f25880a = new a(i10);
    }

    @Override // u7.a
    public void a(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            throw new NullPointerException("key == null || bitmap == null");
        }
        int i10 = w.i(bitmap);
        if (i10 > maxSize()) {
            this.f25880a.remove(str);
        } else {
            this.f25880a.put(str, new b(bitmap, i10));
        }
    }

    @Override // u7.a
    public Bitmap get(String str) {
        b bVar = (b) this.f25880a.get(str);
        if (bVar != null) {
            return bVar.f25882a;
        }
        return null;
    }

    @Override // u7.a
    public int maxSize() {
        return this.f25880a.maxSize();
    }

    @Override // u7.a
    public int size() {
        return this.f25880a.size();
    }

    public i(Context context) {
        this(w.b(context));
    }
}
