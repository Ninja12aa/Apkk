package com.google.android.gms.internal.measurement;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.datastore.preferences.protobuf.C1443e;
import com.google.common.collect.AbstractC2395t;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Dd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f17362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f17363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f17364c;

    public Dd(List list) {
        List<InterfaceC1700ie> listEmptyList = Collections.emptyList();
        List listEmptyList2 = Collections.emptyList();
        this.f17362a = new HashMap();
        this.f17363b = new HashMap();
        this.f17364c = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC1598ce interfaceC1598ce = (InterfaceC1598ce) it.next();
            if (TextUtils.isEmpty(interfaceC1598ce.zzc())) {
                Log.w("MobStore.FileStorage", "Cannot register backend, name empty");
            } else {
                InterfaceC1598ce interfaceC1598ce2 = (InterfaceC1598ce) this.f17362a.put(interfaceC1598ce.zzc(), interfaceC1598ce);
                if (interfaceC1598ce2 != null) {
                    String canonicalName = interfaceC1598ce2.getClass().getCanonicalName();
                    String canonicalName2 = interfaceC1598ce.getClass().getCanonicalName();
                    throw new IllegalArgumentException(C1443e.o(new StringBuilder(String.valueOf(canonicalName).length() + 30 + String.valueOf(canonicalName2).length()), "Cannot override Backend ", canonicalName, " with ", canonicalName2));
                }
            }
        }
        for (InterfaceC1700ie interfaceC1700ie : listEmptyList) {
            if (TextUtils.isEmpty(interfaceC1700ie.zza())) {
                Log.w("MobStore.FileStorage", "Cannot register transform, name empty");
            } else {
                InterfaceC1700ie interfaceC1700ie2 = (InterfaceC1700ie) this.f17363b.put(interfaceC1700ie.zza(), interfaceC1700ie);
                if (interfaceC1700ie2 != null) {
                    String canonicalName3 = interfaceC1700ie2.getClass().getCanonicalName();
                    String canonicalName4 = interfaceC1700ie.getClass().getCanonicalName();
                    throw new IllegalArgumentException(C1443e.o(new StringBuilder(String.valueOf(canonicalName3).length() + 35 + String.valueOf(canonicalName4).length()), "Cannot to override Transform ", canonicalName3, " with ", canonicalName4));
                }
            }
        }
        this.f17364c.addAll(listEmptyList2);
    }

    public final Cd a(Uri uri) {
        List listP;
        AbstractC2395t.b bVar = AbstractC2395t.f20876b;
        AbstractC2395t.a aVar = new AbstractC2395t.a();
        AbstractC2395t.a aVar2 = new AbstractC2395t.a();
        String encodedFragment = uri.getEncodedFragment();
        if (TextUtils.isEmpty(encodedFragment) || !encodedFragment.startsWith("transform=")) {
            listP = com.google.common.collect.V.f20803e;
        } else {
            String strSubstring = encodedFragment.substring(10);
            com.google.common.base.x xVarA = com.google.common.base.x.b().a();
            strSubstring.getClass();
            listP = AbstractC2395t.p(new com.google.common.base.w(xVarA, strSubstring));
        }
        int size = listP.size();
        for (int i10 = 0; i10 < size; i10++) {
            String str = (String) listP.get(i10);
            Matcher matcher = Yd.f17840a.matcher(str);
            if (!matcher.matches()) {
                throw new IllegalArgumentException("Invalid fragment spec: ".concat(String.valueOf(str)));
            }
            aVar2.e(matcher.group(1));
        }
        com.google.common.collect.V vF = aVar2.f();
        int i11 = vF.f20805d;
        for (int i12 = 0; i12 < i11; i12++) {
            String str2 = (String) vF.get(i12);
            InterfaceC1700ie interfaceC1700ie = (InterfaceC1700ie) this.f17363b.get(str2);
            if (interfaceC1700ie == null) {
                String strValueOf = String.valueOf(uri);
                throw new Td(C1443e.o(new StringBuilder(str2.length() + 40 + strValueOf.length()), "Requested transform isn't registered: ", str2, ": ", strValueOf));
            }
            aVar.e(interfaceC1700ie);
        }
        AbstractC2395t<E> abstractC2395tT = aVar.f().t();
        Bd bd2 = new Bd(null);
        String scheme = uri.getScheme();
        InterfaceC1598ce interfaceC1598ce = (InterfaceC1598ce) this.f17362a.get(scheme);
        if (interfaceC1598ce == null) {
            throw new Td(B.l.k("Requested backend isn't registered: ", scheme));
        }
        bd2.f17309a = interfaceC1598ce;
        bd2.f17311c = this.f17364c;
        bd2.f17310b = abstractC2395tT;
        bd2.f17312d = uri;
        if (!abstractC2395tT.isEmpty()) {
            ArrayList arrayList = new ArrayList(uri.getPathSegments());
            if (!arrayList.isEmpty() && !uri.getPath().endsWith(com.medallia.digital.mobilesdk.W0.f24417c)) {
                String str3 = (String) arrayList.get(arrayList.size() - 1);
                ListIterator listIterator = abstractC2395tT.listIterator(abstractC2395tT.size());
                while (listIterator.hasPrevious()) {
                }
                arrayList.set(arrayList.size() - 1, str3);
                uri = uri.buildUpon().path(TextUtils.join(com.medallia.digital.mobilesdk.W0.f24417c, arrayList)).encodedFragment(null).build();
            }
        }
        bd2.f17313e = uri;
        return new Cd(bd2);
    }
}
