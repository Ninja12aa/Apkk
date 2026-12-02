package com.google.android.gms.internal.auth;

import android.net.Uri;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.auth.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0796g {

    /* renamed from: a, reason: collision with root package name */
    public static final Uri f6606a = Uri.parse("content://com.google.android.gsf.gservices");

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f6607b;

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f6608c;

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicBoolean f6609d;

    /* renamed from: e, reason: collision with root package name */
    public static HashMap f6610e;

    /* renamed from: f, reason: collision with root package name */
    public static final HashMap f6611f;

    /* renamed from: g, reason: collision with root package name */
    public static final HashMap f6612g;

    /* renamed from: h, reason: collision with root package name */
    public static final HashMap f6613h;

    /* renamed from: i, reason: collision with root package name */
    public static final HashMap f6614i;
    public static Object j;

    /* renamed from: k, reason: collision with root package name */
    public static final String[] f6615k;

    static {
        Uri.parse("content://com.google.android.gsf.gservices/prefix");
        f6607b = Pattern.compile("^(1|true|t|on|yes|y)$", 2);
        f6608c = Pattern.compile("^(0|false|f|off|no|n)$", 2);
        f6609d = new AtomicBoolean();
        f6611f = new HashMap(16, 1.0f);
        f6612g = new HashMap(16, 1.0f);
        f6613h = new HashMap(16, 1.0f);
        f6614i = new HashMap(16, 1.0f);
        f6615k = new String[0];
    }
}
