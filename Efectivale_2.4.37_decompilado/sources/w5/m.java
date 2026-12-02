package w5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.DropTakeSequence;
import kotlin.sequences.Sequence;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class m extends l {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements Iterable, KMappedMarker {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Sequence f15404b;

        public a(Sequence sequence) {
            this.f15404b = sequence;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.f15404b.iterator();
        }
    }

    public static Iterable h(Sequence sequence) {
        s5.h.f(sequence, "<this>");
        return new a(sequence);
    }

    public static Sequence i(Sequence sequence, int i6) {
        s5.h.f(sequence, "<this>");
        if (i6 >= 0) {
            if (i6 == 0) {
                return sequence;
            }
            if (sequence instanceof DropTakeSequence) {
                return ((DropTakeSequence) sequence).a(i6);
            }
            return new b(sequence, i6);
        }
        throw new IllegalArgumentException(("Requested element count " + i6 + " is less than zero.").toString());
    }

    public static final Appendable j(Sequence sequence, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i6, CharSequence charSequence4, Function1 function1) {
        s5.h.f(sequence, "<this>");
        s5.h.f(appendable, "buffer");
        s5.h.f(charSequence, "separator");
        s5.h.f(charSequence2, "prefix");
        s5.h.f(charSequence3, "postfix");
        s5.h.f(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i7 = 0;
        for (Object obj : sequence) {
            i7++;
            if (i7 > 1) {
                appendable.append(charSequence);
            }
            if (i6 >= 0 && i7 > i6) {
                break;
            }
            kotlin.text.l.a(appendable, obj, function1);
        }
        if (i6 >= 0 && i7 > i6) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final String k(Sequence sequence, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i6, CharSequence charSequence4, Function1 function1) {
        s5.h.f(sequence, "<this>");
        s5.h.f(charSequence, "separator");
        s5.h.f(charSequence2, "prefix");
        s5.h.f(charSequence3, "postfix");
        s5.h.f(charSequence4, "truncated");
        return ((StringBuilder) j(sequence, new StringBuilder(), charSequence, charSequence2, charSequence3, i6, charSequence4, function1)).toString();
    }

    public static /* synthetic */ String l(Sequence sequence, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i6, CharSequence charSequence4, Function1 function1, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i7 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i7 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i7 & 8) != 0) {
            i6 = -1;
        }
        if ((i7 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i7 & 32) != 0) {
            function1 = null;
        }
        CharSequence charSequence5 = charSequence4;
        Function1 function12 = function1;
        return k(sequence, charSequence, charSequence2, charSequence3, i6, charSequence5, function12);
    }

    public static Sequence m(Sequence sequence, Function1 function1) {
        s5.h.f(sequence, "<this>");
        s5.h.f(function1, "transform");
        return new n(sequence, function1);
    }

    public static List n(Sequence sequence) {
        s5.h.f(sequence, "<this>");
        Iterator it = sequence.iterator();
        if (!it.hasNext()) {
            return kotlin.collections.m.j();
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return kotlin.collections.m.d(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
