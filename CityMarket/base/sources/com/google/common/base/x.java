package com.google.common.base;

import java.util.Iterator;

/* JADX INFO: compiled from: Splitter.java */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2366c f20543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f20544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f20545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20546d;

    /* JADX INFO: compiled from: Splitter.java */
    public static abstract class a extends AbstractIterator<String> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final CharSequence f20547c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AbstractC2366c f20548d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f20549e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f20550f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f20551g;

        public a(x xVar, CharSequence charSequence) {
            this.f20548d = xVar.f20543a;
            this.f20549e = xVar.f20544b;
            this.f20551g = xVar.f20546d;
            this.f20547c = charSequence;
        }

        @Override // com.google.common.base.AbstractIterator
        public final String a() {
            AbstractC2366c abstractC2366c;
            int i10 = this.f20550f;
            while (true) {
                int i11 = this.f20550f;
                if (i11 == -1) {
                    this.f20502a = AbstractIterator.State.DONE;
                    return null;
                }
                int iD = d(i11);
                CharSequence charSequence = this.f20547c;
                if (iD == -1) {
                    iD = charSequence.length();
                    this.f20550f = -1;
                } else {
                    this.f20550f = b(iD);
                }
                int i12 = this.f20550f;
                if (i12 == i10) {
                    int i13 = i12 + 1;
                    this.f20550f = i13;
                    if (i13 > charSequence.length()) {
                        this.f20550f = -1;
                    }
                } else {
                    while (true) {
                        abstractC2366c = this.f20548d;
                        if (i10 >= iD || !abstractC2366c.c(charSequence.charAt(i10))) {
                            break;
                        }
                        i10++;
                    }
                    while (iD > i10 && abstractC2366c.c(charSequence.charAt(iD - 1))) {
                        iD--;
                    }
                    if (!this.f20549e || i10 != iD) {
                        int i14 = this.f20551g;
                        if (i14 == 1) {
                            iD = charSequence.length();
                            this.f20550f = -1;
                            while (iD > i10 && abstractC2366c.c(charSequence.charAt(iD - 1))) {
                                iD--;
                            }
                        } else {
                            this.f20551g = i14 - 1;
                        }
                        return charSequence.subSequence(i10, iD).toString();
                    }
                    i10 = this.f20550f;
                }
            }
        }

        public abstract int b(int i10);

        public abstract int d(int i10);
    }

    /* JADX INFO: compiled from: Splitter.java */
    public interface b {
        Iterator<String> a(x xVar, CharSequence charSequence);
    }

    private x(b bVar) {
        this(bVar, false, AbstractC2366c.e.f20521b, Integer.MAX_VALUE);
    }

    private x(b bVar, boolean z10, AbstractC2366c abstractC2366c, int i10) {
        this.f20545c = bVar;
        this.f20544b = z10;
        this.f20543a = abstractC2366c;
        this.f20546d = i10;
    }

    public static x b() {
        return new x(new v(new AbstractC2366c.C0232c("+".charAt(0))));
    }

    public final x a() {
        return new x(this.f20545c, true, this.f20543a, this.f20546d);
    }
}
