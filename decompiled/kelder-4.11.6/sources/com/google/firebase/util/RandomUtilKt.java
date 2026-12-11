package com.google.firebase.util;

import G4.k;
import G4.m;
import V4.e;
import X2.AbstractC0333u3;
import X4.b;
import X4.c;
import android.support.v4.media.session.a;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class RandomUtilKt {
    private static final String ALPHANUMERIC_ALPHABET = "23456789abcdefghjkmnpqrstvwxyz";

    private static /* synthetic */ void getALPHANUMERIC_ALPHABET$annotations() {
    }

    public static final String nextAlphanumericString(e eVar, int i5) {
        l.f(eVar, "<this>");
        if (i5 < 0) {
            throw new IllegalArgumentException(a.l(i5, "invalid length: ").toString());
        }
        c a3 = AbstractC0333u3.a(0, i5);
        ArrayList arrayList = new ArrayList(m.i(a3, 10));
        Iterator it = a3.iterator();
        while (((b) it).f4047U) {
            ((b) it).a();
            arrayList.add(Character.valueOf(ALPHANUMERIC_ALPHABET.charAt(eVar.a(30))));
        }
        return k.p(arrayList, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, null, null, null, 62);
    }
}
