package com.usdk_nimbusds.jose.crypto.impl;

import com.huawei.hms.android.SystemUtils;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import p107gc.C2757j2;
import p107gc.C2758j3;
import p107gc.C2827v1;
import p107gc.C2841x3;
import p107gc.C2852z2;
import p107gc.H2;
import p107gc.Z1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends p139ic.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set<C2757j2> f26367d;

    static {
        Set<C2841x3> set = H2.f27732a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(C2757j2.f28285j);
        linkedHashSet.add(C2757j2.f28286k);
        linkedHashSet.add(C2757j2.f28287l);
        linkedHashSet.add(C2757j2.f28288m);
        f26367d = Collections.unmodifiableSet(linkedHashSet);
    }

    public a(C2758j3 c2758j3) throws C2827v1 {
        super(f26367d, H2.f27732a);
        C2758j3 c2758j4 = c2758j3 != null ? c2758j3 : new C2758j3(SystemUtils.UNKNOWN);
        if (b().contains(c2758j3)) {
            new Z1("SHA-256");
            return;
        }
        throw new C2827v1("Unsupported elliptic curve " + c2758j4 + ", must be " + C2852z2.h(b()));
    }

    public abstract Set<C2758j3> b();
}
