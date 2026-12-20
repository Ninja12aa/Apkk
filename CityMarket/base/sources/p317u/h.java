package p317u;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import androidx.lifecycle.A;
import com.citymarket.nuevaapp.R;

/* JADX INFO: compiled from: BiometricFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements A<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f36397a;

    public h(e eVar) {
        this.f36397a = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    /* JADX WARN: Code duplicated, block: B:24:0x004b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x006a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0071  */
    /* JADX WARN: Code duplicated, block: B:38:0x0075  */
    /* JADX WARN: Code duplicated, block: B:40:0x0085  */
    /* JADX WARN: Code duplicated, block: B:42:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x009f  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a9 A[LOOP:0: B:46:0x009d->B:50:0x00a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x00af  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x008b A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:58:0x00bd, please report this as an issue */
    @Override // androidx.lifecycle.A
    public final void a(d dVar) {
        boolean zI;
        CharSequence charSequenceA;
        Context context;
        int i10;
        String str;
        String[] stringArray;
        int length;
        int i11;
        boolean z10;
        int i12;
        d dVar2 = dVar;
        if (dVar2 != null) {
            e eVar = this.f36397a;
            eVar.getClass();
            int i13 = dVar2.f36384a;
            switch (i13) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                    break;
                case 6:
                default:
                    i13 = 8;
                    break;
            }
            Context context2 = eVar.getContext();
            int i14 = Build.VERSION.SDK_INT;
            if (i14 >= 29 || (!(i13 == 7 || i13 == 9) || context2 == null)) {
                zI = eVar.i();
                charSequenceA = dVar2.f36385b;
                if (zI) {
                    if (charSequenceA == null) {
                        charSequenceA = v.a(eVar.getContext(), i13);
                    }
                    if (i13 == 5) {
                        i12 = eVar.f36387b.f36441j;
                        if (i12 != 0 || i12 == 3) {
                            eVar.l(i13, charSequenceA);
                        }
                        eVar.f();
                    } else {
                        if (eVar.f36387b.f36452u) {
                            eVar.k(i13, charSequenceA);
                        } else {
                            eVar.n(charSequenceA);
                            Handler handler = eVar.f36386a;
                            n nVar = new n(eVar, i13, charSequenceA);
                            context = eVar.getContext();
                            if (context != null) {
                                str = Build.MODEL;
                                if (i14 == 28 || str == null) {
                                    z10 = false;
                                } else {
                                    stringArray = context.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes);
                                    length = stringArray.length;
                                    i11 = 0;
                                    while (true) {
                                        if (i11 < length) {
                                            z10 = false;
                                        } else if (str.startsWith(stringArray[i11])) {
                                            z10 = true;
                                        } else {
                                            i11++;
                                        }
                                    }
                                }
                                i10 = z10 ? 0 : 2000;
                            }
                            handler.postDelayed(nVar, i10);
                        }
                        eVar.f36387b.f36452u = true;
                    }
                } else {
                    if (charSequenceA == null) {
                        charSequenceA = eVar.getString(R.string.default_error_msg) + " " + i13;
                    }
                    eVar.k(i13, charSequenceA);
                }
            } else {
                KeyguardManager keyguardManagerA = A.a(context2);
                if ((keyguardManagerA == null ? false : A.b(keyguardManagerA)) && c.a(eVar.f36387b.d())) {
                    eVar.j();
                } else {
                    zI = eVar.i();
                    charSequenceA = dVar2.f36385b;
                    if (zI) {
                        if (charSequenceA == null) {
                            charSequenceA = v.a(eVar.getContext(), i13);
                        }
                        if (i13 == 5) {
                            i12 = eVar.f36387b.f36441j;
                            if (i12 != 0) {
                                eVar.l(i13, charSequenceA);
                            } else {
                                eVar.l(i13, charSequenceA);
                            }
                            eVar.f();
                        } else {
                            if (eVar.f36387b.f36452u) {
                                eVar.k(i13, charSequenceA);
                            } else {
                                eVar.n(charSequenceA);
                                Handler handler2 = eVar.f36386a;
                                n nVar2 = new n(eVar, i13, charSequenceA);
                                context = eVar.getContext();
                                if (context != null) {
                                    str = Build.MODEL;
                                    if (i14 == 28) {
                                        z10 = false;
                                    } else {
                                        stringArray = context.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes);
                                        length = stringArray.length;
                                        i11 = 0;
                                        while (true) {
                                            if (i11 < length) {
                                                z10 = false;
                                            } else if (str.startsWith(stringArray[i11])) {
                                                z10 = true;
                                            } else {
                                                i11++;
                                            }
                                        }
                                    }
                                    if (z10) {
                                    }
                                }
                                handler2.postDelayed(nVar2, i10);
                            }
                            eVar.f36387b.f36452u = true;
                        }
                    } else {
                        if (charSequenceA == null) {
                            charSequenceA = eVar.getString(R.string.default_error_msg) + " " + i13;
                        }
                        eVar.k(i13, charSequenceA);
                    }
                }
            }
            eVar.f36387b.f(null);
        }
    }
}
