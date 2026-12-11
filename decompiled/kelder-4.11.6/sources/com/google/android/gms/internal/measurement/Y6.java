package com.google.android.gms.internal.measurement;

import B.AbstractC0020i;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import n3.AbstractC1650a;
import n3.C1653d;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class Y6 {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f7215a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f7216b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f7217c;

    public Y6(ArrayList arrayList) {
        List list = Collections.EMPTY_LIST;
        this.f7215a = new HashMap();
        this.f7216b = new HashMap();
        this.f7217c = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InterfaceC0910n7 interfaceC0910n7 = (InterfaceC0910n7) it.next();
            if (TextUtils.isEmpty(interfaceC0910n7.zzc())) {
                Log.w("MobStore.FileStorage", "Cannot register backend, name empty");
            } else {
                InterfaceC0910n7 interfaceC0910n72 = (InterfaceC0910n7) this.f7215a.put(interfaceC0910n7.zzc(), interfaceC0910n7);
                if (interfaceC0910n72 != null) {
                    String canonicalName = interfaceC0910n72.getClass().getCanonicalName();
                    String canonicalName2 = interfaceC0910n7.getClass().getCanonicalName();
                    StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 30 + String.valueOf(canonicalName2).length());
                    sb.append("Cannot override Backend ");
                    sb.append(canonicalName);
                    sb.append(" with ");
                    sb.append(canonicalName2);
                    throw new IllegalArgumentException(sb.toString());
                }
            }
        }
        Iterator it2 = list.iterator();
        if (it2.hasNext()) {
            throw AbstractC0020i.h(it2);
        }
        this.f7217c.addAll(list);
    }

    public final Object a(Uri uri, X6 x6) {
        return x6.a(b(uri));
    }

    public final W6 b(Uri uri) {
        List list;
        C1653d c1653d = n3.h.f11355T;
        Y2.Q.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        Y2.Q.b(4, "initialCapacity");
        Object[] objArr2 = new Object[4];
        String encodedFragment = uri.getEncodedFragment();
        if (TextUtils.isEmpty(encodedFragment) || !encodedFragment.startsWith("transform=")) {
            list = n3.w.f11380W;
        } else {
            String substring = encodedFragment.substring(10);
            i1.n nVar = new i1.n(7, new m3.b("+".charAt(0)));
            m3.c cVar = m3.c.f10924a;
            E2.j jVar = new E2.j();
            jVar.f1350a = nVar;
            jVar.f1351b = true;
            jVar.f1353d = cVar;
            jVar.f1352c = Integer.MAX_VALUE;
            substring.getClass();
            list = n3.h.p(new m3.i(jVar, substring));
        }
        int size = list.size();
        int i5 = 0;
        int i6 = 0;
        while (i5 < size) {
            String str = (String) list.get(i5);
            Matcher matcher = AbstractC0880k7.f7421a.matcher(str);
            if (!matcher.matches()) {
                throw new IllegalArgumentException("Invalid fragment spec: ".concat(String.valueOf(str)));
            }
            String group = matcher.group(1);
            group.getClass();
            int d4 = AbstractC1650a.d(objArr2.length, i6 + 1);
            if (d4 > objArr2.length) {
                objArr2 = Arrays.copyOf(objArr2, d4);
            }
            objArr2[i6] = group;
            i5++;
            i6++;
        }
        n3.w o6 = n3.h.o(i6, objArr2);
        if (o6.f11382V > 0) {
            String str2 = (String) o6.get(0);
            if (this.f7216b.get(str2) != null) {
                throw new ClassCastException();
            }
            String valueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(str2.length() + 40 + valueOf.length());
            sb.append("Requested transform isn't registered: ");
            sb.append(str2);
            sb.append(": ");
            sb.append(valueOf);
            throw new P4.c(sb.toString());
        }
        n3.h s6 = n3.h.o(0, objArr).s();
        W6 w6 = new W6();
        String scheme = uri.getScheme();
        InterfaceC0910n7 interfaceC0910n7 = (InterfaceC0910n7) this.f7215a.get(scheme);
        if (interfaceC0910n7 == null) {
            throw new P4.c(AbstractC1781v.d("Requested backend isn't registered: ", scheme));
        }
        w6.f7176a = interfaceC0910n7;
        w6.f7178c = this.f7217c;
        w6.f7177b = s6;
        if (!s6.isEmpty()) {
            ArrayList arrayList = new ArrayList(uri.getPathSegments());
            if (!arrayList.isEmpty() && !uri.getPath().endsWith("/")) {
                String str3 = (String) arrayList.get(arrayList.size() - 1);
                ListIterator listIterator = s6.listIterator(s6.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous() != null) {
                        throw new ClassCastException();
                    }
                }
                arrayList.set(arrayList.size() - 1, str3);
                uri = uri.buildUpon().path(TextUtils.join("/", arrayList)).encodedFragment(null).build();
            }
        }
        w6.f7179d = uri;
        W6 w62 = new W6();
        w62.f7176a = w6.f7176a;
        w62.f7177b = w6.f7177b;
        w62.f7178c = w6.f7178c;
        w62.f7179d = w6.f7179d;
        return w62;
    }
}
