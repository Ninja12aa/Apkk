package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import android.os.BadParcelableException;
import android.os.Parcel;

/* loaded from: classes.dex */
public abstract class O1 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f7728a = 0;

    static {
        O1.class.getClassLoader();
    }

    public static void a(Parcel parcel) {
        int dataAvail = parcel.dataAvail();
        if (dataAvail > 0) {
            throw new BadParcelableException(android.support.v4.media.session.a.l(dataAvail, "Parcel data not fully consumed, unread size: "));
        }
    }
}
