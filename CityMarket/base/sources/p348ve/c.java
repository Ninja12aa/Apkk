package p348ve;

import Be.f;
import Be.g;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.e;
import kotlin.q;
import kotlinx.coroutines.selects.TrySelectDetailedResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.p;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.P;
import p174kotlin.text.StringsKt;
import p183l7.i;
import p203md.n;
import p316te.C3287k;
import p316te.C3289l;
import p316te.InterfaceC3285j;
import p316te.J;
import p316te.Z0;
import p363we.C3329i;
import p395ye.A;
import p395ye.AbstractC3390c;
import p395ye.B;
import p395ye.C;
import p395ye.C3389b;
import p395ye.I;
import p395ye.k;
import p395ye.v;
import p395ye.z;

/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0004ê\u0001ë\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\"\b\u0002\u0010\u0005\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\b¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00028\u0000H\u0096@¢\u0006\u0002\u0010\"J\u0016\u0010#\u001a\u00020\u00072\u0006\u0010!\u001a\u00028\u0000H\u0082@¢\u0006\u0002\u0010\"J4\u0010$\u001a\u00020\u00072\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010!\u001a\u00028\u00002\u0006\u0010'\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u0010(J\"\u0010)\u001a\u00020\u0007*\u00020*2\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010&\u001a\u00020\u0004H\u0002J#\u0010+\u001a\u00020\u00072\u0006\u0010!\u001a\u00028\u00002\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00070-H\u0002¢\u0006\u0002\u0010.J\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020\u0007002\u0006\u0010!\u001a\u00028\u0000H\u0016¢\u0006\u0004\b1\u00102J\u0018\u00103\u001a\u00020\u00192\u0006\u0010!\u001a\u00028\u0000H\u0090@¢\u0006\u0004\b4\u0010\"Jê\u0001\u00105\u001a\u0002H6\"\u0004\b\u0001\u001062\u0006\u0010!\u001a\u00028\u00002\b\u00107\u001a\u0004\u0018\u0001082\f\u00109\u001a\b\u0012\u0004\u0012\u0002H60:2<\u0010;\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u001d¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(?\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(@\u0012\u0004\u0012\u0002H60<2\f\u0010A\u001a\b\u0012\u0004\u0012\u0002H60:2h\b\u0002\u0010B\u001ab\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u001d¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(?\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(@\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(!\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b('\u0012\u0004\u0012\u0002H60CH\u0084\b¢\u0006\u0002\u0010DJX\u0010E\u001a\u00020\u00072\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010!\u001a\u00028\u00002\u0006\u0010'\u001a\u00020\u00102\u0006\u00107\u001a\u00020*2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00070:2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00070:H\u0082\b¢\u0006\u0002\u0010FJE\u0010G\u001a\u00020\u00042\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010!\u001a\u00028\u00002\u0006\u0010'\u001a\u00020\u00102\b\u00107\u001a\u0004\u0018\u0001082\u0006\u0010H\u001a\u00020\u0019H\u0002¢\u0006\u0002\u0010IJE\u0010J\u001a\u00020\u00042\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010!\u001a\u00028\u00002\u0006\u0010'\u001a\u00020\u00102\b\u00107\u001a\u0004\u0018\u0001082\u0006\u0010H\u001a\u00020\u0019H\u0002¢\u0006\u0002\u0010IJ\u0010\u0010K\u001a\u00020\u00192\u0006\u0010L\u001a\u00020\u0010H\u0003J\u0010\u0010M\u001a\u00020\u00192\u0006\u0010N\u001a\u00020\u0010H\u0002J\r\u0010K\u001a\u00020\u0019H\u0010¢\u0006\u0002\bOJ\u0019\u0010P\u001a\u00020\u0019*\u0002082\u0006\u0010!\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010QJ\b\u0010R\u001a\u00020\u0007H\u0014J\b\u0010S\u001a\u00020\u0007H\u0014J\u000e\u0010T\u001a\u00028\u0000H\u0096@¢\u0006\u0002\u0010UJ,\u0010V\u001a\u00028\u00002\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u0010XJ\"\u0010Y\u001a\u00020\u0007*\u00020*2\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010&\u001a\u00020\u0004H\u0002J\u0016\u0010Z\u001a\u00020\u00072\f\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0002J\u0016\u0010[\u001a\b\u0012\u0004\u0012\u00028\u000000H\u0096@¢\u0006\u0004\b\\\u0010UJ4\u0010]\u001a\b\u0012\u0004\u0012\u00028\u0000002\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b^\u0010XJ\u001c\u0010_\u001a\u00020\u00072\u0012\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u0000000-H\u0002J\u0015\u0010`\u001a\b\u0012\u0004\u0012\u00028\u000000H\u0016¢\u0006\u0004\ba\u0010bJ\u0010\u0010c\u001a\u00020\u00072\u0006\u0010d\u001a\u00020\u0010H\u0004J÷\u0001\u0010e\u001a\u0002H6\"\u0004\b\u0001\u001062\b\u00107\u001a\u0004\u0018\u0001082!\u0010f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(!\u0012\u0004\u0012\u0002H60\u00062Q\u0010;\u001aM\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u001d¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(?\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(@\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(W\u0012\u0004\u0012\u0002H60g2\f\u0010A\u001a\b\u0012\u0004\u0012\u0002H60:2S\b\u0002\u0010B\u001aM\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u001d¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(?\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(@\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(W\u0012\u0004\u0012\u0002H60gH\u0082\b¢\u0006\u0002\u0010hJ`\u0010i\u001a\u00020\u00072\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u00102\u0006\u00107\u001a\u00020*2!\u0010f\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00070:H\u0082\bJ2\u0010j\u001a\u0004\u0018\u0001082\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u00102\b\u00107\u001a\u0004\u0018\u000108H\u0002J2\u0010k\u001a\u0004\u0018\u0001082\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010W\u001a\u00020\u00102\b\u00107\u001a\u0004\u0018\u000108H\u0002J\"\u0010l\u001a\u00020\u0019*\u0002082\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010&\u001a\u00020\u0004H\u0002J\b\u0010m\u001a\u00020\u0007H\u0002J&\u0010n\u001a\u00020\u00192\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010o\u001a\u00020\u0010H\u0002J&\u0010p\u001a\u00020\u00192\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010o\u001a\u00020\u0010H\u0002J\u0012\u0010q\u001a\u00020\u00072\b\b\u0002\u0010r\u001a\u00020\u0010H\u0002J\u0015\u0010s\u001a\u00020\u00072\u0006\u0010t\u001a\u00020\u0010H\u0000¢\u0006\u0002\buJ\u001e\u0010|\u001a\u00020\u00072\n\u0010}\u001a\u0006\u0012\u0002\b\u00030~2\b\u0010!\u001a\u0004\u0018\u000108H\u0014J\"\u0010\u007f\u001a\u00020\u00072\u0006\u0010!\u001a\u00028\u00002\n\u0010}\u001a\u0006\u0012\u0002\b\u00030~H\u0002¢\u0006\u0003\u0010\u0080\u0001J!\u0010\u0081\u0001\u001a\u0004\u0018\u0001082\t\u0010\u0082\u0001\u001a\u0004\u0018\u0001082\t\u0010\u0083\u0001\u001a\u0004\u0018\u000108H\u0002J \u0010\u008f\u0001\u001a\u00020\u00072\n\u0010}\u001a\u0006\u0012\u0002\b\u00030~2\t\u0010\u0082\u0001\u001a\u0004\u0018\u000108H\u0002J\u0015\u0010\u0090\u0001\u001a\u00020\u00072\n\u0010}\u001a\u0006\u0012\u0002\b\u00030~H\u0002J!\u0010\u0091\u0001\u001a\u0004\u0018\u0001082\t\u0010\u0082\u0001\u001a\u0004\u0018\u0001082\t\u0010\u0083\u0001\u001a\u0004\u0018\u000108H\u0002J!\u0010\u0092\u0001\u001a\u0004\u0018\u0001082\t\u0010\u0082\u0001\u001a\u0004\u0018\u0001082\t\u0010\u0083\u0001\u001a\u0004\u0018\u000108H\u0002J!\u0010\u0093\u0001\u001a\u0004\u0018\u0001082\t\u0010\u0082\u0001\u001a\u0004\u0018\u0001082\t\u0010\u0083\u0001\u001a\u0004\u0018\u000108H\u0002J\u0011\u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u009c\u0001H\u0096\u0002J\t\u0010¦\u0001\u001a\u00020\u0007H\u0014J\u0015\u0010§\u0001\u001a\u00020\u00192\n\u0010¨\u0001\u001a\u0005\u0018\u00010\u0097\u0001H\u0016J\u0013\u0010©\u0001\u001a\u00020\u00192\n\u0010¨\u0001\u001a\u0005\u0018\u00010\u0097\u0001J\u0007\u0010©\u0001\u001a\u00020\u0007J \u0010©\u0001\u001a\u00020\u00072\u0011\u0010¨\u0001\u001a\f\u0018\u00010ª\u0001j\u0005\u0018\u0001`«\u0001¢\u0006\u0003\u0010¬\u0001J\u001b\u0010\u00ad\u0001\u001a\u00020\u00192\n\u0010¨\u0001\u001a\u0005\u0018\u00010\u0097\u0001H\u0010¢\u0006\u0003\b®\u0001J\u001e\u0010¯\u0001\u001a\u00020\u00192\n\u0010¨\u0001\u001a\u0005\u0018\u00010\u0097\u00012\u0007\u0010©\u0001\u001a\u00020\u0019H\u0014J\t\u0010°\u0001\u001a\u00020\u0007H\u0002J1\u0010±\u0001\u001a\u00020\u00072&\u0010²\u0001\u001a!\u0012\u0017\u0012\u0015\u0018\u00010\u0097\u0001¢\u0006\r\b=\u0012\t\b>\u0012\u0005\b\b(¨\u0001\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\t\u0010³\u0001\u001a\u00020\u0007H\u0002J\t\u0010´\u0001\u001a\u00020\u0007H\u0002J\t\u0010µ\u0001\u001a\u00020\u0007H\u0002J\t\u0010¶\u0001\u001a\u00020\u0007H\u0002J\u0018\u0010¸\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0007\u0010¹\u0001\u001a\u00020\u0010H\u0002J\u0012\u0010º\u0001\u001a\u00020\u00072\u0007\u0010¹\u0001\u001a\u00020\u0010H\u0002J\u000f\u0010»\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0002J\u0018\u0010¼\u0001\u001a\u00020\u00102\r\u0010½\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0002J\u0018\u0010¾\u0001\u001a\u00020\u00072\r\u0010½\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0002J \u0010¿\u0001\u001a\u00020\u00072\r\u0010½\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\r\u0010À\u0001\u001a\u00020\u0007*\u00020*H\u0002J\r\u0010Á\u0001\u001a\u00020\u0007*\u00020*H\u0002J\u0016\u0010Â\u0001\u001a\u00020\u0007*\u00020*2\u0007\u0010Ã\u0001\u001a\u00020\u0019H\u0002J\u001b\u0010Ë\u0001\u001a\u00020\u00192\u0007\u0010Ì\u0001\u001a\u00020\u00102\u0007\u0010È\u0001\u001a\u00020\u0019H\u0002J\u000f\u0010Ï\u0001\u001a\u00020\u0019H\u0000¢\u0006\u0003\bÐ\u0001J'\u0010Ñ\u0001\u001a\u00020\u00192\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010t\u001a\u00020\u0010H\u0002J)\u0010Ò\u0001\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d2\u0007\u0010Ó\u0001\u001a\u00020\u00102\r\u0010Ô\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0002J)\u0010Õ\u0001\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d2\u0007\u0010Ó\u0001\u001a\u00020\u00102\r\u0010Ô\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0002J2\u0010Ö\u0001\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d2\u0007\u0010Ó\u0001\u001a\u00020\u00102\r\u0010Ô\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0007\u0010×\u0001\u001a\u00020\u0010H\u0002J!\u0010Ø\u0001\u001a\u00020\u00072\u0007\u0010Ó\u0001\u001a\u00020\u00102\r\u0010Ô\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0002J\u0012\u0010Ù\u0001\u001a\u00020\u00072\u0007\u0010Ú\u0001\u001a\u00020\u0010H\u0002J\u0012\u0010Û\u0001\u001a\u00020\u00072\u0007\u0010Ú\u0001\u001a\u00020\u0010H\u0002J\n\u0010Ü\u0001\u001a\u00030Ý\u0001H\u0016J\u0010\u0010Þ\u0001\u001a\u00030Ý\u0001H\u0000¢\u0006\u0003\bß\u0001J\u0007\u0010à\u0001\u001a\u00020\u0007Js\u0010á\u0001\u001aR\u0012\u0015\u0012\u00130\u0097\u0001¢\u0006\r\b=\u0012\t\b>\u0012\u0005\b\b(¨\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u000000¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(!\u0012\u0015\u0012\u00130\u0098\u0001¢\u0006\r\b=\u0012\t\b>\u0012\u0005\b\b(ã\u0001\u0012\u0004\u0012\u00020\u00070â\u0001*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00028\u0000`\bH\u0002J4\u0010ä\u0001\u001a\u00020\u00072\b\u0010¨\u0001\u001a\u00030\u0097\u00012\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u0000002\b\u0010ã\u0001\u001a\u00030\u0098\u0001H\u0002¢\u0006\u0006\bå\u0001\u0010æ\u0001JM\u0010ç\u0001\u001a\u001e\u0012\u0005\u0012\u00030\u0097\u0001\u0012\u0006\u0012\u0004\u0018\u000108\u0012\u0005\u0012\u00030\u0098\u0001\u0012\u0004\u0012\u00020\u00070g*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00028\u0000`\b2\u0006\u0010!\u001a\u00028\u0000H\u0002¢\u0006\u0003\u0010è\u0001Jm\u0010ç\u0001\u001aL\u0012\u0015\u0012\u00130\u0097\u0001¢\u0006\r\b=\u0012\t\b>\u0012\u0005\b\b(¨\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(!\u0012\u0015\u0012\u00130\u0098\u0001¢\u0006\r\b=\u0012\t\b>\u0012\u0005\b\b(ã\u0001\u0012\u0004\u0012\u00020\u00070â\u0001*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00028\u0000`\bH\u0002J+\u0010é\u0001\u001a\u00020\u00072\b\u0010¨\u0001\u001a\u00030\u0097\u00012\u0006\u0010!\u001a\u00028\u00002\b\u0010ã\u0001\u001a\u00030\u0098\u0001H\u0002¢\u0006\u0003\u0010æ\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0005\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\b8\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\t\u0010\u000b\u001a\u00020\fX\u0082\u0004R\t\u0010\r\u001a\u00020\fX\u0082\u0004R\t\u0010\u000e\u001a\u00020\fX\u0082\u0004R\u0014\u0010\u000f\u001a\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\t\u0010\u0017\u001a\u00020\fX\u0082\u0004R\u0014\u0010\u0018\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001aR\u0015\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001d0\u001cX\u0082\u0004R\u0015\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001d0\u001cX\u0082\u0004R\u0015\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001d0\u001cX\u0082\u0004R,\u0010v\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000w8VX\u0096\u0004¢\u0006\f\u0012\u0004\bx\u0010y\u001a\u0004\bz\u0010{R%\u0010\u0084\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0085\u00018VX\u0096\u0004¢\u0006\u000f\u0012\u0005\b\u0086\u0001\u0010y\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R+\u0010\u0089\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u0000000\u0085\u00018VX\u0096\u0004¢\u0006\u000f\u0012\u0005\b\u008a\u0001\u0010y\u001a\u0006\b\u008b\u0001\u0010\u0088\u0001R'\u0010\u008c\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0085\u00018VX\u0096\u0004¢\u0006\u000f\u0012\u0005\b\u008d\u0001\u0010y\u001a\u0006\b\u008e\u0001\u0010\u0088\u0001R\u008a\u0001\u0010\u0094\u0001\u001av\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030~¢\u0006\f\b=\u0012\b\b>\u0012\u0004\b\b(}\u0012\u0016\u0012\u0014\u0018\u000108¢\u0006\r\b=\u0012\t\b>\u0012\u0005\b\b(\u0095\u0001\u0012\u0016\u0012\u0014\u0018\u000108¢\u0006\r\b=\u0012\t\b>\u0012\u0005\b\b(\u0096\u0001\u0012 \u0012\u001e\u0012\u0005\u0012\u00030\u0097\u0001\u0012\u0006\u0012\u0004\u0018\u000108\u0012\u0005\u0012\u00030\u0098\u0001\u0012\u0004\u0012\u00020\u00070g\u0018\u00010gj\u0005\u0018\u0001`\u0099\u0001X\u0082\u0004¢\u0006\t\n\u0000\u0012\u0005\b\u009a\u0001\u0010yR\u0012\u0010\u009d\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080\u001cX\u0082\u0004R\u001a\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u0097\u00018DX\u0084\u0004¢\u0006\b\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u0018\u0010¡\u0001\u001a\u00030\u0097\u00018DX\u0084\u0004¢\u0006\b\u001a\u0006\b¢\u0001\u0010 \u0001R\u0018\u0010£\u0001\u001a\u00030\u0097\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b¤\u0001\u0010 \u0001R\u0012\u0010¥\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001080\u001cX\u0082\u0004R\u0016\u0010·\u0001\u001a\u00020\u00198TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b·\u0001\u0010\u001aR\u001d\u0010Ä\u0001\u001a\u00020\u00198VX\u0097\u0004¢\u0006\u000e\u0012\u0005\bÅ\u0001\u0010y\u001a\u0005\bÄ\u0001\u0010\u001aR\u001b\u0010Æ\u0001\u001a\u00020\u0019*\u00020\u00108BX\u0082\u0004¢\u0006\b\u001a\u0006\bÆ\u0001\u0010Ç\u0001R\u001d\u0010È\u0001\u001a\u00020\u00198VX\u0097\u0004¢\u0006\u000e\u0012\u0005\bÉ\u0001\u0010y\u001a\u0005\bÈ\u0001\u0010\u001aR\u001b\u0010Ê\u0001\u001a\u00020\u0019*\u00020\u00108BX\u0082\u0004¢\u0006\b\u001a\u0006\bÊ\u0001\u0010Ç\u0001R\u001d\u0010Í\u0001\u001a\u00020\u00198VX\u0097\u0004¢\u0006\u000e\u0012\u0005\bÎ\u0001\u0010y\u001a\u0005\bÍ\u0001\u0010\u001a¨\u0006ì\u0001"}, d2 = {"Lkotlinx/coroutines/channels/BufferedChannel;", "E", "Lkotlinx/coroutines/channels/Channel;", "capacity", "", "onUndeliveredElement", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "<init>", "(ILkotlin/jvm/functions/Function1;)V", "sendersAndCloseStatus", "Lkotlinx/atomicfu/AtomicLong;", "receivers", "bufferEnd", "sendersCounter", "", "getSendersCounter$kotlinx_coroutines_core", "()J", "receiversCounter", "getReceiversCounter$kotlinx_coroutines_core", "bufferEndCounter", "getBufferEndCounter", "completedExpandBuffersAndPauseFlag", "isRendezvousOrUnlimited", "", "()Z", "sendSegment", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/coroutines/channels/ChannelSegment;", "receiveSegment", "bufferEndSegment", "send", "element", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onClosedSend", "sendOnNoWaiterSuspend", "segment", "index", "s", "(Lkotlinx/coroutines/channels/ChannelSegment;ILjava/lang/Object;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepareSenderForSuspension", "Lkotlinx/coroutines/Waiter;", "onClosedSendOnNoWaiterSuspend", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "(Ljava/lang/Object;Lkotlinx/coroutines/CancellableContinuation;)V", "trySend", "Lkotlinx/coroutines/channels/ChannelResult;", "trySend-JP2dKIU", "(Ljava/lang/Object;)Ljava/lang/Object;", "sendBroadcast", "sendBroadcast$kotlinx_coroutines_core", "sendImpl", "R", "waiter", "", "onRendezvousOrBuffered", "Lkotlin/Function0;", "onSuspend", "Lkotlin/Function2;", "Lkotlin/ParameterName;", Constants.NAME, "segm", "i", "onClosed", "onNoWaiterSuspend", "Lkotlin/Function4;", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function4;)Ljava/lang/Object;", "sendImplOnNoWaiter", "(Lkotlinx/coroutines/channels/ChannelSegment;ILjava/lang/Object;JLkotlinx/coroutines/Waiter;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "updateCellSend", "closed", "(Lkotlinx/coroutines/channels/ChannelSegment;ILjava/lang/Object;JLjava/lang/Object;Z)I", "updateCellSendSlow", "shouldSendSuspend", "curSendersAndCloseStatus", "bufferOrRendezvousSend", "curSenders", "shouldSendSuspend$kotlinx_coroutines_core", "tryResumeReceiver", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "onReceiveEnqueued", "onReceiveDequeued", "receive", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiveOnNoWaiterSuspend", "r", "(Lkotlinx/coroutines/channels/ChannelSegment;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prepareReceiverForSuspension", "onClosedReceiveOnNoWaiterSuspend", "receiveCatching", "receiveCatching-JP2dKIU", "receiveCatchingOnNoWaiterSuspend", "receiveCatchingOnNoWaiterSuspend-GKJJFZk", "onClosedReceiveCatchingOnNoWaiterSuspend", "tryReceive", "tryReceive-PtdJZtk", "()Ljava/lang/Object;", "dropFirstElementUntilTheSpecifiedCellIsInTheBuffer", "globalCellIndex", "receiveImpl", "onElementRetrieved", "Lkotlin/Function3;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "receiveImplOnNoWaiter", "updateCellReceive", "updateCellReceiveSlow", "tryResumeSender", "expandBuffer", "updateCellExpandBuffer", "b", "updateCellExpandBufferSlow", "incCompletedExpandBufferAttempts", "nAttempts", "waitExpandBufferCompletion", "globalIndex", "waitExpandBufferCompletion$kotlinx_coroutines_core", "onSend", "Lkotlinx/coroutines/selects/SelectClause2;", "getOnSend$annotations", "()V", "getOnSend", "()Lkotlinx/coroutines/selects/SelectClause2;", "registerSelectForSend", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "onClosedSelectOnSend", "(Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;)V", "processResultSelectSend", "ignoredParam", "selectResult", "onReceive", "Lkotlinx/coroutines/selects/SelectClause1;", "getOnReceive$annotations", "getOnReceive", "()Lkotlinx/coroutines/selects/SelectClause1;", "onReceiveCatching", "getOnReceiveCatching$annotations", "getOnReceiveCatching", "onReceiveOrNull", "getOnReceiveOrNull$annotations", "getOnReceiveOrNull", "registerSelectForReceive", "onClosedSelectOnReceive", "processResultSelectReceive", "processResultSelectReceiveOrNull", "processResultSelectReceiveCatching", "onUndeliveredElementReceiveCancellationConstructor", "param", "internalResult", "", "Lkotlin/coroutines/CoroutineContext;", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "getOnUndeliveredElementReceiveCancellationConstructor$annotations", "iterator", "Lkotlinx/coroutines/channels/ChannelIterator;", "_closeCause", "closeCause", "getCloseCause", "()Ljava/lang/Throwable;", "sendException", "getSendException", "receiveException", "getReceiveException", "closeHandler", "onClosedIdempotent", "close", "cause", "cancel", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "(Ljava/util/concurrent/CancellationException;)V", "cancelImpl", "cancelImpl$kotlinx_coroutines_core", "closeOrCancelImpl", "invokeCloseHandler", "invokeOnClose", "handler", "markClosed", "markCancelled", "markCancellationStarted", "completeCloseOrCancel", "isConflatedDropOldest", "completeClose", "sendersCur", "completeCancel", "closeLinkedList", "markAllEmptyCellsAsClosed", "lastSegment", "removeUnprocessedElements", "cancelSuspendedReceiveRequests", "resumeReceiverOnClosedChannel", "resumeSenderOnCancelledChannel", "resumeWaiterOnClosedChannel", "receiver", "isClosedForSend", "isClosedForSend$annotations", "isClosedForSend0", "(J)Z", "isClosedForReceive", "isClosedForReceive$annotations", "isClosedForReceive0", "isClosed", "sendersAndCloseStatusCur", "isEmpty", "isEmpty$annotations", "hasElements", "hasElements$kotlinx_coroutines_core", "isCellNonEmpty", "findSegmentSend", "id", "startFrom", "findSegmentReceive", "findSegmentBufferEnd", "currentBufferEndCounter", "moveSegmentBufferEndToSpecifiedOrLast", "updateSendersCounterIfLower", "value", "updateReceiversCounterIfLower", "toString", "", "toStringDebug", "toStringDebug$kotlinx_coroutines_core", "checkSegmentStructureInvariants", "bindCancellationFunResult", "Lkotlin/reflect/KFunction3;", "context", "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8", "(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", "bindCancellationFun", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Lkotlin/jvm/functions/Function3;", "onCancellationImplDoNotCall", "SendBroadcast", "BufferedChannelIterator", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class c<E> implements h<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f36721d = AtomicLongFieldUpdater.newUpdater(c.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f36722e = AtomicLongFieldUpdater.newUpdater(c.class, "receivers$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f36723f = AtomicLongFieldUpdater.newUpdater(c.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f36724g = AtomicLongFieldUpdater.newUpdater(c.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f36725h = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f36726i = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f36727j = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f36728k = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f36729l = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Function1<E, Unit> f36731b;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final C3287k f36732c;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000e\u0010\n\u001a\u00020\tH\u0096B¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\tH\u0002J,\u0010\r\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010\u0014J\u001c\u0010\u0015\u001a\u00020\u00162\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u00172\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0018\u001a\u00020\u0016H\u0002J\u000e\u0010\u0019\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00028\u0000¢\u0006\u0002\u0010\u001dJ\u0006\u0010\u001e\u001a\u00020\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator;", "Lkotlinx/coroutines/channels/ChannelIterator;", "Lkotlinx/coroutines/Waiter;", "<init>", "(Lkotlinx/coroutines/channels/BufferedChannel;)V", "receiveResult", "", "continuation", "Lkotlinx/coroutines/CancellableContinuationImpl;", "", "hasNext", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onClosedHasNext", "hasNextOnNoWaiterSuspend", "segment", "Lkotlinx/coroutines/channels/ChannelSegment;", "index", "", "r", "", "(Lkotlinx/coroutines/channels/ChannelSegment;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invokeOnCancellation", "", "Lkotlinx/coroutines/internal/Segment;", "onClosedHasNextNoWaiterSuspend", "next", "()Ljava/lang/Object;", "tryResumeHasNext", "element", "(Ljava/lang/Object;)Z", "tryResumeHasNextOnClosedChannel", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a implements j<E>, Z0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public Object f36733a = g.f36756p;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public C3289l<? super Boolean> f36734b;

        public a() {
        }

        @Override // p348ve.j
        @Nullable
        public final Object a(@NotNull C3329i frame) throws Throwable {
            Boolean bool;
            Object obj = this.f36733a;
            boolean z10 = true;
            if (obj == g.f36756p || obj == g.f36752l) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f36726i;
                c<E> cVar = c.this;
                m<E> mVar = (m) atomicReferenceFieldUpdater.get(cVar);
                while (!cVar.w()) {
                    long andIncrement = c.f36722e.getAndIncrement(cVar);
                    long j10 = g.f36742b;
                    long j11 = andIncrement / j10;
                    int i10 = (int) (andIncrement % j10);
                    if (mVar.f38128c != j11) {
                        m<E> mVarN = cVar.n(j11, mVar);
                        if (mVarN == null) {
                            continue;
                        } else {
                            mVar = mVarN;
                        }
                    }
                    Object objG = cVar.G(mVar, i10, andIncrement, null);
                    C c10 = g.f36753m;
                    if (objG == c10) {
                        throw new IllegalStateException("unreachable");
                    }
                    C c11 = g.f36755o;
                    if (objG == c11) {
                        if (andIncrement < cVar.s()) {
                            mVar.a();
                        }
                    } else {
                        if (objG == g.f36754n) {
                            c<E> cVar2 = c.this;
                            C3289l<? super Boolean> c3289lE = J.e(p061dd.a.b(frame));
                            try {
                                this.f36734b = c3289lE;
                                Object objG2 = cVar2.G(mVar, i10, andIncrement, this);
                                if (objG2 != c10) {
                                    C3320a c3320a = null;
                                    Function1<E, Unit> function1 = cVar2.f36731b;
                                    if (objG2 == c11) {
                                        if (andIncrement < cVar2.s()) {
                                            mVar.a();
                                        }
                                        m<E> mVar2 = (m) c.f36726i.get(cVar2);
                                        while (true) {
                                            if (cVar2.w()) {
                                                C3289l<? super Boolean> c3289l = this.f36734b;
                                                Intrinsics.c(c3289l);
                                                this.f36734b = null;
                                                this.f36733a = g.f36752l;
                                                Throwable thO = cVar.o();
                                                if (thO != null) {
                                                    Result.a aVar = Result.f10350b;
                                                    c3289l.resumeWith(q.a(thO));
                                                    break;
                                                }
                                                Result.a aVar2 = Result.f10350b;
                                                c3289l.resumeWith(Boolean.FALSE);
                                                break;
                                            }
                                            long andIncrement2 = c.f36722e.getAndIncrement(cVar2);
                                            long j12 = g.f36742b;
                                            long j13 = andIncrement2 / j12;
                                            int i11 = (int) (andIncrement2 % j12);
                                            if (mVar2.f38128c != j13) {
                                                m<E> mVarN2 = cVar2.n(j13, mVar2);
                                                if (mVarN2 != null) {
                                                    mVar2 = mVarN2;
                                                }
                                            }
                                            Object objG3 = cVar2.G(mVar2, i11, andIncrement2, this);
                                            if (objG3 == g.f36753m) {
                                                c(mVar2, i11);
                                                break;
                                            }
                                            if (objG3 == g.f36755o) {
                                                if (andIncrement2 < cVar2.s()) {
                                                    mVar2.a();
                                                }
                                            } else {
                                                if (objG3 == g.f36754n) {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                                mVar2.a();
                                                this.f36733a = objG3;
                                                this.f36734b = null;
                                                bool = Boolean.TRUE;
                                                if (function1 != null) {
                                                    c3320a = new C3320a(objG3, function1);
                                                }
                                            }
                                        }
                                    } else {
                                        mVar.a();
                                        this.f36733a = objG2;
                                        this.f36734b = null;
                                        bool = Boolean.TRUE;
                                        if (function1 != null) {
                                            c3320a = new C3320a(objG2, function1);
                                        }
                                    }
                                    c3289lE.d(c3320a, bool);
                                    break;
                                }
                                c(mVar, i10);
                                Object objR = c3289lE.r();
                                if (objR == CoroutineSingletons.COROUTINE_SUSPENDED) {
                                    Intrinsics.checkNotNullParameter(frame, "frame");
                                }
                                return objR;
                            } catch (Throwable th) {
                                c3289lE.B();
                                throw th;
                            }
                        }
                        mVar.a();
                        this.f36733a = objG;
                    }
                }
                this.f36733a = g.f36752l;
                Throwable thO2 = cVar.o();
                if (thO2 != null) {
                    int i12 = B.f38068a;
                    throw thO2;
                }
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }

        @Override // p316te.Z0
        public final void c(@NotNull z<?> zVar, int i10) {
            C3289l<? super Boolean> c3289l = this.f36734b;
            if (c3289l != null) {
                c3289l.c(zVar, i10);
            }
        }

        @Override // p348ve.j
        public final E next() throws Throwable {
            E e10 = (E) this.f36733a;
            C c10 = g.f36756p;
            if (e10 == c10) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.f36733a = c10;
            if (e10 != g.f36752l) {
                return e10;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater = c.f36721d;
            Throwable thQ = c.this.q();
            int i10 = B.f38068a;
            throw thQ;
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lkotlinx/coroutines/channels/BufferedChannel$SendBroadcast;", "Lkotlinx/coroutines/Waiter;", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "", "<init>", "(Lkotlinx/coroutines/CancellableContinuation;)V", "getCont", "()Lkotlinx/coroutines/CancellableContinuation;", "invokeOnCancellation", "", "segment", "Lkotlinx/coroutines/internal/Segment;", "index", "", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Z0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C3289l<Boolean> f36736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final InterfaceC3285j<Boolean> f36737b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull InterfaceC3285j<? super Boolean> interfaceC3285j) {
            Intrinsics.d(interfaceC3285j, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlin.Boolean>");
            this.f36736a = (C3289l) interfaceC3285j;
            this.f36737b = interfaceC3285j;
        }

        @Override // p316te.Z0
        public final void c(@NotNull z<?> zVar, int i10) {
            this.f36736a.c(zVar, i10);
        }
    }

    /* JADX INFO: renamed from: ve.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class C0481c extends C2986p implements n<c<?>, f<?>, Object, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0481c f36738a = new C0481c();

        public C0481c() {
            super(3, c.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        @Override // p203md.n
        public final Unit a(c<?> cVar, f<?> fVar, Object obj) {
            c<?> cVar2 = cVar;
            f<?> fVar2 = fVar;
            AtomicLongFieldUpdater atomicLongFieldUpdater = c.f36721d;
            cVar2.getClass();
            m<?> mVar = (m) c.f36726i.get(cVar2);
            while (!cVar2.w()) {
                long andIncrement = c.f36722e.getAndIncrement(cVar2);
                long j10 = g.f36742b;
                long j11 = andIncrement / j10;
                int i10 = (int) (andIncrement % j10);
                if (mVar.f38128c != j11) {
                    m<?> mVarN = cVar2.n(j11, mVar);
                    if (mVarN == null) {
                        continue;
                    } else {
                        mVar = mVarN;
                    }
                }
                Object objG = cVar2.G(mVar, i10, andIncrement, fVar2);
                if (objG == g.f36753m) {
                    Z0 z10 = fVar2 instanceof Z0 ? (Z0) fVar2 : null;
                    if (z10 != null) {
                        z10.c(mVar, i10);
                    }
                } else if (objG == g.f36755o) {
                    if (andIncrement < cVar2.s()) {
                        mVar.a();
                    }
                } else {
                    if (objG == g.f36754n) {
                        throw new IllegalStateException("unexpected");
                    }
                    mVar.a();
                    fVar2.e(objG);
                }
                return Unit.f31176a;
            }
            fVar2.e(g.f36752l);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: BufferedChannel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class d extends C2986p implements n<c<?>, Object, Object, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f36739a = new d();

        public d() {
            super(3, c.class, "processResultSelectReceive", "processResultSelectReceive(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        @Override // p203md.n
        public final Object a(c<?> cVar, Object obj, Object obj2) throws Throwable {
            c<?> cVar2 = cVar;
            AtomicLongFieldUpdater atomicLongFieldUpdater = c.f36721d;
            cVar2.getClass();
            if (obj2 != g.f36752l) {
                return obj2;
            }
            throw cVar2.q();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(int i10, @Nullable Function1<? super E, Unit> function1) {
        this.f36730a = i10;
        this.f36731b = function1;
        if (i10 < 0) {
            throw new IllegalArgumentException(i.h("Invalid channel capacity: ", i10, ", should be >=0").toString());
        }
        m<Object> mVar = g.f36741a;
        this.bufferEnd$volatile = i10 != 0 ? i10 != Integer.MAX_VALUE ? i10 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = f36723f.get(this);
        m<Object> mVar2 = new m<>(0L, null, this, 3);
        this.sendSegment$volatile = mVar2;
        this.receiveSegment$volatile = mVar2;
        if (y()) {
            mVar2 = g.f36741a;
            Intrinsics.d(mVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = mVar2;
        this.f36732c = function1 != 0 ? new C3287k(this, 1) : null;
        this._closeCause$volatile = g.f36759s;
    }

    public /* synthetic */ c(int i10, Function1 function1, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? null : function1);
    }

    public static final m a(c cVar, long j10, m mVar) {
        Object objA;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j11;
        long j12;
        cVar.getClass();
        m<Object> mVar2 = g.f36741a;
        f fVar = f.f36740a;
        loop0: while (true) {
            objA = C3389b.a(mVar, j10, fVar);
            if (!A.b(objA)) {
                z zVarA = A.a(objA);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36725h;
                    z zVar = (z) atomicReferenceFieldUpdater.get(cVar);
                    if (zVar.f38128c >= zVarA.f38128c) {
                        break loop0;
                    }
                    if (!zVarA.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(cVar, zVar, zVarA)) {
                            if (!zVar.f()) {
                                break loop0;
                            }
                            zVar.e();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(cVar) == zVar);
                    if (zVarA.f()) {
                        zVarA.e();
                    }
                }
            } else {
                break;
            }
        }
        boolean zB = A.b(objA);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f36722e;
        if (zB) {
            cVar.i();
            if (mVar.f38128c * ((long) g.f36742b) >= atomicLongFieldUpdater2.get(cVar)) {
                return null;
            }
            mVar.a();
            return null;
        }
        m mVar3 = (m) A.a(objA);
        long j13 = mVar3.f38128c;
        if (j13 <= j10) {
            return mVar3;
        }
        long j14 = ((long) g.f36742b) * j13;
        do {
            atomicLongFieldUpdater = f36721d;
            j11 = atomicLongFieldUpdater.get(cVar);
            j12 = 1152921504606846975L & j11;
            if (j12 >= j14) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(cVar, j11, j12 + (((long) ((int) (j11 >> 60))) << 60)));
        if (j13 * ((long) g.f36742b) >= atomicLongFieldUpdater2.get(cVar)) {
            return null;
        }
        mVar3.a();
        return null;
    }

    public static final void d(c cVar, Object obj, C3289l c3289l) {
        Function1<E, Unit> function1 = cVar.f36731b;
        if (function1 != null) {
            v.a(function1, obj, c3289l.f36328e);
        }
        Throwable thR = cVar.r();
        Result.a aVar = Result.f10350b;
        c3289l.resumeWith(q.a(thR));
    }

    public static final int e(c cVar, m mVar, int i10, Object obj, long j10, Object obj2, boolean z10) {
        cVar.getClass();
        mVar.n(i10, obj);
        if (z10) {
            return cVar.H(mVar, i10, obj, j10, obj2, z10);
        }
        Object objL = mVar.l(i10);
        if (objL == null) {
            if (cVar.h(j10)) {
                if (mVar.k(i10, null, g.f36744d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (mVar.k(i10, null, obj2)) {
                    return 2;
                }
            }
        } else if (objL instanceof Z0) {
            mVar.n(i10, null);
            if (cVar.E(objL, obj)) {
                mVar.o(i10, g.f36749i);
                return 0;
            }
            C c10 = g.f36751k;
            if (mVar.f36769f.getAndSet((i10 * 2) + 1, c10) != c10) {
                mVar.m(i10, true);
            }
            return 5;
        }
        return cVar.H(mVar, i10, obj, j10, obj2, z10);
    }

    public static void u(c cVar) {
        cVar.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f36724g;
        if ((atomicLongFieldUpdater.addAndGet(cVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(cVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    public final Object A(p045cd.b frame, Object obj) throws Throwable {
        I iB;
        C3289l c3289l = new C3289l(p061dd.a.b(frame), 1);
        c3289l.t();
        Function1<E, Unit> function1 = this.f36731b;
        if (function1 == null || (iB = v.b(function1, obj, null)) == null) {
            Throwable thR = r();
            Result.a aVar = Result.f10350b;
            c3289l.resumeWith(q.a(thR));
        } else {
            e.a(iB, r());
            Result.a aVar2 = Result.f10350b;
            c3289l.resumeWith(q.a(iB));
        }
        Object objR = c3289l.r();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objR == coroutineSingletons) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR == coroutineSingletons ? objR : Unit.f31176a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [te.l] */
    /* JADX WARN: Type inference failed for: r13v6 */
    @Nullable
    public final Object B(@NotNull p045cd.b<? super E> frame) {
        m<E> mVar;
        ?? r13;
        C3289l c3289l;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36726i;
        m<E> mVar2 = (m) atomicReferenceFieldUpdater.get(this);
        while (!w()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f36722e;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j10 = g.f36742b;
            long j11 = andIncrement / j10;
            int i10 = (int) (andIncrement % j10);
            if (mVar2.f38128c != j11) {
                m<E> mVarN = n(j11, mVar2);
                if (mVarN == null) {
                    continue;
                } else {
                    mVar = mVarN;
                }
            } else {
                mVar = mVar2;
            }
            Object objG = G(mVar, i10, andIncrement, null);
            C c10 = g.f36753m;
            if (objG == c10) {
                throw new IllegalStateException("unexpected");
            }
            C c11 = g.f36755o;
            if (objG != c11) {
                if (objG == g.f36754n) {
                    C3289l c3289lE = J.e(p061dd.a.b(frame));
                    try {
                        Object objG2 = G(mVar, i10, andIncrement, c3289lE);
                        try {
                            if (objG2 != c10) {
                                c3289l = c3289lE;
                                p348ve.d dVar = null;
                                Function1<E, Unit> function1 = this.f36731b;
                                if (objG2 == c11) {
                                    if (andIncrement < s()) {
                                        mVar.a();
                                    }
                                    m<E> mVar3 = (m) atomicReferenceFieldUpdater.get(this);
                                    while (true) {
                                        if (w()) {
                                            Result.a aVar = Result.f10350b;
                                            c3289l.resumeWith(q.a(q()));
                                            break;
                                        }
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j12 = g.f36742b;
                                        long j13 = andIncrement2 / j12;
                                        int i11 = (int) (andIncrement2 % j12);
                                        if (mVar3.f38128c != j13) {
                                            m<E> mVarN2 = n(j13, mVar3);
                                            if (mVarN2 != null) {
                                                mVar3 = mVarN2;
                                            }
                                        }
                                        Function1<E, Unit> function2 = function1;
                                        objG2 = G(mVar3, i11, andIncrement2, c3289l);
                                        if (objG2 == g.f36753m) {
                                            c3289l.c(mVar3, i11);
                                            break;
                                        }
                                        if (objG2 == g.f36755o) {
                                            if (andIncrement2 < s()) {
                                                mVar3.a();
                                            }
                                            function1 = function2;
                                        } else {
                                            if (objG2 == g.f36754n) {
                                                throw new IllegalStateException("unexpected");
                                            }
                                            mVar3.a();
                                            if (function2 != null) {
                                                dVar = new p348ve.d(this);
                                            }
                                        }
                                    }
                                } else {
                                    mVar.a();
                                    if (function1 != null) {
                                        dVar = new p348ve.d(this);
                                    }
                                }
                                c3289l.d(dVar, objG2);
                                break;
                            }
                            c3289l = c3289lE;
                            c3289l.c(mVar, i10);
                            objG = c3289l.r();
                            if (objG == CoroutineSingletons.COROUTINE_SUSPENDED) {
                                Intrinsics.checkNotNullParameter(frame, "frame");
                            }
                        } catch (Throwable th) {
                            th = th;
                            r13 = c10;
                            r13.B();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r13 = c3289lE;
                    }
                } else {
                    mVar.a();
                }
                return objG;
            }
            if (andIncrement < s()) {
                mVar.a();
            }
            mVar2 = mVar;
        }
        Throwable thQ = q();
        int i12 = B.f38068a;
        throw thQ;
    }

    public final void C(Z0 z10, boolean z11) {
        if (z10 instanceof b) {
            InterfaceC3285j<Boolean> interfaceC3285j = ((b) z10).f36737b;
            Result.a aVar = Result.f10350b;
            interfaceC3285j.resumeWith(Boolean.FALSE);
            return;
        }
        if (z10 instanceof InterfaceC3285j) {
            p045cd.b bVar = (p045cd.b) z10;
            Result.a aVar2 = Result.f10350b;
            bVar.resumeWith(q.a(z11 ? q() : r()));
            return;
        }
        if (z10 instanceof x) {
            C3289l<l<? extends E>> c3289l = ((x) z10).f36780a;
            Result.a aVar3 = Result.f10350b;
            l.b bVar2 = l.f36764b;
            Throwable thO = o();
            bVar2.getClass();
            c3289l.resumeWith(l.a(l.b.a(thO)));
            return;
        }
        if (!(z10 instanceof a)) {
            if (z10 instanceof f) {
                ((f) z10).a(this, g.f36752l);
                return;
            } else {
                throw new IllegalStateException(("Unexpected waiter: " + z10).toString());
            }
        }
        a aVar4 = (a) z10;
        C3289l<? super Boolean> c3289l2 = aVar4.f36734b;
        Intrinsics.c(c3289l2);
        aVar4.f36734b = null;
        aVar4.f36733a = g.f36752l;
        Throwable thO2 = c.this.o();
        if (thO2 == null) {
            Result.a aVar5 = Result.f10350b;
            c3289l2.resumeWith(Boolean.FALSE);
        } else {
            Result.a aVar6 = Result.f10350b;
            c3289l2.resumeWith(q.a(thO2));
        }
    }

    @NotNull
    public final Object D() {
        m<E> mVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f36722e;
        long j10 = atomicLongFieldUpdater.get(this);
        long j11 = f36721d.get(this);
        if (v(j11, true)) {
            l.b bVar = l.f36764b;
            Throwable thO = o();
            bVar.getClass();
            return l.b.a(thO);
        }
        if (j10 >= (j11 & 1152921504606846975L)) {
            l.f36764b.getClass();
            return l.f36765c;
        }
        Object obj = g.f36751k;
        m<E> mVar2 = (m) f36726i.get(this);
        while (!w()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j12 = g.f36742b;
            long j13 = andIncrement / j12;
            int i10 = (int) (andIncrement % j12);
            if (mVar2.f38128c != j13) {
                m<E> mVarN = n(j13, mVar2);
                if (mVarN == null) {
                    continue;
                } else {
                    mVar = mVarN;
                }
            } else {
                mVar = mVar2;
            }
            Object objG = G(mVar, i10, andIncrement, obj);
            if (objG == g.f36753m) {
                Z0 z10 = obj instanceof Z0 ? (Z0) obj : null;
                if (z10 != null) {
                    z10.c(mVar, i10);
                }
                I(andIncrement);
                mVar.i();
                l.f36764b.getClass();
                return l.f36765c;
            }
            if (objG != g.f36755o) {
                if (objG == g.f36754n) {
                    throw new IllegalStateException("unexpected");
                }
                mVar.a();
                l.f36764b.getClass();
                return objG;
            }
            if (andIncrement < s()) {
                mVar.a();
            }
            mVar2 = mVar;
        }
        l.b bVar2 = l.f36764b;
        Throwable thO2 = o();
        bVar2.getClass();
        return l.b.a(thO2);
    }

    public final boolean E(Object obj, E e10) {
        if (obj instanceof f) {
            return ((f) obj).a(this, e10);
        }
        boolean z10 = obj instanceof x;
        Function1<E, Unit> function1 = this.f36731b;
        if (z10) {
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            C3289l<l<? extends E>> c3289l = ((x) obj).f36780a;
            l.f36764b.getClass();
            return g.a(c3289l, l.a(e10), function1 != null ? new e(this) : null);
        }
        if (!(obj instanceof a)) {
            if (obj instanceof InterfaceC3285j) {
                Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
                return g.a((InterfaceC3285j) obj, e10, function1 != null ? new p348ve.d(this) : null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        a aVar = (a) obj;
        C3289l<? super Boolean> c3289l2 = aVar.f36734b;
        Intrinsics.c(c3289l2);
        aVar.f36734b = null;
        aVar.f36733a = e10;
        Boolean bool = Boolean.TRUE;
        Function1<E, Unit> function2 = c.this.f36731b;
        return g.a(c3289l2, bool, function2 != null ? new C3320a(e10, function2) : null);
    }

    public final boolean F(Object obj, m<E> mVar, int i10) {
        TrySelectDetailedResult trySelectDetailedResult;
        if (obj instanceof InterfaceC3285j) {
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return g.a((InterfaceC3285j) obj, Unit.f31176a, null);
        }
        if (!(obj instanceof f)) {
            if (obj instanceof b) {
                return g.a(((b) obj).f36737b, Boolean.TRUE, null);
            }
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        int iK = ((Be.d) obj).k(this, Unit.f31176a);
        g.a aVar = g.f878a;
        if (iK == 0) {
            trySelectDetailedResult = TrySelectDetailedResult.SUCCESSFUL;
        } else if (iK == 1) {
            trySelectDetailedResult = TrySelectDetailedResult.REREGISTER;
        } else if (iK == 2) {
            trySelectDetailedResult = TrySelectDetailedResult.CANCELLED;
        } else {
            if (iK != 3) {
                throw new IllegalStateException(("Unexpected internal result: " + iK).toString());
            }
            trySelectDetailedResult = TrySelectDetailedResult.ALREADY_SELECTED;
        }
        if (trySelectDetailedResult == TrySelectDetailedResult.REREGISTER) {
            mVar.n(i10, null);
        }
        return trySelectDetailedResult == TrySelectDetailedResult.SUCCESSFUL;
    }

    public final Object G(m<E> mVar, int i10, long j10, Object obj) {
        Object objL = mVar.l(i10);
        AtomicReferenceArray atomicReferenceArray = mVar.f36769f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f36721d;
        if (objL == null) {
            if (j10 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return g.f36754n;
                }
                if (mVar.k(i10, objL, obj)) {
                    m();
                    return g.f36753m;
                }
            }
        } else if (objL == g.f36744d && mVar.k(i10, objL, g.f36749i)) {
            m();
            Object obj2 = atomicReferenceArray.get(i10 * 2);
            mVar.n(i10, null);
            return obj2;
        }
        while (true) {
            Object objL2 = mVar.l(i10);
            if (objL2 == null || objL2 == g.f36745e) {
                if (j10 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (mVar.k(i10, objL2, g.f36748h)) {
                        m();
                        return g.f36755o;
                    }
                } else {
                    if (obj == null) {
                        return g.f36754n;
                    }
                    if (mVar.k(i10, objL2, obj)) {
                        m();
                        return g.f36753m;
                    }
                }
            } else {
                if (objL2 != g.f36744d) {
                    C c10 = g.f36750j;
                    if (objL2 != c10 && objL2 != g.f36748h) {
                        if (objL2 == g.f36752l) {
                            m();
                            return g.f36755o;
                        }
                        if (objL2 != g.f36747g && mVar.k(i10, objL2, g.f36746f)) {
                            boolean z10 = objL2 instanceof A;
                            if (z10) {
                                objL2 = ((A) objL2).f36715a;
                            }
                            if (F(objL2, mVar, i10)) {
                                mVar.o(i10, g.f36749i);
                                m();
                                Object obj3 = atomicReferenceArray.get(i10 * 2);
                                mVar.n(i10, null);
                                return obj3;
                            }
                            mVar.o(i10, c10);
                            mVar.i();
                            if (z10) {
                                m();
                            }
                            return g.f36755o;
                        }
                    }
                    return g.f36755o;
                }
                if (mVar.k(i10, objL2, g.f36749i)) {
                    m();
                    Object obj4 = atomicReferenceArray.get(i10 * 2);
                    mVar.n(i10, null);
                    return obj4;
                }
            }
        }
    }

    public final int H(m<E> mVar, int i10, E e10, long j10, Object obj, boolean z10) {
        while (true) {
            Object objL = mVar.l(i10);
            if (objL == null) {
                if (!h(j10) || z10) {
                    if (z10) {
                        if (mVar.k(i10, null, g.f36750j)) {
                            mVar.i();
                            return 4;
                        }
                    } else {
                        if (obj == null) {
                            return 3;
                        }
                        if (mVar.k(i10, null, obj)) {
                            return 2;
                        }
                    }
                } else if (mVar.k(i10, null, g.f36744d)) {
                    return 1;
                }
            } else {
                if (objL != g.f36745e) {
                    C c10 = g.f36751k;
                    if (objL == c10) {
                        mVar.n(i10, null);
                        return 5;
                    }
                    if (objL == g.f36748h) {
                        mVar.n(i10, null);
                        return 5;
                    }
                    if (objL == g.f36752l) {
                        mVar.n(i10, null);
                        i();
                        return 4;
                    }
                    mVar.n(i10, null);
                    if (objL instanceof A) {
                        objL = ((A) objL).f36715a;
                    }
                    if (E(objL, e10)) {
                        mVar.o(i10, g.f36749i);
                        return 0;
                    }
                    if (mVar.f36769f.getAndSet((i10 * 2) + 1, c10) == c10) {
                        return 5;
                    }
                    mVar.m(i10, true);
                    return 5;
                }
                if (mVar.k(i10, objL, g.f36744d)) {
                    return 1;
                }
            }
        }
    }

    public final void I(long j10) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j11;
        long j12;
        if (y()) {
            return;
        }
        do {
            atomicLongFieldUpdater = f36723f;
        } while (atomicLongFieldUpdater.get(this) <= j10);
        int i10 = g.f36743c;
        int i11 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f36724g;
            if (i11 >= i10) {
                do {
                    j11 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j11, 4611686018427387904L + (j11 & 4611686018427387903L)));
                while (true) {
                    long j13 = atomicLongFieldUpdater.get(this);
                    long j14 = atomicLongFieldUpdater2.get(this);
                    long j15 = j14 & 4611686018427387903L;
                    boolean z10 = (j14 & 4611686018427387904L) != 0;
                    if (j13 == j15 && j13 == atomicLongFieldUpdater.get(this)) {
                        break;
                    } else if (!z10) {
                        atomicLongFieldUpdater2.compareAndSet(this, j14, j15 + 4611686018427387904L);
                    }
                }
                do {
                    j12 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j12, j12 & 4611686018427387903L));
                return;
            }
            long j16 = atomicLongFieldUpdater.get(this);
            if (j16 == (atomicLongFieldUpdater2.get(this) & 4611686018427387903L) && j16 == atomicLongFieldUpdater.get(this)) {
                return;
            } else {
                i11++;
            }
        }
    }

    @Override // p348ve.y
    public final void b(@Nullable CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        j(cancellationException, true);
    }

    @Override // p348ve.z
    public final boolean c(@Nullable Throwable th) {
        return j(th, false);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [te.l] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // p348ve.z
    @Nullable
    public Object f(@NotNull p045cd.b frame, Object obj) throws Throwable {
        m mVar;
        ?? r10;
        C3289l c3289l;
        Unit unit;
        Object objR;
        CoroutineSingletons coroutineSingletons;
        m mVar2;
        C3289l c3289l2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36725h;
        m mVar3 = (m) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f36721d;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zV = v(andIncrement, false);
            int i10 = g.f36742b;
            long j11 = i10;
            long j12 = j10 / j11;
            int i11 = (int) (j10 % j11);
            if (mVar3.f38128c != j12) {
                m mVarA = a(this, j12, mVar3);
                if (mVarA != null) {
                    mVar = mVarA;
                } else if (zV) {
                    Object objA = A(frame, obj);
                    if (objA != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        break;
                    }
                    return objA;
                }
            } else {
                mVar = mVar3;
            }
            m mVar4 = mVar;
            int iE = e(this, mVar, i11, obj, j10, null, zV);
            if (iE == 0) {
                mVar4.a();
                break;
            }
            if (iE != 1) {
                if (iE == 2) {
                    if (!zV) {
                        break;
                    }
                    mVar4.i();
                    Object objA2 = A(frame, obj);
                    if (objA2 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        break;
                    }
                    return objA2;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f36722e;
                if (iE == 3) {
                    C3289l c3289lE = J.e(p061dd.a.b(frame));
                    try {
                        int iE2 = e(this, mVar4, i11, obj, j10, c3289lE, false);
                        try {
                            if (iE2 == 0) {
                                c3289l = c3289lE;
                                mVar4.a();
                                Result.a aVar = Result.f10350b;
                                unit = Unit.f31176a;
                            } else {
                                if (iE2 != 1) {
                                    if (iE2 != 2) {
                                        if (iE2 != 4) {
                                            if (iE2 != 5) {
                                                throw new IllegalStateException("unexpected");
                                            }
                                            mVar4.a();
                                            m mVar5 = (m) atomicReferenceFieldUpdater.get(this);
                                            while (true) {
                                                long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                                long j13 = andIncrement2 & 1152921504606846975L;
                                                boolean zV2 = v(andIncrement2, false);
                                                int i12 = g.f36742b;
                                                long j14 = i12;
                                                long j15 = j13 / j14;
                                                int i13 = (int) (j13 % j14);
                                                if (mVar5.f38128c != j15) {
                                                    try {
                                                        m mVarA2 = a(this, j15, mVar5);
                                                        if (mVarA2 != null) {
                                                            mVar2 = mVarA2;
                                                        } else if (zV2) {
                                                            c3289l2 = c3289lE;
                                                            try {
                                                                d(this, obj, c3289l2);
                                                                c3289l = c3289l2;
                                                                break;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                r10 = c3289l2;
                                                                r10.B();
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        c3289l2 = c3289lE;
                                                    }
                                                } else {
                                                    mVar2 = mVar5;
                                                }
                                                c3289lE = c3289lE;
                                                m mVar6 = mVar2;
                                                int iE3 = e(this, mVar2, i13, obj, j13, c3289lE, zV2);
                                                if (iE3 == 0) {
                                                    c3289l = c3289lE;
                                                    mVar6.a();
                                                    Result.a aVar2 = Result.f10350b;
                                                    unit = Unit.f31176a;
                                                } else if (iE3 == 1) {
                                                    c3289l = c3289lE;
                                                    Result.a aVar3 = Result.f10350b;
                                                    unit = Unit.f31176a;
                                                } else if (iE3 == 2) {
                                                    c3289l = c3289lE;
                                                    if (!zV2) {
                                                        c3289l.c(mVar6, i13 + i12);
                                                        break;
                                                    }
                                                    mVar6.i();
                                                } else {
                                                    if (iE3 == 3) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    if (iE3 != 4) {
                                                        if (iE3 == 5) {
                                                            mVar6.a();
                                                        }
                                                        mVar5 = mVar6;
                                                    } else {
                                                        if (j13 < atomicLongFieldUpdater2.get(this)) {
                                                            mVar6.a();
                                                        }
                                                        c3289l = c3289lE;
                                                    }
                                                }
                                            }
                                            r10.B();
                                            throw th;
                                        }
                                        c3289l = c3289lE;
                                        if (j10 < atomicLongFieldUpdater2.get(this)) {
                                            mVar4.a();
                                        }
                                        d(this, obj, c3289l);
                                        break;
                                    } else {
                                        c3289l = c3289lE;
                                        c3289l.c(mVar4, i11 + i10);
                                    }
                                    objR = c3289l.r();
                                    coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                    if (objR == coroutineSingletons) {
                                        Intrinsics.checkNotNullParameter(frame, "frame");
                                    }
                                    if (objR != coroutineSingletons) {
                                        objR = Unit.f31176a;
                                    }
                                    if (objR == coroutineSingletons) {
                                        break;
                                    }
                                    return objR;
                                }
                                c3289l = c3289lE;
                                Result.a aVar4 = Result.f10350b;
                                unit = Unit.f31176a;
                            }
                            c3289l.resumeWith(unit);
                            objR = c3289l.r();
                            coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                            if (objR == coroutineSingletons) {
                                Intrinsics.checkNotNullParameter(frame, "frame");
                            }
                            if (objR != coroutineSingletons) {
                                objR = Unit.f31176a;
                            }
                            if (objR == coroutineSingletons) {
                                break;
                            }
                            return objR;
                        } catch (Throwable th3) {
                            th = th3;
                            r10 = iE2;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        r10 = c3289lE;
                    }
                } else {
                    if (iE == 4) {
                        if (j10 < atomicLongFieldUpdater2.get(this)) {
                            mVar4.a();
                        }
                        Object objA3 = A(frame, obj);
                        if (objA3 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                            break;
                        }
                        return objA3;
                    }
                    if (iE == 5) {
                        mVar4.a();
                    }
                    mVar3 = mVar4;
                }
            } else {
                break;
            }
        }
        return Unit.f31176a;
    }

    @Override // p348ve.z
    @NotNull
    public Object g(E e10) {
        m mVar;
        l.b bVar;
        Unit unit;
        m mVar2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f36721d;
        long j10 = atomicLongFieldUpdater.get(this);
        if (v(j10, false) ? false : !h(j10 & 1152921504606846975L)) {
            l.f36764b.getClass();
            return l.f36765c;
        }
        Object obj = g.f36750j;
        m mVar3 = (m) f36725h.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j11 = andIncrement & 1152921504606846975L;
            boolean zV = v(andIncrement, false);
            int i10 = g.f36742b;
            long j12 = i10;
            long j13 = j11 / j12;
            int i11 = (int) (j11 % j12);
            if (mVar3.f38128c != j13) {
                m mVarA = a(this, j13, mVar3);
                if (mVarA != null) {
                    mVar = mVarA;
                } else if (zV) {
                    break;
                }
            } else {
                mVar = mVar3;
            }
            m mVar4 = mVar;
            int iE = e(this, mVar, i11, e10, j11, obj, zV);
            if (iE == 0) {
                mVar4.a();
                bVar = l.f36764b;
                unit = Unit.f31176a;
            } else if (iE == 1) {
                bVar = l.f36764b;
                unit = Unit.f31176a;
            } else {
                if (iE == 2) {
                    if (zV) {
                        mVar4.i();
                        break;
                    }
                    Z0 z10 = obj instanceof Z0 ? (Z0) obj : null;
                    if (z10 != null) {
                        mVar2 = mVar4;
                        z10.c(mVar2, i11 + i10);
                    } else {
                        mVar2 = mVar4;
                    }
                    mVar2.i();
                    l.f36764b.getClass();
                    return l.f36765c;
                }
                if (iE == 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iE == 4) {
                    if (j11 >= f36722e.get(this)) {
                        break;
                    }
                    mVar4.a();
                    break;
                }
                if (iE == 5) {
                    mVar4.a();
                }
                mVar3 = mVar4;
            }
            bVar.getClass();
            return unit;
        }
        l.b bVar2 = l.f36764b;
        Throwable thR = r();
        bVar2.getClass();
        return l.b.a(thR);
    }

    public final boolean h(long j10) {
        return j10 < f36723f.get(this) || j10 < f36722e.get(this) + ((long) this.f36730a);
    }

    @Override // p348ve.z
    public final boolean i() {
        return v(f36721d.get(this), false);
    }

    @Override // p348ve.y
    @NotNull
    public final j<E> iterator() {
        return new a();
    }

    public final boolean j(@Nullable Throwable th, boolean z10) {
        boolean z11;
        long j10;
        long j11;
        long j12;
        Object obj;
        long j13;
        long j14;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f36721d;
        if (z10) {
            do {
                j14 = atomicLongFieldUpdater.get(this);
                if (((int) (j14 >> 60)) != 0) {
                    break;
                }
                m<Object> mVar = g.f36741a;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j14, (((long) 1) << 60) + (j14 & 1152921504606846975L)));
        }
        C c10 = g.f36759s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36728k;
            if (atomicReferenceFieldUpdater.compareAndSet(this, c10, th)) {
                z11 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != c10) {
                z11 = false;
                break;
            }
        }
        if (z10) {
            do {
                j13 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j13, (((long) 3) << 60) + (j13 & 1152921504606846975L)));
        } else {
            do {
                j10 = atomicLongFieldUpdater.get(this);
                int i10 = (int) (j10 >> 60);
                if (i10 == 0) {
                    j11 = j10 & 1152921504606846975L;
                    j12 = 2;
                } else {
                    if (i10 != 1) {
                        break;
                    }
                    j11 = j10 & 1152921504606846975L;
                    j12 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j10, (j12 << 60) + j11));
        }
        i();
        if (z11) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f36729l;
                obj = atomicReferenceFieldUpdater2.get(this);
                C c11 = obj == null ? g.f36757q : g.f36758r;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, c11)) {
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj);
            }
            if (obj != null) {
                P.e(1, obj);
                ((Function1) obj).invoke(o());
            }
        }
        return z11;
    }

    public final m<E> k(long j10) {
        Object objA;
        long j11;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj = f36727j.get(this);
        m mVar = (m) f36725h.get(this);
        if (mVar.f38128c > ((m) obj).f38128c) {
            obj = mVar;
        }
        m mVar2 = (m) f36726i.get(this);
        if (mVar2.f38128c > ((m) obj).f38128c) {
            obj = mVar2;
        }
        AbstractC3390c abstractC3390c = (AbstractC3390c) obj;
        C c10 = C3389b.f38082a;
        loop0: while (true) {
            abstractC3390c.getClass();
            Object obj2 = AbstractC3390c.f38083a.get(abstractC3390c);
            C c11 = C3389b.f38082a;
            objA = null;
            if (obj2 == c11) {
                break;
            }
            AbstractC3390c abstractC3390c2 = (AbstractC3390c) obj2;
            if (abstractC3390c2 == null) {
                do {
                    atomicReferenceFieldUpdater = AbstractC3390c.f38083a;
                    if (atomicReferenceFieldUpdater.compareAndSet(abstractC3390c, null, c11)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(abstractC3390c) == null);
            } else {
                abstractC3390c = abstractC3390c2;
            }
        }
        m<E> mVar3 = (m) abstractC3390c;
        if (x()) {
            m<E> mVar4 = mVar3;
            loop2: while (true) {
                int i10 = g.f36742b - 1;
                while (true) {
                    if (-1 < i10) {
                        j11 = (mVar4.f38128c * ((long) g.f36742b)) + ((long) i10);
                        if (j11 >= f36722e.get(this)) {
                            while (true) {
                                Object objL = mVar4.l(i10);
                                if (objL != null && objL != g.f36745e) {
                                    if (objL != g.f36744d) {
                                        break;
                                    }
                                    break loop2;
                                }
                                if (mVar4.k(i10, objL, g.f36752l)) {
                                    mVar4.i();
                                    break;
                                }
                            }
                            i10--;
                        }
                    } else {
                        mVar4 = (m) ((AbstractC3390c) AbstractC3390c.f38084b.get(mVar4));
                        if (mVar4 == null) {
                        }
                    }
                    j11 = -1;
                    break;
                }
            }
            if (j11 != -1) {
                l(j11);
            }
        }
        loop5: for (m<E> mVar5 = mVar3; mVar5 != null; mVar5 = (m) ((AbstractC3390c) AbstractC3390c.f38084b.get(mVar5))) {
            for (int i11 = g.f36742b - 1; -1 < i11; i11--) {
                if ((mVar5.f38128c * ((long) g.f36742b)) + ((long) i11) < j10) {
                    break loop5;
                }
                while (true) {
                    Object objL2 = mVar5.l(i11);
                    if (objL2 != null && objL2 != g.f36745e) {
                        if (!(objL2 instanceof A)) {
                            if (!(objL2 instanceof Z0)) {
                                break;
                            }
                            if (mVar5.k(i11, objL2, g.f36752l)) {
                                objA = k.a(objA, objL2);
                                mVar5.m(i11, true);
                                break;
                            }
                        } else {
                            if (mVar5.k(i11, objL2, g.f36752l)) {
                                objA = k.a(objA, ((A) objL2).f36715a);
                                mVar5.m(i11, true);
                                break;
                            }
                        }
                    } else {
                        if (mVar5.k(i11, objL2, g.f36752l)) {
                            mVar5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (objA != null) {
            if (objA instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) objA;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    C((Z0) arrayList.get(size), true);
                }
            } else {
                C((Z0) objA, true);
            }
        }
        return mVar3;
    }

    public final void l(long j10) {
        I iB;
        m<E> mVar = (m) f36726i.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f36722e;
            long j11 = atomicLongFieldUpdater.get(this);
            if (j10 < Math.max(((long) this.f36730a) + j11, f36723f.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j11, j11 + 1)) {
                long j12 = g.f36742b;
                long j13 = j11 / j12;
                int i10 = (int) (j11 % j12);
                if (mVar.f38128c != j13) {
                    m<E> mVarN = n(j13, mVar);
                    if (mVarN == null) {
                        continue;
                    } else {
                        mVar = mVarN;
                    }
                }
                Object objG = G(mVar, i10, j11, null);
                if (objG != g.f36755o) {
                    mVar.a();
                    Function1<E, Unit> function1 = this.f36731b;
                    if (function1 != null && (iB = v.b(function1, objG, null)) != null) {
                        throw iB;
                    }
                } else if (j11 < s()) {
                    mVar.a();
                }
            }
        }
    }

    public final void m() {
        Object objA;
        if (y()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36727j;
        m<E> mVar = (m) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = f36723f.getAndIncrement(this);
            long j10 = andIncrement / ((long) g.f36742b);
            if (s() <= andIncrement) {
                if (mVar.f38128c < j10 && mVar.c() != 0) {
                    z(j10, mVar);
                }
                u(this);
                return;
            }
            if (mVar.f38128c != j10) {
                f fVar = f.f36740a;
                while (true) {
                    objA = C3389b.a(mVar, j10, fVar);
                    if (!A.b(objA)) {
                        z zVarA = A.a(objA);
                        while (true) {
                            z zVar = (z) atomicReferenceFieldUpdater.get(this);
                            if (zVar.f38128c >= zVarA.f38128c) {
                                break;
                            }
                            if (!zVarA.j()) {
                                break;
                            }
                            do {
                                if (atomicReferenceFieldUpdater.compareAndSet(this, zVar, zVarA)) {
                                    if (!zVar.f()) {
                                        break;
                                    }
                                    zVar.e();
                                    break;
                                }
                            } while (atomicReferenceFieldUpdater.get(this) == zVar);
                            if (zVarA.f()) {
                                zVarA.e();
                            }
                        }
                    } else {
                        break;
                    }
                }
                m<E> mVar2 = null;
                if (A.b(objA)) {
                    i();
                    z(j10, mVar);
                    u(this);
                } else {
                    m<E> mVar3 = (m) A.a(objA);
                    long j11 = mVar3.f38128c;
                    if (j11 > j10) {
                        long j12 = j11 * ((long) g.f36742b);
                        if (f36723f.compareAndSet(this, andIncrement + 1, j12)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f36724g;
                            if ((atomicLongFieldUpdater.addAndGet(this, j12 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            u(this);
                        }
                    } else {
                        mVar2 = mVar3;
                    }
                }
                if (mVar2 == null) {
                    continue;
                } else {
                    mVar = mVar2;
                }
            }
            int i10 = (int) (andIncrement % ((long) g.f36742b));
            Object objL = mVar.l(i10);
            boolean z10 = objL instanceof Z0;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f36722e;
            if (!z10 || andIncrement < atomicLongFieldUpdater2.get(this) || !mVar.k(i10, objL, g.f36747g)) {
                while (true) {
                    Object objL2 = mVar.l(i10);
                    if (objL2 instanceof Z0) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (mVar.k(i10, objL2, new A((Z0) objL2))) {
                                u(this);
                                return;
                            }
                        } else if (mVar.k(i10, objL2, g.f36747g)) {
                            if (!F(objL2, mVar, i10)) {
                                mVar.o(i10, g.f36750j);
                                mVar.i();
                                break;
                            } else {
                                mVar.o(i10, g.f36744d);
                                u(this);
                                return;
                            }
                        }
                    } else {
                        if (objL2 == g.f36750j) {
                            break;
                        }
                        if (objL2 == null) {
                            if (mVar.k(i10, objL2, g.f36745e)) {
                                u(this);
                                return;
                            }
                        } else if (objL2 == g.f36744d || objL2 == g.f36748h || objL2 == g.f36749i || objL2 == g.f36751k || objL2 == g.f36752l) {
                            u(this);
                            return;
                        } else if (objL2 != g.f36746f) {
                            throw new IllegalStateException(("Unexpected cell state: " + objL2).toString());
                        }
                    }
                }
                u(this);
            } else if (F(objL, mVar, i10)) {
                mVar.o(i10, g.f36744d);
                u(this);
                return;
            } else {
                mVar.o(i10, g.f36750j);
                mVar.i();
                u(this);
            }
        }
    }

    public final m<E> n(long j10, m<E> mVar) {
        Object objA;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j11;
        m<Object> mVar2 = g.f36741a;
        f fVar = f.f36740a;
        loop0: while (true) {
            objA = C3389b.a(mVar, j10, fVar);
            if (!A.b(objA)) {
                z zVarA = A.a(objA);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36726i;
                    z zVar = (z) atomicReferenceFieldUpdater.get(this);
                    if (zVar.f38128c >= zVarA.f38128c) {
                        break loop0;
                    }
                    if (!zVarA.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, zVar, zVarA)) {
                            if (!zVar.f()) {
                                break loop0;
                            }
                            zVar.e();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == zVar);
                    if (zVarA.f()) {
                        zVarA.e();
                    }
                }
            } else {
                break;
            }
        }
        if (A.b(objA)) {
            i();
            if (mVar.f38128c * ((long) g.f36742b) >= s()) {
                return null;
            }
            mVar.a();
            return null;
        }
        m<E> mVar3 = (m) A.a(objA);
        boolean zY = y();
        long j12 = mVar3.f38128c;
        if (!zY && j10 <= f36723f.get(this) / ((long) g.f36742b)) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f36727j;
                z zVar2 = (z) atomicReferenceFieldUpdater2.get(this);
                if (zVar2.f38128c >= j12 || !mVar3.j()) {
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, zVar2, mVar3)) {
                        if (!zVar2.f()) {
                            break loop3;
                        }
                        zVar2.e();
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == zVar2);
                if (mVar3.f()) {
                    mVar3.e();
                }
            }
        }
        if (j12 <= j10) {
            return mVar3;
        }
        long j13 = ((long) g.f36742b) * j12;
        do {
            atomicLongFieldUpdater = f36722e;
            j11 = atomicLongFieldUpdater.get(this);
            if (j11 >= j13) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j11, j13));
        if (j12 * ((long) g.f36742b) >= s()) {
            return null;
        }
        mVar3.a();
        return null;
    }

    @Nullable
    public final Throwable o() {
        return (Throwable) f36728k.get(this);
    }

    @NotNull
    public final Be.b p() {
        C0481c c0481c = C0481c.f36738a;
        Intrinsics.d(c0481c, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        P.e(3, c0481c);
        d dVar = d.f36739a;
        Intrinsics.d(dVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        P.e(3, dVar);
        return new Be.b(this, c0481c, dVar, this.f36732c);
    }

    public final Throwable q() {
        Throwable thO = o();
        return thO == null ? new p("Channel was closed") : thO;
    }

    @NotNull
    public final Throwable r() {
        Throwable thO = o();
        return thO == null ? new q("Channel was closed") : thO;
    }

    public final long s() {
        return f36721d.get(this) & 1152921504606846975L;
    }

    @Override // p348ve.z
    public final void t(@NotNull t tVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = f36729l;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, tVar)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            C c10 = g.f36757q;
            if (obj != c10) {
                if (obj == g.f36758r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
            C c11 = g.f36758r;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, c10, c11)) {
                    tVar.invoke(o());
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == c10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder();
        int i10 = (int) (f36721d.get(this) >> 60);
        if (i10 == 2) {
            sb2.append("closed,");
        } else if (i10 == 3) {
            sb2.append("cancelled,");
        }
        sb2.append("capacity=" + this.f36730a + ',');
        sb2.append("data=[");
        int i11 = 0;
        List listG = p.g(f36726i.get(this), f36725h.get(this), f36727j.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listG) {
            if (((m) obj) != g.f36741a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j10 = ((m) next).f38128c;
            do {
                Object next2 = it.next();
                long j11 = ((m) next2).f38128c;
                if (j10 > j11) {
                    next = next2;
                    j10 = j11;
                }
            } while (it.hasNext());
        }
        m mVar = (m) next;
        long j12 = f36722e.get(this);
        long jS = s();
        loop2: while (true) {
            int i12 = g.f36742b;
            for (int i13 = i11; i13 < i12; i13++) {
                long j13 = (mVar.f38128c * ((long) g.f36742b)) + ((long) i13);
                if (j13 >= jS && j13 >= j12) {
                    break loop2;
                }
                Object objL = mVar.l(i13);
                Object obj2 = mVar.f36769f.get(i13 * 2);
                if (objL instanceof InterfaceC3285j) {
                    string = (jS > j13 || j13 >= j12) ? (j12 > j13 || j13 >= jS) ? "cont" : "send" : "receive";
                } else if (objL instanceof f) {
                    string = (jS > j13 || j13 >= j12) ? (j12 > j13 || j13 >= jS) ? "select" : "onSend" : "onReceive";
                } else if (objL instanceof x) {
                    string = "receiveCatching";
                } else if (objL instanceof b) {
                    string = "sendBroadcast";
                } else if (objL instanceof A) {
                    string = "EB(" + objL + ')';
                } else if (Intrinsics.a(objL, g.f36746f) || Intrinsics.a(objL, g.f36747g)) {
                    string = "resuming_sender";
                } else {
                    if (objL != null && !objL.equals(g.f36745e) && !objL.equals(g.f36749i) && !objL.equals(g.f36748h) && !objL.equals(g.f36751k) && !objL.equals(g.f36750j) && !objL.equals(g.f36752l)) {
                        string = objL.toString();
                    }
                }
                if (obj2 != null) {
                    sb2.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb2.append(string + ',');
                }
            }
            mVar = (m) mVar.c();
            if (mVar == null) {
                break;
            }
            i11 = 0;
        }
        Intrinsics.checkNotNullParameter(sb2, "<this>");
        if (sb2.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (sb2.charAt(StringsKt.D(sb2)) == ',') {
            Intrinsics.checkNotNullExpressionValue(sb2.deleteCharAt(sb2.length() - 1), "deleteCharAt(...)");
        }
        sb2.append("]");
        return sb2.toString();
    }

    public final boolean v(long j10, boolean z10) {
        int i10 = (int) (j10 >> 60);
        if (i10 == 0 || i10 == 1) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f36722e;
        if (i10 == 2) {
            k(j10 & 1152921504606846975L);
            if (z10) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36726i;
                    m<E> mVarN = (m) atomicReferenceFieldUpdater.get(this);
                    long j11 = atomicLongFieldUpdater.get(this);
                    if (s() <= j11) {
                        break;
                    }
                    long j12 = g.f36742b;
                    long j13 = j11 / j12;
                    if (mVarN.f38128c != j13 && (mVarN = n(j13, mVarN)) == null) {
                        if (((m) atomicReferenceFieldUpdater.get(this)).f38128c < j13) {
                            break;
                        }
                    } else {
                        mVarN.a();
                        int i11 = (int) (j11 % j12);
                        while (true) {
                            Object objL = mVarN.l(i11);
                            if (objL != null && objL != g.f36745e) {
                                if (objL != g.f36744d) {
                                    if (objL != g.f36750j && objL != g.f36752l && objL != g.f36749i && objL != g.f36748h) {
                                        if (objL != g.f36747g) {
                                            if (objL == g.f36746f || j11 != atomicLongFieldUpdater.get(this)) {
                                                break;
                                                break;
                                            }
                                            return false;
                                        }
                                        return false;
                                    }
                                    break;
                                    break;
                                    break;
                                    break;
                                }
                                return false;
                            }
                            if (mVarN.k(i11, objL, g.f36748h)) {
                                m();
                                break;
                            }
                        }
                        f36722e.compareAndSet(this, j11, j11 + 1);
                    }
                }
            }
        } else {
            if (i10 != 3) {
                throw new IllegalStateException(Dc.a.k(i10, "unexpected close status: ").toString());
            }
            m<E> mVarK = k(j10 & 1152921504606846975L);
            I iB = null;
            Object objA = null;
            loop0: do {
                for (int i12 = g.f36742b - 1; -1 < i12; i12--) {
                    long j14 = (mVarK.f38128c * ((long) g.f36742b)) + ((long) i12);
                    while (true) {
                        Object objL2 = mVarK.l(i12);
                        if (objL2 == g.f36749i) {
                            break loop0;
                        }
                        C c10 = g.f36744d;
                        AtomicReferenceArray atomicReferenceArray = mVarK.f36769f;
                        Function1<E, Unit> function1 = this.f36731b;
                        if (objL2 != c10) {
                            if (objL2 != g.f36745e && objL2 != null) {
                                if (!(objL2 instanceof Z0) && !(objL2 instanceof A)) {
                                    C c11 = g.f36747g;
                                    if (objL2 == c11 || objL2 == g.f36746f) {
                                        break loop0;
                                    }
                                    if (objL2 != c11) {
                                        break;
                                    }
                                } else {
                                    if (j14 < atomicLongFieldUpdater.get(this)) {
                                        break loop0;
                                    }
                                    Z0 z11 = objL2 instanceof A ? ((A) objL2).f36715a : (Z0) objL2;
                                    if (mVarK.k(i12, objL2, g.f36752l)) {
                                        if (function1 != null) {
                                            iB = v.b(function1, atomicReferenceArray.get(i12 * 2), iB);
                                        }
                                        objA = k.a(objA, z11);
                                        mVarK.n(i12, null);
                                        mVarK.i();
                                        break;
                                    }
                                }
                            } else if (mVarK.k(i12, objL2, g.f36752l)) {
                                mVarK.i();
                                break;
                            }
                        } else {
                            if (j14 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            if (mVarK.k(i12, objL2, g.f36752l)) {
                                if (function1 != null) {
                                    iB = v.b(function1, atomicReferenceArray.get(i12 * 2), iB);
                                }
                                mVarK.n(i12, null);
                                mVarK.i();
                                break;
                            }
                        }
                    }
                }
                mVarK = (m) ((AbstractC3390c) AbstractC3390c.f38084b.get(mVarK));
            } while (mVarK != null);
            if (objA != null) {
                if (objA instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) objA;
                    for (int size = arrayList.size() - 1; -1 < size; size--) {
                        C((Z0) arrayList.get(size), false);
                    }
                } else {
                    C((Z0) objA, false);
                }
            }
            if (iB != null) {
                throw iB;
            }
        }
        return true;
    }

    public final boolean w() {
        return v(f36721d.get(this), true);
    }

    public boolean x() {
        return false;
    }

    public final boolean y() {
        long j10 = f36723f.get(this);
        return j10 == 0 || j10 == Long.MAX_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z(long j10, m<E> mVar) {
        m<E> mVar2;
        m<E> mVar3;
        while (mVar.f38128c < j10 && (mVar3 = (m) mVar.c()) != null) {
            mVar = mVar3;
        }
        while (true) {
            if (!mVar.d() || (mVar2 = (m) mVar.c()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36727j;
                    z zVar = (z) atomicReferenceFieldUpdater.get(this);
                    if (zVar.f38128c >= mVar.f38128c) {
                        return;
                    }
                    if (!mVar.j()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, zVar, mVar)) {
                            if (zVar.f()) {
                                zVar.e();
                                return;
                            }
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == zVar);
                    if (mVar.f()) {
                        mVar.e();
                    }
                }
            } else {
                mVar = mVar2;
            }
        }
    }
}
