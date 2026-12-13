package com.google.gson.internal.sql;

import com.google.gson.m;
import java.sql.Date;
import java.sql.Timestamp;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f11267a;

    /* renamed from: b, reason: collision with root package name */
    public static final m f11268b;

    /* renamed from: c, reason: collision with root package name */
    public static final m f11269c;

    /* renamed from: d, reason: collision with root package name */
    public static final m f11270d;

    static {
        boolean z8;
        try {
            Class.forName("java.sql.Date");
            z8 = true;
        } catch (ClassNotFoundException unused) {
            z8 = false;
        }
        f11267a = z8;
        if (!z8) {
            f11268b = null;
            f11269c = null;
            f11270d = null;
        } else {
            new com.google.gson.internal.bind.a(Date.class);
            new com.google.gson.internal.bind.a(Timestamp.class);
            f11268b = SqlDateTypeAdapter.f11261b;
            f11269c = SqlTimeTypeAdapter.f11263b;
            f11270d = SqlTimestampTypeAdapter.f11265b;
        }
    }
}
