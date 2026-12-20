package ga;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import o9.o;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class l extends k {

    public static final class a implements Iterable, ba.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f28219a;

        public a(d dVar) {
            this.f28219a = dVar;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.f28219a.iterator();
        }
    }

    public static Iterable e(d dVar) {
        aa.k.f(dVar, "<this>");
        return new a(dVar);
    }

    public static d f(d dVar, int i10) {
        aa.k.f(dVar, "<this>");
        if (i10 >= 0) {
            return i10 == 0 ? dVar : dVar instanceof c ? ((c) dVar).a(i10) : new b(dVar, i10);
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    public static final Appendable g(d dVar, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, z9.l lVar) {
        aa.k.f(dVar, "<this>");
        aa.k.f(appendable, "buffer");
        aa.k.f(charSequence, "separator");
        aa.k.f(charSequence2, "prefix");
        aa.k.f(charSequence3, "postfix");
        aa.k.f(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i11 = 0;
        for (Object obj : dVar) {
            i11++;
            if (i11 > 1) {
                appendable.append(charSequence);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            ha.i.a(appendable, obj, lVar);
        }
        if (i10 >= 0 && i11 > i10) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final String h(d dVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, z9.l lVar) {
        aa.k.f(dVar, "<this>");
        aa.k.f(charSequence, "separator");
        aa.k.f(charSequence2, "prefix");
        aa.k.f(charSequence3, "postfix");
        aa.k.f(charSequence4, "truncated");
        String sb2 = ((StringBuilder) g(dVar, new StringBuilder(), charSequence, charSequence2, charSequence3, i10, charSequence4, lVar)).toString();
        aa.k.e(sb2, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb2;
    }

    public static /* synthetic */ String i(d dVar, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, z9.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i11 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i11 & 4) == 0 ? charSequence3 : "";
        int i12 = (i11 & 8) != 0 ? -1 : i10;
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i11 & 32) != 0) {
            lVar = null;
        }
        return h(dVar, charSequence, charSequence5, charSequence6, i12, charSequence7, lVar);
    }

    public static d j(d dVar, z9.l lVar) {
        aa.k.f(dVar, "<this>");
        aa.k.f(lVar, "transform");
        return new m(dVar, lVar);
    }

    public static final Collection k(d dVar, Collection collection) {
        aa.k.f(dVar, "<this>");
        aa.k.f(collection, FirebaseAnalytics.Param.DESTINATION);
        Iterator it = dVar.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
        return collection;
    }

    public static List l(d dVar) {
        aa.k.f(dVar, "<this>");
        return o.m(m(dVar));
    }

    public static final List m(d dVar) {
        aa.k.f(dVar, "<this>");
        return (List) k(dVar, new ArrayList());
    }
}
