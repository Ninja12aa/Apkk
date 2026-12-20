package com.android.volley.toolbox;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final int f6230a;

    /* renamed from: b, reason: collision with root package name */
    private final List f6231b;

    /* renamed from: c, reason: collision with root package name */
    private final int f6232c;

    /* renamed from: d, reason: collision with root package name */
    private final InputStream f6233d;

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f6234e;

    public f(int i10, List list) {
        this(i10, list, -1, null);
    }

    public final InputStream a() {
        InputStream inputStream = this.f6233d;
        if (inputStream != null) {
            return inputStream;
        }
        if (this.f6234e != null) {
            return new ByteArrayInputStream(this.f6234e);
        }
        return null;
    }

    public final int b() {
        return this.f6232c;
    }

    public final List c() {
        return Collections.unmodifiableList(this.f6231b);
    }

    public final int d() {
        return this.f6230a;
    }

    public f(int i10, List list, int i11, InputStream inputStream) {
        this.f6230a = i10;
        this.f6231b = list;
        this.f6232c = i11;
        this.f6233d = inputStream;
        this.f6234e = null;
    }
}
