package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.load.Key;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class k extends Exception {

    /* renamed from: j, reason: collision with root package name */
    private static final StackTraceElement[] f6319j = new StackTraceElement[0];

    /* renamed from: b, reason: collision with root package name */
    private final List f6320b;

    /* renamed from: e, reason: collision with root package name */
    private Key f6321e;

    /* renamed from: f, reason: collision with root package name */
    private com.bumptech.glide.load.a f6322f;

    /* renamed from: g, reason: collision with root package name */
    private Class f6323g;

    /* renamed from: h, reason: collision with root package name */
    private String f6324h;

    /* renamed from: i, reason: collision with root package name */
    private Exception f6325i;

    public k(String str) {
        this(str, Collections.EMPTY_LIST);
    }

    private void a(Throwable th, List list) {
        if (th instanceof k) {
            Iterator it = ((k) th).e().iterator();
            while (it.hasNext()) {
                a((Throwable) it.next(), list);
            }
        } else if (th != null) {
            list.add(th);
        }
    }

    private static void b(List list, Appendable appendable) {
        try {
            c(list, appendable);
        } catch (IOException e6) {
            throw new RuntimeException(e6);
        }
    }

    private static void c(List list, Appendable appendable) {
        int size = list.size();
        int i6 = 0;
        while (i6 < size) {
            int i7 = i6 + 1;
            appendable.append("Cause (").append(String.valueOf(i7)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th = (Throwable) list.get(i6);
            if (th instanceof k) {
                ((k) th).h(appendable);
            } else {
                d(th, appendable);
            }
            i6 = i7;
        }
    }

    private static void d(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    private void h(Appendable appendable) {
        d(this, appendable);
        b(e(), new a(appendable));
    }

    public List e() {
        return this.f6320b;
    }

    public List f() {
        ArrayList arrayList = new ArrayList();
        a(this, arrayList);
        return arrayList;
    }

    public void g(String str) {
        List f6 = f();
        int size = f6.size();
        int i6 = 0;
        while (i6 < size) {
            StringBuilder sb = new StringBuilder();
            sb.append("Root cause (");
            int i7 = i6 + 1;
            sb.append(i7);
            sb.append(" of ");
            sb.append(size);
            sb.append(")");
            Log.i(str, sb.toString(), (Throwable) f6.get(i6));
            i6 = i7;
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.f6324h);
        String str3 = "";
        if (this.f6323g == null) {
            str = "";
        } else {
            str = ", " + this.f6323g;
        }
        sb.append(str);
        if (this.f6322f == null) {
            str2 = "";
        } else {
            str2 = ", " + this.f6322f;
        }
        sb.append(str2);
        if (this.f6321e != null) {
            str3 = ", " + this.f6321e;
        }
        sb.append(str3);
        List<Throwable> f6 = f();
        if (f6.isEmpty()) {
            return sb.toString();
        }
        if (f6.size() == 1) {
            sb.append("\nThere was 1 root cause:");
        } else {
            sb.append("\nThere were ");
            sb.append(f6.size());
            sb.append(" root causes:");
        }
        for (Throwable th : f6) {
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(Key key, com.bumptech.glide.load.a aVar) {
        j(key, aVar, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(Key key, com.bumptech.glide.load.a aVar, Class cls) {
        this.f6321e = key;
        this.f6322f = aVar;
        this.f6323g = cls;
    }

    public void k(Exception exc) {
        this.f6325i = exc;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    public k(String str, Throwable th) {
        this(str, Collections.singletonList(th));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        h(printStream);
    }

    public k(String str, List list) {
        this.f6324h = str;
        setStackTrace(f6319j);
        this.f6320b = list;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        h(printWriter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements Appendable {

        /* renamed from: b, reason: collision with root package name */
        private final Appendable f6326b;

        /* renamed from: e, reason: collision with root package name */
        private boolean f6327e = true;

        a(Appendable appendable) {
            this.f6326b = appendable;
        }

        private CharSequence a(CharSequence charSequence) {
            if (charSequence == null) {
                return "";
            }
            return charSequence;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c7) {
            if (this.f6327e) {
                this.f6327e = false;
                this.f6326b.append("  ");
            }
            this.f6327e = c7 == '\n';
            this.f6326b.append(c7);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence) {
            CharSequence a7 = a(charSequence);
            return append(a7, 0, a7.length());
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence, int i6, int i7) {
            CharSequence a7 = a(charSequence);
            boolean z6 = false;
            if (this.f6327e) {
                this.f6327e = false;
                this.f6326b.append("  ");
            }
            if (a7.length() > 0 && a7.charAt(i7 - 1) == '\n') {
                z6 = true;
            }
            this.f6327e = z6;
            this.f6326b.append(a7, i6, i7);
            return this;
        }
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }
}
