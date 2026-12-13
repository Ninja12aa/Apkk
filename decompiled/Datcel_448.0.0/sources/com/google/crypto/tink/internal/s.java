package com.google.crypto.tink.internal;

import a1.C0355g;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final C0355g f10782a = new C0355g(6);

    public static void a(p2.b bVar) {
        C4.f fVar;
        ArrayList arrayList = new ArrayList();
        L4.a aVar = L4.a.f4329b;
        Iterator it = ((ConcurrentHashMap) bVar.f14912b).values().iterator();
        while (it.hasNext()) {
            for (C4.l lVar : (List) it.next()) {
                int ordinal = lVar.f1104d.ordinal();
                if (ordinal == 1) {
                    fVar = C4.f.f1088c;
                } else if (ordinal == 2) {
                    fVar = C4.f.f1089d;
                } else {
                    if (ordinal != 3) {
                        throw new IllegalStateException("Unknown key status");
                    }
                    fVar = C4.f.f1090e;
                }
                String str = lVar.f1107g;
                if (str.startsWith("type.googleapis.com/google.crypto.")) {
                    str = str.substring(34);
                }
                arrayList.add(new L4.b(fVar, lVar.f1106f, str, lVar.f1105e.name()));
            }
        }
        C4.l lVar2 = (C4.l) bVar.f14913c;
        Integer valueOf = lVar2 != null ? Integer.valueOf(lVar2.f1106f) : null;
        if (valueOf != null) {
            try {
                int intValue = valueOf.intValue();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (((L4.b) it2.next()).f4332b == intValue) {
                    }
                }
                throw new GeneralSecurityException("primary key ID is not present in entries");
            } catch (GeneralSecurityException e9) {
                throw new IllegalStateException(e9);
            }
        }
        Collections.unmodifiableList(arrayList);
    }
}
