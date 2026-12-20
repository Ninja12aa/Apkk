package androidx.emoji2.text;

import A0.l;
import U0.i;
import android.graphics.Typeface;
import android.os.Trace;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import java.nio.MappedByteBuffer;

/* JADX INFO: compiled from: MetadataRepo.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final V0.b f14890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final char[] f14891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final a f14892c = new a(1024);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Typeface f14893d;

    /* JADX INFO: compiled from: MetadataRepo.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparseArray<a> f14894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public i f14895b;

        private a() {
            this(1);
        }

        public a(int i10) {
            this.f14894a = new SparseArray<>(i10);
        }

        public final void a(@NonNull i iVar, int i10, int i11) {
            int iA = iVar.a(i10);
            SparseArray<a> sparseArray = this.f14894a;
            a aVar = sparseArray == null ? null : sparseArray.get(iA);
            if (aVar == null) {
                aVar = new a();
                sparseArray.put(iVar.a(i10), aVar);
            }
            if (i11 > i10) {
                aVar.a(iVar, i10 + 1, i11);
            } else {
                aVar.f14895b = iVar;
            }
        }
    }

    private h(@NonNull Typeface typeface, @NonNull V0.b bVar) {
        int i10;
        int i11;
        this.f14893d = typeface;
        this.f14890a = bVar;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i12 = iA + bVar.f8416a;
            i10 = bVar.f8417b.getInt(bVar.f8417b.getInt(i12) + i12);
        } else {
            i10 = 0;
        }
        this.f14891b = new char[i10 * 2];
        int iA2 = bVar.a(6);
        if (iA2 != 0) {
            int i13 = iA2 + bVar.f8416a;
            i11 = bVar.f8417b.getInt(bVar.f8417b.getInt(i13) + i13);
        } else {
            i11 = 0;
        }
        for (int i14 = 0; i14 < i11; i14++) {
            i iVar = new i(this, i14);
            V0.a aVarC = iVar.c();
            int iA3 = aVarC.a(4);
            Character.toChars(iA3 != 0 ? aVarC.f8417b.getInt(iA3 + aVarC.f8416a) : 0, this.f14891b, i14 * 2);
            D0.f.a("invalid metadata codepoint length", iVar.b() > 0);
            this.f14892c.a(iVar, 0, iVar.b() - 1);
        }
    }

    @NonNull
    public static h a(@NonNull Typeface typeface, @NonNull MappedByteBuffer mappedByteBuffer) {
        try {
            int i10 = l.f77a;
            Trace.beginSection("EmojiCompat.MetadataRepo.create");
            return new h(typeface, U0.g.a(mappedByteBuffer));
        } finally {
            int i11 = l.f77a;
            Trace.endSection();
        }
    }
}
