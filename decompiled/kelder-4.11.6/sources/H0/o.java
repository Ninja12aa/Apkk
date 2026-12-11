package H0;

import android.text.TextUtils;
import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
public final class o implements n {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1790S;

    /* renamed from: T, reason: collision with root package name */
    public final String f1791T;

    public /* synthetic */ o(String str, int i5) {
        this.f1790S = i5;
        this.f1791T = str;
    }

    public void a(StringBuilder sb, Iterator it) {
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb.append((CharSequence) this.f1791T);
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
        } catch (IOException e6) {
            throw new AssertionError(e6);
        }
    }

    @Override // H0.n
    public boolean f(CharSequence charSequence, int i5, int i6, v vVar) {
        if (!TextUtils.equals(charSequence.subSequence(i5, i6), this.f1791T)) {
            return true;
        }
        vVar.f1820c = (vVar.f1820c & 3) | 4;
        return false;
    }

    public String toString() {
        switch (this.f1790S) {
            case 1:
                return "<" + this.f1791T + '>';
            default:
                return super.toString();
        }
    }

    @Override // H0.n
    public Object b() {
        return this;
    }
}
