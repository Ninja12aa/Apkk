package p316te;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.P;
import p203md.n;
import p395ye.C;
import p395ye.m;
import p395ye.o;

/* JADX INFO: renamed from: te.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\f\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\n·\u0001¸\u0001¹\u0001º\u0001»\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0004J\u001f\u0010\u001f\u001a\u00020 2\u0014\u0010!\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u001b0\"H\u0082\bJ\u001c\u0010'\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001c\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u000eH\u0002J \u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010\u001c\u001a\u00020(2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0-H\u0002J\u001e\u0010.\u001a\u00020\u001b2\u0006\u0010/\u001a\u00020+2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0-H\u0002J\u001a\u00100\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u000eH\u0002J\u001a\u00103\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u0002012\b\u00102\u001a\u0004\u0018\u00010\u000eH\u0002J\u0018\u00104\u001a\u00020\u001b2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020+H\u0002J\u0010\u00108\u001a\u00020\u00052\u0006\u00107\u001a\u00020+H\u0002J\u0016\u00109\u001a\u00020\u001b*\u0002062\b\u00107\u001a\u0004\u0018\u00010+H\u0002J/\u0010:\u001a\u00020\u001b2\u0006\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010+2\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u00050\"H\u0082\bJ\u0006\u0010=\u001a\u00020\u0005J\u0012\u0010>\u001a\u00020?2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000eH\u0002J\b\u0010@\u001a\u00020\u001bH\u0014J\u000f\u0010A\u001a\u00060Bj\u0002`C¢\u0006\u0002\u0010DJ!\u0010E\u001a\u00060Bj\u0002`C*\u00020+2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010GH\u0004¢\u0006\u0002\u0010HJ/\u0010N\u001a\u00020O2'\u0010P\u001a#\u0012\u0015\u0012\u0013\u0018\u00010+¢\u0006\f\bQ\u0012\b\bR\u0012\u0004\b\b(7\u0012\u0004\u0012\u00020\u001b0\"j\u0002`SJ?\u0010N\u001a\u00020O2\u0006\u0010T\u001a\u00020\u00052\u0006\u0010U\u001a\u00020\u00052'\u0010P\u001a#\u0012\u0015\u0012\u0013\u0018\u00010+¢\u0006\f\bQ\u0012\b\bR\u0012\u0004\b\b(7\u0012\u0004\u0012\u00020\u001b0\"j\u0002`SJ\u001d\u0010V\u001a\u00020O2\u0006\u0010U\u001a\u00020\u00052\u0006\u0010W\u001a\u00020<H\u0000¢\u0006\u0002\bXJ+\u0010Y\u001a\u00020\u00052\u0006\u0010W\u001a\u00020<2\u0018\u0010Z\u001a\u0014\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u00050[H\u0082\bJ\u0010\u0010\\\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020]H\u0002J\u0010\u0010^\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020<H\u0002J\u000e\u0010_\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010`J\b\u0010a\u001a\u00020\u0005H\u0002J\u000e\u0010b\u001a\u00020\u001bH\u0082@¢\u0006\u0002\u0010`J\u001e\u0010i\u001a\u00020\u001b2\n\u0010j\u001a\u0006\u0012\u0002\b\u00030k2\b\u0010l\u001a\u0004\u0018\u00010\u000eH\u0002J\u0015\u0010m\u001a\u00020\u001b2\u0006\u0010W\u001a\u00020<H\u0000¢\u0006\u0002\bnJ\u001d\u0010q\u001a\u00020\u001b2\u000e\u00107\u001a\n\u0018\u00010Bj\u0004\u0018\u0001`CH\u0016¢\u0006\u0002\u0010rJ\b\u0010s\u001a\u00020GH\u0014J\u0012\u0010q\u001a\u00020\u00052\b\u00107\u001a\u0004\u0018\u00010+H\u0017J\u0010\u0010t\u001a\u00020\u001b2\u0006\u00107\u001a\u00020+H\u0016J\u000e\u0010u\u001a\u00020\u001b2\u0006\u0010v\u001a\u00020\u0003J\u0010\u0010w\u001a\u00020\u00052\u0006\u00107\u001a\u00020+H\u0016J\u0010\u0010x\u001a\u00020\u00052\b\u00107\u001a\u0004\u0018\u00010+J\u0017\u0010y\u001a\u00020\u00052\b\u00107\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0002\bzJ\u0014\u0010{\u001a\u0004\u0018\u00010\u000e2\b\u00107\u001a\u0004\u0018\u00010\u000eH\u0002J&\u0010|\u001a\u00020}2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010G2\n\b\u0002\u00107\u001a\u0004\u0018\u00010+H\u0080\b¢\u0006\u0002\b~J\u0011\u0010\u007f\u001a\u00060Bj\u0002`CH\u0016¢\u0006\u0002\u0010DJ\u0013\u0010\u0080\u0001\u001a\u00020+2\b\u00107\u001a\u0004\u0018\u00010\u000eH\u0002J\u0015\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u000e2\b\u00107\u001a\u0004\u0018\u00010\u000eH\u0002J\u0013\u0010\u0082\u0001\u001a\u0004\u0018\u0001062\u0006\u0010\u001c\u001a\u000201H\u0002J\u0019\u0010\u0083\u0001\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u0002012\u0006\u0010/\u001a\u00020+H\u0002J\u0019\u0010\u0084\u0001\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0003\b\u0085\u0001J\u001b\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u000e2\b\u0010)\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0003\b\u0087\u0001J\u001f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000e2\b\u0010)\u001a\u0004\u0018\u00010\u000eH\u0002J\u001d\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001c\u001a\u0002012\b\u0010)\u001a\u0004\u0018\u00010\u000eH\u0002J&\u0010\u008d\u0001\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020(2\b\u0010\u008e\u0001\u001a\u00030\u008f\u00012\b\u0010)\u001a\u0004\u0018\u00010\u000eH\u0082\u0010J%\u0010\u0090\u0001\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020(2\b\u0010\u0091\u0001\u001a\u00030\u008f\u00012\b\u0010)\u001a\u0004\u0018\u00010\u000eH\u0002J\u0011\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u008f\u0001*\u00030\u0093\u0001H\u0002J\u0010\u0010\u0098\u0001\u001a\u00020\u00102\u0007\u0010\u008e\u0001\u001a\u00020\u0002J\u0018\u0010\u0099\u0001\u001a\u00020\u001b2\u0007\u0010\u009a\u0001\u001a\u00020+H\u0010¢\u0006\u0003\b\u009b\u0001J\u0012\u0010T\u001a\u00020\u001b2\b\u00107\u001a\u0004\u0018\u00010+H\u0014J\u0012\u0010\u009f\u0001\u001a\u00020\u00052\u0007\u0010\u009a\u0001\u001a\u00020+H\u0014J\u0013\u0010 \u0001\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000eH\u0014J\u0013\u0010¡\u0001\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000eH\u0014J\t\u0010¢\u0001\u001a\u00020GH\u0016J\t\u0010£\u0001\u001a\u00020GH\u0007J\u000f\u0010¤\u0001\u001a\u00020GH\u0010¢\u0006\u0003\b¥\u0001J\u0013\u0010¦\u0001\u001a\u00020G2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000eH\u0002J\t\u0010ª\u0001\u001a\u0004\u0018\u00010+J\u0011\u0010«\u0001\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0003\b¬\u0001J\u0011\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u000eH\u0084@¢\u0006\u0002\u0010`J\u0011\u0010®\u0001\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0002\u0010`J\u001f\u0010´\u0001\u001a\u00020\u001b2\n\u0010j\u001a\u0006\u0012\u0002\b\u00030k2\b\u0010l\u001a\u0004\u0018\u00010\u000eH\u0002J \u0010µ\u0001\u001a\u0004\u0018\u00010\u000e2\b\u0010l\u001a\u0004\u0018\u00010\u000e2\t\u0010¶\u0001\u001a\u0004\u0018\u00010\u000eH\u0002R\u0015\u0010\b\u001a\u0006\u0012\u0002\b\u00030\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rX\u0082\u0004R\u0011\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\rX\u0082\u0004R(\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0011\u0010%\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b%\u0010$R\u0011\u0010&\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b&\u0010$R\u0016\u0010I\u001a\u0004\u0018\u00010+8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0014\u0010L\u001a\u00020\u00058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bM\u0010$R\u0017\u0010c\u001a\u00020d8F¢\u0006\f\u0012\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u0014\u0010o\u001a\u00020\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bp\u0010$R\u001f\u0010\u008a\u0001\u001a\u0004\u0018\u00010+*\u0004\u0018\u00010\u000e8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001b\u0010\u0094\u0001\u001a\t\u0012\u0004\u0012\u00020\u00010\u0095\u00018F¢\u0006\b\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0016\u0010\u009c\u0001\u001a\u00020\u00058TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b\u009c\u0001\u0010$R\u0016\u0010\u009d\u0001\u001a\u00020\u00058PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b\u009e\u0001\u0010$R\u001b\u0010§\u0001\u001a\u00020\u0005*\u0002018BX\u0082\u0004¢\u0006\b\u001a\u0006\b§\u0001\u0010¨\u0001R\u0013\u0010©\u0001\u001a\u00020\u00058F¢\u0006\u0007\u001a\u0005\b©\u0001\u0010$R#\u0010¯\u0001\u001a\u0007\u0012\u0002\b\u00030°\u00018DX\u0084\u0004¢\u0006\u000f\u0012\u0005\b±\u0001\u0010f\u001a\u0006\b²\u0001\u0010³\u0001¨\u0006¼\u0001"}, d2 = {"Lkotlinx/coroutines/JobSupport;", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/ChildJob;", "Lkotlinx/coroutines/ParentJob;", "active", "", "<init>", "(Z)V", Constants.KEY, "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "_state", "Lkotlinx/atomicfu/AtomicRef;", "", "_parentHandle", "Lkotlinx/coroutines/ChildHandle;", "value", "parentHandle", "getParentHandle$kotlinx_coroutines_core", "()Lkotlinx/coroutines/ChildHandle;", "setParentHandle$kotlinx_coroutines_core", "(Lkotlinx/coroutines/ChildHandle;)V", "parent", "getParent", "()Lkotlinx/coroutines/Job;", "initParentJob", "", "state", "getState$kotlinx_coroutines_core", "()Ljava/lang/Object;", "loopOnState", "", "block", "Lkotlin/Function1;", "isActive", "()Z", "isCompleted", "isCancelled", "finalizeFinishingState", "Lkotlinx/coroutines/JobSupport$Finishing;", "proposedUpdate", "getFinalRootCause", "", "exceptions", "", "addSuppressedExceptions", "rootCause", "tryFinalizeSimpleState", "Lkotlinx/coroutines/Incomplete;", "update", "completeStateFinalization", "notifyCancelling", "list", "Lkotlinx/coroutines/NodeList;", "cause", "cancelParent", "notifyCompletion", "notifyHandlers", "predicate", "Lkotlinx/coroutines/JobNode;", "start", "startInternal", "", "onStart", "getCancellationException", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "()Ljava/util/concurrent/CancellationException;", "toCancellationException", "message", "", "(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;", "completionCause", "getCompletionCause", "()Ljava/lang/Throwable;", "completionCauseHandled", "getCompletionCauseHandled", "invokeOnCompletion", "Lkotlinx/coroutines/DisposableHandle;", "handler", "Lkotlin/ParameterName;", io.flutter.plugins.firebase.analytics.Constants.NAME, "Lkotlinx/coroutines/CompletionHandler;", "onCancelling", "invokeImmediately", "invokeOnCompletionInternal", "node", "invokeOnCompletionInternal$kotlinx_coroutines_core", "tryPutNodeIntoList", "tryAdd", "Lkotlin/Function2;", "promoteEmptyToNodeList", "Lkotlinx/coroutines/Empty;", "promoteSingleToNodeList", "join", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "joinInternal", "joinSuspend", "onJoin", "Lkotlinx/coroutines/selects/SelectClause0;", "getOnJoin$annotations", "()V", "getOnJoin", "()Lkotlinx/coroutines/selects/SelectClause0;", "registerSelectForOnJoin", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "ignoredParam", "removeNode", "removeNode$kotlinx_coroutines_core", "onCancelComplete", "getOnCancelComplete$kotlinx_coroutines_core", "cancel", "(Ljava/util/concurrent/CancellationException;)V", "cancellationExceptionMessage", "cancelInternal", "parentCancelled", "parentJob", "childCancelled", "cancelCoroutine", "cancelImpl", "cancelImpl$kotlinx_coroutines_core", "cancelMakeCompleting", "defaultCancellationException", "Lkotlinx/coroutines/JobCancellationException;", "defaultCancellationException$kotlinx_coroutines_core", "getChildJobCancellationCause", "createCauseException", "makeCancelling", "getOrPromoteCancellingList", "tryMakeCancelling", "makeCompleting", "makeCompleting$kotlinx_coroutines_core", "makeCompletingOnce", "makeCompletingOnce$kotlinx_coroutines_core", "tryMakeCompleting", "tryMakeCompletingSlowPath", "exceptionOrNull", "getExceptionOrNull", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "tryWaitForChild", "child", "Lkotlinx/coroutines/ChildHandleNode;", "continueCompleting", "lastChild", "nextChild", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "children", "Lkotlin/sequences/Sequence;", "getChildren", "()Lkotlin/sequences/Sequence;", "attachChild", "handleOnCompletionException", Constants.EXCEPTION, "handleOnCompletionException$kotlinx_coroutines_core", "isScopedCoroutine", "handlesException", "getHandlesException$kotlinx_coroutines_core", "handleJobException", "onCompletionInternal", "afterCompletion", "toString", "toDebugString", "nameString", "nameString$kotlinx_coroutines_core", "stateString", "isCancelling", "(Lkotlinx/coroutines/Incomplete;)Z", "isCompletedExceptionally", "getCompletionExceptionOrNull", "getCompletedInternal", "getCompletedInternal$kotlinx_coroutines_core", "awaitInternal", "awaitSuspend", "onAwaitInternal", "Lkotlinx/coroutines/selects/SelectClause1;", "getOnAwaitInternal$annotations", "getOnAwaitInternal", "()Lkotlinx/coroutines/selects/SelectClause1;", "onAwaitInternalRegFunc", "onAwaitInternalProcessResFunc", "result", "SelectOnJoinCompletionHandler", "Finishing", "ChildCompletion", "AwaitContinuation", "SelectOnAwaitCompletionHandler", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class C3311w0 implements InterfaceC3301r0, r, H0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f36352a = AtomicReferenceFieldUpdater.newUpdater(C3311w0.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f36353b = AtomicReferenceFieldUpdater.newUpdater(C3311w0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: te.w0$a */
    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lkotlinx/coroutines/JobSupport$AwaitContinuation;", "T", "Lkotlinx/coroutines/CancellableContinuationImpl;", "delegate", "Lkotlin/coroutines/Continuation;", "job", "Lkotlinx/coroutines/JobSupport;", "<init>", "(Lkotlin/coroutines/Continuation;Lkotlinx/coroutines/JobSupport;)V", "getContinuationCancellationCause", "", "parent", "Lkotlinx/coroutines/Job;", "nameString", "", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> extends C3289l<T> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @NotNull
        public final C3311w0 f36354i;

        public a(@NotNull p045cd.b<? super T> bVar, @NotNull C3311w0 c3311w0) {
            super(bVar, 1);
            this.f36354i = c3311w0;
        }

        @Override // p316te.C3289l
        @NotNull
        public final String A() {
            return "AwaitContinuation";
        }

        @Override // p316te.C3289l
        @NotNull
        public final Throwable o(@NotNull C3311w0 c3311w0) {
            Throwable thD;
            C3311w0 c3311w1 = this.f36354i;
            c3311w1.getClass();
            Object obj = C3311w0.f36352a.get(c3311w1);
            if (!(obj instanceof c) || (thD = ((c) obj).d()) == null) {
                return obj instanceof C3308v ? ((C3308v) obj).f36350a : c3311w0.o();
            }
            return thD;
        }
    }

    /* JADX INFO: renamed from: te.w0$b */
    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lkotlinx/coroutines/JobSupport$ChildCompletion;", "Lkotlinx/coroutines/JobNode;", "parent", "Lkotlinx/coroutines/JobSupport;", "state", "Lkotlinx/coroutines/JobSupport$Finishing;", "child", "Lkotlinx/coroutines/ChildHandleNode;", "proposedUpdate", "", "<init>", "(Lkotlinx/coroutines/JobSupport;Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)V", "onCancelling", "", "getOnCancelling", "()Z", "invoke", "", "cause", "", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends AbstractC3309v0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final C3311w0 f36355e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public final c f36356f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NotNull
        public final C3299q f36357g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public final Object f36358h;

        public b(@NotNull C3311w0 c3311w0, @NotNull c cVar, @NotNull C3299q c3299q, @Nullable Object obj) {
            this.f36355e = c3311w0;
            this.f36356f = cVar;
            this.f36357g = c3299q;
            this.f36358h = obj;
        }

        @Override // p316te.AbstractC3309v0
        public final boolean j() {
            return false;
        }

        @Override // p316te.AbstractC3309v0
        public final void k(@Nullable Throwable th) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C3311w0.f36352a;
            C3311w0 c3311w0 = this.f36355e;
            c3311w0.getClass();
            C3299q c3299q = this.f36357g;
            C3299q c3299qZ = C3311w0.Z(c3299q);
            c cVar = this.f36356f;
            Object obj = this.f36358h;
            if (c3299qZ == null || !c3311w0.n0(cVar, c3299qZ, obj)) {
                D0 d10 = cVar.f36362a;
                d10.getClass();
                d10.d(new m(2), 2);
                C3299q c3299qZ2 = C3311w0.Z(c3299q);
                if (c3299qZ2 == null || !c3311w0.n0(cVar, c3299qZ2, obj)) {
                    c3311w0.w(c3311w0.I(cVar, obj));
                }
            }
        }
    }

    /* JADX INFO: renamed from: te.w0$c */
    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B!\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0$2\b\u0010%\u001a\u0004\u0018\u00010\tJ\u000e\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\tJ\u0018\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\t0*j\b\u0012\u0004\u0012\u00020\t`+H\u0002J\b\u0010,\u001a\u00020-H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\t\u0010\u000e\u001a\u00020\u000fX\u0082\u0004R$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0015X\u0082\u0004R(\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015X\u0082\u0004R(\u0010\u001b\u001a\u0004\u0018\u00010\u00012\b\u0010\u0010\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b \u0010\u0011R\u0011\u0010!\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b!\u0010\u0011R\u0014\u0010\"\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0011¨\u0006."}, d2 = {"Lkotlinx/coroutines/JobSupport$Finishing;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "Lkotlinx/coroutines/Incomplete;", "list", "Lkotlinx/coroutines/NodeList;", "isCompleting", "", "rootCause", "", "<init>", "(Lkotlinx/coroutines/NodeList;ZLjava/lang/Throwable;)V", "getList", "()Lkotlinx/coroutines/NodeList;", "_isCompleting", "Lkotlinx/atomicfu/AtomicBoolean;", "value", "()Z", "setCompleting", "(Z)V", "_rootCause", "Lkotlinx/atomicfu/AtomicRef;", "getRootCause", "()Ljava/lang/Throwable;", "setRootCause", "(Ljava/lang/Throwable;)V", "_exceptionsHolder", "exceptionsHolder", "getExceptionsHolder", "()Ljava/lang/Object;", "setExceptionsHolder", "(Ljava/lang/Object;)V", "isSealed", "isCancelling", "isActive", "sealLocked", "", "proposedException", "addExceptionLocked", "", Constants.EXCEPTION, "allocateList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "toString", "", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements InterfaceC3292m0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ AtomicIntegerFieldUpdater f36359b = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ AtomicReferenceFieldUpdater f36360c = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ AtomicReferenceFieldUpdater f36361d = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final D0 f36362a;

        public c(@NotNull D0 d10, boolean z10, @Nullable Throwable th) {
            this.f36362a = d10;
            this._isCompleting$volatile = z10 ? 1 : 0;
            this._rootCause$volatile = th;
        }

        @Override // p316te.InterfaceC3292m0
        /* JADX INFO: renamed from: a */
        public final boolean getF36295a() {
            return d() == null;
        }

        @Override // p316te.InterfaceC3292m0
        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final D0 getF36329a() {
            return this.f36362a;
        }

        public final void c(@NotNull Throwable th) {
            Throwable thD = d();
            if (thD == null) {
                f36360c.set(this, th);
                return;
            }
            if (th == thD) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36361d;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                atomicReferenceFieldUpdater.set(this, th);
                return;
            }
            if (!(obj instanceof Throwable)) {
                if (obj instanceof ArrayList) {
                    ((ArrayList) obj).add(th);
                    return;
                } else {
                    throw new IllegalStateException(("State is " + obj).toString());
                }
            }
            if (th == obj) {
                return;
            }
            ArrayList arrayList = new ArrayList(4);
            arrayList.add(obj);
            arrayList.add(th);
            atomicReferenceFieldUpdater.set(this, arrayList);
        }

        @Nullable
        public final Throwable d() {
            return (Throwable) f36360c.get(this);
        }

        public final boolean e() {
            return d() != null;
        }

        @NotNull
        public final ArrayList f(@Nullable Throwable th) {
            ArrayList arrayList;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36361d;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                arrayList = new ArrayList(4);
            } else if (obj instanceof Throwable) {
                ArrayList arrayList2 = new ArrayList(4);
                arrayList2.add(obj);
                arrayList = arrayList2;
            } else {
                if (!(obj instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + obj).toString());
                }
                arrayList = (ArrayList) obj;
            }
            Throwable thD = d();
            if (thD != null) {
                arrayList.add(0, thD);
            }
            if (th != null && !th.equals(thD)) {
                arrayList.add(th);
            }
            atomicReferenceFieldUpdater.set(this, C3317z0.f36376e);
            return arrayList;
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Finishing[cancelling=");
            sb2.append(e());
            sb2.append(", completing=");
            sb2.append(f36359b.get(this) == 1);
            sb2.append(", rootCause=");
            sb2.append(d());
            sb2.append(", exceptions=");
            sb2.append(f36361d.get(this));
            sb2.append(", list=");
            sb2.append(this.f36362a);
            sb2.append(']');
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: te.w0$d */
    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u0012\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lkotlinx/coroutines/JobSupport$SelectOnAwaitCompletionHandler;", "Lkotlinx/coroutines/JobNode;", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "<init>", "(Lkotlinx/coroutines/JobSupport;Lkotlinx/coroutines/selects/SelectInstance;)V", "onCancelling", "", "getOnCancelling", "()Z", "invoke", "", "cause", "", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class d extends AbstractC3309v0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final Be.f<?> f36363e;

        public d(Be.f<?> fVar) {
            this.f36363e = fVar;
        }

        @Override // p316te.AbstractC3309v0
        public final boolean j() {
            return false;
        }

        @Override // p316te.AbstractC3309v0
        public final void k(@Nullable Throwable th) {
            C3311w0 c3311w0 = C3311w0.this;
            c3311w0.getClass();
            Object objA = C3311w0.f36352a.get(c3311w0);
            if (!(objA instanceof C3308v)) {
                objA = C3317z0.a(objA);
            }
            this.f36363e.a(c3311w0, objA);
        }
    }

    /* JADX INFO: renamed from: te.w0$e */
    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u0012\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lkotlinx/coroutines/JobSupport$SelectOnJoinCompletionHandler;", "Lkotlinx/coroutines/JobNode;", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "<init>", "(Lkotlinx/coroutines/JobSupport;Lkotlinx/coroutines/selects/SelectInstance;)V", "onCancelling", "", "getOnCancelling", "()Z", "invoke", "", "cause", "", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class e extends AbstractC3309v0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final Be.f<?> f36365e;

        public e(Be.f<?> fVar) {
            this.f36365e = fVar;
        }

        @Override // p316te.AbstractC3309v0
        public final boolean j() {
            return false;
        }

        @Override // p316te.AbstractC3309v0
        public final void k(@Nullable Throwable th) {
            this.f36365e.a(C3311w0.this, Unit.f31176a);
        }
    }

    /* JADX INFO: renamed from: te.w0$f */
    /* JADX INFO: compiled from: JobSupport.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class f extends C2986p implements n<C3311w0, Be.f<?>, Object, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f36367a = new f();

        public f() {
            super(3, C3311w0.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        @Override // p203md.n
        public final Unit a(C3311w0 c3311w0, Be.f<?> fVar, Object obj) {
            Object obj2;
            C3311w0 c3311w1 = c3311w0;
            Be.f<?> fVar2 = fVar;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C3311w0.f36352a;
            c3311w1.getClass();
            do {
                obj2 = C3311w0.f36352a.get(c3311w1);
                if (!(obj2 instanceof InterfaceC3292m0)) {
                    fVar2.e(Unit.f31176a);
                }
                return Unit.f31176a;
            } while (c3311w1.j0(obj2) < 0);
            fVar2.d(J.f(c3311w1, true, c3311w1.new e(fVar2)));
            return Unit.f31176a;
        }
    }

    public C3311w0(boolean z10) {
        this._state$volatile = z10 ? C3317z0.f36378g : C3317z0.f36377f;
    }

    public static C3299q Z(o oVar) {
        while (oVar.h()) {
            o oVarE = oVar.e();
            if (oVarE == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = o.f38107b;
                Object obj = atomicReferenceFieldUpdater.get(oVar);
                while (true) {
                    oVar = (o) obj;
                    if (!oVar.h()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(oVar);
                }
            } else {
                oVar = oVarE;
            }
        }
        while (true) {
            oVar = oVar.g();
            if (!oVar.h()) {
                if (oVar instanceof C3299q) {
                    return (C3299q) oVar;
                }
                if (oVar instanceof D0) {
                    return null;
                }
            }
        }
    }

    public static String k0(Object obj) {
        if (!(obj instanceof c)) {
            if (obj instanceof InterfaceC3292m0) {
                return ((InterfaceC3292m0) obj).getF36295a() ? "Active" : "New";
            }
            return obj instanceof C3308v ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        if (cVar.e()) {
            return "Cancelling";
        }
        return c.f36359b.get(cVar) == 1 ? "Completing" : "Active";
    }

    public void A(@NotNull CancellationException cancellationException) {
        z(cancellationException);
    }

    public final boolean B(Throwable th) {
        if (V()) {
            return true;
        }
        boolean z10 = th instanceof CancellationException;
        InterfaceC3297p interfaceC3297p = (InterfaceC3297p) f36353b.get(this);
        if (interfaceC3297p == null || interfaceC3297p == F0.f36252a) {
            return z10;
        }
        return interfaceC3297p.c(th) || z10;
    }

    @Override // p316te.InterfaceC3301r0
    public final boolean B0() {
        return !(f36352a.get(this) instanceof InterfaceC3292m0);
    }

    @NotNull
    public String C() {
        return "Job was cancelled";
    }

    @Override // p174kotlin.coroutines.CoroutineContext
    @NotNull
    public final CoroutineContext D(@NotNull CoroutineContext.a<?> aVar) {
        return CoroutineContext.Element.a.b(this, aVar);
    }

    public boolean F(@NotNull Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return z(th) && getF36343c();
    }

    public final void G(InterfaceC3292m0 interfaceC3292m0, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36353b;
        InterfaceC3297p interfaceC3297p = (InterfaceC3297p) atomicReferenceFieldUpdater.get(this);
        if (interfaceC3297p != null) {
            interfaceC3297p.dispose();
            atomicReferenceFieldUpdater.set(this, F0.f36252a);
        }
        C3310w c3310w = null;
        C3308v c3308v = obj instanceof C3308v ? (C3308v) obj : null;
        Throwable th = c3308v != null ? c3308v.f36350a : null;
        if (interfaceC3292m0 instanceof AbstractC3309v0) {
            try {
                ((AbstractC3309v0) interfaceC3292m0).k(th);
                return;
            } catch (Throwable th2) {
                R(new C3310w("Exception in completion handler " + interfaceC3292m0 + " for " + this, th2));
                return;
            }
        }
        D0 f36362a = interfaceC3292m0.getF36329a();
        if (f36362a != null) {
            f36362a.d(new m(1), 1);
            Object obj2 = o.f38106a.get(f36362a);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            for (o oVarG = (o) obj2; !oVarG.equals(f36362a); oVarG = oVarG.g()) {
                if (oVarG instanceof AbstractC3309v0) {
                    try {
                        ((AbstractC3309v0) oVarG).k(th);
                    } catch (Throwable th3) {
                        if (c3310w != null) {
                            kotlin.e.a(c3310w, th3);
                        } else {
                            c3310w = new C3310w("Exception in completion handler " + oVarG + " for " + this, th3);
                            Unit unit = Unit.f31176a;
                        }
                    }
                }
            }
            if (c3310w != null) {
                R(c3310w);
            }
        }
    }

    public final Throwable H(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new C3303s0(C(), null, this) : th;
        }
        Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((H0) obj).l0();
    }

    public final Object I(c cVar, Object obj) {
        Throwable thK;
        C3308v c3308v = obj instanceof C3308v ? (C3308v) obj : null;
        Throwable th = c3308v != null ? c3308v.f36350a : null;
        synchronized (cVar) {
            cVar.e();
            ArrayList<Throwable> arrayListF = cVar.f(th);
            thK = K(cVar, arrayListF);
            if (thK != null && arrayListF.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListF.size()));
                for (Throwable th2 : arrayListF) {
                    if (th2 != thK && th2 != thK && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        kotlin.e.a(thK, th2);
                    }
                }
            }
        }
        if (thK != null && thK != th) {
            obj = new C3308v(thK, false, 2, null);
        }
        if (thK != null && (B(thK) || Q(thK))) {
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C3308v.f36349b.compareAndSet((C3308v) obj, 0, 1);
        }
        c0(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36352a;
        Object c3294n0 = obj instanceof InterfaceC3292m0 ? new C3294n0((InterfaceC3292m0) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, cVar, c3294n0) && atomicReferenceFieldUpdater.get(this) == cVar) {
        }
        G(cVar, obj);
        return obj;
    }

    @Nullable
    public final Object J() throws Throwable {
        Object obj = f36352a.get(this);
        if (obj instanceof InterfaceC3292m0) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (obj instanceof C3308v) {
            throw ((C3308v) obj).f36350a;
        }
        return C3317z0.a(obj);
    }

    public final Throwable K(c cVar, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (cVar.e()) {
                return new C3303s0(C(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof S0) {
            for (Object obj2 : arrayList) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof S0)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    @Override // p316te.InterfaceC3301r0
    @NotNull
    public final Z L(@NotNull Function1<? super Throwable, Unit> function1) {
        return U(true, new C3300q0(function1));
    }

    /* JADX INFO: renamed from: N */
    public boolean getF36343c() {
        return true;
    }

    public boolean O() {
        return this instanceof C3304t;
    }

    public final D0 P(InterfaceC3292m0 interfaceC3292m0) {
        D0 f36362a = interfaceC3292m0.getF36329a();
        if (f36362a != null) {
            return f36362a;
        }
        if (interfaceC3292m0 instanceof C3272c0) {
            return new D0();
        }
        if (interfaceC3292m0 instanceof AbstractC3309v0) {
            h0((AbstractC3309v0) interfaceC3292m0);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC3292m0).toString());
    }

    public boolean Q(@NotNull Throwable th) {
        return false;
    }

    public void R(@NotNull C3310w c3310w) {
        throw c3310w;
    }

    public final void T(@Nullable InterfaceC3301r0 interfaceC3301r0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36353b;
        if (interfaceC3301r0 == null) {
            atomicReferenceFieldUpdater.set(this, F0.f36252a);
            return;
        }
        interfaceC3301r0.start();
        InterfaceC3297p interfaceC3297pO0 = interfaceC3301r0.o0(this);
        atomicReferenceFieldUpdater.set(this, interfaceC3297pO0);
        if (B0()) {
            interfaceC3297pO0.dispose();
            atomicReferenceFieldUpdater.set(this, F0.f36252a);
        }
    }

    @NotNull
    public final Z U(boolean z10, @NotNull AbstractC3309v0 abstractC3309v0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        boolean z11;
        boolean zD;
        abstractC3309v0.f36351d = this;
        loop0: while (true) {
            atomicReferenceFieldUpdater = f36352a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            z11 = true;
            if (!(obj instanceof C3272c0)) {
                if (!(obj instanceof InterfaceC3292m0)) {
                    z11 = false;
                    break;
                }
                InterfaceC3292m0 interfaceC3292m0 = (InterfaceC3292m0) obj;
                D0 f36362a = interfaceC3292m0.getF36329a();
                if (f36362a == null) {
                    Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    h0((AbstractC3309v0) obj);
                } else {
                    if (abstractC3309v0.j()) {
                        c cVar = interfaceC3292m0 instanceof c ? (c) interfaceC3292m0 : null;
                        Throwable thD = cVar != null ? cVar.d() : null;
                        if (thD != null) {
                            if (z10) {
                                abstractC3309v0.k(thD);
                            }
                            return F0.f36252a;
                        }
                        zD = f36362a.d(abstractC3309v0, 5);
                    } else {
                        zD = f36362a.d(abstractC3309v0, 1);
                    }
                    if (zD) {
                        break;
                    }
                }
            } else {
                C3272c0 c3272c0 = (C3272c0) obj;
                if (c3272c0.f36295a) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, abstractC3309v0)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj);
                } else {
                    e0(c3272c0);
                }
            }
        }
        if (z11) {
            return abstractC3309v0;
        }
        if (z10) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            C3308v c3308v = obj2 instanceof C3308v ? (C3308v) obj2 : null;
            abstractC3309v0.k(c3308v != null ? c3308v.f36350a : null);
        }
        return F0.f36252a;
    }

    public boolean V() {
        return this instanceof C3275e;
    }

    public final boolean W(@Nullable Object obj) {
        Object objM0;
        do {
            objM0 = m0(f36352a.get(this), obj);
            if (objM0 == C3317z0.f36372a) {
                return false;
            }
            if (objM0 == C3317z0.f36373b) {
                return true;
            }
        } while (objM0 == C3317z0.f36374c);
        w(objM0);
        return true;
    }

    @Nullable
    public final Object X(@Nullable Object obj) {
        Object objM0;
        do {
            objM0 = m0(f36352a.get(this), obj);
            if (objM0 == C3317z0.f36372a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C3308v c3308v = obj instanceof C3308v ? (C3308v) obj : null;
                throw new IllegalStateException(str, c3308v != null ? c3308v.f36350a : null);
            }
        } while (objM0 == C3317z0.f36374c);
        return objM0;
    }

    @NotNull
    public String Y() {
        return getClass().getSimpleName();
    }

    @Override // p316te.InterfaceC3301r0
    public boolean a() {
        Object obj = f36352a.get(this);
        return (obj instanceof InterfaceC3292m0) && ((InterfaceC3292m0) obj).getF36295a();
    }

    public final void a0(D0 d10, Throwable th) {
        d10.getClass();
        d10.d(new m(4), 4);
        Object obj = o.f38106a.get(d10);
        Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        C3310w c3310w = null;
        for (o oVarG = (o) obj; !oVarG.equals(d10); oVarG = oVarG.g()) {
            if ((oVarG instanceof AbstractC3309v0) && ((AbstractC3309v0) oVarG).j()) {
                try {
                    ((AbstractC3309v0) oVarG).k(th);
                } catch (Throwable th2) {
                    if (c3310w != null) {
                        kotlin.e.a(c3310w, th2);
                    } else {
                        c3310w = new C3310w("Exception in completion handler " + oVarG + " for " + this, th2);
                        Unit unit = Unit.f31176a;
                    }
                }
            }
        }
        if (c3310w != null) {
            R(c3310w);
        }
        B(th);
    }

    @Override // p316te.InterfaceC3301r0
    public void b(@Nullable CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new C3303s0(C(), null, this);
        }
        A(cancellationException);
    }

    @Override // p316te.InterfaceC3301r0
    @NotNull
    public final Be.a b0() {
        f fVar = f.f36367a;
        Intrinsics.d(fVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        P.e(3, fVar);
        return new Be.a(this, fVar, null, 4, null);
    }

    public void c0(@Nullable Object obj) {
    }

    public void d0() {
    }

    public Object e() {
        return J();
    }

    public final void e0(C3272c0 c3272c0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        D0 d10 = new D0();
        Object c3290l0 = d10;
        if (!c3272c0.f36295a) {
            c3290l0 = new C3290l0(d10);
        }
        do {
            atomicReferenceFieldUpdater = f36352a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, c3272c0, c3290l0)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == c3272c0);
    }

    public boolean f0(Object obj) {
        return W(obj);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    @NotNull
    public final CoroutineContext.a<?> getKey() {
        return InterfaceC3301r0.f36340i3;
    }

    public final void h0(AbstractC3309v0 abstractC3309v0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        D0 d10 = new D0();
        abstractC3309v0.getClass();
        o.f38107b.set(d10, abstractC3309v0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = o.f38106a;
        atomicReferenceFieldUpdater2.set(d10, abstractC3309v0);
        loop0: while (atomicReferenceFieldUpdater2.get(abstractC3309v0) == abstractC3309v0) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(abstractC3309v0, abstractC3309v0, d10)) {
                    d10.f(abstractC3309v0);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(abstractC3309v0) == abstractC3309v0);
        }
        o oVarG = abstractC3309v0.g();
        do {
            atomicReferenceFieldUpdater = f36352a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC3309v0, oVarG)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == abstractC3309v0);
    }

    @Override // p316te.InterfaceC3301r0
    public final boolean isCancelled() {
        Object obj = f36352a.get(this);
        return (obj instanceof C3308v) || ((obj instanceof c) && ((c) obj).e());
    }

    @Override // p174kotlin.coroutines.CoroutineContext
    @Nullable
    public final <E extends CoroutineContext.Element> E j(@NotNull CoroutineContext.a<E> aVar) {
        return (E) CoroutineContext.Element.a.a(this, aVar);
    }

    public final int j0(Object obj) {
        boolean z10 = obj instanceof C3272c0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36352a;
        if (z10) {
            if (((C3272c0) obj).f36295a) {
                return 0;
            }
            C3272c0 c3272c0 = C3317z0.f36378g;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c3272c0)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            d0();
            return 1;
        }
        if (!(obj instanceof C3290l0)) {
            return 0;
        }
        D0 d10 = ((C3290l0) obj).f36329a;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, d10)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        d0();
        return 1;
    }

    @Override // p174kotlin.coroutines.CoroutineContext
    @NotNull
    public final CoroutineContext k(@NotNull CoroutineContext coroutineContext) {
        return CoroutineContext.Element.a.c(coroutineContext, this);
    }

    @NotNull
    public Be.b l() {
        C3313x0 c3313x0 = C3313x0.f36368a;
        Intrinsics.d(c3313x0, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        P.e(3, c3313x0);
        C3315y0 c3315y0 = C3315y0.f36369a;
        Intrinsics.d(c3315y0, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        P.e(3, c3315y0);
        return new Be.b(this, c3313x0, c3315y0, null, 8, null);
    }

    @Override // p316te.H0
    @NotNull
    public final CancellationException l0() {
        Throwable thD;
        Object obj = f36352a.get(this);
        if (obj instanceof c) {
            thD = ((c) obj).d();
        } else if (obj instanceof C3308v) {
            thD = ((C3308v) obj).f36350a;
        } else {
            if (obj instanceof InterfaceC3292m0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + obj).toString());
            }
            thD = null;
        }
        CancellationException cancellationException = thD instanceof CancellationException ? (CancellationException) thD : null;
        return cancellationException == null ? new C3303s0("Parent job is ".concat(k0(obj)), thD, this) : cancellationException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final Object m0(Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C c10;
        if (!(obj instanceof InterfaceC3292m0)) {
            return C3317z0.f36372a;
        }
        if (((obj instanceof C3272c0) || (obj instanceof AbstractC3309v0)) && !(obj instanceof C3299q) && !(obj2 instanceof C3308v)) {
            InterfaceC3292m0 interfaceC3292m0 = (InterfaceC3292m0) obj;
            C c11 = C3317z0.f36372a;
            Object c3294n0 = obj2 instanceof InterfaceC3292m0 ? new C3294n0((InterfaceC3292m0) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = f36352a;
                if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC3292m0, c3294n0)) {
                    c0(obj2);
                    G(interfaceC3292m0, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == interfaceC3292m0);
            return C3317z0.f36374c;
        }
        InterfaceC3292m0 interfaceC3292m1 = (InterfaceC3292m0) obj;
        D0 d0P = P(interfaceC3292m1);
        if (d0P == null) {
            return C3317z0.f36374c;
        }
        c cVar = interfaceC3292m1 instanceof c ? (c) interfaceC3292m1 : null;
        if (cVar == null) {
            cVar = new c(d0P, false, null);
        }
        I i10 = new I();
        synchronized (cVar) {
            try {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = c.f36359b;
                if (!(atomicIntegerFieldUpdater.get(cVar) == 1)) {
                    atomicIntegerFieldUpdater.set(cVar, 1);
                    if (cVar != interfaceC3292m1) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f36352a;
                        while (!atomicReferenceFieldUpdater2.compareAndSet(this, interfaceC3292m1, cVar)) {
                            if (atomicReferenceFieldUpdater2.get(this) != interfaceC3292m1) {
                                c10 = C3317z0.f36374c;
                            }
                        }
                    }
                    boolean zE = cVar.e();
                    C3308v c3308v = obj2 instanceof C3308v ? (C3308v) obj2 : null;
                    if (c3308v != null) {
                        cVar.c(c3308v.f36350a);
                    }
                    ?? D10 = zE ? 0 : cVar.d();
                    i10.f31220a = D10;
                    Unit unit = Unit.f31176a;
                    if (D10 != 0) {
                        a0(d0P, D10);
                    }
                    C3299q c3299qZ = Z(d0P);
                    if (c3299qZ != null && n0(cVar, c3299qZ, obj2)) {
                        return C3317z0.f36373b;
                    }
                    d0P.d(new m(2), 2);
                    C3299q c3299qZ2 = Z(d0P);
                    return (c3299qZ2 == null || !n0(cVar, c3299qZ2, obj2)) ? I(cVar, obj2) : C3317z0.f36373b;
                }
                c10 = C3317z0.f36372a;
                return c10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p316te.InterfaceC3301r0
    @Nullable
    public final Object n(@NotNull p077ed.c frame) throws Throwable {
        Object obj;
        do {
            obj = f36352a.get(this);
            if (!(obj instanceof InterfaceC3292m0)) {
                J.c(frame.getF36328e());
                return Unit.f31176a;
            }
        } while (j0(obj) < 0);
        C3289l c3289l = new C3289l(p061dd.a.b(frame), 1);
        c3289l.t();
        c3289l.x(new C3268a0(J.f(this, true, new J0(c3289l))));
        Object objR = c3289l.r();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objR == coroutineSingletons) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        if (objR != coroutineSingletons) {
            objR = Unit.f31176a;
        }
        return objR == coroutineSingletons ? objR : Unit.f31176a;
    }

    public final boolean n0(c cVar, C3299q c3299q, Object obj) {
        while (J.f(c3299q.f36338e, false, new b(this, cVar, c3299q, obj)) == F0.f36252a) {
            c3299q = Z(c3299q);
            if (c3299q == null) {
                return false;
            }
        }
        return true;
    }

    @Override // p316te.InterfaceC3301r0
    @NotNull
    public final CancellationException o() {
        CancellationException cancellationException;
        Object obj = f36352a.get(this);
        if (!(obj instanceof c)) {
            if (obj instanceof InterfaceC3292m0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(obj instanceof C3308v)) {
                return new C3303s0(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((C3308v) obj).f36350a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new C3303s0(C(), th, this) : cancellationException;
        }
        Throwable thD = ((c) obj).d();
        if (thD == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thD instanceof CancellationException ? (CancellationException) thD : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = C();
        }
        return new C3303s0(strConcat, thD, this);
    }

    @Override // p316te.InterfaceC3301r0
    @NotNull
    public final InterfaceC3297p o0(@NotNull C3311w0 c3311w0) {
        C3299q c3299q = new C3299q(c3311w0);
        c3299q.f36351d = this;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36352a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C3272c0) {
                C3272c0 c3272c0 = (C3272c0) obj;
                if (c3272c0.f36295a) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c3299q)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                        }
                    }
                    break loop0;
                }
                e0(c3272c0);
            } else {
                Throwable thD = null;
                if (!(obj instanceof InterfaceC3292m0)) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    C3308v c3308v = obj2 instanceof C3308v ? (C3308v) obj2 : null;
                    c3299q.k(c3308v != null ? c3308v.f36350a : null);
                    return F0.f36252a;
                }
                D0 f36362a = ((InterfaceC3292m0) obj).getF36329a();
                if (f36362a != null) {
                    if (!f36362a.d(c3299q, 7)) {
                        boolean zD = f36362a.d(c3299q, 3);
                        Object obj3 = atomicReferenceFieldUpdater.get(this);
                        if (obj3 instanceof c) {
                            thD = ((c) obj3).d();
                        } else {
                            C3308v c3308v2 = obj3 instanceof C3308v ? (C3308v) obj3 : null;
                            if (c3308v2 != null) {
                                thD = c3308v2.f36350a;
                            }
                        }
                        c3299q.k(thD);
                        if (zD) {
                            break;
                        }
                        return F0.f36252a;
                    }
                    break;
                }
                Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                h0((AbstractC3309v0) obj);
            }
        }
        return c3299q;
    }

    @Override // p174kotlin.coroutines.CoroutineContext
    public final <R> R q0(R r10, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return operation.invoke(r10, this);
    }

    @Override // p316te.InterfaceC3301r0
    @NotNull
    public final Z s0(boolean z10, boolean z11, @NotNull C3307u0 c3307u0) {
        return U(z11, z10 ? new C3298p0(c3307u0) : new C3300q0(c3307u0));
    }

    @Override // p316te.InterfaceC3301r0
    public final boolean start() {
        int iJ0;
        do {
            iJ0 = j0(f36352a.get(this));
            if (iJ0 == 0) {
                return false;
            }
        } while (iJ0 != 1);
        return true;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Y() + '{' + k0(f36352a.get(this)) + '}');
        sb2.append('@');
        sb2.append(J.d(this));
        return sb2.toString();
    }

    @Override // p316te.r
    public final void u(@NotNull C3311w0 c3311w0) {
        z(c3311w0);
    }

    public void w(@Nullable Object obj) {
    }

    public void x(@Nullable Object obj) {
        w(obj);
    }

    @Nullable
    public final Object y(@NotNull p045cd.b<Object> frame) throws Throwable {
        Object obj;
        do {
            obj = f36352a.get(this);
            if (!(obj instanceof InterfaceC3292m0)) {
                if (obj instanceof C3308v) {
                    throw ((C3308v) obj).f36350a;
                }
                return C3317z0.a(obj);
            }
        } while (j0(obj) < 0);
        a aVar = new a(p061dd.a.b(frame), this);
        aVar.t();
        aVar.x(new C3268a0(J.f(this, true, new I0(aVar))));
        Object objR = aVar.r();
        if (objR == CoroutineSingletons.COROUTINE_SUSPENDED) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR;
    }

    public final boolean z(@Nullable Object obj) {
        C c10;
        Object objM0 = C3317z0.f36372a;
        if (O()) {
            do {
                Object obj2 = f36352a.get(this);
                if (obj2 instanceof InterfaceC3292m0) {
                    if (obj2 instanceof c) {
                        c cVar = (c) obj2;
                        cVar.getClass();
                        if (c.f36359b.get(cVar) == 1) {
                        }
                    }
                    objM0 = m0(obj2, new C3308v(H(obj), false, 2, null));
                }
                objM0 = C3317z0.f36372a;
                break;
            } while (objM0 == C3317z0.f36374c);
            if (objM0 == C3317z0.f36373b) {
                return true;
            }
        }
        if (objM0 == C3317z0.f36372a) {
            Throwable thH = null;
            loop1: while (true) {
                Object obj3 = f36352a.get(this);
                if (obj3 instanceof c) {
                    synchronized (obj3) {
                        try {
                            c cVar2 = (c) obj3;
                            cVar2.getClass();
                            if (c.f36361d.get(cVar2) == C3317z0.f36376e) {
                                c10 = C3317z0.f36375d;
                            } else {
                                boolean zE = ((c) obj3).e();
                                if (obj != null || !zE) {
                                    if (thH == null) {
                                        thH = H(obj);
                                    }
                                    ((c) obj3).c(thH);
                                }
                                Throwable thD = zE ? null : ((c) obj3).d();
                                if (thD != null) {
                                    a0(((c) obj3).f36362a, thD);
                                }
                                c10 = C3317z0.f36372a;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else if (obj3 instanceof InterfaceC3292m0) {
                    if (thH == null) {
                        thH = H(obj);
                    }
                    InterfaceC3292m0 interfaceC3292m0 = (InterfaceC3292m0) obj3;
                    if (interfaceC3292m0.getF36295a()) {
                        D0 d0P = P(interfaceC3292m0);
                        if (d0P == null) {
                            continue;
                        } else {
                            c cVar3 = new c(d0P, false, thH);
                            while (true) {
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36352a;
                                if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC3292m0, cVar3)) {
                                    a0(d0P, thH);
                                    c10 = C3317z0.f36372a;
                                } else if (atomicReferenceFieldUpdater.get(this) != interfaceC3292m0) {
                                }
                            }
                        }
                    } else {
                        Object objM1 = m0(obj3, new C3308v(thH, false, 2, null));
                        if (objM1 == C3317z0.f36372a) {
                            throw new IllegalStateException(("Cannot happen in " + obj3).toString());
                        }
                        if (objM1 != C3317z0.f36374c) {
                            objM0 = objM1;
                            break;
                        }
                    }
                } else {
                    c10 = C3317z0.f36375d;
                }
                objM0 = c10;
                break;
            }
        }
        if (objM0 != C3317z0.f36372a && objM0 != C3317z0.f36373b) {
            if (objM0 == C3317z0.f36375d) {
                return false;
            }
            w(objM0);
        }
        return true;
    }
}
