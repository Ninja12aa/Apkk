package x9;

import java.io.BufferedReader;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n9.u;

/* loaded from: classes3.dex */
public abstract class p {

    static final class a extends aa.l implements z9.l {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f36175b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ArrayList arrayList) {
            super(1);
            this.f36175b = arrayList;
        }

        public final void a(String str) {
            aa.k.f(str, "it");
            this.f36175b.add(str);
        }

        @Override // z9.l
        public /* bridge */ /* synthetic */ Object j(Object obj) {
            a((String) obj);
            return u.f31761a;
        }
    }

    public static final long a(Reader reader, Writer writer, int i10) {
        aa.k.f(reader, "<this>");
        aa.k.f(writer, "out");
        char[] cArr = new char[i10];
        int read = reader.read(cArr);
        long j10 = 0;
        while (read >= 0) {
            writer.write(cArr, 0, read);
            j10 += read;
            read = reader.read(cArr);
        }
        return j10;
    }

    public static /* synthetic */ long b(Reader reader, Writer writer, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 8192;
        }
        return a(reader, writer, i10);
    }

    public static final void c(Reader reader, z9.l lVar) {
        aa.k.f(reader, "<this>");
        aa.k.f(lVar, "action");
        BufferedReader bufferedReader = reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, 8192);
        try {
            Iterator it = d(bufferedReader).iterator();
            while (it.hasNext()) {
                lVar.j(it.next());
            }
            u uVar = u.f31761a;
            c.a(bufferedReader, null);
        } finally {
        }
    }

    public static final ga.d d(BufferedReader bufferedReader) {
        ga.d d10;
        aa.k.f(bufferedReader, "<this>");
        d10 = ga.j.d(new n(bufferedReader));
        return d10;
    }

    public static final List e(Reader reader) {
        aa.k.f(reader, "<this>");
        ArrayList arrayList = new ArrayList();
        c(reader, new a(arrayList));
        return arrayList;
    }

    public static final String f(Reader reader) {
        aa.k.f(reader, "<this>");
        StringWriter stringWriter = new StringWriter();
        b(reader, stringWriter, 0, 2, null);
        String stringWriter2 = stringWriter.toString();
        aa.k.e(stringWriter2, "buffer.toString()");
        return stringWriter2;
    }
}
