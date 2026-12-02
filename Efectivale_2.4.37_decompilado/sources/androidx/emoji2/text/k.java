package androidx.emoji2.text;

import android.os.Build;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class k extends SpannableStringBuilder {

    /* renamed from: b, reason: collision with root package name */
    private final Class f3291b;

    /* renamed from: e, reason: collision with root package name */
    private final List f3292e;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a implements TextWatcher, SpanWatcher {

        /* renamed from: b, reason: collision with root package name */
        final Object f3293b;

        /* renamed from: e, reason: collision with root package name */
        private final AtomicInteger f3294e = new AtomicInteger(0);

        a(Object obj) {
            this.f3293b = obj;
        }

        private boolean b(Object obj) {
            return obj instanceof g;
        }

        final void a() {
            this.f3294e.incrementAndGet();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ((TextWatcher) this.f3293b).afterTextChanged(editable);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
            ((TextWatcher) this.f3293b).beforeTextChanged(charSequence, i6, i7, i8);
        }

        final void c() {
            this.f3294e.decrementAndGet();
        }

        @Override // android.text.SpanWatcher
        public void onSpanAdded(Spannable spannable, Object obj, int i6, int i7) {
            if (this.f3294e.get() > 0 && b(obj)) {
                return;
            }
            ((SpanWatcher) this.f3293b).onSpanAdded(spannable, obj, i6, i7);
        }

        @Override // android.text.SpanWatcher
        public void onSpanChanged(Spannable spannable, Object obj, int i6, int i7, int i8, int i9) {
            int i10;
            int i11;
            if (this.f3294e.get() > 0 && b(obj)) {
                return;
            }
            if (Build.VERSION.SDK_INT < 28) {
                if (i6 > i7) {
                    i6 = 0;
                }
                if (i8 > i9) {
                    i10 = i6;
                    i11 = 0;
                    ((SpanWatcher) this.f3293b).onSpanChanged(spannable, obj, i10, i7, i11, i9);
                }
            }
            i10 = i6;
            i11 = i8;
            ((SpanWatcher) this.f3293b).onSpanChanged(spannable, obj, i10, i7, i11, i9);
        }

        @Override // android.text.SpanWatcher
        public void onSpanRemoved(Spannable spannable, Object obj, int i6, int i7) {
            if (this.f3294e.get() > 0 && b(obj)) {
                return;
            }
            ((SpanWatcher) this.f3293b).onSpanRemoved(spannable, obj, i6, i7);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
            ((TextWatcher) this.f3293b).onTextChanged(charSequence, i6, i7, i8);
        }
    }

    k(Class cls, CharSequence charSequence) {
        super(charSequence);
        this.f3292e = new ArrayList();
        androidx.core.util.f.g(cls, "watcherClass cannot be null");
        this.f3291b = cls;
    }

    private void b() {
        for (int i6 = 0; i6 < this.f3292e.size(); i6++) {
            ((a) this.f3292e.get(i6)).a();
        }
    }

    public static k c(Class cls, CharSequence charSequence) {
        return new k(cls, charSequence);
    }

    private void e() {
        for (int i6 = 0; i6 < this.f3292e.size(); i6++) {
            ((a) this.f3292e.get(i6)).onTextChanged(this, 0, length(), length());
        }
    }

    private a f(Object obj) {
        for (int i6 = 0; i6 < this.f3292e.size(); i6++) {
            a aVar = (a) this.f3292e.get(i6);
            if (aVar.f3293b == obj) {
                return aVar;
            }
        }
        return null;
    }

    private boolean g(Class cls) {
        if (this.f3291b == cls) {
            return true;
        }
        return false;
    }

    private boolean h(Object obj) {
        if (obj != null && g(obj.getClass())) {
            return true;
        }
        return false;
    }

    private void i() {
        for (int i6 = 0; i6 < this.f3292e.size(); i6++) {
            ((a) this.f3292e.get(i6)).c();
        }
    }

    public void a() {
        b();
    }

    public void d() {
        i();
        e();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanEnd(Object obj) {
        a f6;
        if (h(obj) && (f6 = f(obj)) != null) {
            obj = f6;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanFlags(Object obj) {
        a f6;
        if (h(obj) && (f6 = f(obj)) != null) {
            obj = f6;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanStart(Object obj) {
        a f6;
        if (h(obj) && (f6 = f(obj)) != null) {
            obj = f6;
        }
        return super.getSpanStart(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public Object[] getSpans(int i6, int i7, Class cls) {
        if (g(cls)) {
            a[] aVarArr = (a[]) super.getSpans(i6, i7, a.class);
            Object[] objArr = (Object[]) Array.newInstance((Class<?>) cls, aVarArr.length);
            for (int i8 = 0; i8 < aVarArr.length; i8++) {
                objArr[i8] = aVarArr[i8].f3293b;
            }
            return objArr;
        }
        return super.getSpans(i6, i7, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int nextSpanTransition(int i6, int i7, Class cls) {
        if (cls == null || g(cls)) {
            cls = a.class;
        }
        return super.nextSpanTransition(i6, i7, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void removeSpan(Object obj) {
        a aVar;
        if (h(obj)) {
            aVar = f(obj);
            if (aVar != null) {
                obj = aVar;
            }
        } else {
            aVar = null;
        }
        super.removeSpan(obj);
        if (aVar != null) {
            this.f3292e.remove(aVar);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void setSpan(Object obj, int i6, int i7, int i8) {
        if (h(obj)) {
            a aVar = new a(obj);
            this.f3292e.add(aVar);
            obj = aVar;
        }
        super.setSpan(obj, i6, i7, i8);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public CharSequence subSequence(int i6, int i7) {
        return new k(this.f3291b, this, i6, i7);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder delete(int i6, int i7) {
        super.delete(i6, i7);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder insert(int i6, CharSequence charSequence) {
        super.insert(i6, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder replace(int i6, int i7, CharSequence charSequence) {
        b();
        super.replace(i6, i7, charSequence);
        i();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder insert(int i6, CharSequence charSequence, int i7, int i8) {
        super.insert(i6, charSequence, i7, i8);
        return this;
    }

    k(Class cls, CharSequence charSequence, int i6, int i7) {
        super(charSequence, i6, i7);
        this.f3292e = new ArrayList();
        androidx.core.util.f.g(cls, "watcherClass cannot be null");
        this.f3291b = cls;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder replace(int i6, int i7, CharSequence charSequence, int i8, int i9) {
        b();
        super.replace(i6, i7, charSequence, i8, i9);
        i();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(char c7) {
        super.append(c7);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(CharSequence charSequence, int i6, int i7) {
        super.append(charSequence, i6, i7);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    public SpannableStringBuilder append(CharSequence charSequence, Object obj, int i6) {
        super.append(charSequence, obj, i6);
        return this;
    }
}
