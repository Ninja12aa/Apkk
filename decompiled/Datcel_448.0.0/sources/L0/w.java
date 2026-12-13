package L0;

import S0.i0;
import S0.j0;
import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.Arrays;
import java.util.HashSet;
import k.C0891a;
import k.C0892b;
import k.C0893c;
import k.C0894d;
import k.DialogInterfaceC0895e;
import org.apache.tika.fork.ForkServer;
import y0.C1521p;

/* loaded from: classes.dex */
public final class w implements j0, V.q {

    /* renamed from: a, reason: collision with root package name */
    public int f4273a;

    /* renamed from: b, reason: collision with root package name */
    public Object f4274b;

    public /* synthetic */ w(int i9, Object[] objArr) {
        this.f4273a = i9;
        this.f4274b = objArr;
    }

    @Override // S0.j0
    public void a() {
        F0.b bVar = ((O0.s) this.f4274b).f4944y;
        if (bVar != null) {
            throw bVar;
        }
    }

    @Override // V.q
    public boolean b(View view) {
        ((BottomSheetBehavior) this.f4274b).B(this.f4273a);
        return true;
    }

    public void c(long j9) {
        int i9 = this.f4273a;
        long[] jArr = (long[]) this.f4274b;
        if (i9 == jArr.length) {
            this.f4274b = Arrays.copyOf(jArr, i9 * 2);
        }
        long[] jArr2 = (long[]) this.f4274b;
        int i10 = this.f4273a;
        this.f4273a = i10 + 1;
        jArr2[i10] = j9;
    }

    public void d(long[] jArr) {
        int length = this.f4273a + jArr.length;
        long[] jArr2 = (long[]) this.f4274b;
        if (length > jArr2.length) {
            this.f4274b = Arrays.copyOf(jArr2, Math.max(jArr2.length * 2, length));
        }
        System.arraycopy(jArr, 0, (long[]) this.f4274b, this.f4273a, jArr.length);
        this.f4273a = length;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.widget.ListAdapter] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    public DialogInterfaceC0895e e() {
        C0892b c0892b = (C0892b) this.f4274b;
        DialogInterfaceC0895e dialogInterfaceC0895e = new DialogInterfaceC0895e(c0892b.f13519a, this.f4273a);
        View view = c0892b.f13523e;
        C0894d c0894d = dialogInterfaceC0895e.f13564f;
        if (view != null) {
            c0894d.f13560w = view;
        } else {
            CharSequence charSequence = c0892b.f13522d;
            if (charSequence != null) {
                c0894d.f13543d = charSequence;
                TextView textView = c0894d.f13558u;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = c0892b.f13521c;
            if (drawable != null) {
                c0894d.f13556s = drawable;
                ImageView imageView = c0894d.f13557t;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    c0894d.f13557t.setImageDrawable(drawable);
                }
            }
        }
        String str = c0892b.f13524f;
        if (str != null) {
            c0894d.f13544e = str;
            TextView textView2 = c0894d.f13559v;
            if (textView2 != null) {
                textView2.setText(str);
            }
        }
        String str2 = c0892b.f13525g;
        if (str2 != null) {
            c0894d.c(-1, str2, c0892b.f13526h);
        }
        CharSequence charSequence2 = c0892b.f13527i;
        if (charSequence2 != null) {
            c0894d.c(-2, charSequence2, c0892b.f13528j);
        }
        if (c0892b.m != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) c0892b.f13520b.inflate(c0894d.f13534A, (ViewGroup) null);
            int i9 = c0892b.f13532p ? c0894d.f13535B : c0894d.f13536C;
            Object obj = c0892b.m;
            ?? r82 = obj;
            if (obj == null) {
                r82 = new C0893c(c0892b.f13519a, i9, R.id.text1, null);
            }
            c0894d.f13561x = r82;
            c0894d.f13562y = c0892b.f13533q;
            if (c0892b.f13530n != null) {
                alertController$RecycleListView.setOnItemClickListener(new C0891a(c0892b, c0894d));
            }
            if (c0892b.f13532p) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            c0894d.f13545f = alertController$RecycleListView;
        }
        View view2 = c0892b.f13531o;
        if (view2 != null) {
            c0894d.f13546g = view2;
            c0894d.f13547h = false;
        }
        dialogInterfaceC0895e.setCancelable(c0892b.f13529k);
        if (c0892b.f13529k) {
            dialogInterfaceC0895e.setCanceledOnTouchOutside(true);
        }
        dialogInterfaceC0895e.setOnCancelListener(null);
        dialogInterfaceC0895e.setOnDismissListener(null);
        p.m mVar = c0892b.l;
        if (mVar != null) {
            dialogInterfaceC0895e.setOnKeyListener(mVar);
        }
        return dialogInterfaceC0895e;
    }

    @Override // S0.j0
    public boolean f() {
        O0.s sVar = (O0.s) this.f4274b;
        if (sVar.f4927D) {
            return false;
        }
        O0.r rVar = (O0.r) sVar.f4937e.get(this.f4273a);
        return rVar.f4920c.u(rVar.f4921d);
    }

    @Override // S0.j0
    public int g(A0.l lVar, B0.g gVar, int i9) {
        O0.s sVar = (O0.s) this.f4274b;
        if (sVar.f4927D) {
            return -3;
        }
        O0.r rVar = (O0.r) sVar.f4937e.get(this.f4273a);
        return rVar.f4920c.z(lVar, gVar, i9, rVar.f4921d);
    }

    @Override // S0.j0
    public int h(long j9) {
        O0.s sVar = (O0.s) this.f4274b;
        if (sVar.f4927D) {
            return -3;
        }
        O0.r rVar = (O0.r) sVar.f4937e.get(this.f4273a);
        i0 i0Var = rVar.f4920c;
        int s5 = i0Var.s(j9, rVar.f4921d);
        i0Var.E(s5);
        return s5;
    }

    public long i(int i9) {
        if (i9 >= 0 && i9 < this.f4273a) {
            return ((long[]) this.f4274b)[i9];
        }
        StringBuilder k2 = U4.e.k("Invalid index ", i9, ", size is ");
        k2.append(this.f4273a);
        throw new IndexOutOfBoundsException(k2.toString());
    }

    public void j(String str, int i9, String str2) {
        if (B.j.d(i9) >= B.j.d(this.f4273a)) {
            HashSet hashSet = (HashSet) this.f4274b;
            if (hashSet == null || B.j.d(i9) > 0 || hashSet.contains(str)) {
                int d4 = B.j.d(i9);
                if (d4 == 0) {
                    Log.d(str, str2);
                    return;
                }
                if (d4 == 1) {
                    Log.i(str, str2);
                } else if (d4 == 2) {
                    Log.w(str, str2);
                } else {
                    if (d4 != 3) {
                        throw new RuntimeException("Should not reach here!");
                    }
                    Log.e(str, str2);
                }
            }
        }
    }

    public long k(a1.n nVar) {
        C1521p c1521p = (C1521p) this.f4274b;
        int i9 = 0;
        nVar.t(c1521p.f17717a, 0, 1, false);
        int i10 = c1521p.f17717a[0] & ForkServer.ERROR;
        if (i10 == 0) {
            return Long.MIN_VALUE;
        }
        int i11 = 128;
        int i12 = 0;
        while ((i10 & i11) == 0) {
            i11 >>= 1;
            i12++;
        }
        int i13 = i10 & (~i11);
        nVar.t(c1521p.f17717a, 1, i12, false);
        while (i9 < i12) {
            i9++;
            i13 = (c1521p.f17717a[i9] & ForkServer.ERROR) + (i13 << 8);
        }
        this.f4273a = i12 + 1 + this.f4273a;
        return i13;
    }

    public /* synthetic */ w(Object obj, int i9) {
        this.f4274b = obj;
        this.f4273a = i9;
    }

    public w(int i9, int i10) {
        switch (i10) {
            case 13:
                this.f4274b = new long[i9];
                break;
            default:
                this.f4274b = null;
                this.f4273a = i9;
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w(int i9, byte b9) {
        this(32, 13);
        switch (i9) {
            case 13:
                break;
            default:
                this.f4274b = new C1521p(8);
                break;
        }
    }

    public w(int i9, D0.j jVar) {
        this.f4273a = i9;
        this.f4274b = new D0.j[]{jVar};
    }

    public w(Context context) {
        this(context, DialogInterfaceC0895e.h(context, 0));
    }

    public w(Context context, int i9) {
        this.f4274b = new C0892b(new ContextThemeWrapper(context, DialogInterfaceC0895e.h(context, i9)));
        this.f4273a = i9;
    }
}
