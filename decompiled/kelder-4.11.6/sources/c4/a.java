package c4;

import G4.i;
import a1.C0611j;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import kotlin.jvm.internal.l;
import r3.InterfaceC1720y;
import u.AbstractC1781v;
import u.o0;

/* loaded from: classes.dex */
public final class a implements InterfaceC1720y {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6549S;

    /* renamed from: T, reason: collision with root package name */
    public int f6550T;

    /* renamed from: U, reason: collision with root package name */
    public Object f6551U;

    public /* synthetic */ a(Object obj, int i5, int i6) {
        this.f6549S = i6;
        this.f6551U = obj;
        this.f6550T = i5;
    }

    public void a(String str, Object... objArr) {
        if (f(4)) {
            if (str == null) {
                str = "null";
            } else if (objArr.length != 0) {
                str = String.format(str, objArr);
            }
            int length = str.length();
            String str2 = (String) this.f6551U;
            if (length <= 1000) {
                Log.d(str2, str);
            } else {
                Log.d(str2, str.substring(0, 1000));
                a(str.substring(1000), new Object[0]);
            }
        }
    }

    public void b(int i5, int i6) {
        int i7 = i6 + i5;
        char[] cArr = (char[]) this.f6551U;
        if (cArr.length <= i7) {
            int i8 = i5 * 2;
            if (i7 < i8) {
                i7 = i8;
            }
            char[] copyOf = Arrays.copyOf(cArr, i7);
            l.e(copyOf, "copyOf(...)");
            this.f6551U = copyOf;
        }
    }

    public void c(String str, Object[] objArr, Throwable th) {
        if (f(2)) {
            if (str == null) {
                str = "null";
            } else if (objArr.length != 0) {
                str = String.format(str, objArr);
            }
            Log.e((String) this.f6551U, str, th);
        }
    }

    @Override // r3.InterfaceC1720y
    public /* synthetic */ ListenableFuture call() {
        return ((o0) this.f6551U).n(this.f6550T);
    }

    public void d(String str, Object... objArr) {
        if (f(2)) {
            if (str == null) {
                str = "null";
            } else if (objArr.length != 0) {
                str = String.format(str, objArr);
            }
            int length = str.length();
            String str2 = (String) this.f6551U;
            if (length <= 1000) {
                Log.i(str2, str);
            } else {
                Log.i(str2, str.substring(0, 1000));
                d(str.substring(1000), new Object[0]);
            }
        }
    }

    public void e() {
        s5.b bVar = s5.b.f11754c;
        char[] array = (char[]) this.f6551U;
        bVar.getClass();
        l.f(array, "array");
        synchronized (bVar) {
            int i5 = bVar.f5756a;
            if (array.length + i5 < s5.a.f11753a) {
                bVar.f5756a = i5 + array.length;
                ((i) bVar.f5757b).addLast(array);
            }
        }
    }

    public boolean f(int i5) {
        return AbstractC1781v.j(this.f6550T) >= AbstractC1781v.j(i5);
    }

    public void g(String str, Object... objArr) {
        if (f(3)) {
            if (str == null) {
                str = "null";
            } else if (objArr.length != 0) {
                str = String.format(str, objArr);
            }
            Log.w((String) this.f6551U, str);
        }
    }

    public void h(String text) {
        l.f(text, "text");
        int length = text.length();
        if (length == 0) {
            return;
        }
        b(this.f6550T, length);
        text.getChars(0, text.length(), (char[]) this.f6551U, this.f6550T);
        this.f6550T += length;
    }

    public String toString() {
        switch (this.f6549S) {
            case 5:
                return new String((char[]) this.f6551U, 0, this.f6550T);
            default:
                return super.toString();
        }
    }

    public a(int i5, int i6) {
        this.f6549S = i6;
        switch (i6) {
            case 3:
                this.f6550T = i5;
                this.f6551U = new HashMap();
                return;
            case 7:
                if (i5 <= 0) {
                    throw new IllegalArgumentException("The max pool size must be > 0");
                }
                this.f6551U = new Object[i5];
                return;
            default:
                this.f6551U = new byte[i5];
                this.f6550T = 0;
                return;
        }
    }

    public a(int i5, C0611j[] c0611jArr) {
        this.f6549S = 2;
        this.f6550T = i5;
        this.f6551U = c0611jArr;
    }

    public a(char c6, int i5) {
        this.f6549S = i5;
        switch (i5) {
            case 6:
                this.f6550T = 1;
                this.f6551U = Collections.singletonList(null);
                break;
        }
    }

    public a(ArrayList arrayList) {
        this.f6549S = 6;
        this.f6550T = 0;
        this.f6551U = arrayList;
    }
}
